package an;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f475b;

    public y(String str, Function1<? super String, Unit> function1) {
        this.f474a = str;
        this.f475b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws BadPaddingException, IllegalBlockSizeException {
        invoke((Cipher) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Cipher cipher) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        byte[] bArrDoFinal = cipher.doFinal(i0.toHexByteArray(this.f474a));
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        this.f475b.invoke(kotlin.text.z.decodeToString(bArrDoFinal));
    }
}
