package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    @NotNull
    public static final f ANONYMOUS;

    @NotNull
    public static final f ARRAY;

    @NotNull
    public static final f DEFAULT_NAME_FOR_COMPANION_OBJECT;

    @NotNull
    public static final f DESTRUCT;

    @NotNull
    public static final f ENUM_GET_ENTRIES;

    @NotNull
    public static final f IMPLICIT_SET_PARAMETER;

    @NotNull
    public static final f INIT;

    @NotNull
    public static final h INSTANCE = new h();

    @NotNull
    public static final f ITERATOR;

    @NotNull
    public static final f LOCAL;

    @NotNull
    public static final f NO_NAME_PROVIDED;

    @NotNull
    public static final f RECEIVER;

    @NotNull
    public static final f ROOT_PACKAGE;

    @NotNull
    public static final f SAFE_IDENTIFIER_FOR_NO_NAME;

    @NotNull
    public static final f THIS;

    @NotNull
    public static final f UNARY;

    @NotNull
    public static final f UNARY_RESULT;

    @NotNull
    public static final f UNDERSCORE_FOR_UNUSED_VAR;

    static {
        f fVarSpecial = f.special("<no name provided>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial, "special(\"<no name provided>\")");
        NO_NAME_PROVIDED = fVarSpecial;
        f fVarSpecial2 = f.special("<root package>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial2, "special(\"<root package>\")");
        ROOT_PACKAGE = fVarSpecial2;
        f fVarIdentifier = f.identifier("Companion");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier, "identifier(\"Companion\")");
        DEFAULT_NAME_FOR_COMPANION_OBJECT = fVarIdentifier;
        f fVarIdentifier2 = f.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier2, "identifier(\"no_name_in_P…_4cd0_b7f5_b46aa3cd5d40\")");
        SAFE_IDENTIFIER_FOR_NO_NAME = fVarIdentifier2;
        f fVarSpecial3 = f.special("<anonymous>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial3, "special(ANONYMOUS_STRING)");
        ANONYMOUS = fVarSpecial3;
        f fVarSpecial4 = f.special("<unary>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial4, "special(\"<unary>\")");
        UNARY = fVarSpecial4;
        f fVarSpecial5 = f.special("<unary-result>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial5, "special(\"<unary-result>\")");
        UNARY_RESULT = fVarSpecial5;
        f fVarSpecial6 = f.special("<this>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial6, "special(\"<this>\")");
        THIS = fVarSpecial6;
        f fVarSpecial7 = f.special("<init>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial7, "special(\"<init>\")");
        INIT = fVarSpecial7;
        f fVarSpecial8 = f.special("<iterator>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial8, "special(\"<iterator>\")");
        ITERATOR = fVarSpecial8;
        f fVarSpecial9 = f.special("<destruct>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial9, "special(\"<destruct>\")");
        DESTRUCT = fVarSpecial9;
        f fVarSpecial10 = f.special("<local>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial10, "special(\"<local>\")");
        LOCAL = fVarSpecial10;
        f fVarSpecial11 = f.special("<unused var>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial11, "special(\"<unused var>\")");
        UNDERSCORE_FOR_UNUSED_VAR = fVarSpecial11;
        f fVarSpecial12 = f.special("<set-?>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial12, "special(\"<set-?>\")");
        IMPLICIT_SET_PARAMETER = fVarSpecial12;
        f fVarSpecial13 = f.special("<array>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial13, "special(\"<array>\")");
        ARRAY = fVarSpecial13;
        f fVarSpecial14 = f.special("<receiver>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial14, "special(\"<receiver>\")");
        RECEIVER = fVarSpecial14;
        f fVarSpecial15 = f.special("<get-entries>");
        Intrinsics.checkNotNullExpressionValue(fVarSpecial15, "special(\"<get-entries>\")");
        ENUM_GET_ENTRIES = fVarSpecial15;
    }

    @NotNull
    public static final f safeIdentifier(f fVar) {
        return (fVar == null || fVar.isSpecial()) ? SAFE_IDENTIFIER_FOR_NO_NAME : fVar;
    }

    public final boolean isSafeIdentifier(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strAsString = name.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "name.asString()");
        return strAsString.length() > 0 && !name.isSpecial();
    }
}
