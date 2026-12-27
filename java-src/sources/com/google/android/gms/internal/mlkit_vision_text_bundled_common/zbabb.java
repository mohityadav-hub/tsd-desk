package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbabb extends zbuf implements zbvn {
    private static final zbabb zbb;
    private int zbd;
    private int zbe;
    private int zbf;

    static {
        zbabb zbabbVar = new zbabb();
        zbb = zbabbVar;
        zbuf.zbD(zbabb.class, zbabbVar);
    }

    private zbabb() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaad zbaadVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbabb();
            case 4:
                return new zbaba(zbaadVar);
            case 5:
                return zbb;
        }
    }
}
