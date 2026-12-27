package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbagt extends zbuf implements zbvn {
    private static final zbagt zbb;
    private int zbd;
    private float zbe;
    private zbtc zbf = zbtc.zbb;

    static {
        zbagt zbagtVar = new zbagt();
        zbb = zbagtVar;
        zbuf.zbD(zbagt.class, zbagtVar);
    }

    private zbagt() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbagr zbagrVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002ည\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbagt();
            case 4:
                return new zbags(zbagrVar);
            case 5:
                return zbb;
        }
    }
}
