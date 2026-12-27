package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaku extends zbuf implements zbvn {
    private static final zbaku zbb;
    private int zbd;
    private zbbt zbe;
    private zbun zbf = zby();

    static {
        zbaku zbakuVar = new zbaku();
        zbb = zbakuVar;
        zbuf.zbD(zbaku.class, zbakuVar);
    }

    private zbaku() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaks zbaksVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zbd", "zbe", "zbf", zbajh.class});
            case 3:
                return new zbaku();
            case 4:
                return new zbakt(zbaksVar);
            case 5:
                return zbb;
        }
    }
}
