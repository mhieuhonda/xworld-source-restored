package io.adjoe.executor;

import io.adjoe.executor.JoExecutor;
import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pro.xworld.app.notify.NoticMsg;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB?\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0011\u001a\u00020\t2\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\t0\u000ej\u0002`\u000fH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\t0\u000ej\u0002`\u000fH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lio/adjoe/executor/JoExecutor;", "Lio/adjoe/executor/r;", "Lio/adjoe/executor/JoExecutor$Type;", "type", "", "size", "Lkotlin/Function3;", "", "", "", "Lio/adjoe/executor/ExecutionErrorListener;", "onError", "<init>", "(Lio/adjoe/executor/JoExecutor$Type;ILub/n;)V", "Lkotlin/Function0;", "Lio/adjoe/utils/Task;", NoticMsg.NOTIC_DIRECTION_TASK, "invoke", "(Lkotlin/jvm/functions/Function0;)V", "Lio/adjoe/utils/Time;", "delay", "(Lio/adjoe/utils/Time;Lkotlin/jvm/functions/Function0;)V", "b", "Lio/adjoe/executor/JoExecutor$Type;", "getType", "()Lio/adjoe/executor/JoExecutor$Type;", "Companion", "Type", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class JoExecutor extends AbstractC1102r {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Type type;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001JA\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/executor/JoExecutor$Companion;", "", "", "size", "", "label", "Lkotlin/Function3;", "Lio/adjoe/executor/JoExecutor$Type;", "", "", "Lio/adjoe/executor/ExecutionErrorListener;", "onError", "Lio/adjoe/executor/JoExecutor;", "create", "(ILjava/lang/String;Lub/n;)Lio/adjoe/executor/JoExecutor;", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final JoExecutor create(int size, String label, ub.n onError) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onError, "onError");
            JoExecutor joExecutor = new JoExecutor(new k(label), size, onError);
            joExecutor.setThreadFactory(s.a(label));
            return joExecutor;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/executor/JoExecutor$Type;", "", "<init>", "()V", "io/adjoe/executor/j", "io/adjoe/executor/k", "io/adjoe/executor/l", "io/adjoe/executor/m", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class Type {
        public /* synthetic */ Type(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Type() {
        }
    }

    public /* synthetic */ JoExecutor(Type type, int i10, ub.n nVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i11 & 2) != 0 ? 1 : i10, nVar);
    }

    public static final void b(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final Type getType() {
        return this.type;
    }

    public final void invoke(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new Runnable() { // from class: eb.b
            @Override // java.lang.Runnable
            public final void run() {
                JoExecutor.b(task);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoExecutor(Type type, int i10, ub.n onError) {
        super(i10, new i(onError, type));
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.type = type;
    }

    public final void invoke(Time delay, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(delay, "delay");
        Intrinsics.checkNotNullParameter(task, "task");
        schedule(delay, task);
    }
}
