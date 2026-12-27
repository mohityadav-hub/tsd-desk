package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbahd extends zbuf implements zbvn {
    private static final zbahd zbb;
    private zbun zbd = zby();

    static {
        zbahd zbahdVar = new zbahd();
        zbb = zbahdVar;
        zbuf.zbD(zbahd.class, zbahdVar);
    }

    private zbahd() {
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
                return zbA(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbaid.class});
            case 3:
                return new zbahd();
            case 4:
                return new zbahc(zbagxVar);
            case 5:
                return zbb;
        }
    }
}
