package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbadz extends zbub implements zbvn {
    private static final zbadz zbd;
    private byte zbf = 2;
    private zbun zbe = zby();

    static {
        zbadz zbadzVar = new zbadz();
        zbd = zbadzVar;
        zbuf.zbD(zbadz.class, zbadzVar);
    }

    private zbadz() {
    }

    public static zbadz zbe() {
        return zbd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbadn zbadnVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbf);
            case 1:
            default:
                this.zbf = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbd, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0000\u0001\u0000\u0003\u001b", new Object[]{"zbe", zbady.class});
            case 3:
                return new zbadz();
            case 4:
                return new zbadw(zbadnVar);
            case 5:
                return zbd;
        }
    }
}
