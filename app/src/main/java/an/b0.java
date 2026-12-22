package an;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f431a;

    public b0(Function2<? super Integer, ? super String, Unit> function2) {
        this.f431a = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(int i10, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.f431a.invoke(Integer.valueOf(i10), msg);
    }
}
