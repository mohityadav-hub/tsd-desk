package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbho extends zbuf implements zbvn {
    private static final zbho zbb;
    private int zbd;
    private int zbe;
    private long zbf;
    private long zbg;

    static {
        zbho zbhoVar = new zbho();
        zbb = zbhoVar;
        zbuf.zbD(zbho.class, zbhoVar);
    }

    private zbho() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbhm zbhmVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
            case 3:
                return new zbho();
            case 4:
                return new zbhn(zbhmVar);
            case 5:
                return zbb;
        }
    }
}
