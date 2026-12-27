package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbhf extends zbuf implements zbvn {
    private static final zbhf zbb;
    private zbun zbd = zby();

    static {
        zbhf zbhfVar = new zbhf();
        zbb = zbhfVar;
        zbuf.zbD(zbhf.class, zbhfVar);
    }

    private zbhf() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbhd zbhdVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbhc.class});
            case 3:
                return new zbhf();
            case 4:
                return new zbhe(zbhdVar);
            case 5:
                return zbb;
        }
    }
}
