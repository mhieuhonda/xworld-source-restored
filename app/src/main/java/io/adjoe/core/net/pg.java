package io.adjoe.core.net;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;

/* JADX INFO: loaded from: classes6.dex */
public final class pg extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f26473a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg(Map map) {
        super(1);
        this.f26473a = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MatchResult matchResult = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String str = (String) this.f26473a.get(matchResult.getGroupValues().get(1));
        return str != null ? str : matchResult.getValue();
    }
}
