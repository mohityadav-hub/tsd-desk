package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbci extends zbuf implements zbvn {
    private static final zbci zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";

    static {
        zbci zbciVar = new zbci();
        zbb = zbciVar;
        zbuf.zbD(zbci.class, zbciVar);
    }

    private zbci() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbcg zbcgVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbci();
            case 4:
                return new zbch(zbcgVar);
            case 5:
                return zbb;
        }
    }
}
