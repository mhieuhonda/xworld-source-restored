package com.vk.id;

import com.vk.silentauth.SilentAuthInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    @NotNull
    public static final VKIDUser toVKIDUser(@NotNull SilentAuthInfo silentAuthInfo) {
        Intrinsics.checkNotNullParameter(silentAuthInfo, "<this>");
        return new VKIDUser(silentAuthInfo.getFirstName(), silentAuthInfo.getLastName(), silentAuthInfo.getPhone(), silentAuthInfo.getPhoto50(), silentAuthInfo.getPhoto100(), silentAuthInfo.getPhoto200(), null, 64, null);
    }
}
