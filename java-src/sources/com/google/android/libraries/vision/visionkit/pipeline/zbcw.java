package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvn;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public final class zbcw extends zbuf implements zbvn {
    private static final zbcw zbb;
    private int zbd;
    private int zbe;
    private int zbf = 2;
    private String zbg = "";

    static {
        zbcw zbcwVar = new zbcw();
        zbb = zbcwVar;
        zbuf.zbD(zbcw.class, zbcwVar);
    }

    private zbcw() {
    }

    public static zbct zba() {
        return (zbct) zbb.zbq();
    }

    static /* synthetic */ void zbd(zbcw zbcwVar, int i) {
        zbcwVar.zbe = i - 1;
        zbcwVar.zbd |= 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf
    protected final Object zbb(int i, Object obj, Object obj2) {
        zbcs zbcsVar = null;
        switch (i - 1) {
            case 0:
                return (byte) 1;
            case 1:
            default:
                return null;
            case 2:
                return zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", zbcu.zba, "zbf", "zbg"});
            case 3:
                return new zbcw();
            case 4:
                return new zbct(zbcsVar);
            case 5:
                return zbb;
        }
    }
}
