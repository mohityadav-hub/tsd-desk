package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbakf extends zbuf implements zbvn {
    private static final zbakf zbb;
    private zbum zbd = zbx();

    static {
        zbakf zbakfVar = new zbakf();
        zbb = zbakfVar;
        zbuf.zbD(zbakf.class, zbakfVar);
    }

    private zbakf() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbakd zbakdVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001%", new Object[]{"zbd"});
            case 3:
                return new zbakf();
            case 4:
                return new zbake(zbakdVar);
            case 5:
                return zbb;
        }
    }
}
