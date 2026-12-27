package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbmp extends zbub implements zbvn {
    private static final zbmp zbd;
    private byte zbe = 2;

    static {
        zbmp zbmpVar = new zbmp();
        zbd = zbmpVar;
        zbuf.zbD(zbmp.class, zbmpVar);
    }

    private zbmp() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbml zbmlVar = null;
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
                return new zbmp();
            case 4:
                return new zbmo(zbmlVar);
            case 5:
                return zbd;
        }
    }
}
