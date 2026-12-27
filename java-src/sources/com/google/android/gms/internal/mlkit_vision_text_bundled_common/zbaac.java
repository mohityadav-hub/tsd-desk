package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaac extends zbub implements zbvn {
    private static final zbaac zbd;
    private int zbe;
    private int zbf;
    private byte zbg = 2;

    static {
        zbaac zbaacVar = new zbaac();
        zbd = zbaacVar;
        zbuf.zbD(zbaac.class, zbaacVar);
    }

    private zbaac() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbzz zbzzVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbg);
            case 1:
            default:
                this.zbg = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbd, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zbe", "zbf", zbaab.zba});
            case 3:
                return new zbaac();
            case 4:
                return new zbaaa(zbzzVar);
            case 5:
                return zbd;
        }
    }
}
