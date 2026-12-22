package com.vk.id.internal.api;

import okhttp3.Call;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    @NotNull
    Call getSilentAuthProviders(@NotNull String str, @NotNull String str2);

    @NotNull
    Call getToken(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6);
}
