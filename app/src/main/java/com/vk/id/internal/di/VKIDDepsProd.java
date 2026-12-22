package com.vk.id.internal.di;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.vk.id.AuthResultHandler;
import com.vk.id.internal.api.VKIDApiService;
import com.vk.id.internal.auth.AuthActivity;
import com.vk.id.internal.auth.AuthProvidersChooserDefault;
import com.vk.id.internal.auth.app.SilentAuthServicesProvider;
import com.vk.id.internal.auth.app.TrustedProvidersCache;
import com.vk.id.internal.auth.h;
import com.vk.id.internal.ipc.VkSilentAuthInfoProvider;
import com.vk.id.internal.ipc.e;
import com.vk.id.internal.user.UserDataFetcher;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class VKIDDepsProd implements a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f23724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f23725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f23726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f23727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f23728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f23729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f23730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f23731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f23732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.vk.id.internal.auth.b f23733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f23734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f23735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f23736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f23737o;

    public VKIDDepsProd(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f23723a = appContext;
        this.f23724b = j.lazy(new Function0<h>() { // from class: com.vk.id.internal.di.VKIDDepsProd$serviceCredentials$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final h invoke() throws PackageManager.NameNotFoundException {
                ActivityInfo activityInfo;
                ComponentName componentName = new ComponentName(this.this$0.f23723a, (Class<?>) AuthActivity.class);
                if (Build.VERSION.SDK_INT >= 33) {
                    activityInfo = this.this$0.f23723a.getPackageManager().getActivityInfo(componentName, PackageManager.ComponentInfoFlags.of(129));
                    Intrinsics.checkNotNull(activityInfo);
                } else {
                    activityInfo = this.this$0.f23723a.getPackageManager().getActivityInfo(componentName, 129);
                    Intrinsics.checkNotNull(activityInfo);
                }
                Bundle metaData = activityInfo.metaData;
                Intrinsics.checkNotNullExpressionValue(metaData, "metaData");
                String strValueOf = String.valueOf(d.a(metaData, "VKIDClientID"));
                Bundle metaData2 = activityInfo.metaData;
                Intrinsics.checkNotNullExpressionValue(metaData2, "metaData");
                String strB = d.b(metaData2, "VKIDClientSecret");
                Bundle metaData3 = activityInfo.metaData;
                Intrinsics.checkNotNullExpressionValue(metaData3, "metaData");
                String strB2 = d.b(metaData3, "VKIDRedirectScheme");
                Bundle metaData4 = activityInfo.metaData;
                Intrinsics.checkNotNullExpressionValue(metaData4, "metaData");
                return new h(strValueOf, strB, strB2 + "://" + d.b(metaData4, "VKIDRedirectHost"));
            }
        });
        this.f23725c = j.lazy(new Function0<SilentAuthServicesProvider>() { // from class: com.vk.id.internal.di.VKIDDepsProd$silentAuthServicesProvider$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SilentAuthServicesProvider invoke() {
                return new SilentAuthServicesProvider(this.this$0.f23723a, (TrustedProvidersCache) this.this$0.f23728f.getValue());
            }
        });
        this.f23726d = j.lazy(new Function0<com.vk.id.internal.api.d>() { // from class: com.vk.id.internal.di.VKIDDepsProd$api$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final com.vk.id.internal.api.d invoke() {
                return new com.vk.id.internal.api.d(new com.vk.id.internal.api.a(this.this$0.f23723a).provide());
            }
        });
        this.f23727e = j.lazy(new Function0<VKIDApiService>() { // from class: com.vk.id.internal.di.VKIDDepsProd$apiService$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final VKIDApiService invoke() {
                return new VKIDApiService((com.vk.id.internal.api.b) this.this$0.getApi().getValue());
            }
        });
        this.f23728f = j.lazy(new Function0<TrustedProvidersCache>() { // from class: com.vk.id.internal.di.VKIDDepsProd$trustedProvidersCache$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TrustedProvidersCache invoke() {
                h hVar = (h) this.this$0.f23724b.getValue();
                return new TrustedProvidersCache(this.this$0.f23727e, hVar.getClientID(), hVar.getClientSecret(), this.this$0.getDispatchers());
            }
        });
        this.f23729g = j.lazy(new Function0<VkSilentAuthInfoProvider>() { // from class: com.vk.id.internal.di.VKIDDepsProd$vkSilentAuthInfoProvider$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final VkSilentAuthInfoProvider invoke() {
                return new VkSilentAuthInfoProvider(this.this$0.f23723a, (SilentAuthServicesProvider) this.this$0.f23725c.getValue(), (pa.b) this.this$0.f23736n.getValue(), 0L, 8, null);
            }
        });
        this.f23730h = j.lazy(new Function0<UserDataFetcher>() { // from class: com.vk.id.internal.di.VKIDDepsProd$userDataFetcher$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final UserDataFetcher invoke() {
                return new UserDataFetcher(this.this$0.getDispatchers(), (h) this.this$0.f23724b.getValue(), (e) this.this$0.getVkSilentAuthInfoProvider().getValue());
            }
        });
        this.f23731i = j.lazy(new Function0<AuthProvidersChooserDefault>() { // from class: com.vk.id.internal.di.VKIDDepsProd$authProvidersChooser$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AuthProvidersChooserDefault invoke() {
                return new AuthProvidersChooserDefault(this.this$0.f23723a, new SilentAuthServicesProvider(this.this$0.f23723a, (TrustedProvidersCache) this.this$0.f23728f.getValue()));
            }
        });
        this.f23732j = j.lazy(new Function0<com.vk.id.a>() { // from class: com.vk.id.internal.di.VKIDDepsProd$authOptionsCreator$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final com.vk.id.a invoke() {
                return new com.vk.id.a(this.this$0.f23723a, this.this$0.f23737o, this.this$0.f23735m, this.this$0.f23724b, this.this$0.f23736n);
            }
        });
        this.f23733k = new com.vk.id.internal.auth.b();
        this.f23734l = j.lazy(new Function0<AuthResultHandler>() { // from class: com.vk.id.internal.di.VKIDDepsProd$authResultHandler$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AuthResultHandler invoke() {
                return new AuthResultHandler(this.this$0.f23723a, this.this$0.getDispatchers(), this.this$0.getAuthCallbacksHolder(), (pa.b) this.this$0.f23736n.getValue(), (ua.a) this.this$0.f23735m.getValue(), (h) this.this$0.f23724b.getValue(), (VKIDApiService) this.this$0.f23727e.getValue());
            }
        });
        this.f23735m = j.lazy(new Function0<ua.a>() { // from class: com.vk.id.internal.di.VKIDDepsProd$prefsStore$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ua.a invoke() {
                return new ua.a(this.this$0.f23723a);
            }
        });
        this.f23736n = j.lazy(new Function0<pa.b>() { // from class: com.vk.id.internal.di.VKIDDepsProd$deviceIdProvider$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final pa.b invoke() {
                return new pa.b(new pa.a(this.this$0.f23723a));
            }
        });
        this.f23737o = j.lazy(new Function0<qa.a>() { // from class: com.vk.id.internal.di.VKIDDepsProd$pkceGenerator$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final qa.a invoke() {
                return new qa.a();
            }
        });
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public i getApi() {
        return this.f23726d;
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public com.vk.id.internal.auth.b getAuthCallbacksHolder() {
        return this.f23733k;
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public com.vk.id.a getAuthOptionsCreator() {
        return (com.vk.id.a) this.f23732j.getValue();
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public i getAuthProvidersChooser() {
        return this.f23731i;
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public i getAuthResultHandler() {
        return this.f23734l;
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public sa.a getDispatchers() {
        return new sa.b();
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public i getUserDataFetcher() {
        return this.f23730h;
    }

    @Override // com.vk.id.internal.di.a
    @NotNull
    public i getVkSilentAuthInfoProvider() {
        return this.f23729g;
    }
}
