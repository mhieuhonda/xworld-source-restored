package io.adjoe.executor;

import io.adjoe.executor.JoExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends JoExecutor.Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26880a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String label) {
        super(null);
        Intrinsics.checkNotNullParameter(label, "label");
        this.f26880a = label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.areEqual(this.f26880a, ((k) obj).f26880a);
    }

    public final int hashCode() {
        return this.f26880a.hashCode();
    }

    public final String toString() {
        return "Custom(label=" + this.f26880a + ')';
    }
}
