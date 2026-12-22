package io.adjoe.foundation;

import io.adjoe.monitoring.model.MetricRecord;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f27106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f27107b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(w1 w1Var, Function0 function0) {
        super(0);
        this.f27106a = w1Var;
        this.f27107b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        M0 m02 = this.f27106a.f27115b;
        List listEmptyList = kotlin.collections.f0.emptyList();
        m02.f26936a.setObjectList("sdk-metrics-cache", listEmptyList, MetricRecord.class);
        m02.f26937b = listEmptyList;
        this.f27107b.invoke();
        return Unit.INSTANCE;
    }
}
