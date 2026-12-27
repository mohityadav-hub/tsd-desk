package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbals extends zbuf implements zbvn {
    private static final zbals zbb;
    private int zbd;
    private zbalp zbe;
    private zbalv zbf;
    private zbaly zbg;

    static {
        zbals zbalsVar = new zbals();
        zbb = zbalsVar;
        zbuf.zbD(zbals.class, zbalsVar);
    }

    private zbals() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbalq zbalqVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
            case 3:
                return new zbals();
            case 4:
                return new zbalr(zbalqVar);
            case 5:
                return zbb;
        }
    }
}
