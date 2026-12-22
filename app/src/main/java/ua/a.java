package ua;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.d;
import com.facebook.internal.ServerProtocol;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46710a;

    @NotNull
    public static final C0688a Companion = new C0688a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: ua.a$a, reason: collision with other inner class name */
    public static final class C0688a {
        public /* synthetic */ C0688a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0688a() {
        }
    }

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f46710a = context;
    }

    public final SharedPreferences a() {
        return d.getDefaultSharedPreferences(this.f46710a);
    }

    @NotNull
    public final String getCodeVerifier$vkid_release() {
        String string = a().getString("pkce_code_verifier", "");
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @NotNull
    public final String getState$vkid_release() {
        String string = a().getString(ServerProtocol.DIALOG_PARAM_STATE, "");
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void setCodeVerifier$vkid_release(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        a().edit().putString("pkce_code_verifier", value).apply();
    }

    public final void setState$vkid_release(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        a().edit().putString(ServerProtocol.DIALOG_PARAM_STATE, value).apply();
    }
}
