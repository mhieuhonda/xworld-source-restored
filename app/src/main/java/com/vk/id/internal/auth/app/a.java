package com.vk.id.internal.auth.app;

import android.content.Context;
import android.content.Intent;
import com.vk.id.internal.auth.AuthActivity;
import com.vk.id.internal.auth.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements i {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23677b;

    public a(@NotNull Context context, @NotNull String appPackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.f23676a = context;
        this.f23677b = appPackage;
    }

    @Override // com.vk.id.internal.auth.i
    public void auth(@NotNull com.vk.id.internal.auth.d authOptions) {
        Intrinsics.checkNotNullParameter(authOptions, "authOptions");
        AuthActivity.INSTANCE.startForAuth$vkid_release(this.f23676a, new Intent("android.intent.action.VIEW", com.vk.id.internal.auth.e.toAuthUriCodeFlow(authOptions, this.f23677b)));
    }
}
