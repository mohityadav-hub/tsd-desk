package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbxj extends zbuf implements zbvn {
    private static final zbxj zbb;
    private int zbd;
    private int zbe = -1;

    static {
        zbxj zbxjVar = new zbxj();
        zbb = zbxjVar;
        zbuf.zbD(zbxj.class, zbxjVar);
    }

    private zbxj() {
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
                return zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbxj();
            case 4:
                return new zbxi(zbwzVar);
            case 5:
                return zbb;
        }
    }
}
