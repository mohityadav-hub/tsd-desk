package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbadi extends zbuf implements zbvn {
    private static final zbadi zbb;
    private int zbd;
    private int zbe;
    private int zbf;

    static {
        zbadi zbadiVar = new zbadi();
        zbb = zbadiVar;
        zbuf.zbD(zbadi.class, zbadiVar);
    }

    private zbadi() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbadg zbadgVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbadi();
            case 4:
                return new zbadh(zbadgVar);
            case 5:
                return zbb;
        }
    }
}
