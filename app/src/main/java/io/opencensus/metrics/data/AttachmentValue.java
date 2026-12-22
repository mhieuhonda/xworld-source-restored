package io.opencensus.metrics.data;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AttachmentValue {

    public static abstract class AttachmentValueString extends AttachmentValue {
        public static AttachmentValueString create(String str) {
            return new AutoValue_AttachmentValue_AttachmentValueString(str);
        }
    }

    public abstract String getValue();
}
