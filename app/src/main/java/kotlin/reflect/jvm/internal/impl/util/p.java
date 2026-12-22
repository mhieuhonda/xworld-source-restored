package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.w;
import kotlin.reflect.jvm.internal.impl.util.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32343a;

    public static final class a extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32344b;

        public a(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i10);
            sb2.append(" value parameter");
            sb2.append(i10 > 1 ? "s" : "");
            super(sb2.toString(), null);
            this.f32344b = i10;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.p, kotlin.reflect.jvm.internal.impl.util.f
        public boolean check(@NotNull w functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() >= this.f32344b;
        }
    }

    public static final class b extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32345b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", null);
            this.f32345b = i10;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.p, kotlin.reflect.jvm.internal.impl.util.f
        public boolean check(@NotNull w functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() == this.f32345b;
        }
    }

    public static final class c extends p {

        @NotNull
        public static final c INSTANCE = new c();

        public c() {
            super("must have no value parameters", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.p, kotlin.reflect.jvm.internal.impl.util.f
        public boolean check(@NotNull w functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().isEmpty();
        }
    }

    public static final class d extends p {

        @NotNull
        public static final d INSTANCE = new d();

        public d() {
            super("must have a single value parameter", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.p, kotlin.reflect.jvm.internal.impl.util.f
        public boolean check(@NotNull w functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() == 1;
        }
    }

    public /* synthetic */ p(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.f
    public abstract /* synthetic */ boolean check(@NotNull w wVar);

    @Override // kotlin.reflect.jvm.internal.impl.util.f
    @NotNull
    public String getDescription() {
        return this.f32343a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.f
    public String invoke(@NotNull w wVar) {
        return f.a.invoke(this, wVar);
    }

    public p(String str) {
        this.f32343a = str;
    }
}
