package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbagj extends zbuf implements zbvn {
    private static final zbagj zbb;
    private int zbd;
    private int zbe;
    private int zbg;
    private boolean zbh;
    private byte zbi = 2;
    private zbun zbf = zby();

    static {
        zbagj zbagjVar = new zbagj();
        zbb = zbagjVar;
        zbuf.zbD(zbagj.class, zbagjVar);
    }

    private zbagj() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbagg zbaggVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbi);
            case 1:
            default:
                this.zbi = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0004\u0000\u0001\u0003\u0006\u0004\u0000\u0001\u0002\u0003ᔄ\u0000\u0004Л\u0005င\u0001\u0006ဇ\u0002", new Object[]{"zbd", "zbe", "zbf", zbagn.class, "zbg", "zbh"});
            case 3:
                return new zbagj();
            case 4:
                return new zbagi(zbaggVar);
            case 5:
                return zbb;
        }
    }
}
