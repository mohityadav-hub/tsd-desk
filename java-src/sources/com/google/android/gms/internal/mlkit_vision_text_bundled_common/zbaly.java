package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaly extends zbuf implements zbvn {
    private static final zbaly zbb;
    private int zbd;
    private boolean zbe;
    private boolean zbf;

    static {
        zbaly zbalyVar = new zbaly();
        zbb = zbalyVar;
        zbuf.zbD(zbaly.class, zbalyVar);
    }

    private zbaly() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbalw zbalwVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbaly();
            case 4:
                return new zbalx(zbalwVar);
            case 5:
                return zbb;
        }
    }
}
