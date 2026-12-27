package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbgl extends zbuf implements zbvn {
    private static final zbgl zbb;
    private zbun zbd = zby();

    static {
        zbgl zbglVar = new zbgl();
        zbb = zbglVar;
        zbuf.zbD(zbgl.class, zbglVar);
    }

    private zbgl() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbgj zbgjVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbgd.class});
            case 3:
                return new zbgl();
            case 4:
                return new zbgk(zbgjVar);
            case 5:
                return zbb;
        }
    }
}
