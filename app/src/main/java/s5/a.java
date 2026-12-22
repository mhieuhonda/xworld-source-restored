package s5;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    @NotNull
    public static final C0657a Companion = new C0657a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f45470a = new LinkedHashMap();

    /* JADX INFO: renamed from: s5.a$a, reason: collision with other inner class name */
    public static final class C0657a {

        /* JADX INFO: renamed from: s5.a$a$a, reason: collision with other inner class name */
        public static final class C0658a implements c {
        }

        public /* synthetic */ C0657a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ <T> c Key() {
            Intrinsics.needClassReification();
            return new C0658a();
        }

        public C0657a() {
        }
    }

    public static final class b extends a {

        @NotNull
        public static final b INSTANCE = new b();

        @Override // s5.a
        public <T> T get(@NotNull c key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }
    }

    public interface c {
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && Intrinsics.areEqual(this.f45470a, ((a) obj).f45470a);
    }

    public abstract <T> T get(@NotNull c cVar);

    @NotNull
    public final Map<c, Object> getExtras$lifecycle_viewmodel_release() {
        return this.f45470a;
    }

    public int hashCode() {
        return this.f45470a.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreationExtras(extras=" + this.f45470a + ')';
    }
}
