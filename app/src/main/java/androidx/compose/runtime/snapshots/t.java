package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;
import s3.j;

/* JADX INFO: loaded from: classes.dex */
public final class t implements c0, Map, KMutableMap {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f8303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f8304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f8305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f8306d;

    public static final class a extends e0 {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s3.j f8307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8308d;

        public a(@NotNull s3.j jVar) {
            this.f8307c = jVar;
        }

        @Override // androidx.compose.runtime.snapshots.e0
        public void assign(@NotNull e0 e0Var) {
            Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            a aVar = (a) e0Var;
            synchronized (u.f8309a) {
                this.f8307c = aVar.f8307c;
                this.f8308d = aVar.f8308d;
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // androidx.compose.runtime.snapshots.e0
        @NotNull
        public e0 create() {
            return new a(this.f8307c);
        }

        @NotNull
        public final s3.j getMap$runtime_release() {
            return this.f8307c;
        }

        public final int getModification$runtime_release() {
            return this.f8308d;
        }

        public final void setMap$runtime_release(@NotNull s3.j jVar) {
            this.f8307c = jVar;
        }

        public final void setModification$runtime_release(int i10) {
            this.f8308d = i10;
        }
    }

    public t() {
        s3.j jVarPersistentHashMapOf = s3.a.persistentHashMapOf();
        a aVar = new a(jVarPersistentHashMapOf);
        if (j.Companion.isInSnapshot()) {
            a aVar2 = new a(jVarPersistentHashMapOf);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.f8303a = aVar;
        this.f8304b = new n(this);
        this.f8305c = new o(this);
        this.f8306d = new q(this);
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    public static /* synthetic */ void getReadable$runtime_release$annotations() {
    }

    public final boolean all$runtime_release(@NotNull Function1<? super Map.Entry<Object, Object>, Boolean> function1) {
        Iterator it = ((s3.f) getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator();
        while (it.hasNext()) {
            if (!function1.invoke((Map.Entry) it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final boolean any$runtime_release(@NotNull Function1<? super Map.Entry<Object, Object>, Boolean> function1) {
        Iterator it = ((s3.f) getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator();
        while (it.hasNext()) {
            if (function1.invoke((Map.Entry) it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public void clear() {
        j current;
        e0 firstStateRecord = getFirstStateRecord();
        Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) SnapshotKt.current((a) firstStateRecord);
        aVar.getMap$runtime_release();
        s3.j jVarPersistentHashMapOf = s3.a.persistentHashMapOf();
        if (jVarPersistentHashMapOf != aVar.getMap$runtime_release()) {
            e0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            SnapshotKt.getSnapshotInitializer();
            synchronized (SnapshotKt.getLock()) {
                current = j.Companion.getCurrent();
                a aVar3 = (a) SnapshotKt.writableRecord(aVar2, this, current);
                synchronized (u.f8309a) {
                    aVar3.setMap$runtime_release(jVarPersistentHashMapOf);
                    aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                }
            }
            SnapshotKt.notifyWrite(current, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return getReadable$runtime_release().getMap$runtime_release().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return getReadable$runtime_release().getMap$runtime_release().containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return getReadable$runtime_release().getMap$runtime_release().get(obj);
    }

    @NotNull
    public final Map<Object, Object> getDebuggerDisplayValue() {
        e0 firstStateRecord = getFirstStateRecord();
        Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return ((a) SnapshotKt.current((a) firstStateRecord)).getMap$runtime_release();
    }

    @NotNull
    public Set<Map.Entry<Object, Object>> getEntries() {
        return this.f8304b;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    @NotNull
    public e0 getFirstStateRecord() {
        return this.f8303a;
    }

    @NotNull
    public Set<Object> getKeys() {
        return this.f8305c;
    }

    public final int getModification$runtime_release() {
        return getReadable$runtime_release().getModification$runtime_release();
    }

    @NotNull
    public final a getReadable$runtime_release() {
        e0 firstStateRecord = getFirstStateRecord();
        Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (a) SnapshotKt.readable((a) firstStateRecord, this);
    }

    public int getSize() {
        return getReadable$runtime_release().getMap$runtime_release().size();
    }

    @NotNull
    public Collection<Object> getValues() {
        return this.f8306d;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return getReadable$runtime_release().getMap$runtime_release().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public /* bridge */ /* synthetic */ e0 mergeRecords(@NotNull e0 e0Var, @NotNull e0 e0Var2, @NotNull e0 e0Var3) {
        return b0.a(this, e0Var, e0Var2, e0Var3);
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public void prependStateRecord(@NotNull e0 e0Var) {
        Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f8303a = (a) e0Var;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        s3.j map$runtime_release;
        int modification$runtime_release;
        Object objPut;
        j current;
        boolean z10;
        do {
            synchronized (u.f8309a) {
                e0 firstStateRecord = getFirstStateRecord();
                Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) SnapshotKt.current((a) firstStateRecord);
                map$runtime_release = aVar.getMap$runtime_release();
                modification$runtime_release = aVar.getModification$runtime_release();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(map$runtime_release);
            j.a aVarBuilder = map$runtime_release.builder();
            objPut = aVarBuilder.put(obj, obj2);
            s3.j jVarBuild = aVarBuilder.build();
            if (Intrinsics.areEqual(jVarBuild, map$runtime_release)) {
                break;
            }
            e0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            SnapshotKt.getSnapshotInitializer();
            synchronized (SnapshotKt.getLock()) {
                current = j.Companion.getCurrent();
                a aVar3 = (a) SnapshotKt.writableRecord(aVar2, this, current);
                synchronized (u.f8309a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setMap$runtime_release(jVarBuild);
                        z10 = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(current, this);
        } while (!z10);
        return objPut;
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<Object, Object> map) {
        s3.j map$runtime_release;
        int modification$runtime_release;
        j current;
        boolean z10;
        do {
            synchronized (u.f8309a) {
                e0 firstStateRecord = getFirstStateRecord();
                Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) SnapshotKt.current((a) firstStateRecord);
                map$runtime_release = aVar.getMap$runtime_release();
                modification$runtime_release = aVar.getModification$runtime_release();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(map$runtime_release);
            j.a aVarBuilder = map$runtime_release.builder();
            aVarBuilder.putAll(map);
            s3.j jVarBuild = aVarBuilder.build();
            if (Intrinsics.areEqual(jVarBuild, map$runtime_release)) {
                return;
            }
            e0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            SnapshotKt.getSnapshotInitializer();
            synchronized (SnapshotKt.getLock()) {
                current = j.Companion.getCurrent();
                a aVar3 = (a) SnapshotKt.writableRecord(aVar2, this, current);
                synchronized (u.f8309a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setMap$runtime_release(jVarBuild);
                        z10 = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(current, this);
        } while (!z10);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        s3.j map$runtime_release;
        int modification$runtime_release;
        Object objRemove;
        j current;
        boolean z10;
        do {
            synchronized (u.f8309a) {
                e0 firstStateRecord = getFirstStateRecord();
                Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) SnapshotKt.current((a) firstStateRecord);
                map$runtime_release = aVar.getMap$runtime_release();
                modification$runtime_release = aVar.getModification$runtime_release();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(map$runtime_release);
            j.a aVarBuilder = map$runtime_release.builder();
            objRemove = aVarBuilder.remove(obj);
            s3.j jVarBuild = aVarBuilder.build();
            if (Intrinsics.areEqual(jVarBuild, map$runtime_release)) {
                break;
            }
            e0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            SnapshotKt.getSnapshotInitializer();
            synchronized (SnapshotKt.getLock()) {
                current = j.Companion.getCurrent();
                a aVar3 = (a) SnapshotKt.writableRecord(aVar2, this, current);
                synchronized (u.f8309a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setMap$runtime_release(jVarBuild);
                        z10 = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(current, this);
        } while (!z10);
        return objRemove;
    }

    public final boolean removeIf$runtime_release(@NotNull Function1<? super Map.Entry<Object, Object>, Boolean> function1) {
        s3.j map$runtime_release;
        int modification$runtime_release;
        j current;
        boolean z10;
        boolean z11 = false;
        do {
            synchronized (u.f8309a) {
                try {
                    e0 firstStateRecord = getFirstStateRecord();
                    Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    a aVar = (a) SnapshotKt.current((a) firstStateRecord);
                    map$runtime_release = aVar.getMap$runtime_release();
                    modification$runtime_release = aVar.getModification$runtime_release();
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                } catch (Throwable th2) {
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th2;
                }
            }
            InlineMarker.finallyEnd(1);
            Intrinsics.checkNotNull(map$runtime_release);
            j.a aVarBuilder = map$runtime_release.builder();
            for (Map.Entry<Object, Object> entry : entrySet()) {
                if (function1.invoke(entry).booleanValue()) {
                    aVarBuilder.remove(entry.getKey());
                    z11 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            s3.j jVarBuild = aVarBuilder.build();
            if (Intrinsics.areEqual(jVarBuild, map$runtime_release)) {
                break;
            }
            e0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            SnapshotKt.getSnapshotInitializer();
            synchronized (SnapshotKt.getLock()) {
                try {
                    current = j.Companion.getCurrent();
                    a aVar3 = (a) SnapshotKt.writableRecord(aVar2, this, current);
                    synchronized (u.f8309a) {
                        try {
                            if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                                aVar3.setMap$runtime_release(jVarBuild);
                                aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            InlineMarker.finallyStart(1);
                        } finally {
                        }
                    }
                    InlineMarker.finallyEnd(1);
                    InlineMarker.finallyStart(1);
                } catch (Throwable th3) {
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th3;
                }
            }
            InlineMarker.finallyEnd(1);
            SnapshotKt.notifyWrite(current, this);
        } while (!z10);
        return z11;
    }

    public final boolean removeValue$runtime_release(Object obj) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Map.Entry) next).getValue(), obj)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public final Map<Object, Object> toMap() {
        return getReadable$runtime_release().getMap$runtime_release();
    }

    @NotNull
    public String toString() {
        e0 firstStateRecord = getFirstStateRecord();
        Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((a) SnapshotKt.current((a) firstStateRecord)).getMap$runtime_release() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }
}
