package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import com.google.android.datatransport.cct.internal.AutoValue_AndroidClientInfo;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class AndroidClientInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        @NonNull
        public abstract AndroidClientInfo build();

        @NonNull
        public abstract Builder setApplicationBuild(String str);

        @NonNull
        public abstract Builder setCountry(String str);

        @NonNull
        public abstract Builder setDevice(String str);

        @NonNull
        public abstract Builder setFingerprint(String str);

        @NonNull
        public abstract Builder setHardware(String str);

        @NonNull
        public abstract Builder setLocale(String str);

        @NonNull
        public abstract Builder setManufacturer(String str);

        @NonNull
        public abstract Builder setMccMnc(String str);

        @NonNull
        public abstract Builder setModel(String str);

        @NonNull
        public abstract Builder setOsBuild(String str);

        @NonNull
        public abstract Builder setProduct(String str);

        @NonNull
        public abstract Builder setSdkVersion(Integer num);
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_AndroidClientInfo.Builder();
    }

    public abstract String getApplicationBuild();

    public abstract String getCountry();

    public abstract String getDevice();

    public abstract String getFingerprint();

    public abstract String getHardware();

    public abstract String getLocale();

    public abstract String getManufacturer();

    public abstract String getMccMnc();

    public abstract String getModel();

    public abstract String getOsBuild();

    public abstract String getProduct();

    public abstract Integer getSdkVersion();
}
