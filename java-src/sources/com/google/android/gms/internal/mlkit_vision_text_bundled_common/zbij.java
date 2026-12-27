package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbij extends zbuf implements zbvn {
    private static final zbij zbb;
    private int zbd;
    private zbih zbf;
    private zbhl zbg;
    private zbalp zbh;
    private zbxb zbk;
    private String zbe = "";
    private String zbi = "en";
    private int zbj = 1;
    private int zbl = -1;
    private String zbm = "";

    static {
        zbij zbijVar = new zbij();
        zbb = zbijVar;
        zbuf.zbD(zbij.class, zbijVar);
    }

    private zbij() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbie zbieVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003᠌\u0005\u0004ဉ\u0006\u0005ဉ\u0002\u0006ဈ\u0004\u0007င\u0007\bဉ\u0003\tဈ\b", new Object[]{"zbd", "zbe", "zbf", "zbj", zbii.zba, "zbk", "zbg", "zbi", "zbl", "zbh", "zbm"});
            case 3:
                return new zbij();
            case 4:
                return new zbif(zbieVar);
            case 5:
                return zbb;
        }
    }
}
