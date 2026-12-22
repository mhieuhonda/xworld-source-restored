package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class n1 extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f26352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26353c;

    public n1(HashMap map, String str) {
        this.f26352b = map;
        this.f26353c = str;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        ((JoeLogger) e7.f26033a.getValue()).warn("getAndSaveIcons onError").withTag(o1.f26374a).withError(x5Var).log();
    }
}
