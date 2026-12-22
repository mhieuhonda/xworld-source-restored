package androidx.compose.foundation.text.selection;

import java.util.Map;
import kotlin.Unit;
import kotlin.collections.b1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z implements u {

    @NotNull
    public static final a Companion = new a(null);
    public static final long DEFAULT_SELECTABLE_ID = 1;
    public static final int DEFAULT_SLOT = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f6403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f6404e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public z(boolean z10, int i10, int i11, l lVar, @NotNull k kVar) {
        this.f6400a = z10;
        this.f6401b = i10;
        this.f6402c = i11;
        this.f6403d = lVar;
        this.f6404e = kVar;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public Map<Long, l> createSubSelections(@NotNull l lVar) {
        if ((lVar.getHandlesCrossed() && lVar.getStart().getOffset() >= lVar.getEnd().getOffset()) || (!lVar.getHandlesCrossed() && lVar.getStart().getOffset() <= lVar.getEnd().getOffset())) {
            return b1.mapOf(kotlin.m.to(Long.valueOf(this.f6404e.getSelectableId()), lVar));
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + lVar).toString());
    }

    @Override // androidx.compose.foundation.text.selection.u
    public void forEachMiddleInfo(@NotNull Function1<? super k, Unit> function1) {
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public CrossStatus getCrossStatus() {
        return this.f6404e.getRawCrossStatus();
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getCurrentInfo() {
        return this.f6404e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getEndInfo() {
        return this.f6404e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public int getEndSlot() {
        return this.f6402c;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getFirstInfo() {
        return this.f6404e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getLastInfo() {
        return this.f6404e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public l getPreviousSelection() {
        return this.f6403d;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public int getSize() {
        return 1;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getStartInfo() {
        return this.f6404e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public int getStartSlot() {
        return this.f6401b;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public boolean isStartHandle() {
        return this.f6400a;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public boolean shouldRecomputeSelection(u uVar) {
        if (getPreviousSelection() == null || uVar == null || !(uVar instanceof z)) {
            return true;
        }
        z zVar = (z) uVar;
        return isStartHandle() != zVar.isStartHandle() || this.f6404e.shouldRecomputeSelection(zVar.f6404e);
    }

    @NotNull
    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + isStartHandle() + ", crossed=" + getCrossStatus() + ", info=\n\t" + this.f6404e + ')';
    }
}
