package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbeh extends zbuf implements zbvn {
    private static final zbeh zbb;
    private int zbd;
    private float zbe;

    static {
        zbeh zbehVar = new zbeh();
        zbb = zbehVar;
        zbuf.zbD(zbeh.class, zbehVar);
    }

    private zbeh() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbef zbefVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ခ\u0000", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbeh();
            case 4:
                return new zbeg(zbefVar);
            case 5:
                return zbb;
        }
    }
}
