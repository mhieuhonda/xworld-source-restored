package com.vk.id.internal.di;

import kotlin.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @NotNull
    i getApi();

    @NotNull
    com.vk.id.internal.auth.b getAuthCallbacksHolder();

    @NotNull
    com.vk.id.a getAuthOptionsCreator();

    @NotNull
    i getAuthProvidersChooser();

    @NotNull
    i getAuthResultHandler();

    @NotNull
    sa.a getDispatchers();

    @NotNull
    i getUserDataFetcher();

    @NotNull
    i getVkSilentAuthInfoProvider();
}
