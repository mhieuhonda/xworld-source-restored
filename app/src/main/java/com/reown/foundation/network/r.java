package com.reown.foundation.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r {

    public static final class a extends r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f20391a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.f20391a = throwable;
        }

        public static /* synthetic */ a copy$default(a aVar, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = aVar.f20391a;
            }
            return aVar.copy(th2);
        }

        @NotNull
        public final Throwable component1() {
            return this.f20391a;
        }

        @NotNull
        public final a copy(@NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new a(throwable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f20391a, ((a) obj).f20391a);
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.f20391a;
        }

        public int hashCode() {
            return this.f20391a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Closed(throwable=" + this.f20391a + ")";
        }
    }

    public static final class b extends r {

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -670455870;
        }

        @NotNull
        public String toString() {
            return "Idle";
        }
    }

    public static final class c extends r {

        @NotNull
        public static final c INSTANCE = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -670265800;
        }

        @NotNull
        public String toString() {
            return "Open";
        }
    }

    public /* synthetic */ r(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public r() {
    }
}
