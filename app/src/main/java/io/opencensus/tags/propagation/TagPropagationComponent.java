package io.opencensus.tags.propagation;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TagPropagationComponent {
    public abstract TagContextBinarySerializer getBinarySerializer();

    public abstract TagContextTextFormat getCorrelationContextFormat();
}
