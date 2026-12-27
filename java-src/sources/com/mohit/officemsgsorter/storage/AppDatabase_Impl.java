package com.mohit.officemsgsorter.storage;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile MessageDao _messageDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) { // from class: com.mohit.officemsgsorter.storage.AppDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `saved_messages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `bucket` TEXT NOT NULL, `subType` TEXT NOT NULL, `primaryId` TEXT NOT NULL, `routeOrLocation` TEXT NOT NULL, `metricOrTime` TEXT NOT NULL, `extraTag` TEXT NOT NULL, `groupName` TEXT NOT NULL, `rawMessage` TEXT NOT NULL, `contentHash` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_saved_messages_bucket_timestamp` ON `saved_messages` (`bucket`, `timestamp`)");
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_saved_messages_contentHash` ON `saved_messages` (`contentHash`)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '77a2e9932aeb1d5a5931533ce0ded3a6')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `saved_messages`");
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                AppDatabase_Impl.this.mDatabase = db;
                AppDatabase_Impl.this.internalInitInvalidationTracker(db);
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap<String, TableInfo.Column> _columnsSavedMessages = new HashMap<>(11);
                _columnsSavedMessages.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsSavedMessages.put("bucket", new TableInfo.Column("bucket", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("subType", new TableInfo.Column("subType", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("primaryId", new TableInfo.Column("primaryId", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("routeOrLocation", new TableInfo.Column("routeOrLocation", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("metricOrTime", new TableInfo.Column("metricOrTime", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("extraTag", new TableInfo.Column("extraTag", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("groupName", new TableInfo.Column("groupName", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("rawMessage", new TableInfo.Column("rawMessage", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("contentHash", new TableInfo.Column("contentHash", "TEXT", true, 0, null, 1));
                _columnsSavedMessages.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysSavedMessages = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesSavedMessages = new HashSet<>(2);
                _indicesSavedMessages.add(new TableInfo.Index("index_saved_messages_bucket_timestamp", false, Arrays.asList("bucket", "timestamp"), Arrays.asList("ASC", "ASC")));
                _indicesSavedMessages.add(new TableInfo.Index("index_saved_messages_contentHash", true, Arrays.asList("contentHash"), Arrays.asList("ASC")));
                TableInfo _infoSavedMessages = new TableInfo("saved_messages", _columnsSavedMessages, _foreignKeysSavedMessages, _indicesSavedMessages);
                TableInfo _existingSavedMessages = TableInfo.read(db, "saved_messages");
                if (!_infoSavedMessages.equals(_existingSavedMessages)) {
                    return new RoomOpenHelper.ValidationResult(false, "saved_messages(com.mohit.officemsgsorter.storage.SavedMessageEntity).\n Expected:\n" + _infoSavedMessages + "\n Found:\n" + _existingSavedMessages);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "77a2e9932aeb1d5a5931533ce0ded3a6", "5656bde2e09e5db36ad9010eb6d2cab2");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap<String, String> _shadowTablesMap = new HashMap<>(0);
        HashMap<String, Set<String>> _viewTables = new HashMap<>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "saved_messages");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `saved_messages`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(MessageDao.class, MessageDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<>();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        List<Migration> _autoMigrations = new ArrayList<>();
        return _autoMigrations;
    }

    @Override // com.mohit.officemsgsorter.storage.AppDatabase
    public MessageDao messageDao() {
        MessageDao messageDao;
        if (this._messageDao != null) {
            return this._messageDao;
        }
        synchronized (this) {
            if (this._messageDao == null) {
                this._messageDao = new MessageDao_Impl(this);
            }
            messageDao = this._messageDao;
        }
        return messageDao;
    }
}
