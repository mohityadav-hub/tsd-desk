package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbsr {
    public static final /* synthetic */ int zba = 0;
    private static volatile int zbb = 100;

    static int zba(byte[] bArr, int i, zbsq zbsqVar) throws zbuq {
        int zbk = zbk(bArr, i, zbsqVar);
        int i2 = zbsqVar.zba;
        if (i2 < 0) {
            throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - zbk) {
            throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zbsqVar.zbc = zbtc.zbb;
            return zbk;
        }
        zbsqVar.zbc = zbtc.zbj(bArr, zbk, i2);
        return zbk + i2;
    }

    static int zbb(int i, byte[] bArr, int i2, int i3, zbub zbubVar, zbud zbudVar, zbwl zbwlVar, zbsq zbsqVar) throws IOException {
        Object obj;
        Object obj2;
        zbtu zbtuVar = zbubVar.zbb;
        zbww zbwwVar = zbudVar.zbb.zbb;
        Object obj3 = null;
        if (zbwwVar == zbww.ENUM) {
            zbk(bArr, i2, zbsqVar);
            throw null;
        }
        switch (zbwwVar) {
            case DOUBLE:
                obj3 = Double.valueOf(Double.longBitsToDouble(zbr(bArr, i2)));
                i2 += 8;
                break;
            case FLOAT:
                obj3 = Float.valueOf(Float.intBitsToFloat(zbc(bArr, i2)));
                i2 += 4;
                break;
            case INT64:
            case UINT64:
                i2 = zbn(bArr, i2, zbsqVar);
                obj3 = Long.valueOf(zbsqVar.zbb);
                break;
            case INT32:
            case UINT32:
                i2 = zbk(bArr, i2, zbsqVar);
                obj3 = Integer.valueOf(zbsqVar.zba);
                break;
            case FIXED64:
            case SFIXED64:
                obj3 = Long.valueOf(zbr(bArr, i2));
                i2 += 8;
                break;
            case FIXED32:
            case SFIXED32:
                obj3 = Integer.valueOf(zbc(bArr, i2));
                i2 += 4;
                break;
            case BOOL:
                i2 = zbn(bArr, i2, zbsqVar);
                obj3 = Boolean.valueOf(zbsqVar.zbb != 0);
                break;
            case STRING:
                i2 = zbh(bArr, i2, zbsqVar);
                obj3 = zbsqVar.zbc;
                break;
            case GROUP:
                int i4 = ((i >>> 3) << 3) | 4;
                zbvx zbb2 = zbvu.zba().zbb(zbudVar.zba.getClass());
                Object zbf = zbtuVar.zbf(zbudVar.zbb);
                if (zbf == null) {
                    Object zbe = zbb2.zbe();
                    zbtuVar.zbj(zbudVar.zbb, zbe);
                    obj = zbe;
                } else {
                    obj = zbf;
                }
                return zbo(obj, zbb2, bArr, i2, i3, i4, zbsqVar);
            case MESSAGE:
                zbvx zbb3 = zbvu.zba().zbb(zbudVar.zba.getClass());
                Object zbf2 = zbtuVar.zbf(zbudVar.zbb);
                if (zbf2 == null) {
                    Object zbe2 = zbb3.zbe();
                    zbtuVar.zbj(zbudVar.zbb, zbe2);
                    obj2 = zbe2;
                } else {
                    obj2 = zbf2;
                }
                return zbp(obj2, zbb3, bArr, i2, i3, zbsqVar);
            case BYTES:
                i2 = zba(bArr, i2, zbsqVar);
                obj3 = zbsqVar.zbc;
                break;
            case ENUM:
                throw new IllegalStateException("Shouldn't reach here.");
            case SINT32:
                i2 = zbk(bArr, i2, zbsqVar);
                obj3 = Integer.valueOf(zbtg.zbb(zbsqVar.zba));
                break;
            case SINT64:
                i2 = zbn(bArr, i2, zbsqVar);
                obj3 = Long.valueOf(zbtg.zbc(zbsqVar.zbb));
                break;
        }
        zbtuVar.zbj(zbudVar.zbb, obj3);
        return i2;
    }

    static int zbc(byte[] bArr, int i) {
        int i2 = bArr[i] & UByte.MAX_VALUE;
        int i3 = bArr[i + 1] & UByte.MAX_VALUE;
        int i4 = bArr[i + 2] & UByte.MAX_VALUE;
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    static int zbd(zbvx zbvxVar, byte[] bArr, int i, int i2, int i3, zbsq zbsqVar) throws IOException {
        Object zbe = zbvxVar.zbe();
        int zbo = zbo(zbe, zbvxVar, bArr, i, i2, i3, zbsqVar);
        zbvxVar.zbf(zbe);
        zbsqVar.zbc = zbe;
        return zbo;
    }

    static int zbe(zbvx zbvxVar, byte[] bArr, int i, int i2, zbsq zbsqVar) throws IOException {
        Object zbe = zbvxVar.zbe();
        int zbp = zbp(zbe, zbvxVar, bArr, i, i2, zbsqVar);
        zbvxVar.zbf(zbe);
        zbsqVar.zbc = zbe;
        return zbp;
    }

    static int zbf(zbvx zbvxVar, int i, byte[] bArr, int i2, int i3, zbun zbunVar, zbsq zbsqVar) throws IOException {
        int zbe = zbe(zbvxVar, bArr, i2, i3, zbsqVar);
        zbunVar.add(zbsqVar.zbc);
        while (zbe < i3) {
            int zbk = zbk(bArr, zbe, zbsqVar);
            if (i != zbsqVar.zba) {
                break;
            }
            zbe = zbe(zbvxVar, bArr, zbk, i3, zbsqVar);
            zbunVar.add(zbsqVar.zbc);
        }
        return zbe;
    }

    static int zbg(byte[] bArr, int i, zbun zbunVar, zbsq zbsqVar) throws IOException {
        zbug zbugVar = (zbug) zbunVar;
        int zbk = zbk(bArr, i, zbsqVar);
        int i2 = zbsqVar.zba + zbk;
        while (zbk < i2) {
            zbk = zbk(bArr, zbk, zbsqVar);
            zbugVar.zbg(zbsqVar.zba);
        }
        if (zbk == i2) {
            return zbk;
        }
        throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zbh(byte[] bArr, int i, zbsq zbsqVar) throws zbuq {
        int zbk = zbk(bArr, i, zbsqVar);
        int i2 = zbsqVar.zba;
        if (i2 < 0) {
            throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            zbsqVar.zbc = "";
            return zbk;
        }
        zbsqVar.zbc = new String(bArr, zbk, i2, zbuo.zba);
        return zbk + i2;
    }

    static int zbi(byte[] bArr, int i, zbsq zbsqVar) throws zbuq {
        int zbk = zbk(bArr, i, zbsqVar);
        int i2 = zbsqVar.zba;
        if (i2 < 0) {
            throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            zbsqVar.zbc = "";
            return zbk;
        }
        int i3 = zbwv.zba;
        int length = bArr.length;
        if ((((length - zbk) - i2) | zbk | i2) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(zbk), Integer.valueOf(i2)));
        }
        int i4 = zbk + i2;
        char[] cArr = new char[i2];
        int i5 = 0;
        while (zbk < i4) {
            byte b = bArr[zbk];
            if (!zbwt.zbd(b)) {
                break;
            }
            zbk++;
            cArr[i5] = (char) b;
            i5++;
        }
        int i6 = i5;
        while (zbk < i4) {
            int i7 = zbk + 1;
            byte b2 = bArr[zbk];
            if (zbwt.zbd(b2)) {
                cArr[i6] = (char) b2;
                zbk = i7;
                i6++;
                while (zbk < i4) {
                    byte b3 = bArr[zbk];
                    if (zbwt.zbd(b3)) {
                        zbk++;
                        cArr[i6] = (char) b3;
                        i6++;
                    }
                }
            } else if (b2 < -32) {
                if (i7 >= i4) {
                    throw new zbuq("Protocol message had invalid UTF-8.");
                }
                zbwt.zbc(b2, bArr[i7], cArr, i6);
                i6++;
                zbk = i7 + 1;
            } else if (b2 < -16) {
                if (i7 >= i4 - 1) {
                    throw new zbuq("Protocol message had invalid UTF-8.");
                }
                int i8 = i7 + 1;
                zbwt.zbb(b2, bArr[i7], bArr[i8], cArr, i6);
                i6++;
                zbk = i8 + 1;
            } else {
                if (i7 >= i4 - 2) {
                    throw new zbuq("Protocol message had invalid UTF-8.");
                }
                int i9 = i7 + 1;
                byte b4 = bArr[i7];
                int i10 = i9 + 1;
                zbwt.zba(b2, b4, bArr[i9], bArr[i10], cArr, i6);
                i6 += 2;
                zbk = i10 + 1;
            }
        }
        zbsqVar.zbc = new String(cArr, 0, i6);
        return i4;
    }

    static int zbj(int i, byte[] bArr, int i2, int i3, zbwm zbwmVar, zbsq zbsqVar) throws zbuq {
        if ((i >>> 3) == 0) {
            throw new zbuq("Protocol message contained an invalid tag (zero).");
        }
        switch (i & 7) {
            case 0:
                int zbn = zbn(bArr, i2, zbsqVar);
                zbwmVar.zbj(i, Long.valueOf(zbsqVar.zbb));
                return zbn;
            case 1:
                zbwmVar.zbj(i, Long.valueOf(zbr(bArr, i2)));
                return i2 + 8;
            case 2:
                int zbk = zbk(bArr, i2, zbsqVar);
                int i4 = zbsqVar.zba;
                if (i4 < 0) {
                    throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                if (i4 > bArr.length - zbk) {
                    throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                if (i4 == 0) {
                    zbwmVar.zbj(i, zbtc.zbb);
                } else {
                    zbwmVar.zbj(i, zbtc.zbj(bArr, zbk, i4));
                }
                return zbk + i4;
            case 3:
                int i5 = (i & (-8)) | 4;
                zbwm zbf = zbwm.zbf();
                int i6 = zbsqVar.zbe + 1;
                zbsqVar.zbe = i6;
                zbs(i6);
                int i7 = 0;
                while (true) {
                    if (i2 < i3) {
                        int zbk2 = zbk(bArr, i2, zbsqVar);
                        int i8 = zbsqVar.zba;
                        if (i8 == i5) {
                            i7 = i8;
                            i2 = zbk2;
                        } else {
                            i7 = i8;
                            i2 = zbj(i8, bArr, zbk2, i3, zbf, zbsqVar);
                        }
                    }
                }
                zbsqVar.zbe--;
                if (i2 > i3 || i7 != i5) {
                    throw new zbuq("Failed to parse the message.");
                }
                zbwmVar.zbj(i, zbf);
                return i2;
            case 4:
            default:
                throw new zbuq("Protocol message contained an invalid tag (zero).");
            case 5:
                zbwmVar.zbj(i, Integer.valueOf(zbc(bArr, i2)));
                return i2 + 4;
        }
    }

    static int zbk(byte[] bArr, int i, zbsq zbsqVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zbl(b, bArr, i2, zbsqVar);
        }
        zbsqVar.zba = b;
        return i2;
    }

    static int zbl(int i, byte[] bArr, int i2, zbsq zbsqVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & WorkQueueKt.MASK;
        if (b >= 0) {
            zbsqVar.zba = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zbsqVar.zba = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zbsqVar.zba = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zbsqVar.zba = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zbsqVar.zba = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zbm(int i, byte[] bArr, int i2, int i3, zbun zbunVar, zbsq zbsqVar) {
        zbug zbugVar = (zbug) zbunVar;
        int zbk = zbk(bArr, i2, zbsqVar);
        zbugVar.zbg(zbsqVar.zba);
        while (zbk < i3) {
            int zbk2 = zbk(bArr, zbk, zbsqVar);
            if (i != zbsqVar.zba) {
                break;
            }
            zbk = zbk(bArr, zbk2, zbsqVar);
            zbugVar.zbg(zbsqVar.zba);
        }
        return zbk;
    }

    static int zbn(byte[] bArr, int i, zbsq zbsqVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zbsqVar.zbb = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= (b2 & ByteCompanionObject.MAX_VALUE) << i4;
            i3 = i5;
            b = b2;
        }
        zbsqVar.zbb = j2;
        return i3;
    }

    static int zbo(Object obj, zbvx zbvxVar, byte[] bArr, int i, int i2, int i3, zbsq zbsqVar) throws IOException {
        zbvp zbvpVar = (zbvp) zbvxVar;
        int i4 = zbsqVar.zbe + 1;
        zbsqVar.zbe = i4;
        zbs(i4);
        int zbc = zbvpVar.zbc(obj, bArr, i, i2, i3, zbsqVar);
        zbsqVar.zbe--;
        zbsqVar.zbc = obj;
        return zbc;
    }

    static int zbp(Object obj, zbvx zbvxVar, byte[] bArr, int i, int i2, zbsq zbsqVar) throws IOException {
        int i3;
        int i4 = i + 1;
        int i5 = bArr[i];
        if (i5 < 0) {
            int zbl = zbl(i5, bArr, i4, zbsqVar);
            i5 = zbsqVar.zba;
            i3 = zbl;
        } else {
            i3 = i4;
        }
        if (i5 < 0 || i5 > i2 - i3) {
            throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = zbsqVar.zbe + 1;
        zbsqVar.zbe = i6;
        zbs(i6);
        int i7 = i5 + i3;
        zbvxVar.zbh(obj, bArr, i3, i7, zbsqVar);
        zbsqVar.zbe--;
        zbsqVar.zbc = obj;
        return i7;
    }

    static int zbq(int i, byte[] bArr, int i2, int i3, zbsq zbsqVar) throws zbuq {
        if ((i >>> 3) == 0) {
            throw new zbuq("Protocol message contained an invalid tag (zero).");
        }
        switch (i & 7) {
            case 0:
                return zbn(bArr, i2, zbsqVar);
            case 1:
                return i2 + 8;
            case 2:
                return zbk(bArr, i2, zbsqVar) + zbsqVar.zba;
            case 3:
                int i4 = (i & (-8)) | 4;
                int i5 = 0;
                while (i2 < i3) {
                    i2 = zbk(bArr, i2, zbsqVar);
                    i5 = zbsqVar.zba;
                    if (i5 == i4) {
                        if (i2 <= i3 || i5 != i4) {
                            throw new zbuq("Failed to parse the message.");
                        }
                        return i2;
                    }
                    i2 = zbq(i5, bArr, i2, i3, zbsqVar);
                }
                if (i2 <= i3) {
                }
                throw new zbuq("Failed to parse the message.");
            case 4:
            default:
                throw new zbuq("Protocol message contained an invalid tag (zero).");
            case 5:
                return i2 + 4;
        }
    }

    static long zbr(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    private static void zbs(int i) throws zbuq {
        if (i >= zbb) {
            throw new zbuq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
