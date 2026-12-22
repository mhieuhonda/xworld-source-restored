package io.adjoe.sdk.internal;

import android.content.Context;
import android.os.Bundle;
import io.adjoe.core.net.df;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.g0;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.r6;
import io.adjoe.core.net.t6;
import io.adjoe.core.net.w6;
import io.adjoe.core.net.z3;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/sdk/internal/StartupInitializer;", "Lh6/b;", "", "<init>", "()V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStartupInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartupInitializer.kt\nio/adjoe/sdk/internal/StartupInitializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class StartupInitializer implements h6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f27776a = f7.f26074p;

    @Override // h6.b
    public final Object create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((JoeLogger) e7.f26033a.getValue()).debug("StartupInitializer called").withTag(f27776a).log();
        z3.a(context);
        AppStateNotifier appStateNotifier = (AppStateNotifier) z3.J.getValue();
        g0 g0Var = appStateNotifier instanceof g0 ? (g0) appStateNotifier : null;
        if (g0Var != null) {
            g0Var.a();
        }
        r6 r6Var = (r6) z3.f26781f.getValue();
        t6 t6Var = r6Var.f26524a;
        t6Var.getClass();
        Intrinsics.checkNotNullParameter("io.adjoe.Playtime.AUTO_INIT_ENABLED", v8.a.DID_METHOD_KEY);
        Bundle bundle = (Bundle) t6Var.f26581b.getValue();
        boolean z10 = bundle != null ? bundle.getBoolean("io.adjoe.Playtime.AUTO_INIT_ENABLED", true) : true;
        t6 t6Var2 = r6Var.f26524a;
        t6Var2.getClass();
        Intrinsics.checkNotNullParameter("io.adjoe.Playtime.DISABLE_SDK_WARM_UP", v8.a.DID_METHOD_KEY);
        Bundle bundle2 = (Bundle) t6Var2.f26581b.getValue();
        boolean z11 = bundle2 != null ? bundle2.getBoolean("io.adjoe.Playtime.DISABLE_SDK_WARM_UP", false) : false;
        if (z10 && !z11) {
            df task = new df(this, context);
            Intrinsics.checkNotNullParameter(task, "task");
            w6 t10 = new w6(task);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        }
        return Unit.INSTANCE;
    }

    @Override // h6.b
    public final List dependencies() {
        return f0.emptyList();
    }
}
