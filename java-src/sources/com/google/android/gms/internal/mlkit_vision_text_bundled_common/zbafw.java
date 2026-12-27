package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbafw extends zbuf implements zbvn {
    private static final zbafw zbb;
    private int zbd = 0;
    private Object zbe;

    static {
        zbafw zbafwVar = new zbafw();
        zbb = zbafwVar;
        zbuf.zbD(zbafw.class, zbafwVar);
    }

    private zbafw() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbafu zbafuVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002=\u0000", new Object[]{"zbe", "zbd"});
            case 3:
                return new zbafw();
            case 4:
                return new zbafv(zbafuVar);
            case 5:
                return zbb;
        }
    }
}
