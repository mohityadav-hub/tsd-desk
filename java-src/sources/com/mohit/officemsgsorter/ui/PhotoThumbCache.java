package com.mohit.officemsgsorter.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mohit/officemsgsorter/ui/PhotoThumbCache;", "", "<init>", "()V", "TARGET_PX", "", "cache", "Landroid/util/LruCache;", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "get", "hash", "load", "path", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class PhotoThumbCache {
    private static final int TARGET_PX = 160;
    public static final PhotoThumbCache INSTANCE = new PhotoThumbCache();
    private static final LruCache<String, ImageBitmap> cache = new LruCache<>(48);

    private PhotoThumbCache() {
    }

    public final ImageBitmap get(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        if (StringsKt.isBlank(hash)) {
            return null;
        }
        return cache.get(hash);
    }

    public final ImageBitmap load(String path, String hash) {
        Object m6865constructorimpl;
        BitmapFactory.Options bounds;
        ImageBitmap it;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(hash, "hash");
        if (!StringsKt.isBlank(hash) && (it = cache.get(hash)) != null) {
            return it;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PhotoThumbCache photoThumbCache = this;
            bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(path, bounds);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (bounds.outWidth > 0 && bounds.outHeight > 0) {
            int sample = 1;
            while (bounds.outWidth / (sample * 2) >= TARGET_PX && bounds.outHeight / (sample * 2) >= TARGET_PX) {
                sample *= 2;
            }
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = sample;
            opts.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap bitmap = BitmapFactory.decodeFile(path, opts);
            if (bitmap == null) {
                return null;
            }
            ImageBitmap image = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
            if (!StringsKt.isBlank(hash)) {
                cache.put(hash, image);
            }
            m6865constructorimpl = Result.m6865constructorimpl(image);
            return (ImageBitmap) (Result.m6871isFailureimpl(m6865constructorimpl) ? null : m6865constructorimpl);
        }
        return null;
    }
}
