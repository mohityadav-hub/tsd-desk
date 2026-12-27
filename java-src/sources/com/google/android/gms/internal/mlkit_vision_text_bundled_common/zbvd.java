package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbvd implements zbvy {
    private static final zbvk zba = new zbvb();
    private final zbvk zbb;

    public zbvd() {
        zbvk zbvkVar = zba;
        int i = zbvu.zba;
        zbvc zbvcVar = new zbvc(zbty.zba(), zbvkVar);
        byte[] bArr = zbuo.zbb;
        this.zbb = zbvcVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy
    public final zbvx zba(Class cls) {
        zbtq zbtqVar;
        int i = zbvz.zba;
        if (!zbuf.class.isAssignableFrom(cls)) {
            int i2 = zbvu.zba;
        }
        zbvj zbb = this.zbb.zbb(cls);
        if (zbb.zbb()) {
            int i3 = zbvu.zba;
            return zbvq.zbc(zbvz.zbm(), zbts.zba(), zbb.zba());
        }
        int i4 = zbvu.zba;
        zbvs zba2 = zbvt.zba();
        zbuy zba3 = zbuz.zba();
        zbwl zbm = zbvz.zbm();
        switch (zbb.zbc() - 1) {
            case 1:
                zbtqVar = null;
                break;
            default:
                zbtqVar = zbts.zba();
                break;
        }
        return zbvp.zbl(cls, zbb, zba2, zba3, zbm, zbtqVar, zbvi.zba());
    }
}
