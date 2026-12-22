package an;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f428c;

    public a0(String str, x xVar, Function1<? super String, Unit> function1) {
        this.f426a = str;
        this.f427b = xVar;
        this.f428c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws BadPaddingException, IllegalBlockSizeException {
        invoke((Cipher) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Cipher cipher) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        byte[] bytes = this.f426a.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        String strEncode = i0.encode(i0.toHexString(bArrDoFinal));
        byte[] iv = cipher.getIV();
        Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        String strEncode2 = i0.encode(i0.toHexString(iv));
        pro.xworld.app.b.getInstance(this.f427b.getActivity()).setUserFingerData(strEncode);
        pro.xworld.app.b.getInstance(this.f427b.getActivity()).setUserCipherIvData(strEncode2);
        this.f428c.invoke(strEncode);
    }
}
