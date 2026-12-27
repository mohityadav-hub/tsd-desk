package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaid extends zbuf implements zbvn {
    private static final zbaid zbb;
    private float zbd;
    private float zbe;

    static {
        zbaid zbaidVar = new zbaid();
        zbb = zbaidVar;
        zbuf.zbD(zbaid.class, zbaidVar);
    }

    private zbaid() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaib zbaibVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0001\u0002\u0001", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbaid();
            case 4:
                return new zbaic(zbaibVar);
            case 5:
                return zbb;
        }
    }
}
