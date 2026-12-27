package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbg extends zbuf implements zbvn {
    private static final zbg zbb;
    private int zbd;
    private int zbe;
    private zbdd zbf;

    static {
        zbg zbgVar = new zbg();
        zbb = zbgVar;
        zbuf.zbD(zbg.class, zbgVar);
    }

    private zbg() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbe zbeVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", zbk.zba, "zbf"});
            case 3:
                return new zbg();
            case 4:
                return new zbf(zbeVar);
            case 5:
                return zbb;
        }
    }
}
