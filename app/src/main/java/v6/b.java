package v6;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface b {

    @NotNull
    public static final C0692b Companion = C0692b.f47096a;

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Function1 f47095a;

        public /* synthetic */ a(Function1 function1) {
            this.f47095a = function1;
        }

        /* JADX INFO: renamed from: await-impl, reason: not valid java name */
        public static Object m6785awaitimpl(Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function1, @NotNull kotlin.coroutines.e<Object> eVar) {
            return function1.invoke(eVar);
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m6786boximpl(Function1 function1) {
            return new a(function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T> Function1<kotlin.coroutines.e<? super T>, Object> m6787constructorimpl(@NotNull Function1<? super kotlin.coroutines.e<? super T>, ? extends Object> getter) {
            Intrinsics.checkNotNullParameter(getter, "getter");
            return getter;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m6788equalsimpl(Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function1, Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(function1, ((a) obj).m6793unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m6789equalsimpl0(Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function1, Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function12) {
            return Intrinsics.areEqual(function1, function12);
        }

        /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
        public static Object m6790getValueimpl(Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function1) {
            return m6786boximpl(function1).getValue();
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m6791hashCodeimpl(Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function1) {
            return function1.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m6792toStringimpl(Function1<? super kotlin.coroutines.e<Object>, ? extends Object> function1) {
            return "AsyncValue(getter=" + function1 + ')';
        }

        @Override // v6.b
        public Object await(@NotNull kotlin.coroutines.e<Object> eVar) {
            return m6785awaitimpl(this.f47095a, eVar);
        }

        public boolean equals(Object obj) {
            return m6788equalsimpl(this.f47095a, obj);
        }

        @Override // v6.b
        public Object getValue() {
            return c.getValue(this);
        }

        public int hashCode() {
            return m6791hashCodeimpl(this.f47095a);
        }

        public String toString() {
            return m6792toStringimpl(this.f47095a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Function1 m6793unboximpl() {
            return this.f47095a;
        }
    }

    /* JADX INFO: renamed from: v6.b$b, reason: collision with other inner class name */
    public static final class C0692b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ C0692b f47096a = new C0692b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Object f47097b = d.m6797constructorimpl(Unit.INSTANCE);

        @NotNull
        /* JADX INFO: renamed from: getUnit-mlR-ZEE, reason: not valid java name */
        public final Object m6794getUnitmlRZEE() {
            return f47097b;
        }
    }

    public static final class c {
        public static <T> T getValue(@NotNull b bVar) {
            throw new IllegalStateException("The driver used with SQLDelight is asynchronous, so SQLDelight should be configured for\nasynchronous usage:\n\nsqldelight {\n  databases {\n    MyDatabase {\n      generateAsync = true\n    }\n  }\n}");
        }
    }

    Object await(@NotNull kotlin.coroutines.e<Object> eVar);

    Object getValue();

    public static final class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f47098a;

        public /* synthetic */ d(Object obj) {
            this.f47098a = obj;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ d m6796boximpl(Object obj) {
            return new d(obj);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m6798equalsimpl(Object obj, Object obj2) {
            return (obj2 instanceof d) && Intrinsics.areEqual(obj, ((d) obj2).m6802unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m6799equalsimpl0(Object obj, Object obj2) {
            return Intrinsics.areEqual(obj, obj2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m6800hashCodeimpl(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m6801toStringimpl(Object obj) {
            return "Value(value=" + obj + ')';
        }

        @Override // v6.b
        public Object await(@NotNull kotlin.coroutines.e<Object> eVar) {
            return m6795awaitimpl(this.f47098a, eVar);
        }

        public boolean equals(Object obj) {
            return m6798equalsimpl(this.f47098a, obj);
        }

        @Override // v6.b
        public Object getValue() {
            return this.f47098a;
        }

        public int hashCode() {
            return m6800hashCodeimpl(this.f47098a);
        }

        public String toString() {
            return m6801toStringimpl(this.f47098a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Object m6802unboximpl() {
            return this.f47098a;
        }

        @NotNull
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T> Object m6797constructorimpl(T t10) {
            return t10;
        }

        /* JADX INFO: renamed from: await-impl, reason: not valid java name */
        public static Object m6795awaitimpl(Object obj, @NotNull kotlin.coroutines.e<Object> eVar) {
            return obj;
        }
    }
}
