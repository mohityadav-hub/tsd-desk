package com.mohit.officemsgsorter.storage;
import android.content.Context;
public abstract class AppDatabase {
    public static Companion Companion;
    public abstract MessageDao messageDao();
    public static final class Companion {
        public AppDatabase get(Context context) { return null; }
    }
}
