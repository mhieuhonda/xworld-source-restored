package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f26397a;

    public p(r rVar) {
        this.f26397a = rVar;
    }

    public final void a(Object obj) {
        fd fdVar = (fd) obj;
        r rVar = this.f26397a;
        try {
            t tVar = rVar.f26517c;
            tVar.a(rVar.f26515a, fdVar, tVar.f26571b, rVar.f26516b);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error running results"), new LogTag[]{c1.f25927n}, e10);
        }
    }
}
