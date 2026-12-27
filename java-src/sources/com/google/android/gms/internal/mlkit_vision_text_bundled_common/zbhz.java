package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbhz extends zbuf implements zbvn {
    private static final zbhz zbb;
    private zbun zbd = zby();

    static {
        zbhz zbhzVar = new zbhz();
        zbb = zbhzVar;
        zbuf.zbD(zbhz.class, zbhzVar);
    }

    private zbhz() {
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
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbhx.class});
            case 3:
                return new zbhz();
            case 4:
                return new zbhy(zbhsVar);
            case 5:
                return zbb;
        }
    }
}
