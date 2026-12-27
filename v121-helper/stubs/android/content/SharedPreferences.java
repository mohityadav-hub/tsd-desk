package android.content;
public interface SharedPreferences {
    long getLong(String key, long defValue);
    Editor edit();
    interface Editor {
        Editor putLong(String key, long value);
        void apply();
    }
}
