package io.adjoe.foundation;

import io.adjoe.johttp.JoHttp;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JoHttp f26961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1116g0 f26962b;

    public S0(JoHttp joHttp, C1116g0 labelFactory) {
        Intrinsics.checkNotNullParameter(joHttp, "joHttp");
        Intrinsics.checkNotNullParameter(labelFactory, "labelFactory");
        this.f26961a = joHttp;
        this.f26962b = labelFactory;
    }
}
