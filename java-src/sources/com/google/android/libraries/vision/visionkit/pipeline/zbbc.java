package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbun;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbbc extends zbuf implements zbvn {
    private static final zbbc zbb;
    private int zbd;
    private zbun zbe = zbuf.zby();
    private long zbf;

    static {
        zbbc zbbcVar = new zbbc();
        zbb = zbbcVar;
        zbuf.zbD(zbbc.class, zbbcVar);
    }

    private zbbc() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbba zbbaVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဂ\u0000", new Object[]{"zbd", "zbe", "zbf"});
            case 3:
                return new zbbc();
            case 4:
                return new zbbb(zbbaVar);
            case 5:
                return zbb;
        }
    }
}
