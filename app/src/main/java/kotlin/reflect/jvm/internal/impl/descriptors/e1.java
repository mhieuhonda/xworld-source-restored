package kotlin.reflect.jvm.internal.impl.descriptors;

import com.google.android.gms.common.internal.ImagesContract;
import com.tapjoy.TapjoyConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 {

    @NotNull
    public static final e1 INSTANCE = new e1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f30793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f30794b;

    public static final class a extends f1 {

        @NotNull
        public static final a INSTANCE = new a();

        public a() {
            super("inherited", false);
        }
    }

    public static final class b extends f1 {

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super(TapjoyConstants.LOG_LEVEL_INTERNAL, false);
        }
    }

    public static final class c extends f1 {

        @NotNull
        public static final c INSTANCE = new c();

        public c() {
            super("invisible_fake", false);
        }
    }

    public static final class d extends f1 {

        @NotNull
        public static final d INSTANCE = new d();

        public d() {
            super(ImagesContract.LOCAL, false);
        }
    }

    public static final class e extends f1 {

        @NotNull
        public static final e INSTANCE = new e();

        public e() {
            super("private", false);
        }
    }

    public static final class f extends f1 {

        @NotNull
        public static final f INSTANCE = new f();

        public f() {
            super("private_to_this", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
        @NotNull
        public String getInternalDisplayName() {
            return "private/*private to this*/";
        }
    }

    public static final class g extends f1 {

        @NotNull
        public static final g INSTANCE = new g();

        public g() {
            super("protected", true);
        }
    }

    public static final class h extends f1 {

        @NotNull
        public static final h INSTANCE = new h();

        public h() {
            super("public", true);
        }
    }

    public static final class i extends f1 {

        @NotNull
        public static final i INSTANCE = new i();

        public i() {
            super("unknown", false);
        }
    }

    static {
        Map mapCreateMapBuilder = kotlin.collections.b1.createMapBuilder();
        mapCreateMapBuilder.put(f.INSTANCE, 0);
        mapCreateMapBuilder.put(e.INSTANCE, 0);
        mapCreateMapBuilder.put(b.INSTANCE, 1);
        mapCreateMapBuilder.put(g.INSTANCE, 1);
        h hVar = h.INSTANCE;
        mapCreateMapBuilder.put(hVar, 2);
        f30793a = kotlin.collections.b1.build(mapCreateMapBuilder);
        f30794b = hVar;
    }

    public final Integer compareLocal$compiler_common(@NotNull f1 first, @NotNull f1 second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first == second) {
            return 0;
        }
        Map map = f30793a;
        Integer num = (Integer) map.get(first);
        Integer num2 = (Integer) map.get(second);
        if (num == null || num2 == null || Intrinsics.areEqual(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean isPrivate(@NotNull f1 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == e.INSTANCE || visibility == f.INSTANCE;
    }
}
