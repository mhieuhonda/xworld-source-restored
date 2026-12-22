package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.l;
import androidx.compose.ui.text.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements l.a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.runtime.collection.b f6526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.runtime.collection.b f6527b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6531d;

        public a(int i10, int i11, int i12, int i13) {
            this.f6528a = i10;
            this.f6529b = i11;
            this.f6530c = i12;
            this.f6531d = i13;
        }

        public static /* synthetic */ a copy$default(a aVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = aVar.f6528a;
            }
            if ((i14 & 2) != 0) {
                i11 = aVar.f6529b;
            }
            if ((i14 & 4) != 0) {
                i12 = aVar.f6530c;
            }
            if ((i14 & 8) != 0) {
                i13 = aVar.f6531d;
            }
            return aVar.copy(i10, i11, i12, i13);
        }

        public final int component1() {
            return this.f6528a;
        }

        public final int component2() {
            return this.f6529b;
        }

        public final int component3() {
            return this.f6530c;
        }

        public final int component4() {
            return this.f6531d;
        }

        @NotNull
        public final a copy(int i10, int i11, int i12, int i13) {
            return new a(i10, i11, i12, i13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6528a == aVar.f6528a && this.f6529b == aVar.f6529b && this.f6530c == aVar.f6530c && this.f6531d == aVar.f6531d;
        }

        public final int getOriginalEnd() {
            return this.f6531d;
        }

        public final int getOriginalStart() {
            return this.f6530c;
        }

        public final int getPreEnd() {
            return this.f6529b;
        }

        public final int getPreStart() {
            return this.f6528a;
        }

        public int hashCode() {
            return (((((this.f6528a * 31) + this.f6529b) * 31) + this.f6530c) * 31) + this.f6531d;
        }

        public final void setOriginalEnd(int i10) {
            this.f6531d = i10;
        }

        public final void setOriginalStart(int i10) {
            this.f6530c = i10;
        }

        public final void setPreEnd(int i10) {
            this.f6529b = i10;
        }

        public final void setPreStart(int i10) {
            this.f6528a = i10;
        }

        @NotNull
        public String toString() {
            return "Change(preStart=" + this.f6528a + ", preEnd=" + this.f6529b + ", originalStart=" + this.f6530c + ", originalEnd=" + this.f6531d + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void a(a aVar, int i10, int i11, int i12) {
        int preEnd;
        if (this.f6527b.isEmpty()) {
            preEnd = 0;
        } else {
            a aVar2 = (a) this.f6527b.last();
            preEnd = aVar2.getPreEnd() - aVar2.getOriginalEnd();
        }
        if (aVar == null) {
            int i13 = i10 - preEnd;
            aVar = new a(i10, i11 + i12, i13, (i11 - i10) + i13);
        } else {
            if (aVar.getPreStart() > i10) {
                aVar.setPreStart(i10);
                aVar.setOriginalStart(i10);
            }
            if (i11 > aVar.getPreEnd()) {
                int preEnd2 = aVar.getPreEnd() - aVar.getOriginalEnd();
                aVar.setPreEnd(i11);
                aVar.setOriginalEnd(i11 - preEnd2);
            }
            aVar.setPreEnd(aVar.getPreEnd() + i12);
        }
        this.f6527b.add(aVar);
    }

    public final void clearChanges() {
        this.f6526a.clear();
    }

    @Override // androidx.compose.foundation.text2.input.l.a
    public int getChangeCount() {
        return this.f6526a.getSize();
    }

    @Override // androidx.compose.foundation.text2.input.l.a
    /* JADX INFO: renamed from: getOriginalRange--jx7JFs */
    public long mo1023getOriginalRangejx7JFs(int i10) {
        a aVar = (a) this.f6526a.getContent()[i10];
        return e0.TextRange(aVar.getOriginalStart(), aVar.getOriginalEnd());
    }

    @Override // androidx.compose.foundation.text2.input.l.a
    /* JADX INFO: renamed from: getRange--jx7JFs */
    public long mo1024getRangejx7JFs(int i10) {
        a aVar = (a) this.f6526a.getContent()[i10];
        return e0.TextRange(aVar.getPreStart(), aVar.getPreEnd());
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ChangeList(changes=[");
        androidx.compose.runtime.collection.b bVar = this.f6526a;
        int size = bVar.getSize();
        if (size > 0) {
            Object[] content = bVar.getContent();
            int i10 = 0;
            do {
                a aVar = (a) content[i10];
                sb2.append('(' + aVar.getOriginalStart() + kotlinx.serialization.json.internal.b.COMMA + aVar.getOriginalEnd() + ")->(" + aVar.getPreStart() + kotlinx.serialization.json.internal.b.COMMA + aVar.getPreEnd() + ')');
                if (i10 < getChangeCount() - 1) {
                    sb2.append(", ");
                }
                i10++;
            } while (i10 < size);
        }
        sb2.append("])");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void trackChange(int i10, int i11, int i12) {
        int preEnd;
        if (i10 == i11 && i12 == 0) {
            return;
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i13 = i12 - (iMax - iMin);
        a aVar = null;
        boolean z10 = false;
        for (int i14 = 0; i14 < this.f6526a.getSize(); i14++) {
            a aVar2 = (a) this.f6526a.getContent()[i14];
            int preStart = aVar2.getPreStart();
            if ((iMin > preStart || preStart > iMax) && (iMin > (preEnd = aVar2.getPreEnd()) || preEnd > iMax)) {
                if (aVar2.getPreStart() > iMax && !z10) {
                    a(aVar, iMin, iMax, i13);
                    z10 = true;
                }
                if (z10) {
                    aVar2.setPreStart(aVar2.getPreStart() + i13);
                    aVar2.setPreEnd(aVar2.getPreEnd() + i13);
                }
                this.f6527b.add(aVar2);
            } else if (aVar == null) {
                aVar = aVar2;
            } else {
                aVar.setPreEnd(aVar2.getPreEnd());
                aVar.setOriginalEnd(aVar2.getOriginalEnd());
            }
        }
        if (!z10) {
            a(aVar, iMin, iMax, i13);
        }
        androidx.compose.runtime.collection.b bVar = this.f6526a;
        this.f6526a = this.f6527b;
        this.f6527b = bVar;
        bVar.clear();
    }

    public d(d dVar) {
        androidx.compose.runtime.collection.b bVar;
        int size;
        int i10 = 0;
        this.f6526a = new androidx.compose.runtime.collection.b(new a[16], 0);
        this.f6527b = new androidx.compose.runtime.collection.b(new a[16], 0);
        if (dVar == null || (bVar = dVar.f6526a) == null || (size = bVar.getSize()) <= 0) {
            return;
        }
        Object[] content = bVar.getContent();
        do {
            a aVar = (a) content[i10];
            this.f6526a.add(new a(aVar.getPreStart(), aVar.getPreEnd(), aVar.getOriginalStart(), aVar.getOriginalEnd()));
            i10++;
        } while (i10 < size);
    }

    public /* synthetic */ d(d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : dVar);
    }
}
