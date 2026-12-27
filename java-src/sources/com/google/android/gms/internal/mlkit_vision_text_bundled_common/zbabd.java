package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.mlkit.common.MlKitException;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbabd implements zbuj {
    static final zbuj zba = new zbabd();

    private zbabd() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuj
    public final boolean zba(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 100:
            case MlKitException.NOT_ENOUGH_SPACE /* 101 */:
                return true;
            default:
                return false;
        }
    }
}
