package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbadp extends zbuf implements zbvn {
    private static final zbadp zbb;
    private int zbd;
    private zbun zbe = zbuf.zby();
    private String zbf = "";
    private float zbg;

    static {
        zbadp zbadpVar = new zbadp();
        zbb = zbadpVar;
        zbuf.zbD(zbadp.class, zbadpVar);
    }

    private zbadp() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbadn zbadnVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000\u0003ခ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg"});
            case 3:
                return new zbadp();
            case 4:
                return new zbado(zbadnVar);
            case 5:
                return zbb;
        }
    }
}
