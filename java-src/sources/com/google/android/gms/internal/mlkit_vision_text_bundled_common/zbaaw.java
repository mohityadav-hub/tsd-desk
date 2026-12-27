package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaaw extends zbuf implements zbvn {
    private static final zbaaw zbb;
    private int zbd;
    private byte zbg = 2;
    private String zbe = "";
    private float zbf = 1.0f;

    static {
        zbaaw zbaawVar = new zbaaw();
        zbb = zbaawVar;
        zbuf.zbD(zbaaw.class, zbaawVar);
    }

    private zbaaw() {
    }

    public final float zbc() {
        return this.zbf;
    }

    public final String zbf() {
        return this.zbe;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaad zbaadVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbg);
            case 1:
            default:
                this.zbg = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbaaw();
            case 4:
                return new zbaav(zbaadVar);
            case 5:
                return zbb;
        }
    }
}
