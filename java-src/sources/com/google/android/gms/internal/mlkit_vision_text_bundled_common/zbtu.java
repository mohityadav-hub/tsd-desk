package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbtu {
    private static final zbtu zbb = new zbtu(true);
    final zbwh zba = new zbwa();
    private boolean zbc;
    private boolean zbd;

    private zbtu() {
    }

    static int zba(zbww zbwwVar, int i, Object obj) {
        int zbD = zbtk.zbD(i << 3);
        if (zbwwVar == zbww.GROUP) {
            zbuo.zbd((zbvm) obj);
            zbD += zbD;
        }
        zbwx zbwxVar = zbwx.INT;
        int i2 = 4;
        switch (zbwwVar) {
            case DOUBLE:
                ((Double) obj).doubleValue();
                i2 = 8;
                break;
            case FLOAT:
                ((Float) obj).floatValue();
                break;
            case INT64:
                i2 = zbtk.zbE(((Long) obj).longValue());
                break;
            case UINT64:
                i2 = zbtk.zbE(((Long) obj).longValue());
                break;
            case INT32:
                i2 = zbtk.zbE(((Integer) obj).intValue());
                break;
            case FIXED64:
                ((Long) obj).longValue();
                i2 = 8;
                break;
            case FIXED32:
                ((Integer) obj).intValue();
                break;
            case BOOL:
                ((Boolean) obj).booleanValue();
                i2 = 1;
                break;
            case STRING:
                if (!(obj instanceof zbtc)) {
                    i2 = zbtk.zbC((String) obj);
                    break;
                } else {
                    int zbd = ((zbtc) obj).zbd();
                    i2 = zbtk.zbD(zbd) + zbd;
                    break;
                }
            case GROUP:
                i2 = ((zbvm) obj).zbo();
                break;
            case MESSAGE:
                if (!(obj instanceof zbuv)) {
                    i2 = zbtk.zbA((zbvm) obj);
                    break;
                } else {
                    int zba = ((zbuv) obj).zba();
                    i2 = zbtk.zbD(zba) + zba;
                    break;
                }
            case BYTES:
                if (!(obj instanceof zbtc)) {
                    int length = ((byte[]) obj).length;
                    i2 = zbtk.zbD(length) + length;
                    break;
                } else {
                    int zbd2 = ((zbtc) obj).zbd();
                    i2 = zbtk.zbD(zbd2) + zbd2;
                    break;
                }
            case UINT32:
                i2 = zbtk.zbD(((Integer) obj).intValue());
                break;
            case ENUM:
                if (!(obj instanceof zbuh)) {
                    i2 = zbtk.zbE(((Integer) obj).intValue());
                    break;
                } else {
                    i2 = zbtk.zbE(((zbuh) obj).zba());
                    break;
                }
            case SFIXED32:
                ((Integer) obj).intValue();
                break;
            case SFIXED64:
                ((Long) obj).longValue();
                i2 = 8;
                break;
            case SINT32:
                int intValue = ((Integer) obj).intValue();
                i2 = zbtk.zbD((intValue >> 31) ^ (intValue + intValue));
                break;
            case SINT64:
                long longValue = ((Long) obj).longValue();
                i2 = zbtk.zbE((longValue >> 63) ^ (longValue + longValue));
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return zbD + i2;
    }

    public static int zbb(zbtt zbttVar, Object obj) {
        zbww zbd = zbttVar.zbd();
        zbttVar.zba();
        zbttVar.zbg();
        return zba(zbd, 32149011, obj);
    }

    public static zbtu zbe() {
        return zbb;
    }

    static void zbk(zbtk zbtkVar, zbww zbwwVar, int i, Object obj) throws IOException {
        if (zbwwVar == zbww.GROUP) {
            zbvm zbvmVar = (zbvm) obj;
            zbuo.zbd(zbvmVar);
            zbtkVar.zbu(i, 3);
            zbvmVar.zbL(zbtkVar);
            zbtkVar.zbu(i, 4);
            return;
        }
        zbtkVar.zbu(i, zbwwVar.zba());
        zbwx zbwxVar = zbwx.INT;
        switch (zbwwVar) {
            case DOUBLE:
                zbtkVar.zbk(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case FLOAT:
                zbtkVar.zbi(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case INT64:
                zbtkVar.zby(((Long) obj).longValue());
                break;
            case UINT64:
                zbtkVar.zby(((Long) obj).longValue());
                break;
            case INT32:
                zbtkVar.zbm(((Integer) obj).intValue());
                break;
            case FIXED64:
                zbtkVar.zbk(((Long) obj).longValue());
                break;
            case FIXED32:
                zbtkVar.zbi(((Integer) obj).intValue());
                break;
            case BOOL:
                zbtkVar.zbb(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case STRING:
                if (!(obj instanceof zbtc)) {
                    zbtkVar.zbt((String) obj);
                    break;
                } else {
                    zbtkVar.zbg((zbtc) obj);
                    break;
                }
            case GROUP:
                ((zbvm) obj).zbL(zbtkVar);
                break;
            case MESSAGE:
                zbtkVar.zbp((zbvm) obj);
                break;
            case BYTES:
                if (!(obj instanceof zbtc)) {
                    byte[] bArr = (byte[]) obj;
                    zbtkVar.zbe(bArr, 0, bArr.length);
                    break;
                } else {
                    zbtkVar.zbg((zbtc) obj);
                    break;
                }
            case UINT32:
                zbtkVar.zbw(((Integer) obj).intValue());
                break;
            case ENUM:
                if (!(obj instanceof zbuh)) {
                    zbtkVar.zbm(((Integer) obj).intValue());
                    break;
                } else {
                    zbtkVar.zbm(((zbuh) obj).zba());
                    break;
                }
            case SFIXED32:
                zbtkVar.zbi(((Integer) obj).intValue());
                break;
            case SFIXED64:
                zbtkVar.zbk(((Long) obj).longValue());
                break;
            case SINT32:
                int intValue = ((Integer) obj).intValue();
                zbtkVar.zbw((intValue >> 31) ^ (intValue + intValue));
                break;
            case SINT64:
                long longValue = ((Long) obj).longValue();
                zbtkVar.zby((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    private static Object zbn(Object obj) {
        if (obj instanceof zbvr) {
            return ((zbvr) obj).zbc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zbo(Map.Entry entry) {
        zbtt zbttVar = (zbtt) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zbuv;
        zbttVar.zbg();
        if (zbttVar.zbe() != zbwx.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zba.put(zbttVar, zbn(value));
            return;
        }
        Object zbf = zbf(zbttVar);
        if (zbf == null) {
            this.zba.put(zbttVar, zbn(value));
            if (z) {
                this.zbd = true;
                return;
            }
            return;
        }
        if (z) {
            throw null;
        }
        this.zba.put(zbttVar, zbf instanceof zbvr ? zbttVar.zbc((zbvr) zbf, (zbvr) value) : zbttVar.zbb(((zbvm) zbf).zbK(), (zbvm) value).zbk());
    }

    private static boolean zbp(Map.Entry entry) {
        zbtt zbttVar = (zbtt) entry.getKey();
        if (zbttVar.zbe() != zbwx.MESSAGE) {
            return true;
        }
        zbttVar.zbg();
        Object value = entry.getValue();
        if (value instanceof zbvn) {
            return ((zbvn) value).zbp();
        }
        if (value instanceof zbuv) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zbq(Map.Entry entry) {
        zbtt zbttVar = (zbtt) entry.getKey();
        Object value = entry.getValue();
        if (zbttVar.zbe() != zbwx.MESSAGE) {
            return zbb(zbttVar, value);
        }
        zbttVar.zbg();
        zbttVar.zbf();
        if (!(value instanceof zbuv)) {
            ((zbtt) entry.getKey()).zba();
            int zbD = zbtk.zbD(8);
            return zbD + zbD + zbtk.zbD(16) + zbtk.zbD(32149011) + zbtk.zbD(24) + zbtk.zbA((zbvm) value);
        }
        ((zbtt) entry.getKey()).zba();
        int zbD2 = zbtk.zbD(8);
        int zbD3 = zbtk.zbD(16) + zbtk.zbD(32149011);
        int zbD4 = zbtk.zbD(24);
        int zba = ((zbuv) value).zba();
        return zbD2 + zbD2 + zbD3 + zbD4 + zbtk.zbD(zba) + zba;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zbtu) {
            return this.zba.equals(((zbtu) obj).zba);
        }
        return false;
    }

    public final int hashCode() {
        return this.zba.hashCode();
    }

    public final int zbc() {
        int zbc = this.zba.zbc();
        int i = 0;
        for (int i2 = 0; i2 < zbc; i2++) {
            i += zbq(this.zba.zbg(i2));
        }
        Iterator it = this.zba.zbd().iterator();
        while (it.hasNext()) {
            i += zbq((Map.Entry) it.next());
        }
        return i;
    }

    /* renamed from: zbd, reason: merged with bridge method [inline-methods] */
    public final zbtu clone() {
        zbtu zbtuVar = new zbtu();
        int zbc = this.zba.zbc();
        for (int i = 0; i < zbc; i++) {
            Map.Entry zbg = this.zba.zbg(i);
            zbtuVar.zbj((zbtt) ((zbwb) zbg).zba(), zbg.getValue());
        }
        for (Map.Entry entry : this.zba.zbd()) {
            zbtuVar.zbj((zbtt) entry.getKey(), entry.getValue());
        }
        zbtuVar.zbd = this.zbd;
        return zbtuVar;
    }

    public final Object zbf(zbtt zbttVar) {
        Object obj = this.zba.get(zbttVar);
        if (!(obj instanceof zbuv)) {
            return obj;
        }
        throw null;
    }

    public final Iterator zbg() {
        return this.zba.isEmpty() ? Collections.emptyIterator() : this.zbd ? new zbuu(this.zba.entrySet().iterator()) : this.zba.entrySet().iterator();
    }

    public final void zbh() {
        if (this.zbc) {
            return;
        }
        int zbc = this.zba.zbc();
        for (int i = 0; i < zbc; i++) {
            Map.Entry zbg = this.zba.zbg(i);
            if (zbg.getValue() instanceof zbuf) {
                ((zbuf) zbg.getValue()).zbB();
            }
        }
        this.zba.zba();
        this.zbc = true;
    }

    public final void zbi(zbtu zbtuVar) {
        int zbc = zbtuVar.zba.zbc();
        for (int i = 0; i < zbc; i++) {
            zbo(zbtuVar.zba.zbg(i));
        }
        Iterator it = zbtuVar.zba.zbd().iterator();
        while (it.hasNext()) {
            zbo((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        if (r0 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuv) == false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zbj(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtt r3, java.lang.Object r4) {
        /*
            r2 = this;
            r3.zbg()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r0 = r3.zbd()
            byte[] r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuo.zbb
            if (r4 == 0) goto L80
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww.DOUBLE
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx.INT
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r0 = r0.zbb()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L45;
                case 1: goto L42;
                case 2: goto L3f;
                case 3: goto L3c;
                case 4: goto L39;
                case 5: goto L36;
                case 6: goto L2d;
                case 7: goto L24;
                case 8: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L56
        L1b:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvm
            if (r0 != 0) goto L49
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuv
            if (r0 == 0) goto L56
            goto L49
        L24:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L49
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh
            if (r0 == 0) goto L56
            goto L49
        L2d:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtc
            if (r0 != 0) goto L49
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L56
            goto L49
        L36:
            boolean r0 = r4 instanceof java.lang.String
            goto L47
        L39:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L47
        L3c:
            boolean r0 = r4 instanceof java.lang.Double
            goto L47
        L3f:
            boolean r0 = r4 instanceof java.lang.Float
            goto L47
        L42:
            boolean r0 = r4 instanceof java.lang.Long
            goto L47
        L45:
            boolean r0 = r4 instanceof java.lang.Integer
        L47:
            if (r0 == 0) goto L56
        L49:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuv
            if (r0 == 0) goto L50
            r0 = 1
            r2.zbd = r0
        L50:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwh r0 = r2.zba
            r0.put(r3, r4)
            return
        L56:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r3.zba()
            r1 = 32149011(0x1ea8e13, float:8.616189E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r3 = r3.zbd()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r3 = r3.zbb()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        L80:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu.zbj(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtt, java.lang.Object):void");
    }

    public final boolean zbl() {
        return this.zbc;
    }

    public final boolean zbm() {
        int zbc = this.zba.zbc();
        for (int i = 0; i < zbc; i++) {
            if (!zbp(this.zba.zbg(i))) {
                return false;
            }
        }
        Iterator it = this.zba.zbd().iterator();
        while (it.hasNext()) {
            if (!zbp((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zbtu(boolean z) {
        zbh();
        zbh();
    }
}
