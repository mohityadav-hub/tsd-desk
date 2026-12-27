package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbwj {
    static String zba(zbtc zbtcVar) {
        StringBuilder sb = new StringBuilder(zbtcVar.zbd());
        for (int i = 0; i < zbtcVar.zbd(); i++) {
            byte zba = zbtcVar.zba(i);
            switch (zba) {
                case 7:
                    sb.append("\\a");
                    break;
                case 8:
                    sb.append("\\b");
                    break;
                case 9:
                    sb.append("\\t");
                    break;
                case 10:
                    sb.append("\\n");
                    break;
                case 11:
                    sb.append("\\v");
                    break;
                case 12:
                    sb.append("\\f");
                    break;
                case 13:
                    sb.append("\\r");
                    break;
                case 34:
                    sb.append("\\\"");
                    break;
                case 39:
                    sb.append("\\'");
                    break;
                case 92:
                    sb.append("\\\\");
                    break;
                default:
                    if (zba < 32 || zba > 126) {
                        sb.append('\\');
                        sb.append((char) (((zba >>> 6) & 3) + 48));
                        sb.append((char) (((zba >>> 3) & 7) + 48));
                        sb.append((char) ((zba & 7) + 48));
                        break;
                    } else {
                        sb.append((char) zba);
                        break;
                    }
                    break;
            }
        }
        return sb.toString();
    }
}
