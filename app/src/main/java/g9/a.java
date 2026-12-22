package g9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25170a;

    /* JADX INFO: renamed from: g9.a$a, reason: collision with other inner class name */
    public static final class C0378a extends a {

        @NotNull
        public static final C0378a INSTANCE = new C0378a();

        public C0378a() {
            super("Session namespaces MUST not be empty", null);
        }
    }

    public static final class b extends a {

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super("Event name and data fields cannot be empty. ChainId must be CAIP-2 compliant", null);
        }
    }

    public static final class c extends a {

        @NotNull
        public static final c INSTANCE = new c();

        public c() {
            super("Extend time is out of range", null);
        }
    }

    public static final class d extends a {

        @NotNull
        public static final d INSTANCE = new d();

        public d() {
            super("Invalid Session Properties requested", null);
        }
    }

    public static final class e extends a {

        @NotNull
        public static final e INSTANCE = new e();

        public e() {
            super("Request topic, method and params fields cannot be empty. ChainId must be CAIP-2 compliant", null);
        }
    }

    public static final class f extends a {

        @NotNull
        public static final f INSTANCE = new f();

        public f() {
            super("Unauthorized event is not authorized for given chain", null);
        }
    }

    public static final class g extends a {

        @NotNull
        public static final g INSTANCE = new g();

        public g() {
            super("Unauthorized method is not authorized for given chain", null);
        }
    }

    public static final class h extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull String _message) {
            super(_message, null);
            Intrinsics.checkNotNullParameter(_message, "_message");
        }
    }

    public static final class i extends a {

        @NotNull
        public static final i INSTANCE = new i();

        public i() {
            super("Invalid namespace id format", null);
        }
    }

    public static final class j extends a {

        @NotNull
        public static final j INSTANCE = new j();

        public j() {
            super("All required namespaces must be approved", null);
        }
    }

    public static final class k extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull String _message) {
            super(_message, null);
            Intrinsics.checkNotNullParameter(_message, "_message");
        }
    }

    public static final class l extends a {

        @NotNull
        public static final l INSTANCE = new l();

        public l() {
            super("All events must be approved: not all events are approved", null);
        }
    }

    public static final class m extends a {

        @NotNull
        public static final m INSTANCE = new m();

        public m() {
            super("All required namespaces must be approved: not all methods are approved", null);
        }
    }

    public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getMessage() {
        return this.f25170a;
    }

    public a(String str) {
        this.f25170a = str;
    }
}
