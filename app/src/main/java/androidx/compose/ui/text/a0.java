package androidx.compose.ui.text;

import androidx.compose.ui.text.c;
import androidx.compose.ui.text.font.l;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f10261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f10262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o4.e f10266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutDirection f10267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m.b f10268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f10269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l.b f10270k;

    public /* synthetic */ a0(c cVar, f0 f0Var, List list, int i10, boolean z10, int i11, o4.e eVar, LayoutDirection layoutDirection, l.b bVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, f0Var, list, i10, z10, i11, eVar, layoutDirection, bVar, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-hu-1Yfo$default, reason: not valid java name */
    public static /* synthetic */ a0 m3297copyhu1Yfo$default(a0 a0Var, c cVar, f0 f0Var, List list, int i10, boolean z10, int i11, o4.e eVar, LayoutDirection layoutDirection, l.b bVar, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            cVar = a0Var.f10260a;
        }
        if ((i12 & 2) != 0) {
            f0Var = a0Var.f10261b;
        }
        if ((i12 & 4) != 0) {
            list = a0Var.f10262c;
        }
        if ((i12 & 8) != 0) {
            i10 = a0Var.f10263d;
        }
        if ((i12 & 16) != 0) {
            z10 = a0Var.f10264e;
        }
        if ((i12 & 32) != 0) {
            i11 = a0Var.f10265f;
        }
        if ((i12 & 64) != 0) {
            eVar = a0Var.f10266g;
        }
        if ((i12 & 128) != 0) {
            layoutDirection = a0Var.f10267h;
        }
        if ((i12 & 256) != 0) {
            bVar = a0Var.getResourceLoader();
        }
        if ((i12 & 512) != 0) {
            j10 = a0Var.f10269j;
        }
        long j11 = j10;
        LayoutDirection layoutDirection2 = layoutDirection;
        l.b bVar2 = bVar;
        int i13 = i11;
        o4.e eVar2 = eVar;
        boolean z11 = z10;
        List list2 = list;
        return a0Var.m3298copyhu1Yfo(cVar, f0Var, list2, i10, z11, i13, eVar2, layoutDirection2, bVar2, j11);
    }

    public static /* synthetic */ void getResourceLoader$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: copy-hu-1Yfo, reason: not valid java name */
    public final a0 m3298copyhu1Yfo(@NotNull c cVar, @NotNull f0 f0Var, @NotNull List<c.b> list, int i10, boolean z10, int i11, @NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection, @NotNull l.b bVar, long j10) {
        return new a0(cVar, f0Var, list, i10, z10, i11, eVar, layoutDirection, bVar, this.f10268i, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.areEqual(this.f10260a, a0Var.f10260a) && Intrinsics.areEqual(this.f10261b, a0Var.f10261b) && Intrinsics.areEqual(this.f10262c, a0Var.f10262c) && this.f10263d == a0Var.f10263d && this.f10264e == a0Var.f10264e && androidx.compose.ui.text.style.s.m3754equalsimpl0(this.f10265f, a0Var.f10265f) && Intrinsics.areEqual(this.f10266g, a0Var.f10266g) && this.f10267h == a0Var.f10267h && Intrinsics.areEqual(this.f10268i, a0Var.f10268i) && o4.b.m5576equalsimpl0(this.f10269j, a0Var.f10269j);
    }

    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long m3299getConstraintsmsEJaDk() {
        return this.f10269j;
    }

    @NotNull
    public final o4.e getDensity() {
        return this.f10266g;
    }

    @NotNull
    public final m.b getFontFamilyResolver() {
        return this.f10268i;
    }

    @NotNull
    public final LayoutDirection getLayoutDirection() {
        return this.f10267h;
    }

    public final int getMaxLines() {
        return this.f10263d;
    }

    /* JADX INFO: renamed from: getOverflow-gIe3tQ8, reason: not valid java name */
    public final int m3300getOverflowgIe3tQ8() {
        return this.f10265f;
    }

    @NotNull
    public final List<c.b> getPlaceholders() {
        return this.f10262c;
    }

    @NotNull
    public final l.b getResourceLoader() {
        l.b bVar = this.f10270k;
        return bVar == null ? d.Companion.from(this.f10268i) : bVar;
    }

    public final boolean getSoftWrap() {
        return this.f10264e;
    }

    @NotNull
    public final f0 getStyle() {
        return this.f10261b;
    }

    @NotNull
    public final c getText() {
        return this.f10260a;
    }

    public int hashCode() {
        return (((((((((((((((((this.f10260a.hashCode() * 31) + this.f10261b.hashCode()) * 31) + this.f10262c.hashCode()) * 31) + this.f10263d) * 31) + androidx.compose.animation.f.a(this.f10264e)) * 31) + androidx.compose.ui.text.style.s.m3755hashCodeimpl(this.f10265f)) * 31) + this.f10266g.hashCode()) * 31) + this.f10267h.hashCode()) * 31) + this.f10268i.hashCode()) * 31) + o4.b.m5585hashCodeimpl(this.f10269j);
    }

    @NotNull
    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f10260a) + ", style=" + this.f10261b + ", placeholders=" + this.f10262c + ", maxLines=" + this.f10263d + ", softWrap=" + this.f10264e + ", overflow=" + ((Object) androidx.compose.ui.text.style.s.m3756toStringimpl(this.f10265f)) + ", density=" + this.f10266g + ", layoutDirection=" + this.f10267h + ", fontFamilyResolver=" + this.f10268i + ", constraints=" + ((Object) o4.b.m5587toStringimpl(this.f10269j)) + ')';
    }

    public /* synthetic */ a0(c cVar, f0 f0Var, List list, int i10, boolean z10, int i11, o4.e eVar, LayoutDirection layoutDirection, m.b bVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, f0Var, list, i10, z10, i11, eVar, layoutDirection, bVar, j10);
    }

    public a0(c cVar, f0 f0Var, List list, int i10, boolean z10, int i11, o4.e eVar, LayoutDirection layoutDirection, l.b bVar, m.b bVar2, long j10) {
        this.f10260a = cVar;
        this.f10261b = f0Var;
        this.f10262c = list;
        this.f10263d = i10;
        this.f10264e = z10;
        this.f10265f = i11;
        this.f10266g = eVar;
        this.f10267h = layoutDirection;
        this.f10268i = bVar2;
        this.f10269j = j10;
        this.f10270k = bVar;
    }

    public a0(c cVar, f0 f0Var, List list, int i10, boolean z10, int i11, o4.e eVar, LayoutDirection layoutDirection, l.b bVar, long j10) {
        this(cVar, f0Var, list, i10, z10, i11, eVar, layoutDirection, bVar, androidx.compose.ui.text.font.i.createFontFamilyResolver(bVar), j10);
    }

    public a0(c cVar, f0 f0Var, List list, int i10, boolean z10, int i11, o4.e eVar, LayoutDirection layoutDirection, m.b bVar, long j10) {
        this(cVar, f0Var, list, i10, z10, i11, eVar, layoutDirection, (l.b) null, bVar, j10);
    }
}
