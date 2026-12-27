package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbpm extends zbuf implements zbvn {
    private static final zbpm zbb;
    private int zbd;
    private zbsp zbe;

    static {
        zbpm zbpmVar = new zbpm();
        zbb = zbpmVar;
        zbuf.zbD(zbpm.class, zbpmVar);
    }

    private zbpm() {
    }

    public static zbpm zbc() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbph zbphVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbpm();
            case 4:
                return new zbpl(zbphVar);
            case 5:
                return zbb;
        }
    }
}
