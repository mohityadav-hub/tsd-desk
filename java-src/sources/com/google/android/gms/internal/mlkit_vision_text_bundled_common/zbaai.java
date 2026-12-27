package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaai extends zbuf implements zbvn {
    private static final zbaai zbb;
    private int zbd;
    private zbpb zbf;
    private byte zbg = 2;
    private zbun zbe = zby();

    static {
        zbaai zbaaiVar = new zbaai();
        zbb = zbaaiVar;
        zbuf.zbD(zbaai.class, zbaaiVar);
    }

    private zbaai() {
    }

    public static zbaai zbf() {
        return zbb;
    }

    public final zbpb zbc() {
        zbpb zbpbVar = this.zbf;
        return zbpbVar == null ? zbpb.zbh() : zbpbVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbaad zbaadVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbg);
            case 1:
            default:
                this.zbg = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000", new Object[]{"zbd", "zbe", zbaag.class, "zbf"});
            case 3:
                return new zbaai();
            case 4:
                return new zbaah(zbaadVar);
            case 5:
                return zbb;
        }
    }
}
