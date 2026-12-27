package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaiv extends zbuf implements zbvn {
    private static final zbaiv zbb;
    private int zbd;
    private String zbe = "visionkit-pa.googleapis.com";
    private String zbf = "";
    private zbun zbg = zby();

    static {
        zbaiv zbaivVar = new zbaiv();
        zbb = zbaivVar;
        zbuf.zbD(zbaiv.class, zbaivVar);
    }

    private zbaiv() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbair zbairVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", zbaiu.class});
            case 3:
                return new zbaiv();
            case 4:
                return new zbais(zbairVar);
            case 5:
                return zbb;
        }
    }
}
