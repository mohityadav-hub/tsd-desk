package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbni extends zbuf implements zbvn {
    private static final zbni zbb;
    private zbun zbd = zby();

    static {
        zbni zbniVar = new zbni();
        zbb = zbniVar;
        zbuf.zbD(zbni.class, zbniVar);
    }

    private zbni() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbng zbngVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbnf.class});
            case 3:
                return new zbni();
            case 4:
                return new zbnh(zbngVar);
            case 5:
                return zbb;
        }
    }
}
