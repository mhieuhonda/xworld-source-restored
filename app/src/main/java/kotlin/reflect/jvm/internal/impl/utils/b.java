package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    public static class a extends AbstractC0463b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f32354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean[] f32355b;

        public a(Function1 function1, boolean[] zArr) {
            this.f32354a = function1;
            this.f32355b = zArr;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.AbstractC0463b, kotlin.reflect.jvm.internal.impl.utils.b.e
        public boolean beforeChildren(N n10) {
            if (((Boolean) this.f32354a.invoke(n10)).booleanValue()) {
                this.f32355b[0] = true;
            }
            return !this.f32355b[0];
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.AbstractC0463b, kotlin.reflect.jvm.internal.impl.utils.b.e
        public Boolean result() {
            return Boolean.valueOf(this.f32355b[0]);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.utils.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0463b implements e {
        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        public void afterChildren(Object obj) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        public boolean beforeChildren(Object obj) {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        public abstract /* synthetic */ Object result();
    }

    public static abstract class c extends AbstractC0463b {

        @NotNull
        protected final Iterable<Object> result;

        public c(@NotNull Iterable<Object> iterable) {
            if (iterable == null) {
                a(0);
            }
            this.result = iterable;
        }

        public static /* synthetic */ void a(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "result";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            } else {
                objArr[1] = "result";
            }
            if (i10 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.AbstractC0463b, kotlin.reflect.jvm.internal.impl.utils.b.e
        @NotNull
        public Iterable<Object> result() {
            Iterable<Object> iterable = this.result;
            if (iterable == null) {
                a(1);
            }
            return iterable;
        }
    }

    public interface d {
        @NotNull
        Iterable<Object> getNeighbors(Object obj);
    }

    public interface e {
        void afterChildren(Object obj);

        boolean beforeChildren(Object obj);

        Object result();
    }

    public static abstract class f extends c {
        public f() {
            super(new LinkedList());
        }
    }

    public interface g {
        boolean checkAndMarkVisited(Object obj);
    }

    public static class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set f32356a;

        public h() {
            this(new HashSet());
        }

        public static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.g
        public boolean checkAndMarkVisited(Object obj) {
            return this.f32356a.add(obj);
        }

        public h(@NotNull Set<Object> set) {
            if (set == null) {
                a(0);
            }
            this.f32356a = set;
        }
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i10) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static <N, R> R dfs(@NotNull Collection<N> collection, @NotNull d dVar, @NotNull g gVar, @NotNull e eVar) {
        if (collection == null) {
            a(0);
        }
        if (dVar == null) {
            a(1);
        }
        if (gVar == null) {
            a(2);
        }
        if (eVar == null) {
            a(3);
        }
        Iterator<N> it = collection.iterator();
        while (it.hasNext()) {
            doDfs(it.next(), dVar, gVar, eVar);
        }
        return (R) eVar.result();
    }

    public static <N> void doDfs(@NotNull N n10, @NotNull d dVar, @NotNull g gVar, @NotNull e eVar) {
        if (n10 == null) {
            a(22);
        }
        if (dVar == null) {
            a(23);
        }
        if (gVar == null) {
            a(24);
        }
        if (eVar == null) {
            a(25);
        }
        if (gVar.checkAndMarkVisited(n10) && eVar.beforeChildren(n10)) {
            Iterator<Object> it = dVar.getNeighbors(n10).iterator();
            while (it.hasNext()) {
                doDfs(it.next(), dVar, gVar, eVar);
            }
            eVar.afterChildren(n10);
        }
    }

    public static <N> Boolean ifAny(@NotNull Collection<N> collection, @NotNull d dVar, @NotNull Function1<N, Boolean> function1) {
        if (collection == null) {
            a(7);
        }
        if (dVar == null) {
            a(8);
        }
        if (function1 == null) {
            a(9);
        }
        return (Boolean) dfs(collection, dVar, new a(function1, new boolean[1]));
    }

    public static <N, R> R dfs(@NotNull Collection<N> collection, @NotNull d dVar, @NotNull e eVar) {
        if (collection == null) {
            a(4);
        }
        if (dVar == null) {
            a(5);
        }
        if (eVar == null) {
            a(6);
        }
        return (R) dfs(collection, dVar, new h(), eVar);
    }
}
