package j5;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.credentials.R$drawable;
import androidx.credentials.b;
import androidx.credentials.f;
import androidx.credentials.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final C0401a Companion = new C0401a(null);

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    public static final class C0401a {
        public /* synthetic */ C0401a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bundle getFinalCreateCredentialData(@NotNull androidx.credentials.b request, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle credentialData = request.getCredentialData();
            Bundle bundle = request.getDisplayInfo().toBundle();
            bundle.putParcelable(b.C0188b.BUNDLE_KEY_CREDENTIAL_TYPE_ICON, Icon.createWithResource(context, request instanceof f ? R$drawable.ic_password : request instanceof h ? R$drawable.ic_passkey : R$drawable.ic_other_sign_in));
            credentialData.putBundle(b.C0188b.BUNDLE_KEY_REQUEST_DISPLAY_INFO, bundle);
            return credentialData;
        }

        public C0401a() {
        }
    }

    @NotNull
    public static final Bundle getFinalCreateCredentialData(@NotNull androidx.credentials.b bVar, @NotNull Context context) {
        return Companion.getFinalCreateCredentialData(bVar, context);
    }
}
