package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbrg extends zbuf implements zbvn {
    private static final zbrg zbb;
    private int zbd;
    private int zbe;
    private float zbg;
    private byte zbh = 2;
    private zbul zbf = zbw();

    static {
        zbrg zbrgVar = new zbrg();
        zbb = zbrgVar;
        zbuf.zbD(zbrg.class, zbrgVar);
    }

    private zbrg() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbpu zbpuVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbh);
            case 1:
            default:
                this.zbh = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ᔄ\u0000\u0002ᔁ\u0001\u0003\u0016", new Object[]{"zbd", "zbe", "zbg", "zbf"});
            case 3:
                return new zbrg();
            case 4:
                return new zbrf(zbpuVar);
            case 5:
                return zbb;
        }
    }
}
