package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import com.google.android.datatransport.cct.internal.AutoValue_LogRequest;
import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class LogRequest {

    @AutoValue.Builder
    public static abstract class Builder {
        @NonNull
        public abstract LogRequest build();

        @NonNull
        public abstract Builder setClientInfo(ClientInfo clientInfo);

        @NonNull
        public abstract Builder setLogEvents(List<LogEvent> list);

        @NonNull
        public abstract Builder setLogSource(Integer num);

        @NonNull
        public abstract Builder setLogSourceName(String str);

        @NonNull
        public abstract Builder setQosTier(QosTier qosTier);

        @NonNull
        public abstract Builder setRequestTimeMs(long j10);

        @NonNull
        public abstract Builder setRequestUptimeMs(long j10);

        @NonNull
        public Builder setSource(int i10) {
            return setLogSource(Integer.valueOf(i10));
        }

        @NonNull
        public Builder setSource(@NonNull String str) {
            return setLogSourceName(str);
        }
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_LogRequest.Builder();
    }

    public abstract ClientInfo getClientInfo();

    @Encodable.Field(name = "logEvent")
    public abstract List<LogEvent> getLogEvents();

    public abstract Integer getLogSource();

    public abstract String getLogSourceName();

    public abstract QosTier getQosTier();

    public abstract long getRequestTimeMs();

    public abstract long getRequestUptimeMs();
}
