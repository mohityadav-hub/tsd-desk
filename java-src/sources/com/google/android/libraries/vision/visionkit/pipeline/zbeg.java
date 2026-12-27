package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbeg extends zbuf implements zbvn {
    private static final zbeg zbb;
    private int zbd;
    private String zbe = "";

    static {
        zbeg zbegVar = new zbeg();
        zbb = zbegVar;
        zbuf.zbD(zbeg.class, zbegVar);
    }

    private zbeg() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbed zbedVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zbd", "zbe"});
            case 3:
                return new zbeg();
            case 4:
                return new zbef(zbedVar);
            case 5:
                return zbb;
        }
    }
}
