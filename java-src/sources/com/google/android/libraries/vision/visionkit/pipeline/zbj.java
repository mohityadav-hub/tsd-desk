package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbj extends zbuf implements zbvn {
    private static final zbj zbb;
    private int zbd;
    private zbeo zbe;

    static {
        zbj zbjVar = new zbj();
        zbb = zbjVar;
        zbuf.zbD(zbj.class, zbjVar);
    }

    private zbj() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbh zbhVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbj();
            case 4:
                return new zbi(zbhVar);
            case 5:
                return zbb;
        }
    }
}
