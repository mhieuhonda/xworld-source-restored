package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final int $stable;

    @NotNull
    public static final k INSTANCE = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SemanticsPropertyKey f10184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SemanticsPropertyKey f10185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SemanticsPropertyKey f10186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SemanticsPropertyKey f10187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SemanticsPropertyKey f10188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SemanticsPropertyKey f10189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SemanticsPropertyKey f10190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SemanticsPropertyKey f10191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SemanticsPropertyKey f10192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SemanticsPropertyKey f10193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final SemanticsPropertyKey f10194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final SemanticsPropertyKey f10195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final SemanticsPropertyKey f10196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SemanticsPropertyKey f10197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final SemanticsPropertyKey f10198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final SemanticsPropertyKey f10199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final SemanticsPropertyKey f10200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final SemanticsPropertyKey f10201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final SemanticsPropertyKey f10202s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final SemanticsPropertyKey f10203t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SemanticsPropertyKey f10204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SemanticsPropertyKey f10205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SemanticsPropertyKey f10206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SemanticsPropertyKey f10207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SemanticsPropertyKey f10208y;

    static {
        SemanticsPropertiesKt$ActionPropertyKey$1 semanticsPropertiesKt$ActionPropertyKey$1 = new Function2<a, a, a>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
            @Override // kotlin.jvm.functions.Function2
            public final a invoke(a aVar, @NotNull a aVar2) {
                String label;
                kotlin.f action;
                if (aVar == null || (label = aVar.getLabel()) == null) {
                    label = aVar2.getLabel();
                }
                if (aVar == null || (action = aVar.getAction()) == null) {
                    action = aVar2.getAction();
                }
                return new a(label, action);
            }
        };
        f10184a = r.AccessibilityKey("GetTextLayoutResult", semanticsPropertiesKt$ActionPropertyKey$1);
        f10185b = r.AccessibilityKey("OnClick", semanticsPropertiesKt$ActionPropertyKey$1);
        f10186c = r.AccessibilityKey("OnLongClick", semanticsPropertiesKt$ActionPropertyKey$1);
        f10187d = r.AccessibilityKey("ScrollBy", semanticsPropertiesKt$ActionPropertyKey$1);
        f10188e = r.AccessibilityKey("ScrollToIndex", semanticsPropertiesKt$ActionPropertyKey$1);
        f10189f = r.AccessibilityKey("SetProgress", semanticsPropertiesKt$ActionPropertyKey$1);
        f10190g = r.AccessibilityKey("SetSelection", semanticsPropertiesKt$ActionPropertyKey$1);
        f10191h = r.AccessibilityKey("SetText", semanticsPropertiesKt$ActionPropertyKey$1);
        f10192i = r.AccessibilityKey("SetTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        f10193j = r.AccessibilityKey("ShowTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        f10194k = r.AccessibilityKey("ClearTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        f10195l = r.AccessibilityKey("InsertTextAtCursor", semanticsPropertiesKt$ActionPropertyKey$1);
        f10196m = r.AccessibilityKey("PerformImeAction", semanticsPropertiesKt$ActionPropertyKey$1);
        f10197n = r.AccessibilityKey("CopyText", semanticsPropertiesKt$ActionPropertyKey$1);
        f10198o = r.AccessibilityKey("CutText", semanticsPropertiesKt$ActionPropertyKey$1);
        f10199p = r.AccessibilityKey("PasteText", semanticsPropertiesKt$ActionPropertyKey$1);
        f10200q = r.AccessibilityKey("Expand", semanticsPropertiesKt$ActionPropertyKey$1);
        f10201r = r.AccessibilityKey("Collapse", semanticsPropertiesKt$ActionPropertyKey$1);
        f10202s = r.AccessibilityKey("Dismiss", semanticsPropertiesKt$ActionPropertyKey$1);
        f10203t = r.AccessibilityKey("RequestFocus", semanticsPropertiesKt$ActionPropertyKey$1);
        f10204u = r.AccessibilityKey("CustomActions");
        f10205v = r.AccessibilityKey("PageUp", semanticsPropertiesKt$ActionPropertyKey$1);
        f10206w = r.AccessibilityKey("PageLeft", semanticsPropertiesKt$ActionPropertyKey$1);
        f10207x = r.AccessibilityKey("PageDown", semanticsPropertiesKt$ActionPropertyKey$1);
        f10208y = r.AccessibilityKey("PageRight", semanticsPropertiesKt$ActionPropertyKey$1);
        $stable = 8;
    }

    @NotNull
    public final SemanticsPropertyKey getClearTextSubstitution() {
        return f10194k;
    }

    @NotNull
    public final SemanticsPropertyKey getCollapse() {
        return f10201r;
    }

    @NotNull
    public final SemanticsPropertyKey getCopyText() {
        return f10197n;
    }

    @NotNull
    public final SemanticsPropertyKey getCustomActions() {
        return f10204u;
    }

    @NotNull
    public final SemanticsPropertyKey getCutText() {
        return f10198o;
    }

    @NotNull
    public final SemanticsPropertyKey getDismiss() {
        return f10202s;
    }

    @NotNull
    public final SemanticsPropertyKey getExpand() {
        return f10200q;
    }

    @NotNull
    public final SemanticsPropertyKey getGetTextLayoutResult() {
        return f10184a;
    }

    @NotNull
    public final SemanticsPropertyKey getInsertTextAtCursor() {
        return f10195l;
    }

    @NotNull
    public final SemanticsPropertyKey getOnClick() {
        return f10185b;
    }

    @NotNull
    public final SemanticsPropertyKey getOnImeAction() {
        return f10196m;
    }

    @NotNull
    public final SemanticsPropertyKey getOnLongClick() {
        return f10186c;
    }

    @NotNull
    public final SemanticsPropertyKey getPageDown() {
        return f10207x;
    }

    @NotNull
    public final SemanticsPropertyKey getPageLeft() {
        return f10206w;
    }

    @NotNull
    public final SemanticsPropertyKey getPageRight() {
        return f10208y;
    }

    @NotNull
    public final SemanticsPropertyKey getPageUp() {
        return f10205v;
    }

    @NotNull
    public final SemanticsPropertyKey getPasteText() {
        return f10199p;
    }

    @NotNull
    public final SemanticsPropertyKey getRequestFocus() {
        return f10203t;
    }

    @NotNull
    public final SemanticsPropertyKey getScrollBy() {
        return f10187d;
    }

    @NotNull
    public final SemanticsPropertyKey getScrollToIndex() {
        return f10188e;
    }

    @NotNull
    public final SemanticsPropertyKey getSetProgress() {
        return f10189f;
    }

    @NotNull
    public final SemanticsPropertyKey getSetSelection() {
        return f10190g;
    }

    @NotNull
    public final SemanticsPropertyKey getSetText() {
        return f10191h;
    }

    @NotNull
    public final SemanticsPropertyKey getSetTextSubstitution() {
        return f10192i;
    }

    @NotNull
    public final SemanticsPropertyKey getShowTextSubstitution() {
        return f10193j;
    }
}
