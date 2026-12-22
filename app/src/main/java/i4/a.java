package i4;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f25598a = new HashMap();

    /* JADX INFO: renamed from: i4.a$a, reason: collision with other inner class name */
    public static final class C0391a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.compose.ui.graphics.vector.c f25599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25600b;

        public C0391a(@NotNull androidx.compose.ui.graphics.vector.c cVar, int i10) {
            this.f25599a = cVar;
            this.f25600b = i10;
        }

        public static /* synthetic */ C0391a copy$default(C0391a c0391a, androidx.compose.ui.graphics.vector.c cVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                cVar = c0391a.f25599a;
            }
            if ((i11 & 2) != 0) {
                i10 = c0391a.f25600b;
            }
            return c0391a.copy(cVar, i10);
        }

        @NotNull
        public final androidx.compose.ui.graphics.vector.c component1() {
            return this.f25599a;
        }

        public final int component2() {
            return this.f25600b;
        }

        @NotNull
        public final C0391a copy(@NotNull androidx.compose.ui.graphics.vector.c cVar, int i10) {
            return new C0391a(cVar, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0391a)) {
                return false;
            }
            C0391a c0391a = (C0391a) obj;
            return Intrinsics.areEqual(this.f25599a, c0391a.f25599a) && this.f25600b == c0391a.f25600b;
        }

        public final int getConfigFlags() {
            return this.f25600b;
        }

        @NotNull
        public final androidx.compose.ui.graphics.vector.c getImageVector() {
            return this.f25599a;
        }

        public int hashCode() {
            return (this.f25599a.hashCode() * 31) + this.f25600b;
        }

        @NotNull
        public String toString() {
            return "ImageVectorEntry(imageVector=" + this.f25599a + ", configFlags=" + this.f25600b + ')';
        }
    }

    public static final class b {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources.Theme f25601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25602b;

        public b(@NotNull Resources.Theme theme, int i10) {
            this.f25601a = theme;
            this.f25602b = i10;
        }

        public static /* synthetic */ b copy$default(b bVar, Resources.Theme theme, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                theme = bVar.f25601a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f25602b;
            }
            return bVar.copy(theme, i10);
        }

        @NotNull
        public final Resources.Theme component1() {
            return this.f25601a;
        }

        public final int component2() {
            return this.f25602b;
        }

        @NotNull
        public final b copy(@NotNull Resources.Theme theme, int i10) {
            return new b(theme, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f25601a, bVar.f25601a) && this.f25602b == bVar.f25602b;
        }

        public final int getId() {
            return this.f25602b;
        }

        @NotNull
        public final Resources.Theme getTheme() {
            return this.f25601a;
        }

        public int hashCode() {
            return (this.f25601a.hashCode() * 31) + this.f25602b;
        }

        @NotNull
        public String toString() {
            return "Key(theme=" + this.f25601a + ", id=" + this.f25602b + ')';
        }
    }

    public final void clear() {
        this.f25598a.clear();
    }

    public final C0391a get(@NotNull b bVar) {
        WeakReference weakReference = (WeakReference) this.f25598a.get(bVar);
        if (weakReference != null) {
            return (C0391a) weakReference.get();
        }
        return null;
    }

    public final void prune(int i10) {
        Iterator it = this.f25598a.entrySet().iterator();
        while (it.hasNext()) {
            C0391a c0391a = (C0391a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (c0391a == null || Configuration.needNewResources(i10, c0391a.getConfigFlags())) {
                it.remove();
            }
        }
    }

    public final void set(@NotNull b bVar, @NotNull C0391a c0391a) {
        this.f25598a.put(bVar, new WeakReference(c0391a));
    }
}
