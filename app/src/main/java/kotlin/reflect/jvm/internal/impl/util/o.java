package kotlin.reflect.jvm.internal.impl.util;

import java.util.Set;
import kotlin.collections.m1;
import kotlin.collections.n1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> ALL_BINARY_OPERATION_NAMES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f AND;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> ASSIGNMENT_OPERATIONS;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> BINARY_OPERATION_NAMES;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> BITWISE_OPERATION_NAMES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f COMPARE_TO;

    @NotNull
    public static final Regex COMPONENT_REGEX;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f CONTAINS;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f DEC;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> DELEGATED_PROPERTY_OPERATORS;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f DIV;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f DIV_ASSIGN;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f EQUALS;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f GET;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f GET_VALUE;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f HASH_CODE;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f HAS_NEXT;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f INC;

    @NotNull
    public static final o INSTANCE = new o();

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f INV;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f INVOKE;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f ITERATOR;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f MINUS;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f MINUS_ASSIGN;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f MOD;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f MOD_ASSIGN;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f NEXT;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f NOT;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f OR;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f PLUS;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f PLUS_ASSIGN;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f PROVIDE_DELEGATE;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f RANGE_TO;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f RANGE_UNTIL;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f REM;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f REM_ASSIGN;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f SET;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f SET_VALUE;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f SHL;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f SHR;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> SIMPLE_UNARY_OPERATION_NAMES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f TIMES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f TIMES_ASSIGN;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f TO_STRING;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f UNARY_MINUS;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> UNARY_OPERATION_NAMES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f UNARY_PLUS;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f USHR;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f XOR;

    static {
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier = kotlin.reflect.jvm.internal.impl.name.f.identifier("getValue");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier, "identifier(\"getValue\")");
        GET_VALUE = fVarIdentifier;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier2 = kotlin.reflect.jvm.internal.impl.name.f.identifier("setValue");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier2, "identifier(\"setValue\")");
        SET_VALUE = fVarIdentifier2;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier3 = kotlin.reflect.jvm.internal.impl.name.f.identifier("provideDelegate");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier3, "identifier(\"provideDelegate\")");
        PROVIDE_DELEGATE = fVarIdentifier3;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier4 = kotlin.reflect.jvm.internal.impl.name.f.identifier("equals");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier4, "identifier(\"equals\")");
        EQUALS = fVarIdentifier4;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier5 = kotlin.reflect.jvm.internal.impl.name.f.identifier("hashCode");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier5, "identifier(\"hashCode\")");
        HASH_CODE = fVarIdentifier5;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier6 = kotlin.reflect.jvm.internal.impl.name.f.identifier("compareTo");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier6, "identifier(\"compareTo\")");
        COMPARE_TO = fVarIdentifier6;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier7 = kotlin.reflect.jvm.internal.impl.name.f.identifier("contains");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier7, "identifier(\"contains\")");
        CONTAINS = fVarIdentifier7;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier8 = kotlin.reflect.jvm.internal.impl.name.f.identifier("invoke");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier8, "identifier(\"invoke\")");
        INVOKE = fVarIdentifier8;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier9 = kotlin.reflect.jvm.internal.impl.name.f.identifier("iterator");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier9, "identifier(\"iterator\")");
        ITERATOR = fVarIdentifier9;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier10 = kotlin.reflect.jvm.internal.impl.name.f.identifier("get");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier10, "identifier(\"get\")");
        GET = fVarIdentifier10;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier11 = kotlin.reflect.jvm.internal.impl.name.f.identifier("set");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier11, "identifier(\"set\")");
        SET = fVarIdentifier11;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier12 = kotlin.reflect.jvm.internal.impl.name.f.identifier("next");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier12, "identifier(\"next\")");
        NEXT = fVarIdentifier12;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier13 = kotlin.reflect.jvm.internal.impl.name.f.identifier("hasNext");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier13, "identifier(\"hasNext\")");
        HAS_NEXT = fVarIdentifier13;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier14 = kotlin.reflect.jvm.internal.impl.name.f.identifier("toString");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier14, "identifier(\"toString\")");
        TO_STRING = fVarIdentifier14;
        COMPONENT_REGEX = new Regex("component\\d+");
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier15 = kotlin.reflect.jvm.internal.impl.name.f.identifier("and");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier15, "identifier(\"and\")");
        AND = fVarIdentifier15;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier16 = kotlin.reflect.jvm.internal.impl.name.f.identifier("or");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier16, "identifier(\"or\")");
        OR = fVarIdentifier16;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier17 = kotlin.reflect.jvm.internal.impl.name.f.identifier("xor");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier17, "identifier(\"xor\")");
        XOR = fVarIdentifier17;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier18 = kotlin.reflect.jvm.internal.impl.name.f.identifier("inv");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier18, "identifier(\"inv\")");
        INV = fVarIdentifier18;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier19 = kotlin.reflect.jvm.internal.impl.name.f.identifier("shl");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier19, "identifier(\"shl\")");
        SHL = fVarIdentifier19;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier20 = kotlin.reflect.jvm.internal.impl.name.f.identifier("shr");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier20, "identifier(\"shr\")");
        SHR = fVarIdentifier20;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier21 = kotlin.reflect.jvm.internal.impl.name.f.identifier("ushr");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier21, "identifier(\"ushr\")");
        USHR = fVarIdentifier21;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier22 = kotlin.reflect.jvm.internal.impl.name.f.identifier("inc");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier22, "identifier(\"inc\")");
        INC = fVarIdentifier22;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier23 = kotlin.reflect.jvm.internal.impl.name.f.identifier("dec");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier23, "identifier(\"dec\")");
        DEC = fVarIdentifier23;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier24 = kotlin.reflect.jvm.internal.impl.name.f.identifier("plus");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier24, "identifier(\"plus\")");
        PLUS = fVarIdentifier24;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier25 = kotlin.reflect.jvm.internal.impl.name.f.identifier("minus");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier25, "identifier(\"minus\")");
        MINUS = fVarIdentifier25;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier26 = kotlin.reflect.jvm.internal.impl.name.f.identifier("not");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier26, "identifier(\"not\")");
        NOT = fVarIdentifier26;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier27 = kotlin.reflect.jvm.internal.impl.name.f.identifier("unaryMinus");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier27, "identifier(\"unaryMinus\")");
        UNARY_MINUS = fVarIdentifier27;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier28 = kotlin.reflect.jvm.internal.impl.name.f.identifier("unaryPlus");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier28, "identifier(\"unaryPlus\")");
        UNARY_PLUS = fVarIdentifier28;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier29 = kotlin.reflect.jvm.internal.impl.name.f.identifier("times");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier29, "identifier(\"times\")");
        TIMES = fVarIdentifier29;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier30 = kotlin.reflect.jvm.internal.impl.name.f.identifier("div");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier30, "identifier(\"div\")");
        DIV = fVarIdentifier30;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier31 = kotlin.reflect.jvm.internal.impl.name.f.identifier("mod");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier31, "identifier(\"mod\")");
        MOD = fVarIdentifier31;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier32 = kotlin.reflect.jvm.internal.impl.name.f.identifier("rem");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier32, "identifier(\"rem\")");
        REM = fVarIdentifier32;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier33 = kotlin.reflect.jvm.internal.impl.name.f.identifier("rangeTo");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier33, "identifier(\"rangeTo\")");
        RANGE_TO = fVarIdentifier33;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier34 = kotlin.reflect.jvm.internal.impl.name.f.identifier("rangeUntil");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier34, "identifier(\"rangeUntil\")");
        RANGE_UNTIL = fVarIdentifier34;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier35 = kotlin.reflect.jvm.internal.impl.name.f.identifier("timesAssign");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier35, "identifier(\"timesAssign\")");
        TIMES_ASSIGN = fVarIdentifier35;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier36 = kotlin.reflect.jvm.internal.impl.name.f.identifier("divAssign");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier36, "identifier(\"divAssign\")");
        DIV_ASSIGN = fVarIdentifier36;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier37 = kotlin.reflect.jvm.internal.impl.name.f.identifier("modAssign");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier37, "identifier(\"modAssign\")");
        MOD_ASSIGN = fVarIdentifier37;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier38 = kotlin.reflect.jvm.internal.impl.name.f.identifier("remAssign");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier38, "identifier(\"remAssign\")");
        REM_ASSIGN = fVarIdentifier38;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier39 = kotlin.reflect.jvm.internal.impl.name.f.identifier("plusAssign");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier39, "identifier(\"plusAssign\")");
        PLUS_ASSIGN = fVarIdentifier39;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier40 = kotlin.reflect.jvm.internal.impl.name.f.identifier("minusAssign");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier40, "identifier(\"minusAssign\")");
        MINUS_ASSIGN = fVarIdentifier40;
        UNARY_OPERATION_NAMES = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier22, fVarIdentifier23, fVarIdentifier28, fVarIdentifier27, fVarIdentifier26, fVarIdentifier18});
        SIMPLE_UNARY_OPERATION_NAMES = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier28, fVarIdentifier27, fVarIdentifier26, fVarIdentifier18});
        Set<kotlin.reflect.jvm.internal.impl.name.f> of2 = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier29, fVarIdentifier24, fVarIdentifier25, fVarIdentifier30, fVarIdentifier31, fVarIdentifier32, fVarIdentifier33, fVarIdentifier34});
        BINARY_OPERATION_NAMES = of2;
        Set<kotlin.reflect.jvm.internal.impl.name.f> of3 = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier15, fVarIdentifier16, fVarIdentifier17, fVarIdentifier18, fVarIdentifier19, fVarIdentifier20, fVarIdentifier21});
        BITWISE_OPERATION_NAMES = of3;
        ALL_BINARY_OPERATION_NAMES = n1.plus(n1.plus((Set) of2, (Iterable) of3), (Iterable) m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier4, fVarIdentifier7, fVarIdentifier6}));
        ASSIGNMENT_OPERATIONS = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier35, fVarIdentifier36, fVarIdentifier37, fVarIdentifier38, fVarIdentifier39, fVarIdentifier40});
        DELEGATED_PROPERTY_OPERATORS = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.f[]{fVarIdentifier, fVarIdentifier2, fVarIdentifier3});
    }
}
