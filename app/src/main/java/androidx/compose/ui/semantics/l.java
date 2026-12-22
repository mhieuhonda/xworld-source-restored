package androidx.compose.ui.semantics;

import androidx.compose.ui.platform.b2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements s, Iterable, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10209a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10211c;

    public final void collapsePeer$ui_release(@NotNull l lVar) {
        if (lVar.f10210b) {
            this.f10210b = true;
        }
        if (lVar.f10211c) {
            this.f10211c = true;
        }
        for (Map.Entry entry : lVar.f10209a.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
            Object value = entry.getValue();
            if (!this.f10209a.containsKey(semanticsPropertyKey)) {
                this.f10209a.put(semanticsPropertyKey, value);
            } else if (value instanceof a) {
                Object obj = this.f10209a.get(semanticsPropertyKey);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                a aVar = (a) obj;
                Map map = this.f10209a;
                String label = aVar.getLabel();
                if (label == null) {
                    label = ((a) value).getLabel();
                }
                kotlin.f action = aVar.getAction();
                if (action == null) {
                    action = ((a) value).getAction();
                }
                map.put(semanticsPropertyKey, new a(label, action));
            }
        }
    }

    public final <T> boolean contains(@NotNull SemanticsPropertyKey semanticsPropertyKey) {
        return this.f10209a.containsKey(semanticsPropertyKey);
    }

    public final boolean containsImportantForAccessibility$ui_release() {
        Set setKeySet = this.f10209a.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((SemanticsPropertyKey) it.next()).isImportantForAccessibility$ui_release()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final l copy() {
        l lVar = new l();
        lVar.f10210b = this.f10210b;
        lVar.f10211c = this.f10211c;
        lVar.f10209a.putAll(this.f10209a);
        return lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f10209a, lVar.f10209a) && this.f10210b == lVar.f10210b && this.f10211c == lVar.f10211c;
    }

    public final <T> T get(@NotNull SemanticsPropertyKey semanticsPropertyKey) {
        T t10 = (T) this.f10209a.get(semanticsPropertyKey);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException("Key not present: " + semanticsPropertyKey + " - consider getOrElse or getOrNull");
    }

    public final <T> T getOrElse(@NotNull SemanticsPropertyKey semanticsPropertyKey, @NotNull Function0<? extends T> function0) {
        T t10 = (T) this.f10209a.get(semanticsPropertyKey);
        return t10 == null ? function0.invoke() : t10;
    }

    public final <T> T getOrElseNullable(@NotNull SemanticsPropertyKey semanticsPropertyKey, @NotNull Function0<? extends T> function0) {
        T t10 = (T) this.f10209a.get(semanticsPropertyKey);
        return t10 == null ? function0.invoke() : t10;
    }

    public int hashCode() {
        return (((this.f10209a.hashCode() * 31) + androidx.compose.animation.f.a(this.f10210b)) * 31) + androidx.compose.animation.f.a(this.f10211c);
    }

    public final boolean isClearingSemantics() {
        return this.f10211c;
    }

    public final boolean isMergingSemanticsOfDescendants() {
        return this.f10210b;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Map.Entry<SemanticsPropertyKey, Object>> iterator() {
        return this.f10209a.entrySet().iterator();
    }

    public final void mergeChild$ui_release(@NotNull l lVar) {
        for (Map.Entry entry : lVar.f10209a.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
            Object value = entry.getValue();
            Object obj = this.f10209a.get(semanticsPropertyKey);
            Intrinsics.checkNotNull(semanticsPropertyKey, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
            Object objMerge = semanticsPropertyKey.merge(obj, value);
            if (objMerge != null) {
                this.f10209a.put(semanticsPropertyKey, objMerge);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.semantics.s
    public <T> void set(@NotNull SemanticsPropertyKey semanticsPropertyKey, T t10) {
        if (!(t10 instanceof a) || !contains(semanticsPropertyKey)) {
            this.f10209a.put(semanticsPropertyKey, t10);
            return;
        }
        Object obj = this.f10209a.get(semanticsPropertyKey);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj;
        Map map = this.f10209a;
        a aVar2 = (a) t10;
        String label = aVar2.getLabel();
        if (label == null) {
            label = aVar.getLabel();
        }
        kotlin.f action = aVar2.getAction();
        if (action == null) {
            action = aVar.getAction();
        }
        map.put(semanticsPropertyKey, new a(label, action));
    }

    public final void setClearingSemantics(boolean z10) {
        this.f10211c = z10;
    }

    public final void setMergingSemanticsOfDescendants(boolean z10) {
        this.f10210b = z10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        if (this.f10210b) {
            sb2.append("");
            sb2.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.f10211c) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f10209a.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
            Object value = entry.getValue();
            sb2.append(str);
            sb2.append(semanticsPropertyKey.getName());
            sb2.append(" : ");
            sb2.append(value);
            str = ", ";
        }
        return b2.simpleIdentityToString(this, null) + "{ " + ((Object) sb2) + " }";
    }
}
