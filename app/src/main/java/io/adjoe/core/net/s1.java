package io.adjoe.core.net;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ id f26554a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(id idVar) {
        super(0);
        this.f26554a = idVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        v1.f26638a.add(this.f26554a);
        return Unit.INSTANCE;
    }
}
