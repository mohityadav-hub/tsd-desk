package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbafi extends zbuf implements zbvn {
    private static final zbafi zbb;
    private int zbd = 0;
    private Object zbe;

    static {
        zbafi zbafiVar = new zbafi();
        zbb = zbafiVar;
        zbuf.zbD(zbafi.class, zbafiVar);
    }

    private zbafi() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbafg zbafgVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zbe", "zbd", zbafa.class, zbaew.class});
            case 3:
                return new zbafi();
            case 4:
                return new zbafh(zbafgVar);
            case 5:
                return zbb;
        }
    }
}
