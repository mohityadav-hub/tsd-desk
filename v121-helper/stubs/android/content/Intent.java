package android.content;
public class Intent {
    public Intent(Context packageContext, Class<?> cls) {}
    public Intent setAction(String action) { return this; }
    public String getAction() { return null; }
    public Intent putExtra(String name, long value) { return this; }
    public long getLongExtra(String name, long defaultValue) { return defaultValue; }
    public Intent setFlags(int flags) { return this; }
}
