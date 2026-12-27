package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbajh extends zbuf implements zbvn {
    private static final zbajh zbb;
    private String zbd = "";
    private String zbe = "";
    private double zbf;

    static {
        zbajh zbajhVar = new zbajh();
        zbb = zbajhVar;
        zbuf.zbD(zbajh.class, zbajhVar);
    }

    private zbajh() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbajf zbajfVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0000\u0003Ȉ", new Object[]{"zbd", "zbf", "zbe"});
            case 3:
                return new zbajh();
            case 4:
                return new zbajg(zbajfVar);
            case 5:
                return zbb;
        }
    }
}
