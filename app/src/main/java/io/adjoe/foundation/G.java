package io.adjoe.foundation;

import io.adjoe.johttp.JoHttp;
import io.adjoe.logger.JoeLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JoHttp f26916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JoeLogger f26917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.i f26918c;

    public G(JoHttp joHttp, JoeLogger joeLogger) {
        Intrinsics.checkNotNullParameter(joHttp, "joHttp");
        this.f26916a = joHttp;
        this.f26917b = joeLogger;
        this.f26918c = kotlin.j.lazy(new C1144v(this));
    }
}
