package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbbi extends zbuf implements zbvn {
    private static final zbbi zbb;
    private int zbd;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbee zbe;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbek zbf;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbeh zbg;

    static {
        zbbi zbbiVar = new zbbi();
        zbb = zbbiVar;
        zbuf.zbD(zbbi.class, zbbiVar);
    }

    private zbbi() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbbg zbbgVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0004ဉ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
            case 3:
                return new zbbi();
            case 4:
                return new zbbh(zbbgVar);
            case 5:
                return zbb;
        }
    }
}
