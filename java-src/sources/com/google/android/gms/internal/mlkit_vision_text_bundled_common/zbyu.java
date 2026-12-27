package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbyu extends zbuf implements zbvn {
    private static final zbyu zbb;
    private int zbd;
    private int zbe;

    static {
        zbyu zbyuVar = new zbyu();
        zbb = zbyuVar;
        zbuf.zbD(zbyu.class, zbyuVar);
    }

    private zbyu() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbwz zbwzVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbyu();
            case 4:
                return new zbyt(zbwzVar);
            case 5:
                return zbb;
        }
    }
}
