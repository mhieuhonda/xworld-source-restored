package androidx.activity.contextaware;

import android.content.Context;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f545b;

    public c(CancellableContinuation<Object> cancellableContinuation, Function1<Context, Object> function1) {
        this.f544a = cancellableContinuation;
        this.f545b = function1;
    }

    @Override // androidx.activity.contextaware.d
    public void onContextAvailable(Context context) {
        Object objM4919constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        CancellableContinuation cancellableContinuation = this.f544a;
        Function1 function1 = this.f545b;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(function1.invoke(context));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(l.createFailure(th2));
        }
        cancellableContinuation.resumeWith(objM4919constructorimpl);
    }
}
