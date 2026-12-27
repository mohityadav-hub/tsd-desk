package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbakl extends zbuf implements zbvn {
    private static final zbakl zbb;
    private zbun zbd = zby();

    static {
        zbakl zbaklVar = new zbakl();
        zbb = zbaklVar;
        zbuf.zbD(zbakl.class, zbaklVar);
    }

    private zbakl() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbakj zbakjVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbaki.class});
            case 3:
                return new zbakl();
            case 4:
                return new zbakk(zbakjVar);
            case 5:
                return zbb;
        }
    }
}
