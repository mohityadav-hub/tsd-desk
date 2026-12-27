package com.google.mlkit.vision.text.pipeline;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes10.dex */
public abstract class VkpTextRecognizerOptions {

    /* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
    public static abstract class Builder {
        public abstract VkpTextRecognizerOptions build();

        abstract Builder setConfigLabel(String str);

        public abstract Builder setEnableLowLatencyInBackground(boolean z);

        public abstract Builder setLanguageHint(String str);

        public abstract Builder setModelDir(String str);
    }

    public static Builder builder(String configLabel, String modelDir, String languageHint) {
        zbc zbcVar = new zbc();
        zbcVar.setConfigLabel(configLabel);
        if (modelDir == null) {
            modelDir = "mlkit-google-ocr-models";
        }
        zbcVar.setModelDir(modelDir);
        zbcVar.setLanguageHint(languageHint);
        zbcVar.setEnableLowLatencyInBackground(false);
        return zbcVar;
    }

    abstract String zba();

    abstract String zbb();

    abstract String zbc();

    abstract boolean zbd();
}
