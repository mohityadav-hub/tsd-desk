package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbagq extends zbuf implements zbvn {
    private static final zbagq zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;
    private byte zbi = 2;

    static {
        zbagq zbagqVar = new zbagq();
        zbb = zbagqVar;
        zbuf.zbD(zbagq.class, zbagqVar);
    }

    private zbagq() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbago zbagoVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbi);
            case 1:
            default:
                this.zbi = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0004\u0001ᔁ\u0000\u0002ᔁ\u0001\u0003ᔁ\u0002\u0004ᔁ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
            case 3:
                return new zbagq();
            case 4:
                return new zbagp(zbagoVar);
            case 5:
                return zbb;
        }
    }
}
