package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbeq extends zbuf implements zbvn {
    private static final zbeq zbb;
    private int zbd;
    private int zbf;
    private int zbg;
    private float zbi;
    private zbun zbe = zby();
    private String zbh = "";

    static {
        zbeq zbeqVar = new zbeq();
        zbb = zbeqVar;
        zbuf.zbD(zbeq.class, zbeqVar);
    }

    private zbeq() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbeo zbeoVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001c\u0002င\u0000\u0003င\u0001\u0004ဈ\u0002\u0005ခ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
            case 3:
                return new zbeq();
            case 4:
                return new zbep(zbeoVar);
            case 5:
                return zbb;
        }
    }
}
