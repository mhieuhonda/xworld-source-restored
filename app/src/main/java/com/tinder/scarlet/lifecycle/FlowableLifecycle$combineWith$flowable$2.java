package com.tinder.scarlet.lifecycle;

import fa.c;
import io.reactivex.schedulers.Timed;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class FlowableLifecycle$combineWith$flowable$2 extends FunctionReferenceImpl implements Function1<List<? extends Timed<c.a>>, c.a> {
    public static final FlowableLifecycle$combineWith$flowable$2 INSTANCE = new FlowableLifecycle$combineWith$flowable$2();

    public FlowableLifecycle$combineWith$flowable$2() {
        super(1, g.class, "combine", "combine(Ljava/util/List;)Lcom/tinder/scarlet/Lifecycle$State;", 1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final c.a invoke2(@NotNull List<Timed<c.a>> p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return g.combine(p02);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ c.a invoke(List<? extends Timed<c.a>> list) {
        return invoke2((List<Timed<c.a>>) list);
    }
}
