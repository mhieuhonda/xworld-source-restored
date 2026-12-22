package an;

import android.app.Activity;
import android.content.DialogInterface;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.CancellationSignal;
import android.util.Log;
import android.widget.Toast;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f469i;

    public static final class a extends BiometricPrompt$AuthenticationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function2 f471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ t f472c;

        public a(Function1 function1, Function2 function2, t tVar) {
            this.f470a = function1;
            this.f471b = function2;
            this.f472c = tVar;
        }

        public void onAuthenticationError(int i10, CharSequence charSequence) {
            Log.e("authenticate", "errorCode: " + i10);
            this.f471b.invoke(Integer.valueOf(i10), String.valueOf(charSequence));
        }

        public void onAuthenticationFailed() {
            Log.e("authenticate", "failedCode: 16");
            Toast.makeText(this.f472c.getActivity(), this.f472c.getActivity().getResources().getString(R$string.finger_tip_failed), 0).show();
        }

        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            Log.e("authenticate", "helpCode: " + i10);
            Toast.makeText(this.f472c.getActivity(), '_' + i10 + ": " + ((Object) charSequence), 0).show();
        }

        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
            Cipher cipher;
            if (authenticationResult != null) {
                try {
                    BiometricPrompt.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
                    if (cryptoObject != null && (cipher = cryptoObject.getCipher()) != null) {
                        this.f470a.invoke(cipher);
                        return;
                    }
                } catch (Throwable th2) {
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    Log.e("authenticate", message);
                    this.f471b.invoke(15, "Q2:" + Log.getStackTraceString(th2));
                    return;
                }
            }
            throw new RuntimeException("cipher is null!");
        }
    }

    public t(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f461a = new d(activity);
        this.f462b = activity;
        this.f463c = true;
        this.f464d = "XWORLD_BIOMETRIC_KEY";
    }

    public static final void c(Function2 function2, t tVar) {
        String string = tVar.f462b.getResources().getString(R$string.finger_tip_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        function2.invoke(10, string);
    }

    public static final void d(Function2 function2, t tVar, DialogInterface dialogInterface, int i10) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        String string = tVar.f462b.getResources().getString(R$string.finger_tip_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        function2.invoke(10, string);
    }

    @Override // an.g0
    public void authenticate(@NotNull Function1<? super Cipher, Unit> onSuccess, @NotNull final Function2<? super Integer, ? super String, Unit> onError) {
        String str;
        Cipher cipherLoadCipher;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        CancellationSignal cancellationSignal = new CancellationSignal();
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: an.p
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                t.c(onError, this);
            }
        });
        f.a();
        BiometricPrompt.Builder builderA = n.a(this.f462b);
        String title = getTitle();
        if (title != null) {
            builderA.setTitle(title);
        }
        String subTitle = getSubTitle();
        if (subTitle != null) {
            builderA.setSubtitle(subTitle);
        }
        String hint = getHint();
        if (hint != null) {
            builderA.setDescription(hint);
        }
        String negative = getNegative();
        if (negative != null) {
            builderA.setNegativeButton(negative, this.f462b.getMainExecutor(), new DialogInterface.OnClickListener() { // from class: an.q
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    t.d(onError, this, dialogInterface, i10);
                }
            });
        }
        BiometricPrompt biometricPromptBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(biometricPromptBuild, "with(...)");
        try {
            cipherLoadCipher = loadCipher(getEncrypt(), getKeyAlias(), getIvBytes());
            str = "";
        } catch (Throwable th2) {
            str = "Q1:" + Log.getStackTraceString(th2);
            cipherLoadCipher = null;
        }
        if (cipherLoadCipher == null) {
            onError.invoke(15, str);
        } else {
            biometricPromptBuild.authenticate(o.a(cipherLoadCipher), cancellationSignal, this.f462b.getMainExecutor(), m.a(new a(onSuccess, onError, this)));
        }
    }

    @Override // an.g0
    public int checkBiometric() {
        return this.f461a.checkBiometric();
    }

    @NotNull
    public final Activity getActivity() {
        return this.f462b;
    }

    @Override // an.g0
    public boolean getEncrypt() {
        return this.f463c;
    }

    @Override // an.g0
    public String getHint() {
        return this.f468h;
    }

    @Override // an.g0
    public byte[] getIvBytes() {
        return this.f465e;
    }

    @Override // an.g0
    @NotNull
    public String getKeyAlias() {
        return this.f464d;
    }

    @Override // an.g0
    public String getNegative() {
        return this.f469i;
    }

    @Override // an.g0
    public String getSubTitle() {
        return this.f467g;
    }

    @Override // an.g0
    public String getTitle() {
        return this.f466f;
    }

    @Override // an.g0
    @NotNull
    public Cipher loadCipher(boolean z10, @NotNull String keyAlias, byte[] bArr) {
        Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
        return this.f461a.loadCipher(z10, keyAlias, bArr);
    }

    @Override // an.g0
    public void setEncrypt(boolean z10) {
        this.f463c = z10;
    }

    @Override // an.g0
    public void setHint(String str) {
        this.f468h = str;
    }

    @Override // an.g0
    public void setIvBytes(byte[] bArr) {
        this.f465e = bArr;
    }

    @Override // an.g0
    public void setKeyAlias(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f464d = str;
    }

    @Override // an.g0
    public void setNegative(String str) {
        this.f469i = str;
    }

    @Override // an.g0
    public void setSubTitle(String str) {
        this.f467g = str;
    }

    @Override // an.g0
    public void setTitle(String str) {
        this.f466f = str;
    }

    @Override // an.g0
    public boolean shouldNexTimeLoad(int i10) {
        return this.f461a.shouldNexTimeLoad(i10);
    }

    @Override // an.g0
    @NotNull
    public String supportBiometric() {
        return this.f461a.supportBiometric();
    }

    @Override // an.g0
    public boolean supportBiometric1() {
        return this.f461a.supportBiometric1();
    }
}
