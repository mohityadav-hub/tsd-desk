package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbafo extends zbuf implements zbvn {
    private static final zbafo zbb;
    private int zbd;
    private int zbe;
    private long zbf;
    private long zbg;

    static {
        zbafo zbafoVar = new zbafo();
        zbb = zbafoVar;
        zbuf.zbD(zbafo.class, zbafoVar);
    }

    private zbafo() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbafj zbafjVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
            case 3:
                return new zbafo();
            case 4:
                return new zbafn(zbafjVar);
            case 5:
                return zbb;
        }
    }
}
