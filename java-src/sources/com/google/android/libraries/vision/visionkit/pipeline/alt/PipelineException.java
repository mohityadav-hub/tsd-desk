package com.google.android.libraries.vision.visionkit.pipeline.alt;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbki;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbko;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkx;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtp;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuq;
import com.google.android.libraries.vision.visionkit.pipeline.zbad;
import com.google.android.libraries.vision.visionkit.pipeline.zber;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
public class PipelineException extends Exception {
    private static final String ROOT_CAUSE_DELIMITER = "#vk ";
    private final zbd statusCode;
    private final String statusMessage;
    private final zber visionkitStatus;

    public PipelineException(int statusCode, String statusMessage) {
        super(zbd.values()[statusCode].zba() + ": " + statusMessage);
        this.statusCode = zbd.values()[statusCode];
        this.statusMessage = statusMessage;
        this.visionkitStatus = null;
    }

    public List<zbad> getComponentStatuses() {
        zber zberVar = this.visionkitStatus;
        return zberVar != null ? zberVar.zbf() : zbkx.zbh();
    }

    public zbki<String> getRootCauseMessage() {
        Object next;
        Object obj;
        if (!this.statusMessage.contains(ROOT_CAUSE_DELIMITER)) {
            return zbki.zbd();
        }
        List zbb = zbko.zba(ROOT_CAUSE_DELIMITER).zbb(this.statusMessage);
        if (!(zbb instanceof List)) {
            Iterator it = zbb.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        } else {
            if (zbb.isEmpty()) {
                throw new NoSuchElementException();
            }
            obj = zbb.get(zbb.size() - 1);
        }
        return zbki.zbe((String) obj);
    }

    public zbd getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    private PipelineException(zber status) {
        super(zbd.values()[status.zba()].zba() + ": " + status.zbe());
        this.statusCode = zbd.values()[status.zba()];
        this.statusMessage = status.zbe();
        this.visionkitStatus = status;
    }

    PipelineException(byte[] serializedStatus) throws zbuq {
        this(zber.zbd(serializedStatus, zbtp.zba()));
    }
}
