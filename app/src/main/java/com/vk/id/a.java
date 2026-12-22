package com.vk.id;

import android.content.Context;
import com.vk.id.auth.VKIDAuthParams;
import com.vk.id.internal.auth.e;
import com.vk.id.internal.auth.h;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.collections.p0;
import kotlin.collections.w0;
import kotlin.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f23633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f23634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f23635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f23636e;

    public a(@NotNull Context appContext, @NotNull i pkceGenerator, @NotNull i prefsStore, @NotNull i serviceCredentials, @NotNull i deviceIdProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pkceGenerator, "pkceGenerator");
        Intrinsics.checkNotNullParameter(prefsStore, "prefsStore");
        Intrinsics.checkNotNullParameter(serviceCredentials, "serviceCredentials");
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        this.f23632a = appContext;
        this.f23633b = pkceGenerator;
        this.f23634c = prefsStore;
        this.f23635d = serviceCredentials;
        this.f23636e = deviceIdProvider;
    }

    @NotNull
    public final com.vk.id.internal.auth.d create$vkid_release(@NotNull VKIDAuthParams authParams) {
        Intrinsics.checkNotNullParameter(authParams, "authParams");
        String strGenerateRandomCodeVerifier = ((qa.a) this.f23633b.getValue()).generateRandomCodeVerifier(new SecureRandom());
        String strDeriveCodeVerifierChallenge = ((qa.a) this.f23633b.getValue()).deriveCodeVerifierChallenge(strGenerateRandomCodeVerifier);
        ((ua.a) this.f23634c.getValue()).setCodeVerifier$vkid_release(strGenerateRandomCodeVerifier);
        List listPlus = p0.plus((Collection) p0.plus((Iterable) new kotlin.ranges.b('A', 'Z'), (Iterable) new kotlin.ranges.b('a', 'z')), (Iterable) new kotlin.ranges.b('0', '9'));
        IntRange intRange = new IntRange(1, 32);
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((w0) it).nextInt();
            Character ch2 = (Character) p0.random(listPlus, Random.INSTANCE);
            ch2.charValue();
            arrayList.add(ch2);
        }
        String strJoinToString$default = p0.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        ((ua.a) this.f23634c.getValue()).setState$vkid_release(strJoinToString$default);
        VKIDAuthParams.Locale locale = authParams.getLocale();
        if (locale == null) {
            locale = VKIDAuthParams.Locale.INSTANCE.systemLocale(this.f23632a);
        }
        VKIDAuthParams.Theme theme = authParams.getTheme();
        if (theme == null) {
            theme = VKIDAuthParams.Theme.INSTANCE.systemTheme(this.f23632a);
        }
        h hVar = (h) this.f23635d.getValue();
        return new com.vk.id.internal.auth.d(hVar.getClientID(), hVar.getClientSecret(), strDeriveCodeVerifierChallenge, "sha256", ((pa.b) this.f23636e.getValue()).getDeviceId(this.f23632a), hVar.getRedirectUri(), strJoinToString$default, locale != null ? e.toQueryParam(locale) : null, theme != null ? e.toQueryParam(theme) : null, !authParams.getUseOAuthProviderIfPossible(), authParams.getOAuth());
    }
}
