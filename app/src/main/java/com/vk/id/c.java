package com.vk.id;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23645a;

    public static final class a extends c {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String description) {
            super(description, null);
            Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(getDescription(), ((a) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    public static final class b extends c {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f23646b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String description, @NotNull Throwable throwable) {
            super(description, null);
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.f23646b = throwable;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(getDescription(), bVar.getDescription()) && Intrinsics.areEqual(this.f23646b, bVar.f23646b);
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.f23646b;
        }

        public int hashCode() {
            return (getDescription().hashCode() * 31) + this.f23646b.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.vk.id.c$c, reason: collision with other inner class name */
    public static final class C0341c extends c {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0341c(@NotNull String description) {
            super(description, null);
            Intrinsics.checkNotNullParameter(description, "description");
        }
    }

    public static final class d extends c {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String description) {
            super(description, null);
            Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && Intrinsics.areEqual(getDescription(), ((d) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    public static final class e extends c {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f23647b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String description, Throwable th2) {
            super(description, null);
            Intrinsics.checkNotNullParameter(description, "description");
            this.f23647b = th2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(getDescription(), eVar.getDescription()) && Intrinsics.areEqual(this.f23647b, eVar.f23647b);
        }

        public final Throwable getThrowable() {
            return this.f23647b;
        }

        public int hashCode() {
            int iHashCode = getDescription().hashCode() * 31;
            Throwable th2 = this.f23647b;
            return iHashCode + (th2 != null ? th2.hashCode() : 0);
        }
    }

    public static final class f extends c {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f23648b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String description, Throwable th2) {
            super(description, null);
            Intrinsics.checkNotNullParameter(description, "description");
            this.f23648b = th2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(getDescription(), fVar.getDescription()) && Intrinsics.areEqual(this.f23648b, fVar.f23648b);
        }

        public final Throwable getThrowable() {
            return this.f23648b;
        }

        public int hashCode() {
            int iHashCode = getDescription().hashCode() * 31;
            Throwable th2 = this.f23648b;
            return iHashCode + (th2 != null ? th2.hashCode() : 0);
        }
    }

    public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getDescription() {
        return this.f23645a;
    }

    public c(String str) {
        this.f23645a = str;
    }
}
