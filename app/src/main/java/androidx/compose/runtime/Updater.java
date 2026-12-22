package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class Updater {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f7932a;

    public /* synthetic */ Updater(k kVar) {
        this.f7932a = kVar;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Updater m2064boximpl(k kVar) {
        return new Updater(kVar);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> k m2065constructorimpl(@NotNull k kVar) {
        return kVar;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2066equalsimpl(k kVar, Object obj) {
        return (obj instanceof Updater) && Intrinsics.areEqual(kVar, ((Updater) obj).m2076unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2067equalsimpl0(k kVar, k kVar2) {
        return Intrinsics.areEqual(kVar, kVar2);
    }

    public static /* synthetic */ void getComposer$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2068hashCodeimpl(k kVar) {
        return kVar.hashCode();
    }

    /* JADX INFO: renamed from: init-impl, reason: not valid java name */
    public static final void m2069initimpl(k kVar, @NotNull final Function1<Object, Unit> function1) {
        if (kVar.getInserting()) {
            kVar.apply(Unit.INSTANCE, new Function2<Object, Unit, Unit>() { // from class: androidx.compose.runtime.Updater$init$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Unit unit) {
                    invoke2(obj, unit);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object obj, @NotNull Unit unit) {
                    function1.invoke(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: reconcile-impl, reason: not valid java name */
    public static final void m2070reconcileimpl(k kVar, @NotNull final Function1<Object, Unit> function1) {
        kVar.apply(Unit.INSTANCE, new Function2<Object, Unit, Unit>() { // from class: androidx.compose.runtime.Updater$reconcile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, Unit unit) {
                invoke2(obj, unit);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj, @NotNull Unit unit) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m2071setimpl(k kVar, int i10, @NotNull Function2<Object, ? super Integer, Unit> function2) {
        if (kVar.getInserting() || !Intrinsics.areEqual(kVar.rememberedValue(), Integer.valueOf(i10))) {
            kVar.updateRememberedValue(Integer.valueOf(i10));
            kVar.apply(Integer.valueOf(i10), function2);
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2073toStringimpl(k kVar) {
        return "Updater(composer=" + kVar + ')';
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final void m2074updateimpl(k kVar, int i10, @NotNull Function2<Object, ? super Integer, Unit> function2) {
        boolean inserting = kVar.getInserting();
        if (inserting || !Intrinsics.areEqual(kVar.rememberedValue(), Integer.valueOf(i10))) {
            kVar.updateRememberedValue(Integer.valueOf(i10));
            if (inserting) {
                return;
            }
            kVar.apply(Integer.valueOf(i10), function2);
        }
    }

    public boolean equals(Object obj) {
        return m2066equalsimpl(this.f7932a, obj);
    }

    public int hashCode() {
        return m2068hashCodeimpl(this.f7932a);
    }

    public String toString() {
        return m2073toStringimpl(this.f7932a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ k m2076unboximpl() {
        return this.f7932a;
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final <V> void m2072setimpl(k kVar, V v10, @NotNull Function2<Object, ? super V, Unit> function2) {
        if (kVar.getInserting() || !Intrinsics.areEqual(kVar.rememberedValue(), v10)) {
            kVar.updateRememberedValue(v10);
            kVar.apply(v10, function2);
        }
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final <V> void m2075updateimpl(k kVar, V v10, @NotNull Function2<Object, ? super V, Unit> function2) {
        boolean inserting = kVar.getInserting();
        if (inserting || !Intrinsics.areEqual(kVar.rememberedValue(), v10)) {
            kVar.updateRememberedValue(v10);
            if (inserting) {
                return;
            }
            kVar.apply(v10, function2);
        }
    }
}
