package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbahx extends zbuf implements zbvn {
    private static final zbahx zbb;
    private zbuk zbd = zbv();

    static {
        zbahx zbahxVar = new zbahx();
        zbb = zbahxVar;
        zbuf.zbD(zbahx.class, zbahxVar);
    }

    private zbahx() {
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
                return zbA(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001$", new Object[]{"zbd"});
            case 3:
                return new zbahx();
            case 4:
                return new zbahw(zbagxVar);
            case 5:
                return zbb;
        }
    }
}
