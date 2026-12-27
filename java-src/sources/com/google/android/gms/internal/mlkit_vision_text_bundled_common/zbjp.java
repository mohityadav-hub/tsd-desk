package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbjp extends zbuf implements zbvn {
    private static final zbjp zbb;
    private byte zbe = 2;
    private zbun zbd = zby();

    static {
        zbjp zbjpVar = new zbjp();
        zbb = zbjpVar;
        zbuf.zbD(zbjp.class, zbjpVar);
    }

    private zbjp() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbjn zbjnVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbe);
            case 1:
            default:
                this.zbe = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", zbjm.class});
            case 3:
                return new zbjp();
            case 4:
                return new zbjo(zbjnVar);
            case 5:
                return zbb;
        }
    }
}
