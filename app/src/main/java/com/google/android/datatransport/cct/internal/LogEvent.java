package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import com.google.android.datatransport.cct.internal.AutoValue_LogEvent;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class LogEvent {

    @AutoValue.Builder
    public static abstract class Builder {
        @NonNull
        public abstract LogEvent build();

        @NonNull
        public abstract Builder setComplianceData(ComplianceData complianceData);

        @NonNull
        public abstract Builder setEventCode(Integer num);

        @NonNull
        public abstract Builder setEventTimeMs(long j10);

        @NonNull
        public abstract Builder setEventUptimeMs(long j10);

        @NonNull
        public abstract Builder setExperimentIds(ExperimentIds experimentIds);

        @NonNull
        public abstract Builder setNetworkConnectionInfo(NetworkConnectionInfo networkConnectionInfo);

        @NonNull
        public abstract Builder setSourceExtension(byte[] bArr);

        @NonNull
        public abstract Builder setSourceExtensionJsonProto3(String str);

        @NonNull
        public abstract Builder setTimezoneOffsetSeconds(long j10);
    }

    private static Builder builder() {
        return new AutoValue_LogEvent.Builder();
    }

    @NonNull
    public static Builder jsonBuilder(@NonNull String str) {
        return builder().setSourceExtensionJsonProto3(str);
    }

    @NonNull
    public static Builder protoBuilder(@NonNull byte[] bArr) {
        return builder().setSourceExtension(bArr);
    }

    public abstract ComplianceData getComplianceData();

    public abstract Integer getEventCode();

    public abstract long getEventTimeMs();

    public abstract long getEventUptimeMs();

    public abstract ExperimentIds getExperimentIds();

    public abstract NetworkConnectionInfo getNetworkConnectionInfo();

    public abstract byte[] getSourceExtension();

    public abstract String getSourceExtensionJsonProto3();

    public abstract long getTimezoneOffsetSeconds();
}
