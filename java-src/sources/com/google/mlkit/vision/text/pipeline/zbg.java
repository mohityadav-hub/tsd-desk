package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaaw;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes10.dex */
final class zbg {
    static String zba(List list) {
        Iterator it = list.iterator();
        float f = 0.0f;
        String str = "und";
        while (it.hasNext()) {
            zbaaw zbaawVar = (zbaaw) it.next();
            if (f < zbaawVar.zbc()) {
                f = zbaawVar.zbc();
                str = zbaawVar.zbf();
            }
        }
        return str;
    }
}
