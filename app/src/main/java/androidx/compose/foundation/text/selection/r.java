package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.l;
import androidx.compose.foundation.text.selection.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface r {

    @NotNull
    public static final a Companion = a.f6373a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f6373a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f6374b = new r() { // from class: androidx.compose.foundation.text.selection.m
            @Override // androidx.compose.foundation.text.selection.r
            public final l adjust(u uVar) {
                return r.a.h(uVar);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final r f6375c = new r() { // from class: androidx.compose.foundation.text.selection.n
            @Override // androidx.compose.foundation.text.selection.r
            public final l adjust(u uVar) {
                return r.a.f(uVar);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final r f6376d = new r() { // from class: androidx.compose.foundation.text.selection.o
            @Override // androidx.compose.foundation.text.selection.r
            public final l adjust(u uVar) {
                return r.a.j(uVar);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final r f6377e = new r() { // from class: androidx.compose.foundation.text.selection.p
            @Override // androidx.compose.foundation.text.selection.r
            public final l adjust(u uVar) {
                return r.a.i(uVar);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final r f6378f = new r() { // from class: androidx.compose.foundation.text.selection.q
            @Override // androidx.compose.foundation.text.selection.r
            public final l adjust(u uVar) {
                return r.a.g(uVar);
            }
        };

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.r$a$a, reason: collision with other inner class name */
        public static final class C0091a implements androidx.compose.foundation.text.selection.b {
            public static final C0091a INSTANCE = new C0091a();

            @Override // androidx.compose.foundation.text.selection.b
            /* JADX INFO: renamed from: getBoundary-fzxv0v0 */
            public final long mo992getBoundaryfzxv0v0(@NotNull k kVar, int i10) {
                return androidx.compose.foundation.text.m.getParagraphBoundary(kVar.getInputText(), i10);
            }
        }

        public static final class b implements androidx.compose.foundation.text.selection.b {
            public static final b INSTANCE = new b();

            @Override // androidx.compose.foundation.text.selection.b
            /* JADX INFO: renamed from: getBoundary-fzxv0v0 */
            public final long mo992getBoundaryfzxv0v0(@NotNull k kVar, int i10) {
                return kVar.getTextLayoutResult().m3314getWordBoundaryjx7JFs(i10);
            }
        }

        public static final l f(u uVar) {
            return SelectionAdjustmentKt.ensureAtLeastOneChar(f6374b.adjust(uVar), uVar);
        }

        public static final l g(u uVar) {
            l.a end;
            l.a aVarG;
            l.a start;
            l.a end2;
            l previousSelection = uVar.getPreviousSelection();
            if (previousSelection == null) {
                return f6376d.adjust(uVar);
            }
            if (uVar.isStartHandle()) {
                end = previousSelection.getStart();
                aVarG = SelectionAdjustmentKt.g(uVar, uVar.getStartInfo(), end);
                end2 = previousSelection.getEnd();
                start = aVarG;
            } else {
                end = previousSelection.getEnd();
                aVarG = SelectionAdjustmentKt.g(uVar, uVar.getEndInfo(), end);
                start = previousSelection.getStart();
                end2 = aVarG;
            }
            if (Intrinsics.areEqual(aVarG, end)) {
                return previousSelection;
            }
            return SelectionAdjustmentKt.ensureAtLeastOneChar(new l(start, end2, uVar.getCrossStatus() == CrossStatus.CROSSED || (uVar.getCrossStatus() == CrossStatus.COLLAPSED && start.getOffset() > end2.getOffset())), uVar);
        }

        public static final l h(u uVar) {
            return new l(uVar.getStartInfo().anchorForOffset(uVar.getStartInfo().getRawStartHandleOffset()), uVar.getEndInfo().anchorForOffset(uVar.getEndInfo().getRawEndHandleOffset()), uVar.getCrossStatus() == CrossStatus.CROSSED);
        }

        public static final l i(u uVar) {
            return SelectionAdjustmentKt.a(uVar, C0091a.INSTANCE);
        }

        public static final l j(u uVar) {
            return SelectionAdjustmentKt.a(uVar, b.INSTANCE);
        }

        @NotNull
        public final r getCharacter() {
            return f6375c;
        }

        @NotNull
        public final r getCharacterWithWordAccelerate() {
            return f6378f;
        }

        @NotNull
        public final r getNone() {
            return f6374b;
        }

        @NotNull
        public final r getParagraph() {
            return f6377e;
        }

        @NotNull
        public final r getWord() {
            return f6376d;
        }
    }

    @NotNull
    l adjust(@NotNull u uVar);
}
