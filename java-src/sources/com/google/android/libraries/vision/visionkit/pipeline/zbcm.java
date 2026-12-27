package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbun;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbcm extends zbuf implements zbvn {
    private static final zbcm zbb;
    private zbun zbd = zby();

    static {
        zbcm zbcmVar = new zbcm();
        zbb = zbcmVar;
        zbuf.zbD(zbcm.class, zbcmVar);
    }

    private zbcm() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbcg zbcgVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbck.class});
            case 3:
                return new zbcm();
            case 4:
                return new zbcl(zbcgVar);
            case 5:
                return zbb;
        }
    }
}
