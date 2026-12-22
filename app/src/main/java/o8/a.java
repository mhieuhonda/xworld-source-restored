package o8;

import com.reown.android.push.PushInterface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ void a(PushInterface pushInterface, String str, boolean z10, Function0 function0, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        pushInterface.register(str, z10, function0, function1);
    }
}
