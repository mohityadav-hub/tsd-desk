package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbyw extends zbuf implements zbvn {
    private static final zbyw zbb;
    private int zbd;
    private String zbe = "";
    private zbzc zbf;

    static {
        zbyw zbywVar = new zbyw();
        zbb = zbywVar;
        zbuf.zbD(zbyw.class, zbywVar);
    }

    private zbyw() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbwz zbwzVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbyw();
            case 4:
                return new zbyv(zbwzVar);
            case 5:
                return zbb;
        }
    }
}
