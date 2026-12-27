package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbhx extends zbuf implements zbvn {
    private static final zbhx zbb;
    private zbuk zbd = zbv();

    static {
        zbhx zbhxVar = new zbhx();
        zbb = zbhxVar;
        zbuf.zbD(zbhx.class, zbhxVar);
    }

    private zbhx() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbhs zbhsVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001$", new Object[]{"zbd"});
            case 3:
                return new zbhx();
            case 4:
                return new zbhw(zbhsVar);
            case 5:
                return zbb;
        }
    }
}
