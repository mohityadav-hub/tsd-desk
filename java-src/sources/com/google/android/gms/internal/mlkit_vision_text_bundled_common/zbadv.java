package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbadv extends zbuf implements zbvn {
    private static final zbadv zbb;
    private zbun zbd = zby();

    static {
        zbadv zbadvVar = new zbadv();
        zbb = zbadvVar;
        zbuf.zbD(zbadv.class, zbadvVar);
    }

    private zbadv() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbadn zbadnVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbadu.class});
            case 3:
                return new zbadv();
            case 4:
                return new zbads(zbadnVar);
            case 5:
                return zbb;
        }
    }
}
