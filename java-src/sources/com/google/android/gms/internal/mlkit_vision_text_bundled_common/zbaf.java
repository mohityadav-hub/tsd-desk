package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaf extends zbuf implements zbvn {
    private static final zbaf zbb;
    private int zbd;
    private zbaw zbe;
    private zbsh zbf;
    private String zbg = "";

    static {
        zbaf zbafVar = new zbaf();
        zbb = zbafVar;
        zbuf.zbD(zbaf.class, zbafVar);
    }

    private zbaf() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbad zbadVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0002\u0003ဉ\u0001", new Object[]{"zbd", "zbe", "zbg", "zbf"});
            case 3:
                return new zbaf();
            case 4:
                return new zbae(zbadVar);
            case 5:
                return zbb;
        }
    }
}
