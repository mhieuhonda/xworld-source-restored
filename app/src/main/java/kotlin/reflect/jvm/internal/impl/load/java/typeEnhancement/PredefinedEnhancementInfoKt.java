package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PredefinedEnhancementInfoKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31299a = new d(NullabilityQualifier.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f31300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f31301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f31302d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        f31300b = new d(nullabilityQualifier, null, false, false, 8, null);
        f31301c = new d(nullabilityQualifier, null, true, false, 8, null);
        final SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        final String strJavaLang = signatureBuildingComponents.javaLang("Object");
        final String strJavaFunction = signatureBuildingComponents.javaFunction("Predicate");
        final String strJavaFunction2 = signatureBuildingComponents.javaFunction("Function");
        final String strJavaFunction3 = signatureBuildingComponents.javaFunction("Consumer");
        final String strJavaFunction4 = signatureBuildingComponents.javaFunction("BiFunction");
        final String strJavaFunction5 = signatureBuildingComponents.javaFunction("BiConsumer");
        final String strJavaFunction6 = signatureBuildingComponents.javaFunction("UnaryOperator");
        final String strJavaUtil = signatureBuildingComponents.javaUtil("stream/Stream");
        final String strJavaUtil2 = signatureBuildingComponents.javaUtil("Optional");
        h hVar = new h();
        new h.a(hVar, signatureBuildingComponents.javaUtil("Iterator")).function("forEachRemaining", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaFunction3, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        new h.a(hVar, signatureBuildingComponents.javaLang("Iterable")).function("spliterator", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(signatureBuildingComponents.javaUtil("Spliterator"), PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        h.a aVar = new h.a(hVar, signatureBuildingComponents.javaUtil("Collection"));
        aVar.function("removeIf", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaFunction, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
                function.returns(JvmPrimitiveType.BOOLEAN);
            }
        });
        aVar.function("stream", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(strJavaUtil, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        aVar.function("parallelStream", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(strJavaUtil, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        new h.a(hVar, signatureBuildingComponents.javaUtil("List")).function("replaceAll", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaFunction6, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        h.a aVar2 = new h.a(hVar, signatureBuildingComponents.javaUtil("Map"));
        aVar2.function("forEach", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaFunction5, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        aVar2.function("putIfAbsent", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
            }
        });
        aVar2.function("replace", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
            }
        });
        aVar2.function("replace", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(JvmPrimitiveType.BOOLEAN);
            }
        });
        aVar2.function("replaceAll", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaFunction4, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        aVar2.function("compute", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaFunction4, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31299a, PredefinedEnhancementInfoKt.f31299a);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
            }
        });
        aVar2.function("computeIfAbsent", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaFunction2, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        aVar2.function("computeIfPresent", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaFunction4, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31301c, PredefinedEnhancementInfoKt.f31299a);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
            }
        });
        aVar2.function("merge", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31301c);
                function.parameter(strJavaFunction4, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31301c, PredefinedEnhancementInfoKt.f31301c, PredefinedEnhancementInfoKt.f31299a);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
            }
        });
        h.a aVar3 = new h.a(hVar, strJavaUtil2);
        aVar3.function("empty", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(strJavaUtil2, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31301c);
            }
        });
        aVar3.function("of", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31301c);
                function.returns(strJavaUtil2, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31301c);
            }
        });
        aVar3.function("ofNullable", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
                function.returns(strJavaUtil2, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31301c);
            }
        });
        aVar3.function("get", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31301c);
            }
        });
        aVar3.function("ifPresent", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaFunction3, PredefinedEnhancementInfoKt.f31300b, PredefinedEnhancementInfoKt.f31301c);
            }
        });
        new h.a(hVar, signatureBuildingComponents.javaLang("ref/Reference")).function("get", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$7$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31299a);
            }
        });
        new h.a(hVar, strJavaFunction).function("test", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$8$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(JvmPrimitiveType.BOOLEAN);
            }
        });
        new h.a(hVar, signatureBuildingComponents.javaFunction("BiPredicate")).function("test", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$9$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(JvmPrimitiveType.BOOLEAN);
            }
        });
        new h.a(hVar, strJavaFunction3).function("accept", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$10$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        new h.a(hVar, strJavaFunction5).function("accept", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$11$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        new h.a(hVar, strJavaFunction2).function("apply", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$12$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        new h.a(hVar, strJavaFunction4).function("apply", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$13$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.parameter(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        new h.a(hVar, signatureBuildingComponents.javaFunction("Supplier")).function("get", new Function1<h.a.C0435a, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$14$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h.a.C0435a c0435a) {
                invoke2(c0435a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h.a.C0435a function) {
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.returns(strJavaLang, PredefinedEnhancementInfoKt.f31300b);
            }
        });
        f31302d = hVar.build();
    }

    @NotNull
    public static final Map<String, g> getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
        return f31302d;
    }
}
