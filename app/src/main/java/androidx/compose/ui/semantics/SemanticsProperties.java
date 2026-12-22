package androidx.compose.ui.semantics;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SemanticsProperties {

    @NotNull
    public static final SemanticsProperties INSTANCE = new SemanticsProperties();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SemanticsPropertyKey f10123a = r.AccessibilityKey("ContentDescription", new Function2<List<? extends String>, List<? extends String>, List<? extends String>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list, List<? extends String> list2) {
            return invoke2((List<String>) list, (List<String>) list2);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final List<String> invoke2(List<String> list, @NotNull List<String> list2) {
            List<String> mutableList;
            if (list == null || (mutableList = p0.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SemanticsPropertyKey f10124b = r.AccessibilityKey("StateDescription");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SemanticsPropertyKey f10125c = r.AccessibilityKey("ProgressBarRangeInfo");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SemanticsPropertyKey f10126d = r.AccessibilityKey("PaneTitle", new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1
        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, @NotNull String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SemanticsPropertyKey f10127e = r.AccessibilityKey("SelectableGroup");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SemanticsPropertyKey f10128f = r.AccessibilityKey("CollectionInfo");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SemanticsPropertyKey f10129g = r.AccessibilityKey("CollectionItemInfo");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SemanticsPropertyKey f10130h = r.AccessibilityKey("Heading");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SemanticsPropertyKey f10131i = r.AccessibilityKey("Disabled");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SemanticsPropertyKey f10132j = r.AccessibilityKey("LiveRegion");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final SemanticsPropertyKey f10133k = r.AccessibilityKey("Focused");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final SemanticsPropertyKey f10134l = r.AccessibilityKey("IsTraversalGroup");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final SemanticsPropertyKey f10135m = new SemanticsPropertyKey("InvisibleToUser", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Unit unit, @NotNull Unit unit2) {
            return unit;
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SemanticsPropertyKey f10136n = r.AccessibilityKey("TraversalIndex", new Function2<Float, Float, Float>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1
        public final Float invoke(Float f10, float f11) {
            return f10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Float invoke(Float f10, Float f11) {
            return invoke(f10, f11.floatValue());
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final SemanticsPropertyKey f10137o = r.AccessibilityKey("HorizontalScrollAxisRange");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final SemanticsPropertyKey f10138p = r.AccessibilityKey("VerticalScrollAxisRange");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final SemanticsPropertyKey f10139q = r.AccessibilityKey("IsPopup", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Unit unit, @NotNull Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final SemanticsPropertyKey f10140r = r.AccessibilityKey("IsDialog", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Unit unit, @NotNull Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final SemanticsPropertyKey f10141s = r.AccessibilityKey("Role", new Function2<i, i, i>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Role$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ i invoke(i iVar, i iVar2) {
            return m3236invokeqtAw6s(iVar, iVar2.m3250unboximpl());
        }

        /* JADX INFO: renamed from: invoke-qtA-w6s, reason: not valid java name */
        public final i m3236invokeqtAw6s(i iVar, int i10) {
            return iVar;
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final SemanticsPropertyKey f10142t = new SemanticsPropertyKey("TestTag", false, new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TestTag$1
        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, @NotNull String str2) {
            return str;
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SemanticsPropertyKey f10143u = r.AccessibilityKey("Text", new Function2<List<? extends androidx.compose.ui.text.c>, List<? extends androidx.compose.ui.text.c>, List<? extends androidx.compose.ui.text.c>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Text$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ List<? extends androidx.compose.ui.text.c> invoke(List<? extends androidx.compose.ui.text.c> list, List<? extends androidx.compose.ui.text.c> list2) {
            return invoke2((List<androidx.compose.ui.text.c>) list, (List<androidx.compose.ui.text.c>) list2);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final List<androidx.compose.ui.text.c> invoke2(List<androidx.compose.ui.text.c> list, @NotNull List<androidx.compose.ui.text.c> list2) {
            List<androidx.compose.ui.text.c> mutableList;
            if (list == null || (mutableList = p0.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SemanticsPropertyKey f10144v = new SemanticsPropertyKey("TextSubstitution", null, 2, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SemanticsPropertyKey f10145w = new SemanticsPropertyKey("IsShowingTextSubstitution", null, 2, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SemanticsPropertyKey f10146x = r.AccessibilityKey("EditableText");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SemanticsPropertyKey f10147y = r.AccessibilityKey("TextSelectionRange");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SemanticsPropertyKey f10148z = r.AccessibilityKey("ImeAction");
    public static final SemanticsPropertyKey A = r.AccessibilityKey("Selected");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SemanticsPropertyKey f10120B = r.AccessibilityKey("ToggleableState");
    public static final SemanticsPropertyKey C = r.AccessibilityKey("Password");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final SemanticsPropertyKey f10121D = r.AccessibilityKey("Error");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final SemanticsPropertyKey f10122E = new SemanticsPropertyKey("IndexForKey", null, 2, null);
    public static final int $stable = 8;

    public static /* synthetic */ void getInvisibleToUser$annotations() {
    }

    public static /* synthetic */ void getIsContainer$annotations() {
    }

    @NotNull
    public final SemanticsPropertyKey getCollectionInfo() {
        return f10128f;
    }

    @NotNull
    public final SemanticsPropertyKey getCollectionItemInfo() {
        return f10129g;
    }

    @NotNull
    public final SemanticsPropertyKey getContentDescription() {
        return f10123a;
    }

    @NotNull
    public final SemanticsPropertyKey getDisabled() {
        return f10131i;
    }

    @NotNull
    public final SemanticsPropertyKey getEditableText() {
        return f10146x;
    }

    @NotNull
    public final SemanticsPropertyKey getError() {
        return f10121D;
    }

    @NotNull
    public final SemanticsPropertyKey getFocused() {
        return f10133k;
    }

    @NotNull
    public final SemanticsPropertyKey getHeading() {
        return f10130h;
    }

    @NotNull
    public final SemanticsPropertyKey getHorizontalScrollAxisRange() {
        return f10137o;
    }

    @NotNull
    public final SemanticsPropertyKey getImeAction() {
        return f10148z;
    }

    @NotNull
    public final SemanticsPropertyKey getIndexForKey() {
        return f10122E;
    }

    @NotNull
    public final SemanticsPropertyKey getInvisibleToUser() {
        return f10135m;
    }

    @NotNull
    public final SemanticsPropertyKey getIsContainer() {
        return f10134l;
    }

    @NotNull
    public final SemanticsPropertyKey getIsDialog() {
        return f10140r;
    }

    @NotNull
    public final SemanticsPropertyKey getIsPopup() {
        return f10139q;
    }

    @NotNull
    public final SemanticsPropertyKey getIsShowingTextSubstitution() {
        return f10145w;
    }

    @NotNull
    public final SemanticsPropertyKey getIsTraversalGroup() {
        return f10134l;
    }

    @NotNull
    public final SemanticsPropertyKey getLiveRegion() {
        return f10132j;
    }

    @NotNull
    public final SemanticsPropertyKey getPaneTitle() {
        return f10126d;
    }

    @NotNull
    public final SemanticsPropertyKey getPassword() {
        return C;
    }

    @NotNull
    public final SemanticsPropertyKey getProgressBarRangeInfo() {
        return f10125c;
    }

    @NotNull
    public final SemanticsPropertyKey getRole() {
        return f10141s;
    }

    @NotNull
    public final SemanticsPropertyKey getSelectableGroup() {
        return f10127e;
    }

    @NotNull
    public final SemanticsPropertyKey getSelected() {
        return A;
    }

    @NotNull
    public final SemanticsPropertyKey getStateDescription() {
        return f10124b;
    }

    @NotNull
    public final SemanticsPropertyKey getTestTag() {
        return f10142t;
    }

    @NotNull
    public final SemanticsPropertyKey getText() {
        return f10143u;
    }

    @NotNull
    public final SemanticsPropertyKey getTextSelectionRange() {
        return f10147y;
    }

    @NotNull
    public final SemanticsPropertyKey getTextSubstitution() {
        return f10144v;
    }

    @NotNull
    public final SemanticsPropertyKey getToggleableState() {
        return f10120B;
    }

    @NotNull
    public final SemanticsPropertyKey getTraversalIndex() {
        return f10136n;
    }

    @NotNull
    public final SemanticsPropertyKey getVerticalScrollAxisRange() {
        return f10138p;
    }
}
