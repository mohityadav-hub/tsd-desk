package com.mohit.officemsgsorter.storage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class MessageDao_Impl implements MessageDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<SavedMessageEntity> __insertionAdapterOfSavedMessageEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final SharedSQLiteStatement __preparedStmtOfDeleteOlderThan;
    private final EntityDeletionOrUpdateAdapter<SavedMessageEntity> __updateAdapterOfSavedMessageEntity;

    public MessageDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfSavedMessageEntity = new EntityInsertionAdapter<SavedMessageEntity>(__db) { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `saved_messages` (`id`,`bucket`,`subType`,`primaryId`,`routeOrLocation`,`metricOrTime`,`extraTag`,`groupName`,`rawMessage`,`contentHash`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final SavedMessageEntity entity) {
                statement.bindLong(1, entity.getId());
                statement.bindString(2, entity.getBucket());
                statement.bindString(3, entity.getSubType());
                statement.bindString(4, entity.getPrimaryId());
                statement.bindString(5, entity.getRouteOrLocation());
                statement.bindString(6, entity.getMetricOrTime());
                statement.bindString(7, entity.getExtraTag());
                statement.bindString(8, entity.getGroupName());
                statement.bindString(9, entity.getRawMessage());
                statement.bindString(10, entity.getContentHash());
                statement.bindLong(11, entity.getTimestamp());
            }
        };
        this.__updateAdapterOfSavedMessageEntity = new EntityDeletionOrUpdateAdapter<SavedMessageEntity>(__db) { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `saved_messages` SET `id` = ?,`bucket` = ?,`subType` = ?,`primaryId` = ?,`routeOrLocation` = ?,`metricOrTime` = ?,`extraTag` = ?,`groupName` = ?,`rawMessage` = ?,`contentHash` = ?,`timestamp` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final SavedMessageEntity entity) {
                statement.bindLong(1, entity.getId());
                statement.bindString(2, entity.getBucket());
                statement.bindString(3, entity.getSubType());
                statement.bindString(4, entity.getPrimaryId());
                statement.bindString(5, entity.getRouteOrLocation());
                statement.bindString(6, entity.getMetricOrTime());
                statement.bindString(7, entity.getExtraTag());
                statement.bindString(8, entity.getGroupName());
                statement.bindString(9, entity.getRawMessage());
                statement.bindString(10, entity.getContentHash());
                statement.bindLong(11, entity.getTimestamp());
                statement.bindLong(12, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM saved_messages WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteOlderThan = new SharedSQLiteStatement(__db) { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM saved_messages WHERE timestamp < ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM saved_messages";
            }
        };
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object insertIfNew(final SavedMessageEntity msg, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                MessageDao_Impl.this.__db.beginTransaction();
                try {
                    Long _result = Long.valueOf(MessageDao_Impl.this.__insertionAdapterOfSavedMessageEntity.insertAndReturnId(msg));
                    MessageDao_Impl.this.__db.setTransactionSuccessful();
                    return _result;
                } finally {
                    MessageDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object update(final SavedMessageEntity msg, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.7
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                MessageDao_Impl.this.__db.beginTransaction();
                try {
                    MessageDao_Impl.this.__updateAdapterOfSavedMessageEntity.handle(msg);
                    MessageDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    MessageDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object deleteById(final long id, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.8
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = MessageDao_Impl.this.__preparedStmtOfDeleteById.acquire();
                _stmt.bindLong(1, id);
                try {
                    MessageDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        MessageDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.INSTANCE;
                    } finally {
                        MessageDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    MessageDao_Impl.this.__preparedStmtOfDeleteById.release(_stmt);
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object deleteOlderThan(final long cutoffMillis, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement _stmt = MessageDao_Impl.this.__preparedStmtOfDeleteOlderThan.acquire();
                _stmt.bindLong(1, cutoffMillis);
                try {
                    MessageDao_Impl.this.__db.beginTransaction();
                    try {
                        Integer _result = Integer.valueOf(_stmt.executeUpdateDelete());
                        MessageDao_Impl.this.__db.setTransactionSuccessful();
                        return _result;
                    } finally {
                        MessageDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    MessageDao_Impl.this.__preparedStmtOfDeleteOlderThan.release(_stmt);
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object deleteAll(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.10
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = MessageDao_Impl.this.__preparedStmtOfDeleteAll.acquire();
                try {
                    MessageDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        MessageDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.INSTANCE;
                    } finally {
                        MessageDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    MessageDao_Impl.this.__preparedStmtOfDeleteAll.release(_stmt);
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Flow<List<SavedMessageEntity>> observeAll() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM saved_messages ORDER BY timestamp ASC, id ASC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"saved_messages"}, new Callable<List<SavedMessageEntity>>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.11
            @Override // java.util.concurrent.Callable
            public List<SavedMessageEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(MessageDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfBucket = CursorUtil.getColumnIndexOrThrow(_cursor, "bucket");
                    int _cursorIndexOfSubType = CursorUtil.getColumnIndexOrThrow(_cursor, "subType");
                    int _cursorIndexOfPrimaryId = CursorUtil.getColumnIndexOrThrow(_cursor, "primaryId");
                    int _cursorIndexOfRouteOrLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "routeOrLocation");
                    int _cursorIndexOfMetricOrTime = CursorUtil.getColumnIndexOrThrow(_cursor, "metricOrTime");
                    int _cursorIndexOfExtraTag = CursorUtil.getColumnIndexOrThrow(_cursor, "extraTag");
                    int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
                    int _cursorIndexOfRawMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "rawMessage");
                    int _cursorIndexOfContentHash = CursorUtil.getColumnIndexOrThrow(_cursor, "contentHash");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    List<SavedMessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpBucket = _cursor.getString(_cursorIndexOfBucket);
                        String _tmpSubType = _cursor.getString(_cursorIndexOfSubType);
                        String _tmpPrimaryId = _cursor.getString(_cursorIndexOfPrimaryId);
                        String _tmpRouteOrLocation = _cursor.getString(_cursorIndexOfRouteOrLocation);
                        String _tmpMetricOrTime = _cursor.getString(_cursorIndexOfMetricOrTime);
                        String _tmpExtraTag = _cursor.getString(_cursorIndexOfExtraTag);
                        String _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
                        String _tmpRawMessage = _cursor.getString(_cursorIndexOfRawMessage);
                        String _tmpContentHash = _cursor.getString(_cursorIndexOfContentHash);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        SavedMessageEntity _item = new SavedMessageEntity(_tmpId, _tmpBucket, _tmpSubType, _tmpPrimaryId, _tmpRouteOrLocation, _tmpMetricOrTime, _tmpExtraTag, _tmpGroupName, _tmpRawMessage, _tmpContentHash, _tmpTimestamp);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object getAllOnce(final Continuation<? super List<SavedMessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM saved_messages ORDER BY id ASC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<SavedMessageEntity>>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.12
            @Override // java.util.concurrent.Callable
            public List<SavedMessageEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(MessageDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfBucket = CursorUtil.getColumnIndexOrThrow(_cursor, "bucket");
                    int _cursorIndexOfSubType = CursorUtil.getColumnIndexOrThrow(_cursor, "subType");
                    int _cursorIndexOfPrimaryId = CursorUtil.getColumnIndexOrThrow(_cursor, "primaryId");
                    int _cursorIndexOfRouteOrLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "routeOrLocation");
                    int _cursorIndexOfMetricOrTime = CursorUtil.getColumnIndexOrThrow(_cursor, "metricOrTime");
                    int _cursorIndexOfExtraTag = CursorUtil.getColumnIndexOrThrow(_cursor, "extraTag");
                    int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
                    int _cursorIndexOfRawMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "rawMessage");
                    int _cursorIndexOfContentHash = CursorUtil.getColumnIndexOrThrow(_cursor, "contentHash");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    List<SavedMessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpBucket = _cursor.getString(_cursorIndexOfBucket);
                        String _tmpSubType = _cursor.getString(_cursorIndexOfSubType);
                        String _tmpPrimaryId = _cursor.getString(_cursorIndexOfPrimaryId);
                        String _tmpRouteOrLocation = _cursor.getString(_cursorIndexOfRouteOrLocation);
                        String _tmpMetricOrTime = _cursor.getString(_cursorIndexOfMetricOrTime);
                        String _tmpExtraTag = _cursor.getString(_cursorIndexOfExtraTag);
                        String _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
                        String _tmpRawMessage = _cursor.getString(_cursorIndexOfRawMessage);
                        String _tmpContentHash = _cursor.getString(_cursorIndexOfContentHash);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        SavedMessageEntity _item = new SavedMessageEntity(_tmpId, _tmpBucket, _tmpSubType, _tmpPrimaryId, _tmpRouteOrLocation, _tmpMetricOrTime, _tmpExtraTag, _tmpGroupName, _tmpRawMessage, _tmpContentHash, _tmpTimestamp);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Object getByBucketOnce(final String bucket, final Continuation<? super List<SavedMessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM saved_messages WHERE bucket = ? ORDER BY id DESC", 1);
        _statement.bindString(1, bucket);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<SavedMessageEntity>>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.13
            @Override // java.util.concurrent.Callable
            public List<SavedMessageEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(MessageDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfBucket = CursorUtil.getColumnIndexOrThrow(_cursor, "bucket");
                    int _cursorIndexOfSubType = CursorUtil.getColumnIndexOrThrow(_cursor, "subType");
                    int _cursorIndexOfPrimaryId = CursorUtil.getColumnIndexOrThrow(_cursor, "primaryId");
                    int _cursorIndexOfRouteOrLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "routeOrLocation");
                    int _cursorIndexOfMetricOrTime = CursorUtil.getColumnIndexOrThrow(_cursor, "metricOrTime");
                    int _cursorIndexOfExtraTag = CursorUtil.getColumnIndexOrThrow(_cursor, "extraTag");
                    int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
                    int _cursorIndexOfRawMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "rawMessage");
                    int _cursorIndexOfContentHash = CursorUtil.getColumnIndexOrThrow(_cursor, "contentHash");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    List<SavedMessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpBucket = _cursor.getString(_cursorIndexOfBucket);
                        String _tmpSubType = _cursor.getString(_cursorIndexOfSubType);
                        String _tmpPrimaryId = _cursor.getString(_cursorIndexOfPrimaryId);
                        String _tmpRouteOrLocation = _cursor.getString(_cursorIndexOfRouteOrLocation);
                        String _tmpMetricOrTime = _cursor.getString(_cursorIndexOfMetricOrTime);
                        String _tmpExtraTag = _cursor.getString(_cursorIndexOfExtraTag);
                        String _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
                        String _tmpRawMessage = _cursor.getString(_cursorIndexOfRawMessage);
                        String _tmpContentHash = _cursor.getString(_cursorIndexOfContentHash);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        SavedMessageEntity _item = new SavedMessageEntity(_tmpId, _tmpBucket, _tmpSubType, _tmpPrimaryId, _tmpRouteOrLocation, _tmpMetricOrTime, _tmpExtraTag, _tmpGroupName, _tmpRawMessage, _tmpContentHash, _tmpTimestamp);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Flow<List<SavedMessageEntity>> observeByBucket(final String bucket) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM saved_messages WHERE bucket = ? ORDER BY timestamp ASC, id ASC", 1);
        _statement.bindString(1, bucket);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"saved_messages"}, new Callable<List<SavedMessageEntity>>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.14
            @Override // java.util.concurrent.Callable
            public List<SavedMessageEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(MessageDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfBucket = CursorUtil.getColumnIndexOrThrow(_cursor, "bucket");
                    int _cursorIndexOfSubType = CursorUtil.getColumnIndexOrThrow(_cursor, "subType");
                    int _cursorIndexOfPrimaryId = CursorUtil.getColumnIndexOrThrow(_cursor, "primaryId");
                    int _cursorIndexOfRouteOrLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "routeOrLocation");
                    int _cursorIndexOfMetricOrTime = CursorUtil.getColumnIndexOrThrow(_cursor, "metricOrTime");
                    int _cursorIndexOfExtraTag = CursorUtil.getColumnIndexOrThrow(_cursor, "extraTag");
                    int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
                    int _cursorIndexOfRawMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "rawMessage");
                    int _cursorIndexOfContentHash = CursorUtil.getColumnIndexOrThrow(_cursor, "contentHash");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    List<SavedMessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpBucket = _cursor.getString(_cursorIndexOfBucket);
                        String _tmpSubType = _cursor.getString(_cursorIndexOfSubType);
                        String _tmpPrimaryId = _cursor.getString(_cursorIndexOfPrimaryId);
                        String _tmpRouteOrLocation = _cursor.getString(_cursorIndexOfRouteOrLocation);
                        String _tmpMetricOrTime = _cursor.getString(_cursorIndexOfMetricOrTime);
                        String _tmpExtraTag = _cursor.getString(_cursorIndexOfExtraTag);
                        String _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
                        String _tmpRawMessage = _cursor.getString(_cursorIndexOfRawMessage);
                        String _tmpContentHash = _cursor.getString(_cursorIndexOfContentHash);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        SavedMessageEntity _item = new SavedMessageEntity(_tmpId, _tmpBucket, _tmpSubType, _tmpPrimaryId, _tmpRouteOrLocation, _tmpMetricOrTime, _tmpExtraTag, _tmpGroupName, _tmpRawMessage, _tmpContentHash, _tmpTimestamp);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.mohit.officemsgsorter.storage.MessageDao
    public Flow<List<SavedMessageEntity>> searchAll(final String query) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM saved_messages WHERE rawMessage LIKE '%' || ? || '%' OR primaryId LIKE '%' || ? || '%' ORDER BY timestamp ASC, id ASC", 2);
        _statement.bindString(1, query);
        _statement.bindString(2, query);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"saved_messages"}, new Callable<List<SavedMessageEntity>>() { // from class: com.mohit.officemsgsorter.storage.MessageDao_Impl.15
            @Override // java.util.concurrent.Callable
            public List<SavedMessageEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(MessageDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfBucket = CursorUtil.getColumnIndexOrThrow(_cursor, "bucket");
                    int _cursorIndexOfSubType = CursorUtil.getColumnIndexOrThrow(_cursor, "subType");
                    int _cursorIndexOfPrimaryId = CursorUtil.getColumnIndexOrThrow(_cursor, "primaryId");
                    int _cursorIndexOfRouteOrLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "routeOrLocation");
                    int _cursorIndexOfMetricOrTime = CursorUtil.getColumnIndexOrThrow(_cursor, "metricOrTime");
                    int _cursorIndexOfExtraTag = CursorUtil.getColumnIndexOrThrow(_cursor, "extraTag");
                    int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
                    int _cursorIndexOfRawMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "rawMessage");
                    int _cursorIndexOfContentHash = CursorUtil.getColumnIndexOrThrow(_cursor, "contentHash");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    List<SavedMessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpBucket = _cursor.getString(_cursorIndexOfBucket);
                        String _tmpSubType = _cursor.getString(_cursorIndexOfSubType);
                        String _tmpPrimaryId = _cursor.getString(_cursorIndexOfPrimaryId);
                        String _tmpRouteOrLocation = _cursor.getString(_cursorIndexOfRouteOrLocation);
                        String _tmpMetricOrTime = _cursor.getString(_cursorIndexOfMetricOrTime);
                        String _tmpExtraTag = _cursor.getString(_cursorIndexOfExtraTag);
                        String _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
                        String _tmpRawMessage = _cursor.getString(_cursorIndexOfRawMessage);
                        String _tmpContentHash = _cursor.getString(_cursorIndexOfContentHash);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        SavedMessageEntity _item = new SavedMessageEntity(_tmpId, _tmpBucket, _tmpSubType, _tmpPrimaryId, _tmpRouteOrLocation, _tmpMetricOrTime, _tmpExtraTag, _tmpGroupName, _tmpRawMessage, _tmpContentHash, _tmpTimestamp);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
