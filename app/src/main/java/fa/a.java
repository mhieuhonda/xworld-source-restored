package fa;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: fa.a$a, reason: collision with other inner class name */
    public static final class C0363a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f24684a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0363a(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.f24684a = throwable;
        }

        public static /* synthetic */ C0363a copy$default(C0363a c0363a, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = c0363a.f24684a;
            }
            return c0363a.copy(th2);
        }

        @NotNull
        public final Throwable component1() {
            return this.f24684a;
        }

        @NotNull
        public final C0363a copy(@NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new C0363a(throwable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0363a) && Intrinsics.areEqual(this.f24684a, ((C0363a) obj).f24684a);
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.f24684a;
        }

        public int hashCode() {
            return this.f24684a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(throwable=" + this.f24684a + ')';
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f24685a;

        public b(Object obj) {
            super(null);
            this.f24685a = obj;
        }

        public static /* synthetic */ b copy$default(b bVar, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = bVar.f24685a;
            }
            return bVar.copy(obj);
        }

        public final Object component1() {
            return this.f24685a;
        }

        @NotNull
        public final b copy(Object obj) {
            return new b(obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f24685a, ((b) obj).f24685a);
        }

        public final Object getValue() {
            return this.f24685a;
        }

        public int hashCode() {
            Object obj = this.f24685a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.f24685a + ')';
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
