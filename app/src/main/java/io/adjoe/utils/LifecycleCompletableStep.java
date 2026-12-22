package io.adjoe.utils;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0004`\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/adjoe/utils/LifecycleCompletableStep;", "", "<init>", "()V", "Lio/adjoe/utils/TaskCompletionResult;", "result", "", TJAdUnitConstants.String.VIDEO_COMPLETE, "(Lio/adjoe/utils/TaskCompletionResult;)V", "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "wait", "(Lkotlin/jvm/functions/Function1;)V", "", "clearListeners", "reset", "(Z)V", "isCompleted", "()Z", "getResult", "()Lio/adjoe/utils/TaskCompletionResult;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleStep.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleStep.kt\nio/adjoe/utils/LifecycleCompletableStep\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1855#2,2:189\n*S KotlinDebug\n*F\n+ 1 LifecycleStep.kt\nio/adjoe/utils/LifecycleCompletableStep\n*L\n83#1:189,2\n*E\n"})
public final class LifecycleCompletableStep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28011a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TaskCompletionResult f28012b;

    public static /* synthetic */ void reset$default(LifecycleCompletableStep lifecycleCompletableStep, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        lifecycleCompletableStep.reset(z10);
    }

    public final void complete(@NotNull TaskCompletionResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (isCompleted()) {
            return;
        }
        this.f28012b = result;
        Iterator it = this.f28011a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(result);
        }
        this.f28011a.clear();
    }

    /* JADX INFO: renamed from: getResult, reason: from getter */
    public final TaskCompletionResult getF28012b() {
        return this.f28012b;
    }

    public final boolean isCompleted() {
        return this.f28012b != null;
    }

    public final void reset(boolean clearListeners) {
        this.f28012b = null;
        if (clearListeners) {
            this.f28011a.clear();
        }
    }

    public final void wait(@NotNull Function1<? super TaskCompletionResult, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TaskCompletionResult taskCompletionResult = this.f28012b;
        if (taskCompletionResult != null) {
            listener.invoke(taskCompletionResult);
        } else {
            this.f28011a.add(listener);
        }
    }
}
