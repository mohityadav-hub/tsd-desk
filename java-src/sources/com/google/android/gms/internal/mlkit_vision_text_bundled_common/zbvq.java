package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbvq implements zbvx {
    private final zbvm zba;
    private final zbwl zbb;
    private final boolean zbc;
    private final zbtq zbd;

    private zbvq(zbwl zbwlVar, zbtq zbtqVar, zbvm zbvmVar) {
        this.zbb = zbwlVar;
        this.zbc = zbvmVar instanceof zbub;
        this.zbd = zbtqVar;
        this.zba = zbvmVar;
    }

    static zbvq zbc(zbwl zbwlVar, zbtq zbtqVar, zbvm zbvmVar) {
        return new zbvq(zbwlVar, zbtqVar, zbvmVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zba(Object obj) {
        int zbb = ((zbuf) obj).zbc.zbb();
        return this.zbc ? zbb + ((zbub) obj).zbb.zbc() : zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zbb(Object obj) {
        int hashCode = ((zbuf) obj).zbc.hashCode();
        return this.zbc ? (hashCode * 53) + ((zbub) obj).zbb.zba.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final Object zbe() {
        zbvm zbvmVar = this.zba;
        return zbvmVar instanceof zbuf ? ((zbuf) zbvmVar).zbt() : zbvmVar.zbJ().zbl();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbf(Object obj) {
        this.zbb.zbb(obj);
        this.zbd.zba(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbg(Object obj, Object obj2) {
        zbvz.zbp(this.zbb, obj, obj2);
        if (this.zbc) {
            zbvz.zbo(this.zbd, obj, obj2);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0074. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zbh(java.lang.Object r10, byte[] r11, int r12, int r13, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf r0 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuf) r0
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm r1 = r0.zbc
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm.zbc()
            if (r1 != r2) goto L12
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm.zbf()
            r0.zbc = r1
            goto L13
        L12:
        L13:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbub r10 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbub) r10
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu r10 = r10.zbg()
            r0 = 0
            r2 = r0
        L1b:
            if (r12 >= r13) goto Lc9
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbk(r11, r12, r14)
            int r12 = r14.zba
            r3 = 11
            r5 = 2
            if (r12 == r3) goto L66
            r3 = r12 & 7
            if (r3 != r5) goto L61
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp r2 = r14.zbd
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvm r3 = r9.zba
            int r5 = r12 >>> 3
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbud r8 = r2.zbc(r3, r5)
            r2 = r8
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbud r2 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbud) r2
            if (r8 == 0) goto L56
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvm r12 = r8.zba
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvu r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvu.zba()
            java.lang.Class r12 = r12.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r12 = r2.zbb(r12)
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbe(r12, r11, r4, r13, r14)
            java.lang.Object r2 = r14.zbc
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuc r3 = r8.zbb
            r10.zbj(r3, r2)
            r2 = r8
            goto L1b
        L56:
            r2 = r12
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbj(r2, r3, r4, r5, r6, r7)
            r2 = r8
            goto L1b
        L61:
            int r12 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbq(r12, r11, r4, r13, r14)
            goto L1b
        L66:
            r12 = 0
            r3 = r0
        L68:
            if (r4 >= r13) goto Lbc
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbk(r11, r4, r14)
            int r6 = r14.zba
            int r7 = r6 >>> 3
            r8 = r6 & 7
            switch(r7) {
                case 2: goto L9f;
                case 3: goto L78;
                default: goto L77;
            }
        L77:
            goto Lb3
        L78:
            if (r2 == 0) goto L94
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvm r6 = r2.zba
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvu r7 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvu.zba()
            java.lang.Class r6 = r6.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r6 = r7.zbb(r6)
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbe(r6, r11, r4, r13, r14)
            java.lang.Object r6 = r14.zbc
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuc r7 = r2.zbb
            r10.zbj(r7, r6)
            goto L68
        L94:
            if (r8 != r5) goto Lb3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zba(r11, r4, r14)
            java.lang.Object r3 = r14.zbc
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtc r3 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtc) r3
            goto L68
        L9f:
            if (r8 != 0) goto Lb3
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbk(r11, r4, r14)
            int r12 = r14.zba
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp r2 = r14.zbd
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvm r6 = r9.zba
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbud r2 = r2.zbc(r6, r12)
            r6 = r2
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbud r6 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbud) r6
            goto L68
        Lb3:
            r7 = 12
            if (r6 == r7) goto Lbc
            int r4 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsr.zbq(r6, r11, r4, r13, r14)
            goto L68
        Lbc:
            if (r3 == 0) goto Lc5
            int r12 = r12 << 3
            r12 = r12 | r5
            r1.zbj(r12, r3)
            goto Lc6
        Lc5:
        Lc6:
            r12 = r4
            goto L1b
        Lc9:
            if (r12 != r13) goto Lcc
            return
        Lcc:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuq r10 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuq
            java.lang.String r11 = "Failed to parse the message."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvq.zbh(java.lang.Object, byte[], int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq):void");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbi(Object obj, zbwy zbwyVar) throws IOException {
        Iterator zbg = ((zbub) obj).zbb.zbg();
        while (zbg.hasNext()) {
            Map.Entry entry = (Map.Entry) zbg.next();
            zbtt zbttVar = (zbtt) entry.getKey();
            if (zbttVar.zbe() != zbwx.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zbttVar.zbg();
            zbttVar.zbf();
            if (entry instanceof zbut) {
                zbttVar.zba();
                zbwyVar.zbx(32149011, ((zbut) entry).zba().zbb());
            } else {
                zbttVar.zba();
                zbwyVar.zbx(32149011, entry.getValue());
            }
        }
        ((zbuf) obj).zbc.zbk(zbwyVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbj(Object obj, Object obj2) {
        if (!((zbuf) obj).zbc.equals(((zbuf) obj2).zbc)) {
            return false;
        }
        if (this.zbc) {
            return ((zbub) obj).zbb.equals(((zbub) obj2).zbb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbk(Object obj) {
        return ((zbub) obj).zbb.zbm();
    }
}
