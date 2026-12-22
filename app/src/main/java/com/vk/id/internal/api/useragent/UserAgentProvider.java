package com.vk.id.internal.api.useragent;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import fe.d;
import java.util.Arrays;
import java.util.Locale;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import u4.b;

/* JADX INFO: loaded from: classes6.dex */
public final class UserAgentProvider {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f23657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f23658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f23659d;

    public UserAgentProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23656a = context;
        this.f23657b = j.lazy(new Function0<String>() { // from class: com.vk.id.internal.api.useragent.UserAgentProvider$userAgent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                UserAgentProvider userAgentProvider = this.this$0;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%s/%s-%s (Android %s; SDK %d; %s; %s %s; %s; %dx%d)", Arrays.copyOf(new Object[]{"VKID_1.3.2(" + userAgentProvider.e() + ")", this.this$0.b(), this.this$0.a(), Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT), Build.SUPPORTED_ABIS[0], Build.MANUFACTURER, Build.MODEL, System.getProperty("user.language"), Integer.valueOf(Math.max(this.this$0.c().x, this.this$0.c().y)), Integer.valueOf(Math.min(this.this$0.c().x, this.this$0.c().y))}, 11));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return userAgentProvider.f(str);
            }
        });
        this.f23658c = j.lazy(new Function0<PackageInfo>() { // from class: com.vk.id.internal.api.useragent.UserAgentProvider$packageInfo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final PackageInfo invoke() {
                try {
                    return this.this$0.f23656a.getPackageManager().getPackageInfo(this.this$0.f23656a.getPackageName(), 0);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        this.f23659d = j.lazy(new Function0<Point>() { // from class: com.vk.id.internal.api.useragent.UserAgentProvider$displaySize$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Point invoke() {
                Object systemService = this.this$0.f23656a.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Point point = new Point();
                ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
                return point;
            }
        });
    }

    public final String a() {
        PackageInfo packageInfoD = d();
        String string = packageInfoD != null ? Long.valueOf(b.getLongVersionCode(packageInfoD)).toString() : null;
        return string == null ? "" : string;
    }

    public final String b() {
        PackageInfo packageInfoD = d();
        String str = packageInfoD != null ? packageInfoD.versionName : null;
        return str == null ? "" : str;
    }

    public final Point c() {
        return (Point) this.f23659d.getValue();
    }

    public final PackageInfo d() {
        return (PackageInfo) this.f23658c.getValue();
    }

    public final String e() {
        return this.f23656a.getPackageName();
    }

    public final String f(String str) {
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (32 > iCodePointAt || iCodePointAt >= 127) {
                d dVar = new d();
                dVar.writeUtf8(str, 0, iCharCount);
                while (iCharCount < str.length()) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    dVar.writeUtf8CodePoint((32 > iCodePointAt2 || iCodePointAt2 >= 127) ? 63 : iCodePointAt2);
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return dVar.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    @NotNull
    public final String getUserAgent$vkid_release() {
        return (String) this.f23657b.getValue();
    }
}
