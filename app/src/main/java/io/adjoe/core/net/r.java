package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f26516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f26517c;

    public r(t tVar, int i10, s sVar) {
        this.f26517c = tVar;
        this.f26515a = i10;
        this.f26516b = sVar;
    }

    public static void a(Exception exc) {
        o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error running results"), new LogTag[]{c1.f25927n}, exc);
    }
}
