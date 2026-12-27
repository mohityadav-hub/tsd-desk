package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbala extends zbuf implements zbvn {
    private static final zbala zbb;
    private long zbe;
    private long zbf;
    private zbtc zbd = zbtc.zbb;
    private zbun zbg = zby();

    static {
        zbala zbalaVar = new zbala();
        zbb = zbalaVar;
        zbuf.zbD(zbala.class, zbalaVar);
    }

    private zbala() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaky zbakyVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\n\u0002\u0002\u0003\u0002\u0004\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", zbajt.class});
            case 3:
                return new zbala();
            case 4:
                return new zbakz(zbakyVar);
            case 5:
                return zbb;
        }
    }
}
