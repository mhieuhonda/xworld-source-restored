package androidx.compose.foundation.text.selection;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.b1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class MultiSelectionLayout implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f6259f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CrossStatus.values().length];
            try {
                iArr[CrossStatus.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CrossStatus.NOT_CROSSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CrossStatus.CROSSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MultiSelectionLayout(@NotNull Map<Long, Integer> map, @NotNull List<k> list, int i10, int i11, boolean z10, l lVar) {
        this.f6254a = map;
        this.f6255b = list;
        this.f6256c = i10;
        this.f6257d = i11;
        this.f6258e = z10;
        this.f6259f = lVar;
        if (list.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + he.e.EXTENSION_SEPARATOR).toString());
    }

    public final void a(Map map, l lVar, k kVar, int i10, int i11) {
        l lVarMakeSingleLayoutSelection = lVar.getHandlesCrossed() ? kVar.makeSingleLayoutSelection(i11, i10) : kVar.makeSingleLayoutSelection(i10, i11);
        if (i10 <= i11) {
            map.put(Long.valueOf(kVar.getSelectableId()), lVarMakeSingleLayoutSelection);
            return;
        }
        throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + lVarMakeSingleLayoutSelection).toString());
    }

    public final int b(long j10) {
        Object obj = this.f6254a.get(Long.valueOf(j10));
        if (obj != null) {
            return ((Number) obj).intValue();
        }
        throw new IllegalArgumentException(("Invalid selectableId: " + j10).toString());
    }

    public final boolean c(MultiSelectionLayout multiSelectionLayout) {
        if (getSize() != multiSelectionLayout.getSize()) {
            return true;
        }
        int size = this.f6255b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((k) this.f6255b.get(i10)).shouldRecomputeSelection((k) multiSelectionLayout.f6255b.get(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public Map<Long, l> createSubSelections(@NotNull final l lVar) {
        if (lVar.getStart().getSelectableId() != lVar.getEnd().getSelectableId()) {
            final Map mapCreateMapBuilder = b1.createMapBuilder();
            a(mapCreateMapBuilder, lVar, getFirstInfo(), (lVar.getHandlesCrossed() ? lVar.getEnd() : lVar.getStart()).getOffset(), getFirstInfo().getTextLength());
            forEachMiddleInfo(new Function1<k, Unit>() { // from class: androidx.compose.foundation.text.selection.MultiSelectionLayout$createSubSelections$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(k kVar) {
                    invoke2(kVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull k kVar) {
                    this.this$0.a(mapCreateMapBuilder, lVar, kVar, 0, kVar.getTextLength());
                }
            });
            a(mapCreateMapBuilder, lVar, getLastInfo(), 0, (lVar.getHandlesCrossed() ? lVar.getStart() : lVar.getEnd()).getOffset());
            return b1.build(mapCreateMapBuilder);
        }
        if ((lVar.getHandlesCrossed() && lVar.getStart().getOffset() >= lVar.getEnd().getOffset()) || (!lVar.getHandlesCrossed() && lVar.getStart().getOffset() <= lVar.getEnd().getOffset())) {
            return b1.mapOf(kotlin.m.to(Long.valueOf(lVar.getStart().getSelectableId()), lVar));
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + lVar).toString());
    }

    public final int d(int i10, boolean z10) {
        return (i10 - (!z10 ? 1 : 0)) / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e(int r4, boolean r5) {
        /*
            r3 = this;
            androidx.compose.foundation.text.selection.CrossStatus r0 = r3.getCrossStatus()
            int[] r1 = androidx.compose.foundation.text.selection.MultiSelectionLayout.a.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L17
            r2 = 2
            if (r0 == r2) goto L21
            r2 = 3
            if (r0 != r2) goto L1b
            if (r5 != 0) goto L19
        L17:
            r5 = r1
            goto L21
        L19:
            r5 = 0
            goto L21
        L1b:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L21:
            int r4 = r3.d(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.MultiSelectionLayout.e(int, boolean):int");
    }

    @Override // androidx.compose.foundation.text.selection.u
    public void forEachMiddleInfo(@NotNull Function1<? super k, Unit> function1) {
        int iB = b(getFirstInfo().getSelectableId());
        int iB2 = b(getLastInfo().getSelectableId());
        int i10 = iB + 1;
        if (i10 >= iB2) {
            return;
        }
        while (i10 < iB2) {
            function1.invoke(this.f6255b.get(i10));
            i10++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public CrossStatus getCrossStatus() {
        return getStartSlot() < getEndSlot() ? CrossStatus.NOT_CROSSED : getStartSlot() > getEndSlot() ? CrossStatus.CROSSED : ((k) this.f6255b.get(getStartSlot() / 2)).getRawCrossStatus();
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getCurrentInfo() {
        return isStartHandle() ? getStartInfo() : getEndInfo();
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getEndInfo() {
        return (k) this.f6255b.get(e(getEndSlot(), false));
    }

    @Override // androidx.compose.foundation.text.selection.u
    public int getEndSlot() {
        return this.f6257d;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getFirstInfo() {
        return getCrossStatus() == CrossStatus.CROSSED ? getEndInfo() : getStartInfo();
    }

    @NotNull
    public final List<k> getInfoList() {
        return this.f6255b;
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getLastInfo() {
        return getCrossStatus() == CrossStatus.CROSSED ? getStartInfo() : getEndInfo();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public l getPreviousSelection() {
        return this.f6259f;
    }

    @NotNull
    public final Map<Long, Integer> getSelectableIdToInfoListIndex() {
        return this.f6254a;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public int getSize() {
        return this.f6255b.size();
    }

    @Override // androidx.compose.foundation.text.selection.u
    @NotNull
    public k getStartInfo() {
        return (k) this.f6255b.get(e(getStartSlot(), true));
    }

    @Override // androidx.compose.foundation.text.selection.u
    public int getStartSlot() {
        return this.f6256c;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public boolean isStartHandle() {
        return this.f6258e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public boolean shouldRecomputeSelection(u uVar) {
        if (getPreviousSelection() == null || uVar == null || !(uVar instanceof MultiSelectionLayout)) {
            return true;
        }
        MultiSelectionLayout multiSelectionLayout = (MultiSelectionLayout) uVar;
        return (isStartHandle() == multiSelectionLayout.isStartHandle() && getStartSlot() == multiSelectionLayout.getStartSlot() && getEndSlot() == multiSelectionLayout.getEndSlot() && !c(multiSelectionLayout)) ? false : true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MultiSelectionLayout(isStartHandle=");
        sb2.append(isStartHandle());
        sb2.append(", startPosition=");
        boolean z10 = true;
        float f10 = 2;
        sb2.append((getStartSlot() + 1) / f10);
        sb2.append(", endPosition=");
        sb2.append((getEndSlot() + 1) / f10);
        sb2.append(", crossed=");
        sb2.append(getCrossStatus());
        sb2.append(", infos=");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("[\n\t");
        List list = this.f6255b;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            k kVar = (k) list.get(i10);
            if (z10) {
                z10 = false;
            } else {
                sb3.append(",\n\t");
            }
            StringBuilder sb4 = new StringBuilder();
            i10++;
            sb4.append(i10);
            sb4.append(" -> ");
            sb4.append(kVar);
            sb3.append(sb4.toString());
        }
        sb3.append("\n]");
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        sb2.append(string);
        sb2.append(')');
        return sb2.toString();
    }
}
