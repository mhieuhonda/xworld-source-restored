package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.connect.bridge.ApplicationClickInfo;
import io.adjoe.utils.TimeKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class id extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jd f26210a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(jd jdVar) {
        super(1);
        this.f26210a = jdVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        r1 it = (r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        kotlin.i iVar = e7.f26033a;
        JoeLogger.Log logDebug = ((JoeLogger) iVar.getValue()).debug("New user click received");
        LogTag logTag = f7.f26066h;
        LogTag logTag2 = f7.f26067i;
        logDebug.withTag(logTag, logTag2).withData(kotlin.m.to("PackageName", it.f26520a)).log();
        jd jdVar = this.f26210a;
        if (jdVar.f26251b.f26220b) {
            Map mutableMap = kotlin.collections.c1.toMutableMap(jdVar.f26252c);
            mutableMap.put(it.f26520a, new ApplicationClickInfo(TimeKt.now()));
            jd jdVar2 = this.f26210a;
            Map map = kotlin.collections.c1.toMap(mutableMap);
            jdVar2.f26250a.setObjectMap("rcc", map, ApplicationClickInfo.class);
            jdVar2.f26252c = map;
            ((JoeLogger) iVar.getValue()).debug("User click registered").withTag(logTag, logTag2).withData(kotlin.m.to("PackageName", it.f26520a)).log();
        } else {
            ((JoeLogger) iVar.getValue()).debug("User not authenticated, rejecting click registration").withTag(logTag, logTag2).withData(kotlin.m.to("PackageName", it.f26520a)).log();
        }
        return Unit.INSTANCE;
    }
}
