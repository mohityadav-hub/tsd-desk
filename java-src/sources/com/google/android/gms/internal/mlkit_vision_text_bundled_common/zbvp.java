package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbvp<T> implements zbvx<T> {
    private static final int[] zba = new int[0];
    private static final Unsafe zbb = zbws.zbg();
    private final int[] zbc;
    private final Object[] zbd;
    private final int zbe;
    private final int zbf;
    private final zbvm zbg;
    private final boolean zbh;
    private final int[] zbi;
    private final int zbj;
    private final int zbk;
    private final zbwl zbl;
    private final zbtq zbm;

    private zbvp(int[] iArr, Object[] objArr, int i, int i2, zbvm zbvmVar, boolean z, int[] iArr2, int i3, int i4, zbvs zbvsVar, zbuy zbuyVar, zbwl zbwlVar, zbtq zbtqVar, zbvh zbvhVar) {
        this.zbc = iArr;
        this.zbd = objArr;
        this.zbe = i;
        this.zbf = i2;
        boolean z2 = false;
        if (zbtqVar != null && (zbvmVar instanceof zbub)) {
            z2 = true;
        }
        this.zbh = z2;
        this.zbi = iArr2;
        this.zbj = i3;
        this.zbk = i4;
        this.zbl = zbwlVar;
        this.zbm = zbtqVar;
        this.zbg = zbvmVar;
    }

    private static void zbA(Object obj) {
        if (!zbL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zbB(Object obj, Object obj2, int i) {
        if (zbI(obj2, i)) {
            long zbs = zbs(i) & 1048575;
            Object object = zbb.getObject(obj2, zbs);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zbc[i] + " is present but null: " + obj2.toString());
            }
            zbvx zbv = zbv(i);
            if (!zbI(obj, i)) {
                if (zbL(object)) {
                    Object zbe = zbv.zbe();
                    zbv.zbg(zbe, object);
                    zbb.putObject(obj, zbs, zbe);
                } else {
                    zbb.putObject(obj, zbs, object);
                }
                zbD(obj, i);
                return;
            }
            Object object2 = zbb.getObject(obj, zbs);
            if (!zbL(object2)) {
                Object zbe2 = zbv.zbe();
                zbv.zbg(zbe2, object2);
                zbb.putObject(obj, zbs, zbe2);
                object2 = zbe2;
            }
            zbv.zbg(object2, object);
        }
    }

    private final void zbC(Object obj, Object obj2, int i) {
        int i2 = this.zbc[i];
        if (zbM(obj2, i2, i)) {
            long zbs = zbs(i) & 1048575;
            Object object = zbb.getObject(obj2, zbs);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zbc[i] + " is present but null: " + obj2.toString());
            }
            zbvx zbv = zbv(i);
            if (!zbM(obj, i2, i)) {
                if (zbL(object)) {
                    Object zbe = zbv.zbe();
                    zbv.zbg(zbe, object);
                    zbb.putObject(obj, zbs, zbe);
                } else {
                    zbb.putObject(obj, zbs, object);
                }
                zbE(obj, i2, i);
                return;
            }
            Object object2 = zbb.getObject(obj, zbs);
            if (!zbL(object2)) {
                Object zbe2 = zbv.zbe();
                zbv.zbg(zbe2, object2);
                zbb.putObject(obj, zbs, zbe2);
                object2 = zbe2;
            }
            zbv.zbg(object2, object);
        }
    }

    private final void zbD(Object obj, int i) {
        int zbp = zbp(i);
        long j = 1048575 & zbp;
        if (j == 1048575) {
            return;
        }
        zbws.zbq(obj, j, (1 << (zbp >>> 20)) | zbws.zbc(obj, j));
    }

    private final void zbE(Object obj, int i, int i2) {
        zbws.zbq(obj, zbp(i2) & 1048575, i);
    }

    private final void zbF(Object obj, int i, Object obj2) {
        zbb.putObject(obj, zbs(i) & 1048575, obj2);
        zbD(obj, i);
    }

    private final void zbG(Object obj, int i, int i2, Object obj2) {
        zbb.putObject(obj, zbs(i2) & 1048575, obj2);
        zbE(obj, i, i2);
    }

    private final boolean zbH(Object obj, Object obj2, int i) {
        return zbI(obj, i) == zbI(obj2, i);
    }

    private final boolean zbI(Object obj, int i) {
        int zbp = zbp(i);
        long j = zbp & 1048575;
        if (j != 1048575) {
            return (zbws.zbc(obj, j) & (1 << (zbp >>> 20))) != 0;
        }
        int zbs = zbs(i);
        long j2 = zbs & 1048575;
        switch (zbr(zbs)) {
            case 0:
                return Double.doubleToRawLongBits(zbws.zba(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zbws.zbb(obj, j2)) != 0;
            case 2:
                return zbws.zbd(obj, j2) != 0;
            case 3:
                return zbws.zbd(obj, j2) != 0;
            case 4:
                return zbws.zbc(obj, j2) != 0;
            case 5:
                return zbws.zbd(obj, j2) != 0;
            case 6:
                return zbws.zbc(obj, j2) != 0;
            case 7:
                return zbws.zbw(obj, j2);
            case 8:
                Object zbf = zbws.zbf(obj, j2);
                if (zbf instanceof String) {
                    return !((String) zbf).isEmpty();
                }
                if (zbf instanceof zbtc) {
                    return !zbtc.zbb.equals(zbf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zbws.zbf(obj, j2) != null;
            case 10:
                return !zbtc.zbb.equals(zbws.zbf(obj, j2));
            case 11:
                return zbws.zbc(obj, j2) != 0;
            case 12:
                return zbws.zbc(obj, j2) != 0;
            case 13:
                return zbws.zbc(obj, j2) != 0;
            case 14:
                return zbws.zbd(obj, j2) != 0;
            case 15:
                return zbws.zbc(obj, j2) != 0;
            case 16:
                return zbws.zbd(obj, j2) != 0;
            case 17:
                return zbws.zbf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zbJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zbI(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zbK(Object obj, int i, zbvx zbvxVar) {
        return zbvxVar.zbk(zbws.zbf(obj, i & 1048575));
    }

    private static boolean zbL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zbuf) {
            return ((zbuf) obj).zbG();
        }
        return true;
    }

    private final boolean zbM(Object obj, int i, int i2) {
        return zbws.zbc(obj, (long) (zbp(i2) & 1048575)) == i;
    }

    private static boolean zbN(Object obj, long j) {
        return ((Boolean) zbws.zbf(obj, j)).booleanValue();
    }

    private static final int zbO(byte[] bArr, int i, int i2, zbww zbwwVar, Class cls, zbsq zbsqVar) throws IOException {
        zbww zbwwVar2 = zbww.DOUBLE;
        switch (zbwwVar) {
            case DOUBLE:
                int i3 = i + 8;
                zbsqVar.zbc = Double.valueOf(Double.longBitsToDouble(zbsr.zbr(bArr, i)));
                return i3;
            case FLOAT:
                int i4 = i + 4;
                zbsqVar.zbc = Float.valueOf(Float.intBitsToFloat(zbsr.zbc(bArr, i)));
                return i4;
            case INT64:
            case UINT64:
                int zbn = zbsr.zbn(bArr, i, zbsqVar);
                zbsqVar.zbc = Long.valueOf(zbsqVar.zbb);
                return zbn;
            case INT32:
            case UINT32:
            case ENUM:
                int zbk = zbsr.zbk(bArr, i, zbsqVar);
                zbsqVar.zbc = Integer.valueOf(zbsqVar.zba);
                return zbk;
            case FIXED64:
            case SFIXED64:
                int i5 = i + 8;
                zbsqVar.zbc = Long.valueOf(zbsr.zbr(bArr, i));
                return i5;
            case FIXED32:
            case SFIXED32:
                int i6 = i + 4;
                zbsqVar.zbc = Integer.valueOf(zbsr.zbc(bArr, i));
                return i6;
            case BOOL:
                int zbn2 = zbsr.zbn(bArr, i, zbsqVar);
                zbsqVar.zbc = Boolean.valueOf(zbsqVar.zbb != 0);
                return zbn2;
            case STRING:
                return zbsr.zbi(bArr, i, zbsqVar);
            case GROUP:
            default:
                throw new RuntimeException("unsupported field type.");
            case MESSAGE:
                return zbsr.zbe(zbvu.zba().zbb(cls), bArr, i, i2, zbsqVar);
            case BYTES:
                return zbsr.zba(bArr, i, zbsqVar);
            case SINT32:
                int zbk2 = zbsr.zbk(bArr, i, zbsqVar);
                zbsqVar.zbc = Integer.valueOf(zbtg.zbb(zbsqVar.zba));
                return zbk2;
            case SINT64:
                int zbn3 = zbsr.zbn(bArr, i, zbsqVar);
                zbsqVar.zbc = Long.valueOf(zbtg.zbc(zbsqVar.zbb));
                return zbn3;
        }
    }

    private static final void zbP(int i, Object obj, zbwy zbwyVar) throws IOException {
        if (obj instanceof String) {
            zbwyVar.zbH(i, (String) obj);
        } else {
            zbwyVar.zbd(i, (zbtc) obj);
        }
    }

    static zbwm zbd(Object obj) {
        zbuf zbufVar = (zbuf) obj;
        zbwm zbwmVar = zbufVar.zbc;
        if (zbwmVar != zbwm.zbc()) {
            return zbwmVar;
        }
        zbwm zbf = zbwm.zbf();
        zbufVar.zbc = zbf;
        return zbf;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0366  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp zbl(java.lang.Class r33, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvj r34, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs r35, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuy r36, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl r37, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtq r38, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvh r39) {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp.zbl(java.lang.Class, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvj, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvs, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuy, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwl, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtq, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvh):com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp");
    }

    private static double zbm(Object obj, long j) {
        return ((Double) zbws.zbf(obj, j)).doubleValue();
    }

    private static float zbn(Object obj, long j) {
        return ((Float) zbws.zbf(obj, j)).floatValue();
    }

    private static int zbo(Object obj, long j) {
        return ((Integer) zbws.zbf(obj, j)).intValue();
    }

    private final int zbp(int i) {
        return this.zbc[i + 2];
    }

    private final int zbq(int i, int i2) {
        int length = (this.zbc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zbc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zbr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zbs(int i) {
        return this.zbc[i + 1];
    }

    private static long zbt(Object obj, long j) {
        return ((Long) zbws.zbf(obj, j)).longValue();
    }

    private final zbuj zbu(int i) {
        int i2 = i / 3;
        return (zbuj) this.zbd[i2 + i2 + 1];
    }

    private final zbvx zbv(int i) {
        Object[] objArr = this.zbd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zbvx zbvxVar = (zbvx) objArr[i3];
        if (zbvxVar != null) {
            return zbvxVar;
        }
        zbvx zbb2 = zbvu.zba().zbb((Class) objArr[i3 + 1]);
        this.zbd[i3] = zbb2;
        return zbb2;
    }

    private final Object zbw(int i) {
        int i2 = i / 3;
        return this.zbd[i2 + i2];
    }

    private final Object zbx(Object obj, int i) {
        zbvx zbv = zbv(i);
        int zbs = zbs(i) & 1048575;
        if (!zbI(obj, i)) {
            return zbv.zbe();
        }
        Object object = zbb.getObject(obj, zbs);
        if (zbL(object)) {
            return object;
        }
        Object zbe = zbv.zbe();
        if (object != null) {
            zbv.zbg(zbe, object);
        }
        return zbe;
    }

    private final Object zby(Object obj, int i, int i2) {
        zbvx zbv = zbv(i2);
        if (!zbM(obj, i, i2)) {
            return zbv.zbe();
        }
        Object object = zbb.getObject(obj, zbs(i2) & 1048575);
        if (zbL(object)) {
            return object;
        }
        Object zbe = zbv.zbe();
        if (object != null) {
            zbv.zbg(zbe, object);
        }
        return zbe;
    }

    private static Field zbz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v119, types: [int] */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v125, types: [int] */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r0v137, types: [int] */
    /* JADX WARN: Type inference failed for: r0v138 */
    /* JADX WARN: Type inference failed for: r0v140, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v143, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v145, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v150, types: [int] */
    /* JADX WARN: Type inference failed for: r0v151 */
    /* JADX WARN: Type inference failed for: r0v156, types: [int] */
    /* JADX WARN: Type inference failed for: r0v157 */
    /* JADX WARN: Type inference failed for: r0v168, types: [int] */
    /* JADX WARN: Type inference failed for: r0v169 */
    /* JADX WARN: Type inference failed for: r0v174, types: [int] */
    /* JADX WARN: Type inference failed for: r0v175 */
    /* JADX WARN: Type inference failed for: r0v219, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v300, types: [int] */
    /* JADX WARN: Type inference failed for: r0v305 */
    /* JADX WARN: Type inference failed for: r0v306 */
    /* JADX WARN: Type inference failed for: r0v307 */
    /* JADX WARN: Type inference failed for: r0v308 */
    /* JADX WARN: Type inference failed for: r0v309 */
    /* JADX WARN: Type inference failed for: r0v310 */
    /* JADX WARN: Type inference failed for: r0v311 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v187 */
    /* JADX WARN: Type inference failed for: r1v190 */
    /* JADX WARN: Type inference failed for: r1v191 */
    /* JADX WARN: Type inference failed for: r1v193 */
    /* JADX WARN: Type inference failed for: r1v194 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v84, types: [int] */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [int] */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v89, types: [int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v39, types: [int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v46, types: [int] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zba(Object obj) {
        int i;
        int i2;
        ?? r5;
        ?? r2;
        int zbC;
        int zbC2;
        ?? r3;
        int zbB;
        ?? r1;
        ?? r4;
        ?? r22;
        Unsafe unsafe = zbb;
        boolean z = false;
        int i3 = 1048575;
        ?? r12 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.zbc.length) {
            int zbs = zbs(i4);
            int zbr = zbr(zbs);
            int[] iArr = this.zbc;
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & i3;
            if (zbr <= 17) {
                if (i9 != i6) {
                    r12 = i9 == i3 ? z : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i = i6;
                i2 = r12;
                r5 = 1 << (i8 >>> 20);
            } else {
                i = i6;
                i2 = r12;
                r5 = z;
            }
            int i10 = zbs & i3;
            if (zbr >= zbtv.DOUBLE_LIST_PACKED.zba()) {
                zbtv.SINT64_LIST_PACKED.zba();
            }
            long j = i10;
            switch (zbr) {
                case 0:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 4;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 4;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 1;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zbtc) {
                            int zbD = zbtk.zbD(i11);
                            int zbd = ((zbtc) object).zbd();
                            i5 += zbD + zbtk.zbD(zbd) + zbd;
                            break;
                        } else {
                            i5 += zbtk.zbD(i11) + zbtk.zbC((String) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbvz.zbh(i7, unsafe.getObject(obj, j), zbv(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        zbtc zbtcVar = (zbtc) unsafe.getObject(obj, j);
                        int zbD2 = zbtk.zbD(i7 << 3);
                        int zbd2 = zbtcVar.zbd();
                        i5 += zbD2 + zbtk.zbD(zbd2) + zbd2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 4;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbD(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD((i12 >> 31) ^ (i12 + i12));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE((j2 >> 63) ^ (j2 + j2));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zbJ(obj, i4, i, i2, r5)) {
                        i5 += zbtk.zbz(i7, (zbvm) unsafe.getObject(obj, j), zbv(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i5 += zbvz.zbd(i7, (List) unsafe.getObject(obj, j), z);
                    break;
                case 19:
                    i5 += zbvz.zbb(i7, (List) unsafe.getObject(obj, j), z);
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zbvz.zba;
                    i5 += list.size() == 0 ? z : zbvz.zbg(list) + (list.size() * zbtk.zbD(i7 << 3));
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i14 = zbvz.zba;
                    int size = list2.size();
                    i5 += size == 0 ? z : zbvz.zbl(list2) + (size * zbtk.zbD(i7 << 3));
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i15 = zbvz.zba;
                    int size2 = list3.size();
                    i5 += size2 == 0 ? z : zbvz.zbf(list3) + (size2 * zbtk.zbD(i7 << 3));
                    break;
                case 23:
                    i5 += zbvz.zbd(i7, (List) unsafe.getObject(obj, j), z);
                    break;
                case 24:
                    i5 += zbvz.zbb(i7, (List) unsafe.getObject(obj, j), z);
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i16 = zbvz.zba;
                    int size3 = list4.size();
                    i5 += size3 == 0 ? z : size3 * (zbtk.zbD(i7 << 3) + 1);
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i17 = zbvz.zba;
                    int size4 = r0.size();
                    if (size4 == 0) {
                        r2 = z;
                    } else {
                        int zbD3 = zbtk.zbD(i7 << 3) * size4;
                        if (r0 instanceof zbux) {
                            zbux zbuxVar = (zbux) r0;
                            r2 = zbD3;
                            for (?? r32 = z; r32 < size4; r32++) {
                                Object zba2 = zbuxVar.zba();
                                if (zba2 instanceof zbtc) {
                                    int zbd3 = ((zbtc) zba2).zbd();
                                    zbC2 = (r2 == true ? 1 : 0) + zbtk.zbD(zbd3) + zbd3;
                                } else {
                                    zbC2 = (r2 == true ? 1 : 0) + zbtk.zbC((String) zba2);
                                }
                                r2 = zbC2;
                            }
                        } else {
                            r2 = zbD3;
                            for (?? r33 = z; r33 < size4; r33++) {
                                Object obj2 = r0.get(r33);
                                if (obj2 instanceof zbtc) {
                                    int zbd4 = ((zbtc) obj2).zbd();
                                    zbC = (r2 == true ? 1 : 0) + zbtk.zbD(zbd4) + zbd4;
                                } else {
                                    zbC = (r2 == true ? 1 : 0) + zbtk.zbC((String) obj2);
                                }
                                r2 = zbC;
                            }
                        }
                    }
                    i5 += r2;
                    break;
                case 27:
                    ?? r02 = (List) unsafe.getObject(obj, j);
                    zbvx zbv = zbv(i4);
                    int i18 = zbvz.zba;
                    int size5 = r02.size();
                    if (size5 == 0) {
                        r3 = z;
                    } else {
                        r3 = zbtk.zbD(i7 << 3) * size5;
                        for (?? r42 = z; r42 < size5; r42++) {
                            Object obj3 = r02.get(r42);
                            if (obj3 instanceof zbuw) {
                                int zba3 = ((zbuw) obj3).zba();
                                zbB = (r3 == true ? 1 : 0) + zbtk.zbD(zba3) + zba3;
                            } else {
                                zbB = (r3 == true ? 1 : 0) + zbtk.zbB((zbvm) obj3, zbv);
                            }
                            r3 = zbB;
                        }
                    }
                    i5 += r3;
                    break;
                case 28:
                    ?? r03 = (List) unsafe.getObject(obj, j);
                    int i19 = zbvz.zba;
                    int size6 = r03.size();
                    if (size6 == 0) {
                        r1 = z;
                    } else {
                        r1 = size6 * zbtk.zbD(i7 << 3);
                        for (?? r23 = z; r23 < r03.size(); r23++) {
                            int zbd5 = ((zbtc) r03.get(r23)).zbd();
                            r1 = (r1 == true ? 1 : 0) + zbtk.zbD(zbd5) + zbd5;
                        }
                    }
                    i5 += r1;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i20 = zbvz.zba;
                    int size7 = list5.size();
                    i5 += size7 == 0 ? z : zbvz.zbk(list5) + (size7 * zbtk.zbD(i7 << 3));
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i21 = zbvz.zba;
                    int size8 = list6.size();
                    i5 += size8 == 0 ? z : zbvz.zba(list6) + (size8 * zbtk.zbD(i7 << 3));
                    break;
                case 31:
                    i5 += zbvz.zbb(i7, (List) unsafe.getObject(obj, j), z);
                    break;
                case 32:
                    i5 += zbvz.zbd(i7, (List) unsafe.getObject(obj, j), z);
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i22 = zbvz.zba;
                    int size9 = list7.size();
                    i5 += size9 == 0 ? z : zbvz.zbi(list7) + (size9 * zbtk.zbD(i7 << 3));
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i23 = zbvz.zba;
                    int size10 = list8.size();
                    i5 += size10 == 0 ? z : zbvz.zbj(list8) + (size10 * zbtk.zbD(i7 << 3));
                    break;
                case 35:
                    int zbe = zbvz.zbe((List) unsafe.getObject(obj, j));
                    if (zbe > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbe) + zbe;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int zbc = zbvz.zbc((List) unsafe.getObject(obj, j));
                    if (zbc > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbc) + zbc;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int zbg = zbvz.zbg((List) unsafe.getObject(obj, j));
                    if (zbg > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbg) + zbg;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int zbl = zbvz.zbl((List) unsafe.getObject(obj, j));
                    if (zbl > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbl) + zbl;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int zbf = zbvz.zbf((List) unsafe.getObject(obj, j));
                    if (zbf > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbf) + zbf;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int zbe2 = zbvz.zbe((List) unsafe.getObject(obj, j));
                    if (zbe2 > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbe2) + zbe2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int zbc2 = zbvz.zbc((List) unsafe.getObject(obj, j));
                    if (zbc2 > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbc2) + zbc2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i24 = zbvz.zba;
                    int size11 = list9.size();
                    if (size11 > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(size11) + size11;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int zbk = zbvz.zbk((List) unsafe.getObject(obj, j));
                    if (zbk > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbk) + zbk;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int zba4 = zbvz.zba((List) unsafe.getObject(obj, j));
                    if (zba4 > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zba4) + zba4;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int zbc3 = zbvz.zbc((List) unsafe.getObject(obj, j));
                    if (zbc3 > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbc3) + zbc3;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int zbe3 = zbvz.zbe((List) unsafe.getObject(obj, j));
                    if (zbe3 > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbe3) + zbe3;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int zbi = zbvz.zbi((List) unsafe.getObject(obj, j));
                    if (zbi > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbi) + zbi;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                    int zbj = zbvz.zbj((List) unsafe.getObject(obj, j));
                    if (zbj > 0) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbj) + zbj;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    ?? r04 = (List) unsafe.getObject(obj, j);
                    zbvx zbv2 = zbv(i4);
                    int i25 = zbvz.zba;
                    int size12 = r04.size();
                    if (size12 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        ?? r34 = z2;
                        while (r34 < size12) {
                            int zbz = zbtk.zbz(i7, (zbvm) r04.get(r34), zbv2);
                            r34++;
                            r4 = (r4 == true ? 1 : 0) + zbz;
                        }
                    }
                    i5 += r4;
                    break;
                case 50:
                    zbvg zbvgVar = (zbvg) unsafe.getObject(obj, j);
                    zbvf zbvfVar = (zbvf) zbw(i4);
                    if (zbvgVar.isEmpty()) {
                        r22 = z;
                    } else {
                        r22 = z;
                        for (Map.Entry entry : zbvgVar.entrySet()) {
                            r22 = (r22 == true ? 1 : 0) + zbvfVar.zba(i7, entry.getKey(), entry.getValue());
                        }
                    }
                    i5 += r22;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 4;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(zbt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(zbt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(zbo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 4;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 1;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zbM(obj, i7, i4)) {
                        int i26 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zbtc) {
                            int zbD4 = zbtk.zbD(i26);
                            int zbd6 = ((zbtc) object2).zbd();
                            i5 += zbD4 + zbtk.zbD(zbd6) + zbd6;
                            break;
                        } else {
                            i5 += zbtk.zbD(i26) + zbtk.zbC((String) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbvz.zbh(i7, unsafe.getObject(obj, j), zbv(i4));
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zbM(obj, i7, i4)) {
                        zbtc zbtcVar2 = (zbtc) unsafe.getObject(obj, j);
                        int zbD5 = zbtk.zbD(i7 << 3);
                        int zbd7 = zbtcVar2.zbd();
                        i5 += zbD5 + zbtk.zbD(zbd7) + zbd7;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD(zbo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE(zbo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 4;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbD(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zbM(obj, i7, i4)) {
                        int zbo = zbo(obj, j);
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbD((zbo >> 31) ^ (zbo + zbo));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zbM(obj, i7, i4)) {
                        long zbt = zbt(obj, j);
                        i5 += zbtk.zbD(i7 << 3) + zbtk.zbE((zbt >> 63) ^ (zbt + zbt));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zbM(obj, i7, i4)) {
                        i5 += zbtk.zbz(i7, (zbvm) unsafe.getObject(obj, j), zbv(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i6 = i;
            r12 = i2;
            z = false;
            i3 = 1048575;
        }
        int zba5 = i5 + ((zbuf) obj).zbc.zba();
        if (!this.zbh) {
            return zba5;
        }
        zbtu zbtuVar = ((zbub) obj).zbb;
        int zbc4 = zbtuVar.zba.zbc();
        int i27 = 0;
        for (int i28 = 0; i28 < zbc4; i28++) {
            Map.Entry zbg2 = zbtuVar.zba.zbg(i28);
            i27 += zbtu.zbb((zbtt) ((zbwb) zbg2).zba(), zbg2.getValue());
        }
        for (Map.Entry entry2 : zbtuVar.zba.zbd()) {
            i27 += zbtu.zbb((zbtt) entry2.getKey(), entry2.getValue());
        }
        return zba5 + i27;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zbb(Object obj) {
        int i = 0;
        for (int i2 = 0; i2 < this.zbc.length; i2 += 3) {
            int zbs = zbs(i2);
            int[] iArr = this.zbc;
            int i3 = 1048575 & zbs;
            int zbr = zbr(zbs);
            int i4 = iArr[i2];
            long j = i3;
            switch (zbr) {
                case 0:
                    long doubleToLongBits = Double.doubleToLongBits(zbws.zba(obj, j));
                    byte[] bArr = zbuo.zbb;
                    i = (i * 53) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i = (i * 53) + Float.floatToIntBits(zbws.zbb(obj, j));
                    break;
                case 2:
                    long zbd = zbws.zbd(obj, j);
                    byte[] bArr2 = zbuo.zbb;
                    i = (i * 53) + ((int) (zbd ^ (zbd >>> 32)));
                    break;
                case 3:
                    long zbd2 = zbws.zbd(obj, j);
                    byte[] bArr3 = zbuo.zbb;
                    i = (i * 53) + ((int) (zbd2 ^ (zbd2 >>> 32)));
                    break;
                case 4:
                    i = (i * 53) + zbws.zbc(obj, j);
                    break;
                case 5:
                    long zbd3 = zbws.zbd(obj, j);
                    byte[] bArr4 = zbuo.zbb;
                    i = (i * 53) + ((int) (zbd3 ^ (zbd3 >>> 32)));
                    break;
                case 6:
                    i = (i * 53) + zbws.zbc(obj, j);
                    break;
                case 7:
                    i = (i * 53) + zbuo.zba(zbws.zbw(obj, j));
                    break;
                case 8:
                    i = (i * 53) + ((String) zbws.zbf(obj, j)).hashCode();
                    break;
                case 9:
                    int i5 = i * 53;
                    Object zbf = zbws.zbf(obj, j);
                    i = i5 + (zbf != null ? zbf.hashCode() : 37);
                    break;
                case 10:
                    i = (i * 53) + zbws.zbf(obj, j).hashCode();
                    break;
                case 11:
                    i = (i * 53) + zbws.zbc(obj, j);
                    break;
                case 12:
                    i = (i * 53) + zbws.zbc(obj, j);
                    break;
                case 13:
                    i = (i * 53) + zbws.zbc(obj, j);
                    break;
                case 14:
                    long zbd4 = zbws.zbd(obj, j);
                    byte[] bArr5 = zbuo.zbb;
                    i = (i * 53) + ((int) (zbd4 ^ (zbd4 >>> 32)));
                    break;
                case 15:
                    i = (i * 53) + zbws.zbc(obj, j);
                    break;
                case 16:
                    long zbd5 = zbws.zbd(obj, j);
                    byte[] bArr6 = zbuo.zbb;
                    i = (i * 53) + ((int) (zbd5 ^ (zbd5 >>> 32)));
                    break;
                case 17:
                    int i6 = i * 53;
                    Object zbf2 = zbws.zbf(obj, j);
                    i = i6 + (zbf2 != null ? zbf2.hashCode() : 37);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    i = (i * 53) + zbws.zbf(obj, j).hashCode();
                    break;
                case 50:
                    i = (i * 53) + zbws.zbf(obj, j).hashCode();
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zbM(obj, i4, i2)) {
                        long doubleToLongBits2 = Double.doubleToLongBits(zbm(obj, j));
                        byte[] bArr7 = zbuo.zbb;
                        i = (i * 53) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + Float.floatToIntBits(zbn(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zbM(obj, i4, i2)) {
                        long zbt = zbt(obj, j);
                        byte[] bArr8 = zbuo.zbb;
                        i = (i * 53) + ((int) (zbt ^ (zbt >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zbM(obj, i4, i2)) {
                        long zbt2 = zbt(obj, j);
                        byte[] bArr9 = zbuo.zbb;
                        i = (i * 53) + ((int) (zbt2 ^ (zbt2 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbo(obj, j);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zbM(obj, i4, i2)) {
                        long zbt3 = zbt(obj, j);
                        byte[] bArr10 = zbuo.zbb;
                        i = (i * 53) + ((int) (zbt3 ^ (zbt3 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbo(obj, j);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbuo.zba(zbN(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + ((String) zbws.zbf(obj, j)).hashCode();
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbws.zbf(obj, j).hashCode();
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbws.zbf(obj, j).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbo(obj, j);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbo(obj, j);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbo(obj, j);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zbM(obj, i4, i2)) {
                        long zbt4 = zbt(obj, j);
                        byte[] bArr11 = zbuo.zbb;
                        i = (i * 53) + ((int) (zbt4 ^ (zbt4 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbo(obj, j);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zbM(obj, i4, i2)) {
                        long zbt5 = zbt(obj, j);
                        byte[] bArr12 = zbuo.zbb;
                        i = (i * 53) + ((int) (zbt5 ^ (zbt5 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zbM(obj, i4, i2)) {
                        i = (i * 53) + zbws.zbf(obj, j).hashCode();
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i * 53) + ((zbuf) obj).zbc.hashCode();
        return this.zbh ? (hashCode * 53) + ((zbub) obj).zbb.zba.hashCode() : hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:233:0x0b31, code lost:
    
        throw new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0e84, code lost:
    
        if (r7 == 1048575) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0e86, code lost:
    
        r26.putInt(r0, r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0e8c, code lost:
    
        r3 = r15.zbj;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0e92, code lost:
    
        if (r3 >= r15.zbk) goto L710;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0e94, code lost:
    
        r6 = r15.zbi;
        r7 = r15.zbl;
        r8 = r15.zbc;
        r6 = r6[r3];
        r8 = r8[r6];
        r9 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbws.zbf(r0, r15.zbs(r6) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0eab, code lost:
    
        if (r9 == null) goto L713;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0ead, code lost:
    
        r11 = r15.zbu(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0eb1, code lost:
    
        if (r11 == null) goto L712;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0eb3, code lost:
    
        r6 = ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvf) r15.zbw(r6)).zbc();
        r9 = ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvg) r9).entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0ecb, code lost:
    
        if (r9.hasNext() == false) goto L711;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0ecd, code lost:
    
        r12 = (java.util.Map.Entry) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0ee1, code lost:
    
        if (r11.zba(((java.lang.Integer) r12.getValue()).intValue()) != false) goto L714;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0f2d, code lost:
    
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0ee3, code lost:
    
        if (r4 != 0) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0ee5, code lost:
    
        r4 = r7.zba(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0ee9, code lost:
    
        r13 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvf.zbb(r6, r12.getKey(), r12.getValue());
        r14 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtc.zbb;
        r14 = new byte[r13];
        r16 = r7;
        r10 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth(r14, 0, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0f01, code lost:
    
        com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvf.zbe(r10, r6, r12.getKey(), r12.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0f0c, code lost:
    
        r4.zbj((r8 << 3) | 2, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsy.zba(r10, r14));
        r9.remove();
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0f26, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0f2c, code lost:
    
        throw new java.lang.RuntimeException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0f47, code lost:
    
        r3 = r3 + 1;
        r4 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0f4d, code lost:
    
        if (r4 == 0) goto L587;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0f4f, code lost:
    
        ((com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf) r0).zbc = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0f56, code lost:
    
        if (r1 != 0) goto L593;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0f5a, code lost:
    
        if (r2 != r35) goto L591;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0f64, code lost:
    
        throw new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuq(r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0f6d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0f65, code lost:
    
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0f69, code lost:
    
        if (r2 > r35) goto L597;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0f6b, code lost:
    
        if (r5 != r1) goto L597;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0f73, code lost:
    
        throw new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuq(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:256:0x09e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x09f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0def A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0e00 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v132 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zbc(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq r37) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 4108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp.zbc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq):int");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final Object zbe() {
        return ((zbuf) this.zbg).zbt();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbf(Object obj) {
        if (zbL(obj)) {
            if (obj instanceof zbuf) {
                zbuf zbufVar = (zbuf) obj;
                zbufVar.zbE(Integer.MAX_VALUE);
                zbufVar.zba = 0;
                zbufVar.zbC();
            }
            int[] iArr = this.zbc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zbs = zbs(i);
                long j = 1048575 & zbs;
                switch (zbr(zbs)) {
                    case 9:
                    case 17:
                        if (zbI(obj, i)) {
                            zbv(i).zbf(zbb.getObject(obj, j));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                        ((zbun) zbws.zbf(obj, j)).zbb();
                        break;
                    case 50:
                        Object object = zbb.getObject(obj, j);
                        if (object != null) {
                            Unsafe unsafe = zbb;
                            ((zbvg) object).zbc();
                            unsafe.putObject(obj, j, object);
                            break;
                        } else {
                            break;
                        }
                    case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    case 68:
                        if (zbM(obj, this.zbc[i], i)) {
                            zbv(i).zbf(zbb.getObject(obj, j));
                            break;
                        } else {
                            break;
                        }
                }
            }
            this.zbl.zbb(obj);
            if (this.zbh) {
                this.zbm.zba(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbg(Object obj, Object obj2) {
        zbA(obj);
        if (obj2 == null) {
            throw null;
        }
        for (int i = 0; i < this.zbc.length; i += 3) {
            int zbs = zbs(i);
            int i2 = 1048575 & zbs;
            int[] iArr = this.zbc;
            int zbr = zbr(zbs);
            int i3 = iArr[i];
            long j = i2;
            switch (zbr) {
                case 0:
                    if (zbI(obj2, i)) {
                        zbws.zbo(obj, j, zbws.zba(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zbI(obj2, i)) {
                        zbws.zbp(obj, j, zbws.zbb(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zbI(obj2, i)) {
                        zbws.zbm(obj, j, zbws.zbw(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zbI(obj2, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zbB(obj, obj2, i);
                    break;
                case 10:
                    if (zbI(obj2, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zbB(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zbun zbunVar = (zbun) zbws.zbf(obj, j);
                    zbun zbunVar2 = (zbun) zbws.zbf(obj2, j);
                    int size = zbunVar.size();
                    int size2 = zbunVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zbunVar.zbc()) {
                            zbunVar = zbunVar.zbd(size2 + size);
                        }
                        zbunVar.addAll(zbunVar2);
                    }
                    if (size > 0) {
                        zbunVar2 = zbunVar;
                    }
                    zbws.zbs(obj, j, zbunVar2);
                    break;
                case 50:
                    int i4 = zbvz.zba;
                    zbws.zbs(obj, j, zbvh.zba(zbws.zbf(obj, j), zbws.zbf(obj2, j)));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zbM(obj2, i3, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    zbC(obj, obj2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zbM(obj2, i3, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zbC(obj, obj2, i);
                    break;
            }
        }
        zbvz.zbp(this.zbl, obj, obj2);
        if (this.zbh) {
            zbvz.zbo(this.zbm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbh(Object obj, byte[] bArr, int i, int i2, zbsq zbsqVar) throws IOException {
        zbc(obj, bArr, i, i2, 0, zbsqVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zbi(java.lang.Object r23, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwy r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvp.zbi(java.lang.Object, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwy):void");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbj(Object obj, Object obj2) {
        boolean zbE;
        for (int i = 0; i < this.zbc.length; i += 3) {
            int zbs = zbs(i);
            long j = zbs & 1048575;
            switch (zbr(zbs)) {
                case 0:
                    if (zbH(obj, obj2, i) && Double.doubleToLongBits(zbws.zba(obj, j)) == Double.doubleToLongBits(zbws.zba(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zbH(obj, obj2, i) && Float.floatToIntBits(zbws.zbb(obj, j)) == Float.floatToIntBits(zbws.zbb(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zbH(obj, obj2, i) && zbws.zbd(obj, j) == zbws.zbd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zbH(obj, obj2, i) && zbws.zbd(obj, j) == zbws.zbd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zbH(obj, obj2, i) && zbws.zbc(obj, j) == zbws.zbc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zbH(obj, obj2, i) && zbws.zbd(obj, j) == zbws.zbd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zbH(obj, obj2, i) && zbws.zbc(obj, j) == zbws.zbc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zbH(obj, obj2, i) && zbws.zbw(obj, j) == zbws.zbw(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zbH(obj, obj2, i) && zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zbH(obj, obj2, i) && zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zbH(obj, obj2, i) && zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zbH(obj, obj2, i) && zbws.zbc(obj, j) == zbws.zbc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zbH(obj, obj2, i) && zbws.zbc(obj, j) == zbws.zbc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zbH(obj, obj2, i) && zbws.zbc(obj, j) == zbws.zbc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zbH(obj, obj2, i) && zbws.zbd(obj, j) == zbws.zbd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zbH(obj, obj2, i) && zbws.zbc(obj, j) == zbws.zbc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zbH(obj, obj2, i) && zbws.zbd(obj, j) == zbws.zbd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zbH(obj, obj2, i) && zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zbE = zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j));
                    break;
                case 50:
                    zbE = zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zbp = zbp(i) & 1048575;
                    if (zbws.zbc(obj, zbp) == zbws.zbc(obj2, zbp) && zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zbE) {
                return false;
            }
        }
        if (!((zbuf) obj).zbc.equals(((zbuf) obj2).zbc)) {
            return false;
        }
        if (this.zbh) {
            return ((zbub) obj).zbb.equals(((zbub) obj2).zbb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbk(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zbj) {
            int[] iArr = this.zbi;
            int[] iArr2 = this.zbc;
            int i6 = iArr[i4];
            int i7 = iArr2[i6];
            int zbs = zbs(i6);
            int i8 = this.zbc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 == i5) {
                i = i5;
                i2 = i3;
            } else if (i9 != 1048575) {
                i2 = zbb.getInt(obj, i9);
                i = i9;
            } else {
                i2 = i3;
                i = i9;
            }
            if ((268435456 & zbs) != 0 && !zbJ(obj, i6, i, i2, i10)) {
                return false;
            }
            switch (zbr(zbs)) {
                case 9:
                case 17:
                    if (zbJ(obj, i6, i, i2, i10) && !zbK(obj, zbs, zbv(i6))) {
                        return false;
                    }
                    break;
                case 27:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    List list = (List) zbws.zbf(obj, zbs & 1048575);
                    if (!list.isEmpty()) {
                        zbvx zbv = zbv(i6);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (!zbv.zbk(list.get(i11))) {
                                return false;
                            }
                        }
                        break;
                    } else {
                        continue;
                    }
                case 50:
                    zbvg zbvgVar = (zbvg) zbws.zbf(obj, zbs & 1048575);
                    if (!zbvgVar.isEmpty() && ((zbvf) zbw(i6)).zbc().zbc.zbb() == zbwx.MESSAGE) {
                        zbvx zbvxVar = null;
                        for (Object obj2 : zbvgVar.values()) {
                            if (zbvxVar == null) {
                                zbvxVar = zbvu.zba().zbb(obj2.getClass());
                            }
                            if (!zbvxVar.zbk(obj2)) {
                                return false;
                            }
                        }
                        break;
                    }
                    break;
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                case 68:
                    if (zbM(obj, i7, i6) && !zbK(obj, zbs, zbv(i6))) {
                        return false;
                    }
                    break;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return !this.zbh || ((zbub) obj).zbb.zbm();
    }
}
