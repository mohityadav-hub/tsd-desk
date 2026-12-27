package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaha extends zbuf implements zbvn {
    private static final zbaha zbb;
    private int zbd;
    private zbul zbe = zbw();

    static {
        zbaha zbahaVar = new zbaha();
        zbb = zbahaVar;
        zbuf.zbD(zbaha.class, zbahaVar);
    }

    private zbaha() {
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
                return zbA(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002'", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbaha();
            case 4:
                return new zbagz(zbagxVar);
            case 5:
                return zbb;
        }
    }
}
