package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbcr extends zbuf implements zbvn {
    private static final zbcr zbb;
    private int zbd;
    private boolean zbe;
    private String zbf = "";

    static {
        zbcr zbcrVar = new zbcr();
        zbb = zbcrVar;
        zbuf.zbD(zbcr.class, zbcrVar);
    }

    private zbcr() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbcp zbcpVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbcr();
            case 4:
                return new zbcq(zbcpVar);
            case 5:
                return zbb;
        }
    }
}
