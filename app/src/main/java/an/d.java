package an;

import android.app.Activity;
import android.app.KeyguardManager;
import android.os.Handler;
import android.util.Log;
import androidx.core.os.e;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import x4.a;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.i f442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e0 f443j;

    public static final class a extends a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2 f446c;

        public a(Function1 function1, d dVar, Function2 function2) {
            this.f444a = function1;
            this.f445b = dVar;
            this.f446c = function2;
        }

        @Override // x4.a.c
        public void onAuthenticationError(int i10, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            e0 e0Var = this.f445b.f443j;
            if (e0Var != null) {
                e0Var.setHint(errString.toString());
            }
            Log.e("authenticate", "errorCode: " + i10);
            this.f446c.invoke(Integer.valueOf(i10), errString.toString());
            e0 e0Var2 = this.f445b.f443j;
            if (e0Var2 != null) {
                e0Var2.dismiss();
            }
        }

        @Override // x4.a.c
        public void onAuthenticationFailed() {
            String string = this.f445b.getActivity().getResources().getString(R$string.finger_tip_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            e0 e0Var = this.f445b.f443j;
            if (e0Var != null) {
                e0Var.setHint(string);
            }
            Log.e("authenticate", "failedCode: 16");
        }

        @Override // x4.a.c
        public void onAuthenticationHelp(int i10, CharSequence helpString) {
            Intrinsics.checkNotNullParameter(helpString, "helpString");
            e0 e0Var = this.f445b.f443j;
            if (e0Var != null) {
                e0Var.setHint('_' + i10 + ": " + ((Object) helpString));
            }
            Log.e("authenticate", "helpCode: " + i10);
        }

        @Override // x4.a.c
        public void onAuthenticationSucceeded(a.d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            try {
                Cipher cipher = result.getCryptoObject().getCipher();
                if (cipher == null) {
                    throw new RuntimeException("cipher is null!");
                }
                this.f444a.invoke(cipher);
                e0 e0Var = this.f445b.f443j;
                if (e0Var != null) {
                    e0Var.dismiss();
                }
            } catch (Throwable th2) {
                try {
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    Log.e("authenticate", message);
                    String str = "M2:" + Log.getStackTraceString(th2);
                    e0 e0Var2 = this.f445b.f443j;
                    if (e0Var2 != null) {
                        e0Var2.setHint(str);
                    }
                    this.f446c.invoke(15, str);
                    e0 e0Var3 = this.f445b.f443j;
                    if (e0Var3 != null) {
                        e0Var3.dismiss();
                    }
                } catch (Throwable th3) {
                    e0 e0Var4 = this.f445b.f443j;
                    if (e0Var4 != null) {
                        e0Var4.dismiss();
                    }
                    throw th3;
                }
            }
        }
    }

    public d(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f434a = activity;
        this.f435b = true;
        this.f436c = "XWORLD_BIOMETRIC_KEY";
        this.f442i = kotlin.j.lazy(new Function0() { // from class: an.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d.f(this.f425a);
            }
        });
    }

    public static final void d(d dVar, Function2 function2) {
        String string = dVar.f434a.getResources().getString(R$string.finger_tip_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        e0 e0Var = dVar.f443j;
        if (e0Var != null) {
            e0Var.setHint(string);
        }
        function2.invoke(10, string);
    }

    public static final Unit e(androidx.core.os.e eVar) {
        eVar.cancel();
        return Unit.INSTANCE;
    }

    public static final x4.a f(d dVar) {
        x4.a aVarFrom = x4.a.from(dVar.f434a);
        Intrinsics.checkNotNullExpressionValue(aVarFrom, "from(...)");
        return aVarFrom;
    }

    @Override // an.g0
    public void authenticate(@NotNull Function1<? super Cipher, Unit> onSuccess, @NotNull final Function2<? super Integer, ? super String, Unit> onError) {
        String str;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final androidx.core.os.e eVar = new androidx.core.os.e();
        eVar.setOnCancelListener(new e.a() { // from class: an.b
            @Override // androidx.core.os.e.a
            public final void onCancel() {
                d.d(this.f429a, onError);
            }
        });
        e0 e0Var = this.f443j;
        if (e0Var != null) {
            e0Var.dismiss();
        }
        Cipher cipherLoadCipher = null;
        this.f443j = null;
        e0 e0VarCreate = x.Companion.create(this.f434a);
        this.f443j = e0VarCreate;
        if (e0VarCreate != null) {
            e0VarCreate.setData(4, onError, new Function0() { // from class: an.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d.e(eVar);
                }
            });
        }
        e0 e0Var2 = this.f443j;
        if (e0Var2 != null) {
            e0Var2.show();
        }
        try {
            cipherLoadCipher = loadCipher(getEncrypt(), getKeyAlias(), getIvBytes());
            str = "";
        } catch (Throwable th2) {
            str = "M1:" + Log.getStackTraceString(th2);
        }
        if (cipherLoadCipher != null) {
            g().authenticate(new a.e(cipherLoadCipher), 0, eVar, new a(onSuccess, this, onError), (Handler) null);
            return;
        }
        e0 e0Var3 = this.f443j;
        if (e0Var3 != null) {
            e0Var3.setHint(str);
        }
        onError.invoke(15, str);
        e0 e0Var4 = this.f443j;
        if (e0Var4 != null) {
            e0Var4.dismiss();
        }
    }

    @Override // an.g0
    public int checkBiometric() {
        KeyguardManager keyguardManager = (KeyguardManager) this.f434a.getSystemService(KeyguardManager.class);
        if (!g().isHardwareDetected()) {
            return 1;
        }
        if (keyguardManager.isKeyguardSecure()) {
            return !g().hasEnrolledFingerprints() ? 11 : 0;
        }
        return 14;
    }

    public final x4.a g() {
        return (x4.a) this.f442i.getValue();
    }

    @NotNull
    public final Activity getActivity() {
        return this.f434a;
    }

    @Override // an.g0
    public boolean getEncrypt() {
        return this.f435b;
    }

    @Override // an.g0
    public String getHint() {
        return this.f440g;
    }

    @Override // an.g0
    public byte[] getIvBytes() {
        return this.f437d;
    }

    @Override // an.g0
    @NotNull
    public String getKeyAlias() {
        return this.f436c;
    }

    @Override // an.g0
    public String getNegative() {
        return this.f441h;
    }

    @Override // an.g0
    public String getSubTitle() {
        return this.f439f;
    }

    @Override // an.g0
    public String getTitle() {
        return this.f438e;
    }

    @Override // an.g0
    @NotNull
    public /* bridge */ Cipher loadCipher(boolean z10, @NotNull String str, byte[] bArr) {
        return f0.a(this, z10, str, bArr);
    }

    @Override // an.g0
    public void setEncrypt(boolean z10) {
        this.f435b = z10;
    }

    @Override // an.g0
    public void setHint(String str) {
        this.f440g = str;
    }

    @Override // an.g0
    public void setIvBytes(byte[] bArr) {
        this.f437d = bArr;
    }

    @Override // an.g0
    public void setKeyAlias(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f436c = str;
    }

    @Override // an.g0
    public void setNegative(String str) {
        this.f441h = str;
    }

    @Override // an.g0
    public void setSubTitle(String str) {
        this.f439f = str;
    }

    @Override // an.g0
    public void setTitle(String str) {
        this.f438e = str;
    }

    @Override // an.g0
    public /* bridge */ boolean shouldNexTimeLoad(int i10) {
        return f0.b(this, i10);
    }

    @Override // an.g0
    @NotNull
    public /* bridge */ String supportBiometric() {
        return f0.c(this);
    }

    @Override // an.g0
    public /* bridge */ boolean supportBiometric1() {
        return f0.d(this);
    }
}
