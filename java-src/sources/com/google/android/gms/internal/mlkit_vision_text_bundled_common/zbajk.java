package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbajk extends zbuf implements zbvn {
    private static final zbajk zbb;
    private int zbd;
    private zbajh zbe;
    private zbakx zbf;

    static {
        zbajk zbajkVar = new zbajk();
        zbb = zbajkVar;
        zbuf.zbD(zbajk.class, zbajkVar);
    }

    private zbajk() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaji zbajiVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbajk();
            case 4:
                return new zbajj(zbajiVar);
            case 5:
                return zbb;
        }
    }
}
