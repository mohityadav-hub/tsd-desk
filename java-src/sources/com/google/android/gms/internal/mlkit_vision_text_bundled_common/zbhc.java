package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbhc extends zbuf implements zbvn {
    private static final zbhc zbb;
    private int zbd;
    private String zbe = "";
    private float zbf;

    static {
        zbhc zbhcVar = new zbhc();
        zbb = zbhcVar;
        zbuf.zbD(zbhc.class, zbhcVar);
    }

    private zbhc() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbha zbhaVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbhc();
            case 4:
                return new zbhb(zbhaVar);
            case 5:
                return zbb;
        }
    }
}
