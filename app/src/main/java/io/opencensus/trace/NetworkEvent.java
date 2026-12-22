package io.opencensus.trace;

import io.opencensus.common.Timestamp;
import io.opencensus.internal.Utils;
import io.opencensus.trace.AutoValue_NetworkEvent;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class NetworkEvent extends BaseMessageEvent {

    @Deprecated
    public static abstract class Builder {
        public abstract NetworkEvent build();

        public abstract Builder setCompressedMessageSize(long j10);

        public abstract Builder setKernelTimestamp(Timestamp timestamp);

        public abstract Builder setMessageId(long j10);

        @Deprecated
        public Builder setMessageSize(long j10) {
            return setUncompressedMessageSize(j10);
        }

        public abstract Builder setType(Type type);

        public abstract Builder setUncompressedMessageSize(long j10);
    }

    public enum Type {
        SENT,
        RECV
    }

    public static Builder builder(Type type, long j10) {
        return new AutoValue_NetworkEvent.Builder().setType((Type) Utils.checkNotNull(type, "type")).setMessageId(j10).setUncompressedMessageSize(0L).setCompressedMessageSize(0L);
    }

    public abstract long getCompressedMessageSize();

    public abstract Timestamp getKernelTimestamp();

    public abstract long getMessageId();

    @Deprecated
    public long getMessageSize() {
        return getUncompressedMessageSize();
    }

    public abstract Type getType();

    public abstract long getUncompressedMessageSize();
}
