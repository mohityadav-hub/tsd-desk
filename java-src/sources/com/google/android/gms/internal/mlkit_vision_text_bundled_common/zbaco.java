package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaco extends zbuf implements zbvn {
    private static final zbaco zbb;
    private byte zbe = 2;
    private zbun zbd = zby();

    static {
        zbaco zbacoVar = new zbaco();
        zbb = zbacoVar;
        zbuf.zbD(zbaco.class, zbacoVar);
    }

    private zbaco() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbacm zbacmVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbe);
            case 1:
            default:
                this.zbe = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", zbacl.class});
            case 3:
                return new zbaco();
            case 4:
                return new zbacn(zbacmVar);
            case 5:
                return zbb;
        }
    }
}
