package io.adjoe.foundation;

import io.adjoe.monitoring.model.MetricRecord;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f27062a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(w1 w1Var) {
        super(1);
        this.f27062a = w1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MetricRecord metric = (MetricRecord) obj;
        Intrinsics.checkNotNullParameter(metric, "metric");
        w1 w1Var = this.f27062a;
        q1 q1Var = q1.f27069a;
        M0 m02 = w1Var.f27115b;
        Intrinsics.checkNotNullParameter(metric, "metric");
        List mutableList = kotlin.collections.p0.toMutableList((Collection) m02.f26937b);
        mutableList.add(metric);
        m02.f26936a.setObjectList("sdk-metrics-cache", mutableList, MetricRecord.class);
        m02.f26937b = mutableList;
        if (w1Var.f27115b.f26937b.size() >= 100) {
            w1.a(w1Var, q1Var, 2);
        }
        return Unit.INSTANCE;
    }
}
