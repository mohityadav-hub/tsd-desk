package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbcl extends zbuf implements zbvn {
    private static final zbcl zbb;
    private int zbd;
    private zbbz zbe;
    private zbuk zbf = zbv();

    static {
        zbcl zbclVar = new zbcl();
        zbb = zbclVar;
        zbuf.zbD(zbcl.class, zbclVar);
    }

    private zbcl() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbcj zbcjVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u0013", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbcl();
            case 4:
                return new zbck(zbcjVar);
            case 5:
                return zbb;
        }
    }
}
