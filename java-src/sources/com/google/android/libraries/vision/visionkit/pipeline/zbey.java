package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbun;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbey extends zbuf implements zbvn {
    private static final zbey zbb;
    private int zbd;
    private String zbe = "";
    private zbun zbf = zbuf.zby();
    private boolean zbg;

    static {
        zbey zbeyVar = new zbey();
        zbb = zbeyVar;
        zbuf.zbD(zbey.class, zbeyVar);
    }

    private zbey() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbev zbevVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001a\u0003ဇ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg"});
            case 3:
                return new zbey();
            case 4:
                return new zbex(zbevVar);
            case 5:
                return zbb;
        }
    }
}
