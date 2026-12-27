package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbsp extends zbuf implements zbvn {
    private static final zbsp zbb;
    private String zbd = "";
    private zbtc zbe = zbtc.zbb;

    static {
        zbsp zbspVar = new zbsp();
        zbb = zbspVar;
        zbuf.zbD(zbsp.class, zbspVar);
    }

    private zbsp() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbsn zbsnVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return new zbvw(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbsp();
            case 4:
                return new zbso(zbsnVar);
            case 5:
                return zbb;
        }
    }
}
