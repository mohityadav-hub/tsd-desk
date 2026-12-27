package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbek extends zbuf implements zbvn {
    private static final zbek zbb;
    private int zbd;
    private long zbe;
    private float zbf;

    static {
        zbek zbekVar = new zbek();
        zbb = zbekVar;
        zbuf.zbD(zbek.class, zbekVar);
    }

    private zbek() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbei zbeiVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbek();
            case 4:
                return new zbej(zbeiVar);
            case 5:
                return zbb;
        }
    }
}
