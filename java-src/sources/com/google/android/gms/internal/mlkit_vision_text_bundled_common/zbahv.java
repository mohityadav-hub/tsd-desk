package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbahv extends zbuf implements zbvn {
    private static final zbahv zbb;
    private int zbd = 0;
    private Object zbe;
    private float zbf;

    static {
        zbahv zbahvVar = new zbahv();
        zbb = zbahvVar;
        zbuf.zbD(zbahv.class, zbahvVar);
    }

    private zbahv() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbagx zbagxVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001?\u0000\u0002Ȼ\u0000\u0003\u0001\u0004<\u0000", new Object[]{"zbe", "zbd", "zbf", zbahx.class});
            case 3:
                return new zbahv();
            case 4:
                return new zbahu(zbagxVar);
            case 5:
                return zbb;
        }
    }
}
