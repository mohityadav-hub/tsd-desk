package com.mohit.officemsgsorter.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import com.mohit.officemsgsorter.storage.AppDatabase;
import com.mohit.officemsgsorter.storage.BackupAndExportManager;
import com.mohit.officemsgsorter.storage.MessageDao;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

public final class AutoBackupManager {
    private static final String TAG = "TSDDeskPro";
    private static final String PREFS = "tsd_desk_prefs";
    private static final String KEY_LAST_AUTO_BACKUP = "last_auto_backup_ms";
    private static final long INTERVAL_MS = 24L * 60L * 60L * 1000L;
    private static final int KEEP_BACKUPS = 7;
    private static final String AUTO_BACKUP_PREFIX = "tsd_desk_auto_backup_";

    private AutoBackupManager() {
    }

    public static void maybeSchedule(Context context) {
        try {
            if (context == null) {
                return;
            }
            SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
            long now = System.currentTimeMillis();
            long last = prefs.getLong(KEY_LAST_AUTO_BACKUP, 0L);
            if (last > 0L && now - last < INTERVAL_MS) {
                return;
            }
            prefs.edit().putLong(KEY_LAST_AUTO_BACKUP, now).apply();
            final Context app = context.getApplicationContext() != null ? context.getApplicationContext() : context;
            Thread worker = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        perform(app);
                    } catch (Throwable t) {
                        Log.w(TAG, "Auto backup failed", t);
                    }
                }
            }, "tsd-auto-backup");
            worker.start();
        } catch (Throwable t) {
            Log.w(TAG, "Auto backup schedule failed", t);
        }
    }

    private static void perform(Context context) {
        File dir = context.getExternalFilesDir("backups");
        if (dir == null) {
            dir = new File(context.getFilesDir(), "backups");
        }
        if (dir == null) {
            return;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, AUTO_BACKUP_PREFIX + System.currentTimeMillis() + ".json");
        Uri uri = Uri.fromFile(file);
        MessageDao dao = AppDatabase.Companion.get(context).messageDao();
        BackupDone done = new BackupDone(dir, file);
        Object result = BackupAndExportManager.INSTANCE.writeJsonBackupToUri(context, uri, dao, done);
        if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            done.finish(result);
        }
    }

    private static final class BackupDone implements Continuation<Object> {
        private final File dir;
        private final File file;
        private final AtomicBoolean finished = new AtomicBoolean(false);

        BackupDone(File dir, File file) {
            this.dir = dir;
            this.file = file;
        }

        @Override
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override
        public void resumeWith(Object result) {
            finish(result);
        }

        void finish(Object result) {
            if (!finished.compareAndSet(false, true)) {
                return;
            }
            try {
                boolean success = result != null;
                if (success) {
                    try {
                        ResultKt.throwOnFailure(result);
                    } catch (Throwable failure) {
                        success = false;
                    }
                }
                if (!success) {
                    deleteQuietly(file);
                    return;
                }
                rotateBackups();
            } catch (Throwable t) {
                Log.w(TAG, "Auto backup cleanup failed", t);
            }
        }

        private void rotateBackups() {
            File[] files = dir.listFiles();
            if (files == null || files.length == 0) {
                return;
            }
            List<File> backups = new ArrayList<File>(files.length);
            for (File candidate : files) {
                if (candidate != null && candidate.getName().startsWith(AUTO_BACKUP_PREFIX)) {
                    backups.add(candidate);
                }
            }
            if (backups.size() <= KEEP_BACKUPS) {
                return;
            }
            Collections.sort(backups, new Comparator<File>() {
                @Override
                public int compare(File a, File b) {
                    return Long.compare(a.lastModified(), b.lastModified());
                }
            });
            int removeCount = backups.size() - KEEP_BACKUPS;
            for (int i = 0; i < removeCount; i++) {
                deleteQuietly(backups.get(i));
            }
        }

        private static void deleteQuietly(File target) {
            try {
                if (target != null && target.exists()) {
                    target.delete();
                }
            } catch (Throwable ignore) {
            }
        }
    }
}
