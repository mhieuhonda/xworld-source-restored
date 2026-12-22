package io.adjoe.executor;

import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f26888a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Function0 function0) {
        super(0);
        this.f26888a = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            this.f26888a.invoke();
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (CancellationException unused3) {
        }
        return Unit.INSTANCE;
    }
}
