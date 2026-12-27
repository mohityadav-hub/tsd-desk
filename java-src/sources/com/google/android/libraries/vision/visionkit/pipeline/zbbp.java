package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbbp extends zbuf implements zbvn {
    private static final zbbp zbb;
    private int zbd;
    private int zbe;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbdg zbf;
    private zbu zbg;

    static {
        zbbp zbbpVar = new zbbp();
        zbb = zbbpVar;
        zbuf.zbD(zbbp.class, zbbpVar);
    }

    private zbbp() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbbm zbbmVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zbd", "zbe", zbbo.zba, "zbf", "zbg"});
            case 3:
                return new zbbp();
            case 4:
                return new zbbn(zbbmVar);
            case 5:
                return zbb;
        }
    }
}
