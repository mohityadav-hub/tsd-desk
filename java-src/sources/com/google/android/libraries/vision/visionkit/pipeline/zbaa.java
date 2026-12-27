package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbix;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbun;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbaa extends zbuf implements zbvn {
    private static final zbaa zbb;
    private int zbd;
    private int zbf;
    private zbun zbe = zby();
    private zbun zbg = zbuf.zby();

    static {
        zbaa zbaaVar = new zbaa();
        zbb = zbaaVar;
        zbuf.zbD(zbaa.class, zbaaVar);
    }

    private zbaa() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zby zbyVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002င\u0000\u0003\u001a", new Object[]{"zbd", "zbe", zbix.class, "zbf", "zbg"});
            case 3:
                return new zbaa();
            case 4:
                return new zbz(zbyVar);
            case 5:
                return zbb;
        }
    }
}
