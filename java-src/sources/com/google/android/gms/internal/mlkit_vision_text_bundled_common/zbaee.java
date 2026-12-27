package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaee extends zbuf implements zbvn {
    private static final zbaee zbb;
    private int zbd;
    private zbun zbe = zby();
    private zbaed zbf;
    private float zbg;
    private int zbh;
    private boolean zbi;
    private boolean zbj;

    static {
        zbaee zbaeeVar = new zbaee();
        zbb = zbaeeVar;
        zbuf.zbD(zbaee.class, zbaeeVar);
        zbadz zbe = zbadz.zbe();
        zbww zbwwVar = zbww.MESSAGE;
        zbaee zbaeeVar2 = zbb;
        zbuf.zbr(zbe, zbaeeVar2, zbaeeVar2, null, 32149011, zbwwVar, zbaee.class);
    }

    private zbaee() {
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
                return zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0003\u0003ဉ\u0000\u0004ခ\u0001\u0005ဇ\u0004\u0006᠌\u0002", new Object[]{"zbd", "zbe", zbaed.class, "zbi", "zbf", "zbg", "zbj", "zbh", zbaeb.zba});
            case 3:
                return new zbaee();
            case 4:
                return new zbaea(zbadnVar);
            case 5:
                return zbb;
        }
    }
}
