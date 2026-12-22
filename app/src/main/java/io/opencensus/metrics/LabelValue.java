package io.opencensus.metrics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LabelValue {
    public static LabelValue create(String str) {
        return new AutoValue_LabelValue(str);
    }

    public abstract String getValue();
}
