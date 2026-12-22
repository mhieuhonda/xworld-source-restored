package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.w;
import kotlin.reflect.jvm.internal.impl.util.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32337a;

    public static final class a extends j {

        @NotNull
        public static final a INSTANCE = new a();

        public a() {
            super("must be a member function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.j, kotlin.reflect.jvm.internal.impl.util.f
        public boolean check(@NotNull w functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getDispatchReceiverParameter() != null;
        }
    }

    public static final class b extends j {

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super("must be a member or an extension function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.j, kotlin.reflect.jvm.internal.impl.util.f
        public boolean check(@NotNull w functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.getDispatchReceiverParameter() == null && functionDescriptor.getExtensionReceiverParameter() == null) ? false : true;
        }
    }

    public /* synthetic */ j(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.f
    public abstract /* synthetic */ boolean check(@NotNull w wVar);

    @Override // kotlin.reflect.jvm.internal.impl.util.f
    @NotNull
    public String getDescription() {
        return this.f32337a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.f
    public String invoke(@NotNull w wVar) {
        return f.a.invoke(this, wVar);
    }

    public j(String str) {
        this.f32337a = str;
    }
}
