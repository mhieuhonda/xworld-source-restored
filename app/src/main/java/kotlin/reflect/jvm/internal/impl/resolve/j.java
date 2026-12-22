package kotlin.reflect.jvm.internal.impl.resolve;

import androidx.appcompat.app.d0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f31941a = new b0("ResolutionAnchorProvider");

    public static final c0 getResolutionAnchorIfAny(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        d0.a(c0Var.getCapability(f31941a));
        return null;
    }
}
