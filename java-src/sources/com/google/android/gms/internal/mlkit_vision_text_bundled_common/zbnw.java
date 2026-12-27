package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbnw extends zbuf implements zbvn {
    private static final zbnw zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;
    private float zbi;
    private long zbj;
    private byte zbk = 2;

    static {
        zbnw zbnwVar = new zbnw();
        zbb = zbnwVar;
        zbuf.zbD(zbnw.class, zbnwVar);
    }

    private zbnw() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbnu zbnuVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbk);
            case 1:
            default:
                this.zbk = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0004\u0001ᔁ\u0000\u0002ᔁ\u0001\u0003ᔁ\u0002\u0004ᔁ\u0003\u0005ခ\u0004\u0006ဂ\u0005", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
            case 3:
                return new zbnw();
            case 4:
                return new zbnv(zbnuVar);
            case 5:
                return zbb;
        }
    }
}
