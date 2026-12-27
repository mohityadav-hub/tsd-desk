package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbqd extends zbuf implements zbvn {
    private static final zbqd zbb;
    private int zbd;
    private double zbe;
    private double zbf;

    static {
        zbqd zbqdVar = new zbqd();
        zbb = zbqdVar;
        zbuf.zbD(zbqd.class, zbqdVar);
    }

    private zbqd() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbpu zbpuVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbqd();
            case 4:
                return new zbqc(zbpuVar);
            case 5:
                return zbb;
        }
    }
}
