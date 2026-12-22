package androidx.compose.foundation.text2.input;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.collections.e0;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n3.c f6653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1 f6654b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.t$a$a, reason: collision with other inner class name */
        public static final class C0106a implements androidx.compose.runtime.saveable.d {
            public static final int $stable;

            @NotNull
            public static final C0106a INSTANCE = new C0106a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final androidx.compose.runtime.saveable.d f6655a;

            /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.t$a$a$a, reason: collision with other inner class name */
            public static final class C0107a implements androidx.compose.runtime.saveable.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.saveable.d f6656a;

                public C0107a(androidx.compose.runtime.saveable.d dVar) {
                    this.f6656a = dVar;
                }

                @Override // androidx.compose.runtime.saveable.d
                @NotNull
                public n3.c restore(@NotNull Object obj) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    List list = (List) obj;
                    int iIntValue = ((Number) list.get(0)).intValue();
                    int iIntValue2 = ((Number) list.get(1)).intValue();
                    int iIntValue3 = ((Number) list.get(2)).intValue();
                    androidx.compose.runtime.saveable.d dVar = this.f6656a;
                    List listCreateListBuilder = e0.createListBuilder();
                    int i10 = 3;
                    while (i10 < iIntValue2 + 3) {
                        Object objRestore = dVar.restore(list.get(i10));
                        Intrinsics.checkNotNull(objRestore);
                        listCreateListBuilder.add(objRestore);
                        i10++;
                    }
                    List listBuild = e0.build(listCreateListBuilder);
                    androidx.compose.runtime.saveable.d dVar2 = this.f6656a;
                    List listCreateListBuilder2 = e0.createListBuilder();
                    while (i10 < iIntValue2 + iIntValue3 + 3) {
                        Object objRestore2 = dVar2.restore(list.get(i10));
                        Intrinsics.checkNotNull(objRestore2);
                        listCreateListBuilder2.add(objRestore2);
                        i10++;
                    }
                    return new n3.c(listBuild, e0.build(listCreateListBuilder2), iIntValue);
                }

                @Override // androidx.compose.runtime.saveable.d
                @NotNull
                public Object save(@NotNull androidx.compose.runtime.saveable.e eVar, @NotNull n3.c cVar) {
                    androidx.compose.runtime.saveable.d dVar = this.f6656a;
                    List listCreateListBuilder = e0.createListBuilder();
                    listCreateListBuilder.add(Integer.valueOf(cVar.f33390a));
                    listCreateListBuilder.add(Integer.valueOf(cVar.f33391b.size()));
                    listCreateListBuilder.add(Integer.valueOf(cVar.f33392c.size()));
                    SnapshotStateList snapshotStateList = cVar.f33391b;
                    int size = snapshotStateList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        listCreateListBuilder.add(dVar.save(eVar, snapshotStateList.get(i10)));
                    }
                    SnapshotStateList snapshotStateList2 = cVar.f33392c;
                    int size2 = snapshotStateList2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        listCreateListBuilder.add(dVar.save(eVar, snapshotStateList2.get(i11)));
                    }
                    return e0.build(listCreateListBuilder);
                }
            }

            static {
                c.a aVar = n3.c.Companion;
                f6655a = new C0107a(n3.a.Companion.getSaver());
                $stable = 8;
            }

            @Override // androidx.compose.runtime.saveable.d
            public t restore(@NotNull Object obj) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Object obj3 = list.get(1);
                n3.a aVar = obj2 != null ? (n3.a) n3.a.Companion.getSaver().restore(obj2) : null;
                androidx.compose.runtime.saveable.d dVar = f6655a;
                Intrinsics.checkNotNull(obj3);
                n3.c cVar = (n3.c) dVar.restore(obj3);
                Intrinsics.checkNotNull(cVar);
                return new t(aVar, cVar);
            }

            @Override // androidx.compose.runtime.saveable.d
            @NotNull
            public Object save(@NotNull androidx.compose.runtime.saveable.e eVar, @NotNull t tVar) {
                n3.a aVarB = tVar.b();
                return f0.listOf(aVarB != null ? n3.a.Companion.getSaver().save(eVar, aVarB) : null, f6655a.save(eVar, tVar.f6653a));
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final void a() {
        androidx.compose.runtime.snapshots.j jVarCreateNonObservableSnapshot = androidx.compose.runtime.snapshots.j.Companion.createNonObservableSnapshot();
        try {
            androidx.compose.runtime.snapshots.j jVarMakeCurrent = jVarCreateNonObservableSnapshot.makeCurrent();
            try {
                n3.a aVarB = b();
                if (aVarB != null) {
                    this.f6653a.record(aVarB);
                }
                c(null);
            } finally {
                jVarCreateNonObservableSnapshot.restoreCurrent(jVarMakeCurrent);
            }
        } finally {
            jVarCreateNonObservableSnapshot.dispose();
        }
    }

    public final n3.a b() {
        return (n3.a) this.f6654b.getValue();
    }

    public final void c(n3.a aVar) {
        this.f6654b.setValue(aVar);
    }

    public final void clearHistory() {
        c(null);
        this.f6653a.clearHistory();
    }

    public final boolean getCanRedo() {
        return this.f6653a.getCanRedo$foundation_release() && b() == null;
    }

    public final boolean getCanUndo() {
        return this.f6653a.getCanUndo$foundation_release() || b() != null;
    }

    public final void record(@NotNull n3.a aVar) {
        androidx.compose.runtime.snapshots.j jVarCreateNonObservableSnapshot = androidx.compose.runtime.snapshots.j.Companion.createNonObservableSnapshot();
        try {
            androidx.compose.runtime.snapshots.j jVarMakeCurrent = jVarCreateNonObservableSnapshot.makeCurrent();
            try {
                n3.a aVarB = b();
                if (aVarB == null) {
                    c(aVar);
                    return;
                }
                n3.a aVarMerge = u.merge(aVarB, aVar);
                if (aVarMerge != null) {
                    c(aVarMerge);
                } else {
                    a();
                    c(aVar);
                }
            } finally {
                jVarCreateNonObservableSnapshot.restoreCurrent(jVarMakeCurrent);
            }
        } finally {
            jVarCreateNonObservableSnapshot.dispose();
        }
    }

    public final void redo(@NotNull r rVar) {
        if (getCanRedo()) {
            n3.b.redo(rVar, (n3.a) this.f6653a.redo());
        }
    }

    public final void undo(@NotNull r rVar) {
        if (getCanUndo()) {
            a();
            n3.b.undo(rVar, (n3.a) this.f6653a.undo());
        }
    }

    public t(n3.a aVar, @NotNull n3.c cVar) {
        this.f6653a = cVar;
        this.f6654b = j3.mutableStateOf$default(aVar, null, 2, null);
    }

    public /* synthetic */ t(n3.a aVar, n3.c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? new n3.c(null, null, 100, 3, null) : cVar);
    }
}
