package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbmd extends zbub implements zbvn {
    private static final zbmd zbd;
    private byte zbe = 2;

    static {
        zbmd zbmdVar = new zbmd();
        zbd = zbmdVar;
        zbuf.zbD(zbmd.class, zbmdVar);
    }

    private zbmd() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbmb zbmbVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbe);
            case 1:
            default:
                this.zbe = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbd, "\u0001\u0000", null);
            case 3:
                return new zbmd();
            case 4:
                return new zbmc(zbmbVar);
            case 5:
                return zbd;
        }
    }
}
