package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbly extends zbuf implements zbvn {
    private static final zbly zbb;
    private String zbd = "";
    private boolean zbe;

    static {
        zbly zblyVar = new zbly();
        zbb = zblyVar;
        zbuf.zbD(zbly.class, zblyVar);
    }

    private zbly() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zblq zblqVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0007", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbly();
            case 4:
                return new zblx(zblqVar);
            case 5:
                return zbb;
        }
    }
}
