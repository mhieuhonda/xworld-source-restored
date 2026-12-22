package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final g INSTANCE = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f31682a = new Regex("[^\\p{L}\\p{Digit}]");

    @NotNull
    public static final f contextReceiverName(int i10) {
        f fVarIdentifier = f.identifier("_context_receiver_" + i10);
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier, "identifier(\"_context_receiver_$index\")");
        return fVarIdentifier;
    }

    @NotNull
    public static final String sanitizeAsJavaIdentifier(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f31682a.replace(name, "_");
    }
}
