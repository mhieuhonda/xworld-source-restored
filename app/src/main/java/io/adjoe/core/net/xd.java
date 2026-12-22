package io.adjoe.core.net;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class xd extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f26730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26732c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(fe feVar, int i10, String str) {
        super(0);
        this.f26730a = feVar;
        this.f26731b = i10;
        this.f26732c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((sd) this.f26730a.f26098a.getValue()).getWritableDatabase().delete("RewardLevel", "package_name = ? AND level > " + this.f26731b, new String[]{this.f26732c});
        return Unit.INSTANCE;
    }
}
