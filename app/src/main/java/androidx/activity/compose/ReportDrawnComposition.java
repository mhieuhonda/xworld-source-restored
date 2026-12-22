package androidx.activity.compose;

import androidx.activity.e0;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ReportDrawnComposition implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SnapshotStateObserver f532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f533d;

    public ReportDrawnComposition(@NotNull e0 e0Var, @NotNull Function0<Boolean> function0) {
        this.f530a = e0Var;
        this.f531b = function0;
        SnapshotStateObserver snapshotStateObserver = new SnapshotStateObserver(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.activity.compose.ReportDrawnComposition$snapshotStateObserver$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function02) {
                invoke2((Function0<Unit>) function02);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Function0<Unit> function02) {
                function02.invoke();
            }
        });
        snapshotStateObserver.start();
        this.f532c = snapshotStateObserver;
        this.f533d = new ReportDrawnComposition$checkReporter$1(this);
        e0Var.addOnReportDrawnListener(this);
        if (e0Var.isFullyDrawnReported()) {
            return;
        }
        e0Var.addReporter();
        a(function0);
    }

    public final void a(final Function0 function0) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.f532c.observeReads(function0, this.f533d, new Function0<Unit>() { // from class: androidx.activity.compose.ReportDrawnComposition$observeReporter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                booleanRef.element = function0.invoke().booleanValue();
            }
        });
        if (booleanRef.element) {
            removeReporter();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m177invoke();
        return Unit.INSTANCE;
    }

    public final void removeReporter() {
        this.f532c.clear(this.f531b);
        if (!this.f530a.isFullyDrawnReported()) {
            this.f530a.removeReporter();
        }
        m177invoke();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public void m177invoke() {
        this.f532c.clear();
        this.f532c.stop();
    }
}
