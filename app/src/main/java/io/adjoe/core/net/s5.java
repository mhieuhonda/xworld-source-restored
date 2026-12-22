package io.adjoe.core.net;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s5 implements n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p6 f26557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ld f26558b;

    public s5(n6 ctx, p6 loggerFields) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        this.f26557a = new p6(loggerFields);
        this.f26558b = ctx.a();
    }

    @Override // io.adjoe.core.net.n6
    public final void a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.f26558b.a(tag, message, null, o6.f26381b, this.f26557a.f26405a);
    }

    @Override // io.adjoe.core.net.n6
    public final ld a() {
        return this.f26558b;
    }

    @Override // io.adjoe.core.net.n6
    public final s5 a(p6 newFields) {
        Intrinsics.checkNotNullParameter(newFields, "loggerFields");
        p6 p6Var = new p6();
        p6 newFields2 = this.f26557a;
        Intrinsics.checkNotNullParameter(newFields2, "newFields");
        for (Map.Entry entry : newFields2.f26405a.entrySet()) {
            p6Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        Intrinsics.checkNotNullParameter(newFields, "newFields");
        for (Map.Entry entry2 : newFields.f26405a.entrySet()) {
            p6Var.a((String) entry2.getKey(), (String) entry2.getValue());
        }
        return new s5(this.f26558b, p6Var);
    }
}
