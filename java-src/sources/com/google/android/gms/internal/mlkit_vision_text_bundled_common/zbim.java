package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbim extends zbuf implements zbvn {
    private static final zbim zbb;
    private int zbd;
    private zbafq zbe;
    private float zbf;
    private byte zbg = 2;

    static {
        zbim zbimVar = new zbim();
        zbb = zbimVar;
        zbuf.zbD(zbim.class, zbimVar);
    }

    private zbim() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbik zbikVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbg);
            case 1:
            default:
                this.zbg = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbim();
            case 4:
                return new zbil(zbikVar);
            case 5:
                return zbb;
        }
    }
}
