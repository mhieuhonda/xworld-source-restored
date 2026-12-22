package io.opencensus.trace;

import io.opencensus.internal.Utils;
import io.opencensus.trace.AutoValue_MessageEvent;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MessageEvent extends BaseMessageEvent {

    public static abstract class Builder {
        public abstract MessageEvent build();

        public abstract Builder setCompressedMessageSize(long j10);

        public abstract Builder setMessageId(long j10);

        public abstract Builder setType(Type type);

        public abstract Builder setUncompressedMessageSize(long j10);
    }

    public enum Type {
        SENT,
        RECEIVED
    }

    public static Builder builder(Type type, long j10) {
        return new AutoValue_MessageEvent.Builder().setType((Type) Utils.checkNotNull(type, "type")).setMessageId(j10).setUncompressedMessageSize(0L).setCompressedMessageSize(0L);
    }

    public abstract long getCompressedMessageSize();

    public abstract long getMessageId();

    public abstract Type getType();

    public abstract long getUncompressedMessageSize();
}
