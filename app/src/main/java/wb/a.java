package wb;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;
import ub.n;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0004*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007JU\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\u0006\u0010\b\u001a\u00028\u00002$\b\u0004\u0010\f\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJU\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\u0006\u0010\b\u001a\u00028\u00002$\b\u0004\u0010\f\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Lwb/a;", "", "<init>", "()V", o5.a.GPS_DIRECTION_TRUE, "Lwb/e;", "notNull", "()Lwb/e;", "initialValue", "Lkotlin/Function3;", "Lkotlin/reflect/m;", "", "onChange", "observable", "(Ljava/lang/Object;Lub/n;)Lwb/e;", "", "vetoable", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: wb.a$a, reason: collision with other inner class name */
    public static final class C0704a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f47392b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0704a(T t10, n nVar) {
            super(t10);
            this.f47392b = nVar;
        }

        @Override // wb.c
        public void afterChange(m property, T t10, T t11) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f47392b.invoke(property, t10, t11);
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f47393b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(T t10, n nVar) {
            super(t10);
            this.f47393b = nVar;
        }

        @Override // wb.c
        public boolean beforeChange(m property, T t10, T t11) {
            Intrinsics.checkNotNullParameter(property, "property");
            return ((Boolean) this.f47393b.invoke(property, t10, t11)).booleanValue();
        }
    }

    @NotNull
    public final <T> e notNull() {
        return new wb.b();
    }

    @NotNull
    public final <T> e observable(T initialValue, @NotNull n onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new C0704a(initialValue, onChange);
    }

    @NotNull
    public final <T> e vetoable(T initialValue, @NotNull n onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new b(initialValue, onChange);
    }
}
