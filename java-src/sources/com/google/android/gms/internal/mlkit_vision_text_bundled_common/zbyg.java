package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbyg extends zbuf implements zbvn {
    private static final zbyg zbb;
    private int zbd;
    private boolean zbe;
    private boolean zbf;

    static {
        zbyg zbygVar = new zbyg();
        zbb = zbygVar;
        zbuf.zbD(zbyg.class, zbygVar);
    }

    private zbyg() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbwz zbwzVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbyg();
            case 4:
                return new zbyf(zbwzVar);
            case 5:
                return zbb;
        }
    }
}
