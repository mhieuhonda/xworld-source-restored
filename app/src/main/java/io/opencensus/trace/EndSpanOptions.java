package io.opencensus.trace;

import io.opencensus.trace.AutoValue_EndSpanOptions;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EndSpanOptions {
    public static final EndSpanOptions DEFAULT = builder().build();

    public static abstract class Builder {
        public abstract EndSpanOptions build();

        public abstract Builder setSampleToLocalSpanStore(boolean z10);

        public abstract Builder setStatus(Status status);
    }

    public static Builder builder() {
        return new AutoValue_EndSpanOptions.Builder().setSampleToLocalSpanStore(false);
    }

    public abstract boolean getSampleToLocalSpanStore();

    public abstract Status getStatus();
}
