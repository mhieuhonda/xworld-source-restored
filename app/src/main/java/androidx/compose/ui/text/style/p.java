package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.x;
import o4.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f10734c = new p(0, 0, 3, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10736b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getNone$annotations() {
        }

        @NotNull
        public final p getNone() {
            return p.f10734c;
        }

        public a() {
        }
    }

    public /* synthetic */ p(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    /* JADX INFO: renamed from: copy-NB67dxo$default, reason: not valid java name */
    public static /* synthetic */ p m3735copyNB67dxo$default(p pVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = pVar.f10735a;
        }
        if ((i10 & 2) != 0) {
            j11 = pVar.f10736b;
        }
        return pVar.m3736copyNB67dxo(j10, j11);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-NB67dxo, reason: not valid java name */
    public final p m3736copyNB67dxo(long j10, long j11) {
        return new p(j10, j11, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return x.m5780equalsimpl0(this.f10735a, pVar.f10735a) && x.m5780equalsimpl0(this.f10736b, pVar.f10736b);
    }

    /* JADX INFO: renamed from: getFirstLine-XSAIIZE, reason: not valid java name */
    public final long m3737getFirstLineXSAIIZE() {
        return this.f10735a;
    }

    /* JADX INFO: renamed from: getRestLine-XSAIIZE, reason: not valid java name */
    public final long m3738getRestLineXSAIIZE() {
        return this.f10736b;
    }

    public int hashCode() {
        return (x.m5784hashCodeimpl(this.f10735a) * 31) + x.m5784hashCodeimpl(this.f10736b);
    }

    @NotNull
    public String toString() {
        return "TextIndent(firstLine=" + ((Object) x.m5790toStringimpl(this.f10735a)) + ", restLine=" + ((Object) x.m5790toStringimpl(this.f10736b)) + ')';
    }

    public p(long j10, long j11) {
        this.f10735a = j10;
        this.f10736b = j11;
    }

    public /* synthetic */ p(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? y.getSp(0) : j10, (i10 & 2) != 0 ? y.getSp(0) : j11, null);
    }
}
