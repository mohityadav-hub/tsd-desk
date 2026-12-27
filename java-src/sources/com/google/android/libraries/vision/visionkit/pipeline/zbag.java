package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbag extends zbuf implements zbvn {
    private static final zbag zbb;
    private int zbd;
    private long zbe;
    private float zbf = 0.5f;

    static {
        zbag zbagVar = new zbag();
        zbb = zbagVar;
        zbuf.zbD(zbag.class, zbagVar);
    }

    private zbag() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbae zbaeVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbag();
            case 4:
                return new zbaf(zbaeVar);
            case 5:
                return zbb;
        }
    }
}
