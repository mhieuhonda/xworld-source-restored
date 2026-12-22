package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r {
    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b getClassId(@NotNull kc.c cVar, int i10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        kotlin.reflect.jvm.internal.impl.name.b bVarFromString = kotlin.reflect.jvm.internal.impl.name.b.fromString(cVar.getQualifiedClassName(i10), cVar.isLocalClassName(i10));
        Intrinsics.checkNotNullExpressionValue(bVarFromString, "fromString(getQualifiedC… isLocalClassName(index))");
        return bVarFromString;
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f getName(@NotNull kc.c cVar, int i10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        kotlin.reflect.jvm.internal.impl.name.f fVarGuessByFirstCharacter = kotlin.reflect.jvm.internal.impl.name.f.guessByFirstCharacter(cVar.getString(i10));
        Intrinsics.checkNotNullExpressionValue(fVarGuessByFirstCharacter, "guessByFirstCharacter(getString(index))");
        return fVarGuessByFirstCharacter;
    }
}
