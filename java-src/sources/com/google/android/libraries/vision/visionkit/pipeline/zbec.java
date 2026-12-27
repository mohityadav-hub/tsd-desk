package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbec extends zbuf implements zbvn {
    private static final zbec zbb;
    private int zbd;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbe zbe;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbk zbf;
    private zbdz zbg;
    private boolean zbh;
    private byte zbi = 2;

    static {
        zbec zbecVar = new zbec();
        zbb = zbecVar;
        zbuf.zbD(zbec.class, zbecVar);
    }

    private zbec() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbea zbeaVar = null;
        switch (i - 1) {
            case 0:
                return Byte.valueOf(this.zbi);
            case 1:
            default:
                this.zbi = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဇ\u0003\u0003ᐉ\u0002\u0004ဉ\u0001", new Object[]{"zbd", "zbe", "zbh", "zbg", "zbf"});
            case 3:
                return new zbec();
            case 4:
                return new zbeb(zbeaVar);
            case 5:
                return zbb;
        }
    }
}
