package com.tiktok.open.sdk.core.model;

import android.os.Bundle;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"com/tiktok/open/sdk/core/model/Base$Request", "Landroid/os/Parcelable;", "<init>", "()V", "", "validate", "()Z", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "", "sdkName", "sdkVersion", "(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;", "", "getType", "()I", "type", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Base$Request implements Parcelable {
    public abstract int getType();

    @NotNull
    public abstract Bundle toBundle();

    @NotNull
    public final Bundle toBundle(@NotNull String sdkName, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Bundle bundle = new Bundle();
        bundle.putInt("_bytedance_params_type", getType());
        bundle.putString("_aweme_params_caller_open_sdk_name", sdkName);
        bundle.putString("_aweme_params_caller_open_sdk_version", sdkVersion);
        return bundle;
    }

    public abstract boolean validate();
}
