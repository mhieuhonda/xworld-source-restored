package pa;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pa.b;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements b.InterfaceC0524b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0523a f37492b = new C0523a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: pa.a$a, reason: collision with other inner class name */
    public static final class C0523a {
        public /* synthetic */ C0523a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0523a() {
        }
    }

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f37493a = context;
    }

    public final String a(long j10) {
        return "__vk__device_token__" + j10;
    }

    public final SharedPreferences b(Context context) {
        SharedPreferences defaultSharedPreferences = d.getDefaultSharedPreferences(context);
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        return defaultSharedPreferences;
    }

    @Override // pa.b.InterfaceC0524b
    public void clearDeviceToken(long j10) {
        b(this.f37493a).edit().remove(a(j10)).apply();
    }

    @Override // pa.b.InterfaceC0524b
    @NotNull
    public String getDeviceId() {
        String string = b(this.f37493a).getString("__vk_device_id__", "");
        return string == null ? "" : string;
    }

    @Override // pa.b.InterfaceC0524b
    @NotNull
    public String getDeviceToken(long j10) {
        String string = b(this.f37493a).getString(a(j10), "");
        return string == null ? "" : string;
    }

    @Override // pa.b.InterfaceC0524b
    @NotNull
    public String getSystemDeviceId() {
        String string = b(this.f37493a).getString("__vk_system_device_id__", "");
        return string == null ? "" : string;
    }

    @Override // pa.b.InterfaceC0524b
    public void setDeviceId(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        b(this.f37493a).edit().putString("__vk_device_id__", deviceId).apply();
    }

    @Override // pa.b.InterfaceC0524b
    public void setDeviceToken(long j10, @NotNull String deviceToken) {
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        b(this.f37493a).edit().putString(a(j10), deviceToken).apply();
    }

    @Override // pa.b.InterfaceC0524b
    public void setSystemDeviceId(@NotNull String systemDeviceId) {
        Intrinsics.checkNotNullParameter(systemDeviceId, "systemDeviceId");
        b(this.f37493a).edit().putString("__vk_system_device_id__", systemDeviceId).apply();
    }
}
