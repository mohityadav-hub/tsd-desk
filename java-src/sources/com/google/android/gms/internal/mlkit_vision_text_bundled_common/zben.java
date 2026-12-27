package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zben extends zbuf implements zbvn {
    private static final zben zbb;
    private int zbd;
    private zbfu zbe;
    private zbnm zbf;
    private zbbn zbg;
    private zbfl zbh;
    private zbet zbi;
    private zbeq zbj;
    private zbff zbk;
    private byte zbl = 2;

    static {
        zben zbenVar = new zben();
        zbb = zbenVar;
        zbuf.zbD(zben.class, zbenVar);
    }

    private zben() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbel zbelVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbl);
            case 1:
            default:
                this.zbl = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
            case 3:
                return new zben();
            case 4:
                return new zbem(zbelVar);
            case 5:
                return zbb;
        }
    }
}
