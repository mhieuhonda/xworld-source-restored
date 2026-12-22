package com.tiktok.open.sdk.share;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    @NotNull
    public static final a toShareResponse(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("_aweme_open_sdk_params_state");
        int i10 = bundle.getInt("_aweme_open_sdk_params_sub_error_code");
        return new a(string, bundle.getInt("_aweme_open_sdk_params_error_code"), Integer.valueOf(i10), bundle.getString("_aweme_open_sdk_params_error_msg"), bundle.getBundle("_bytedance_params_extra"));
    }
}
