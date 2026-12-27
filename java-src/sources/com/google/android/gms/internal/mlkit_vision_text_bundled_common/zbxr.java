package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbxr extends zbuf implements zbvn {
    private static final zbxr zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh = 2;

    static {
        zbxr zbxrVar = new zbxr();
        zbb = zbxrVar;
        zbuf.zbD(zbxr.class, zbxrVar);
    }

    private zbxr() {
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
                return zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zbd", "zbe", zbxq.zba, "zbf", "zbg", "zbh"});
            case 3:
                return new zbxr();
            case 4:
                return new zbxp(zbwzVar);
            case 5:
                return zbb;
        }
    }
}
