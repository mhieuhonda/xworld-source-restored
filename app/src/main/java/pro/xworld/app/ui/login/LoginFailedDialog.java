package pro.xworld.app.ui.login;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lpro/xworld/app/ui/login/LoginFailedDialog;", "Landroid/app/AlertDialog;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", TJAdUnitConstants.String.BEACON_SHOW_PATH, "()V", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "Companion", "a", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoginFailedDialog extends AlertDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Activity activity;

    /* JADX INFO: renamed from: pro.xworld.app.ui.login.LoginFailedDialog$a, reason: from kotlin metadata */
    public static final class Companion {

        /* JADX INFO: renamed from: pro.xworld.app.ui.login.LoginFailedDialog$a$a, reason: collision with other inner class name */
        public static final class DialogInterfaceOnClickListenerC0567a implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Function1 f38702a;

            public DialogInterfaceOnClickListenerC0567a(Function1<? super Boolean, Unit> function1) {
                this.f38702a = function1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Companion companion = LoginFailedDialog.INSTANCE;
                this.f38702a.invoke(Boolean.TRUE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LoginFailedDialog create(@NotNull Activity activity, @NotNull Function1<? super Boolean, Unit> retry) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(retry, "retry");
            LoginFailedDialog loginFailedDialog = new LoginFailedDialog(activity);
            loginFailedDialog.setMessage(activity.getResources().getString(R$string.login_retry));
            loginFailedDialog.setCancelable(true);
            loginFailedDialog.setButton(-1, activity.getResources().getString(R$string.retry), new DialogInterfaceOnClickListenerC0567a(retry));
            loginFailedDialog.create();
            return loginFailedDialog;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFailedDialog(@NotNull Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @NotNull
    public final Activity getActivity() {
        return this.activity;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
