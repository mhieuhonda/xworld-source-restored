package androidx.window.layout;

import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface r extends m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15696a;

        @NotNull
        public static final C0234a Companion = new C0234a(null);

        @NotNull
        public static final a NONE = new a(nd.e.LEVEL_NAME_NONE);

        @NotNull
        public static final a FULL = new a("FULL");

        /* JADX INFO: renamed from: androidx.window.layout.r$a$a, reason: collision with other inner class name */
        public static final class C0234a {
            public /* synthetic */ C0234a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0234a() {
            }
        }

        public a(String str) {
            this.f15696a = str;
        }

        @NotNull
        public String toString() {
            return this.f15696a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15697a;

        @NotNull
        public static final a Companion = new a(null);

        @NotNull
        public static final b VERTICAL = new b("VERTICAL");

        @NotNull
        public static final b HORIZONTAL = new b("HORIZONTAL");

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public b(String str) {
            this.f15697a = str;
        }

        @NotNull
        public String toString() {
            return this.f15697a;
        }
    }

    public static final class c {

        @NotNull
        public static final a Companion = new a(null);

        @NotNull
        public static final c FLAT = new c("FLAT");

        @NotNull
        public static final c HALF_OPENED = new c("HALF_OPENED");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15698a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public c(String str) {
            this.f15698a = str;
        }

        @NotNull
        public String toString() {
            return this.f15698a;
        }
    }

    @Override // androidx.window.layout.m
    @NotNull
    /* synthetic */ Rect getBounds();

    @NotNull
    a getOcclusionType();

    @NotNull
    b getOrientation();

    @NotNull
    c getState();

    boolean isSeparating();
}
