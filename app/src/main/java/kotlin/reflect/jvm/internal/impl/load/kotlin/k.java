package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31443a = new d(JvmPrimitiveType.BOOLEAN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f31444b = new d(JvmPrimitiveType.CHAR);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f31445c = new d(JvmPrimitiveType.BYTE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f31446d = new d(JvmPrimitiveType.SHORT);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f31447e = new d(JvmPrimitiveType.INT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f31448f = new d(JvmPrimitiveType.FLOAT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f31449g = new d(JvmPrimitiveType.LONG);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f31450h = new d(JvmPrimitiveType.DOUBLE);

    public static final class a extends k {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final k f31451i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull k elementType) {
            super(null);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            this.f31451i = elementType;
        }

        @NotNull
        public final k getElementType() {
            return this.f31451i;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d getBOOLEAN$descriptors_jvm() {
            return k.f31443a;
        }

        @NotNull
        public final d getBYTE$descriptors_jvm() {
            return k.f31445c;
        }

        @NotNull
        public final d getCHAR$descriptors_jvm() {
            return k.f31444b;
        }

        @NotNull
        public final d getDOUBLE$descriptors_jvm() {
            return k.f31450h;
        }

        @NotNull
        public final d getFLOAT$descriptors_jvm() {
            return k.f31448f;
        }

        @NotNull
        public final d getINT$descriptors_jvm() {
            return k.f31447e;
        }

        @NotNull
        public final d getLONG$descriptors_jvm() {
            return k.f31449g;
        }

        @NotNull
        public final d getSHORT$descriptors_jvm() {
            return k.f31446d;
        }

        public b() {
        }
    }

    public static final class c extends k {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f31452i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String internalName) {
            super(null);
            Intrinsics.checkNotNullParameter(internalName, "internalName");
            this.f31452i = internalName;
        }

        @NotNull
        public final String getInternalName() {
            return this.f31452i;
        }
    }

    public static final class d extends k {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final JvmPrimitiveType f31453i;

        public d(JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f31453i = jvmPrimitiveType;
        }

        public final JvmPrimitiveType getJvmPrimitiveType() {
            return this.f31453i;
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public String toString() {
        return m.INSTANCE.toString(this);
    }

    public k() {
    }
}
