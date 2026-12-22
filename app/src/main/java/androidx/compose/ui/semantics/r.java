package androidx.compose.ui.semantics;

import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.b0;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.input.w;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.m[] f10214a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(r.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    static {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsProperties.getStateDescription();
        semanticsProperties.getProgressBarRangeInfo();
        semanticsProperties.getPaneTitle();
        semanticsProperties.getLiveRegion();
        semanticsProperties.getFocused();
        semanticsProperties.getIsTraversalGroup();
        semanticsProperties.getIsTraversalGroup();
        semanticsProperties.getTraversalIndex();
        semanticsProperties.getHorizontalScrollAxisRange();
        semanticsProperties.getVerticalScrollAxisRange();
        semanticsProperties.getRole();
        semanticsProperties.getTestTag();
        semanticsProperties.getTextSubstitution();
        semanticsProperties.getIsShowingTextSubstitution();
        semanticsProperties.getEditableText();
        semanticsProperties.getTextSelectionRange();
        semanticsProperties.getImeAction();
        semanticsProperties.getSelected();
        semanticsProperties.getCollectionInfo();
        semanticsProperties.getCollectionItemInfo();
        semanticsProperties.getToggleableState();
        k.INSTANCE.getCustomActions();
    }

    @NotNull
    public static final <T> SemanticsPropertyKey AccessibilityKey(@NotNull String str) {
        return new SemanticsPropertyKey(str, true);
    }

    public static final Object a() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final void clearTextSubstitution(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getClearTextSubstitution(), new a(str, function0));
    }

    public static /* synthetic */ void clearTextSubstitution$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        clearTextSubstitution(sVar, str, function0);
    }

    public static final void collapse(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getCollapse(), new a(str, function0));
    }

    public static /* synthetic */ void collapse$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        collapse(sVar, str, function0);
    }

    public static final void copyText(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getCopyText(), new a(str, function0));
    }

    public static /* synthetic */ void copyText$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        copyText(sVar, str, function0);
    }

    public static final void cutText(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getCutText(), new a(str, function0));
    }

    public static /* synthetic */ void cutText$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        cutText(sVar, str, function0);
    }

    public static final void dialog(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getIsDialog(), Unit.INSTANCE);
    }

    public static final void disabled(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getDisabled(), Unit.INSTANCE);
    }

    public static final void dismiss(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getDismiss(), new a(str, function0));
    }

    public static /* synthetic */ void dismiss$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        dismiss(sVar, str, function0);
    }

    public static final void error(@NotNull s sVar, @NotNull String str) {
        sVar.set(SemanticsProperties.INSTANCE.getError(), str);
    }

    public static final void expand(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getExpand(), new a(str, function0));
    }

    public static /* synthetic */ void expand$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        expand(sVar, str, function0);
    }

    @NotNull
    public static final b getCollectionInfo(@NotNull s sVar) {
        return (b) SemanticsProperties.INSTANCE.getCollectionInfo().getValue(sVar, f10214a[18]);
    }

    @NotNull
    public static final c getCollectionItemInfo(@NotNull s sVar) {
        return (c) SemanticsProperties.INSTANCE.getCollectionItemInfo().getValue(sVar, f10214a[19]);
    }

    @NotNull
    public static final String getContentDescription(@NotNull s sVar) {
        return (String) a();
    }

    @NotNull
    public static final List<e> getCustomActions(@NotNull s sVar) {
        return (List) k.INSTANCE.getCustomActions().getValue(sVar, f10214a[21]);
    }

    @NotNull
    public static final androidx.compose.ui.text.c getEditableText(@NotNull s sVar) {
        return (androidx.compose.ui.text.c) SemanticsProperties.INSTANCE.getEditableText().getValue(sVar, f10214a[14]);
    }

    public static final boolean getFocused(@NotNull s sVar) {
        return ((Boolean) SemanticsProperties.INSTANCE.getFocused().getValue(sVar, f10214a[4])).booleanValue();
    }

    @NotNull
    public static final j getHorizontalScrollAxisRange(@NotNull s sVar) {
        return (j) SemanticsProperties.INSTANCE.getHorizontalScrollAxisRange().getValue(sVar, f10214a[8]);
    }

    public static final int getImeAction(@NotNull s sVar) {
        return ((w) SemanticsProperties.INSTANCE.getImeAction().getValue(sVar, f10214a[16])).m3521unboximpl();
    }

    public static /* synthetic */ void getImeAction$annotations(s sVar) {
    }

    public static final int getLiveRegion(@NotNull s sVar) {
        return ((g) SemanticsProperties.INSTANCE.getLiveRegion().getValue(sVar, f10214a[3])).m3242unboximpl();
    }

    @NotNull
    public static final String getPaneTitle(@NotNull s sVar) {
        return (String) SemanticsProperties.INSTANCE.getPaneTitle().getValue(sVar, f10214a[2]);
    }

    @NotNull
    public static final h getProgressBarRangeInfo(@NotNull s sVar) {
        return (h) SemanticsProperties.INSTANCE.getProgressBarRangeInfo().getValue(sVar, f10214a[1]);
    }

    public static final int getRole(@NotNull s sVar) {
        return ((i) SemanticsProperties.INSTANCE.getRole().getValue(sVar, f10214a[10])).m3250unboximpl();
    }

    public static final boolean getSelected(@NotNull s sVar) {
        return ((Boolean) SemanticsProperties.INSTANCE.getSelected().getValue(sVar, f10214a[17])).booleanValue();
    }

    @NotNull
    public static final String getStateDescription(@NotNull s sVar) {
        return (String) SemanticsProperties.INSTANCE.getStateDescription().getValue(sVar, f10214a[0]);
    }

    @NotNull
    public static final String getTestTag(@NotNull s sVar) {
        return (String) SemanticsProperties.INSTANCE.getTestTag().getValue(sVar, f10214a[11]);
    }

    @NotNull
    public static final androidx.compose.ui.text.c getText(@NotNull s sVar) {
        return (androidx.compose.ui.text.c) a();
    }

    public static final void getTextLayoutResult(@NotNull s sVar, String str, Function1<? super List<b0>, Boolean> function1) {
        sVar.set(k.INSTANCE.getGetTextLayoutResult(), new a(str, function1));
    }

    public static /* synthetic */ void getTextLayoutResult$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        getTextLayoutResult(sVar, str, function1);
    }

    public static final long getTextSelectionRange(@NotNull s sVar) {
        return ((d0) SemanticsProperties.INSTANCE.getTextSelectionRange().getValue(sVar, f10214a[15])).m3332unboximpl();
    }

    @NotNull
    public static final androidx.compose.ui.text.c getTextSubstitution(@NotNull s sVar) {
        return (androidx.compose.ui.text.c) SemanticsProperties.INSTANCE.getTextSubstitution().getValue(sVar, f10214a[12]);
    }

    @NotNull
    public static final ToggleableState getToggleableState(@NotNull s sVar) {
        return (ToggleableState) SemanticsProperties.INSTANCE.getToggleableState().getValue(sVar, f10214a[20]);
    }

    public static final float getTraversalIndex(@NotNull s sVar) {
        return ((Number) SemanticsProperties.INSTANCE.getTraversalIndex().getValue(sVar, f10214a[7])).floatValue();
    }

    @NotNull
    public static final j getVerticalScrollAxisRange(@NotNull s sVar) {
        return (j) SemanticsProperties.INSTANCE.getVerticalScrollAxisRange().getValue(sVar, f10214a[9]);
    }

    public static final void heading(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getHeading(), Unit.INSTANCE);
    }

    public static final void indexForKey(@NotNull s sVar, @NotNull Function1<Object, Integer> function1) {
        sVar.set(SemanticsProperties.INSTANCE.getIndexForKey(), function1);
    }

    public static final void insertTextAtCursor(@NotNull s sVar, String str, Function1<? super androidx.compose.ui.text.c, Boolean> function1) {
        sVar.set(k.INSTANCE.getInsertTextAtCursor(), new a(str, function1));
    }

    public static /* synthetic */ void insertTextAtCursor$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        insertTextAtCursor(sVar, str, function1);
    }

    public static final void invisibleToUser(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getInvisibleToUser(), Unit.INSTANCE);
    }

    public static final boolean isContainer(@NotNull s sVar) {
        return ((Boolean) SemanticsProperties.INSTANCE.getIsTraversalGroup().getValue(sVar, f10214a[5])).booleanValue();
    }

    public static /* synthetic */ void isContainer$annotations(s sVar) {
    }

    public static final boolean isShowingTextSubstitution(@NotNull s sVar) {
        return ((Boolean) SemanticsProperties.INSTANCE.getIsShowingTextSubstitution().getValue(sVar, f10214a[13])).booleanValue();
    }

    public static final boolean isTraversalGroup(@NotNull s sVar) {
        return ((Boolean) SemanticsProperties.INSTANCE.getIsTraversalGroup().getValue(sVar, f10214a[6])).booleanValue();
    }

    public static final void onClick(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getOnClick(), new a(str, function0));
    }

    public static /* synthetic */ void onClick$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        onClick(sVar, str, function0);
    }

    /* JADX INFO: renamed from: onImeAction-9UiTYpY, reason: not valid java name */
    public static final void m3258onImeAction9UiTYpY(@NotNull s sVar, int i10, String str, Function0<Boolean> function0) {
        sVar.set(SemanticsProperties.INSTANCE.getImeAction(), w.m3515boximpl(i10));
        sVar.set(k.INSTANCE.getOnImeAction(), new a(str, function0));
    }

    /* JADX INFO: renamed from: onImeAction-9UiTYpY$default, reason: not valid java name */
    public static /* synthetic */ void m3259onImeAction9UiTYpY$default(s sVar, int i10, String str, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        m3258onImeAction9UiTYpY(sVar, i10, str, function0);
    }

    public static final void onLongClick(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getOnLongClick(), new a(str, function0));
    }

    public static /* synthetic */ void onLongClick$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        onLongClick(sVar, str, function0);
    }

    public static final void pageDown(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getPageDown(), new a(str, function0));
    }

    public static /* synthetic */ void pageDown$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        pageDown(sVar, str, function0);
    }

    public static final void pageLeft(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getPageLeft(), new a(str, function0));
    }

    public static /* synthetic */ void pageLeft$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        pageLeft(sVar, str, function0);
    }

    public static final void pageRight(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getPageRight(), new a(str, function0));
    }

    public static /* synthetic */ void pageRight$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        pageRight(sVar, str, function0);
    }

    public static final void pageUp(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getPageUp(), new a(str, function0));
    }

    public static /* synthetic */ void pageUp$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        pageUp(sVar, str, function0);
    }

    public static final void password(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getPassword(), Unit.INSTANCE);
    }

    public static final void pasteText(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getPasteText(), new a(str, function0));
    }

    public static /* synthetic */ void pasteText$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        pasteText(sVar, str, function0);
    }

    public static final void popup(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getIsPopup(), Unit.INSTANCE);
    }

    public static final void requestFocus(@NotNull s sVar, String str, Function0<Boolean> function0) {
        sVar.set(k.INSTANCE.getRequestFocus(), new a(str, function0));
    }

    public static /* synthetic */ void requestFocus$default(s sVar, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        requestFocus(sVar, str, function0);
    }

    public static final void scrollBy(@NotNull s sVar, String str, Function2<? super Float, ? super Float, Boolean> function2) {
        sVar.set(k.INSTANCE.getScrollBy(), new a(str, function2));
    }

    public static /* synthetic */ void scrollBy$default(s sVar, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        scrollBy(sVar, str, function2);
    }

    public static final void scrollToIndex(@NotNull s sVar, String str, @NotNull Function1<? super Integer, Boolean> function1) {
        sVar.set(k.INSTANCE.getScrollToIndex(), new a(str, function1));
    }

    public static /* synthetic */ void scrollToIndex$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        scrollToIndex(sVar, str, function1);
    }

    public static final void selectableGroup(@NotNull s sVar) {
        sVar.set(SemanticsProperties.INSTANCE.getSelectableGroup(), Unit.INSTANCE);
    }

    public static final void setCollectionInfo(@NotNull s sVar, @NotNull b bVar) {
        SemanticsProperties.INSTANCE.getCollectionInfo().setValue(sVar, f10214a[18], bVar);
    }

    public static final void setCollectionItemInfo(@NotNull s sVar, @NotNull c cVar) {
        SemanticsProperties.INSTANCE.getCollectionItemInfo().setValue(sVar, f10214a[19], cVar);
    }

    public static final void setContainer(@NotNull s sVar, boolean z10) {
        SemanticsProperties.INSTANCE.getIsTraversalGroup().setValue(sVar, f10214a[5], Boolean.valueOf(z10));
    }

    public static final void setContentDescription(@NotNull s sVar, @NotNull String str) {
        sVar.set(SemanticsProperties.INSTANCE.getContentDescription(), e0.listOf(str));
    }

    public static final void setCustomActions(@NotNull s sVar, @NotNull List<e> list) {
        k.INSTANCE.getCustomActions().setValue(sVar, f10214a[21], list);
    }

    public static final void setEditableText(@NotNull s sVar, @NotNull androidx.compose.ui.text.c cVar) {
        SemanticsProperties.INSTANCE.getEditableText().setValue(sVar, f10214a[14], cVar);
    }

    public static final void setFocused(@NotNull s sVar, boolean z10) {
        SemanticsProperties.INSTANCE.getFocused().setValue(sVar, f10214a[4], Boolean.valueOf(z10));
    }

    public static final void setHorizontalScrollAxisRange(@NotNull s sVar, @NotNull j jVar) {
        SemanticsProperties.INSTANCE.getHorizontalScrollAxisRange().setValue(sVar, f10214a[8], jVar);
    }

    /* JADX INFO: renamed from: setImeAction-4L7nppU, reason: not valid java name */
    public static final void m3260setImeAction4L7nppU(@NotNull s sVar, int i10) {
        SemanticsProperties.INSTANCE.getImeAction().setValue(sVar, f10214a[16], w.m3515boximpl(i10));
    }

    /* JADX INFO: renamed from: setLiveRegion-hR3wRGc, reason: not valid java name */
    public static final void m3261setLiveRegionhR3wRGc(@NotNull s sVar, int i10) {
        SemanticsProperties.INSTANCE.getLiveRegion().setValue(sVar, f10214a[3], g.m3237boximpl(i10));
    }

    public static final void setPaneTitle(@NotNull s sVar, @NotNull String str) {
        SemanticsProperties.INSTANCE.getPaneTitle().setValue(sVar, f10214a[2], str);
    }

    public static final void setProgress(@NotNull s sVar, String str, Function1<? super Float, Boolean> function1) {
        sVar.set(k.INSTANCE.getSetProgress(), new a(str, function1));
    }

    public static /* synthetic */ void setProgress$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        setProgress(sVar, str, function1);
    }

    public static final void setProgressBarRangeInfo(@NotNull s sVar, @NotNull h hVar) {
        SemanticsProperties.INSTANCE.getProgressBarRangeInfo().setValue(sVar, f10214a[1], hVar);
    }

    /* JADX INFO: renamed from: setRole-kuIjeqM, reason: not valid java name */
    public static final void m3262setRolekuIjeqM(@NotNull s sVar, int i10) {
        SemanticsProperties.INSTANCE.getRole().setValue(sVar, f10214a[10], i.m3245boximpl(i10));
    }

    public static final void setSelected(@NotNull s sVar, boolean z10) {
        SemanticsProperties.INSTANCE.getSelected().setValue(sVar, f10214a[17], Boolean.valueOf(z10));
    }

    public static final void setSelection(@NotNull s sVar, String str, ub.n nVar) {
        sVar.set(k.INSTANCE.getSetSelection(), new a(str, nVar));
    }

    public static /* synthetic */ void setSelection$default(s sVar, String str, ub.n nVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        setSelection(sVar, str, nVar);
    }

    public static final void setShowingTextSubstitution(@NotNull s sVar, boolean z10) {
        SemanticsProperties.INSTANCE.getIsShowingTextSubstitution().setValue(sVar, f10214a[13], Boolean.valueOf(z10));
    }

    public static final void setStateDescription(@NotNull s sVar, @NotNull String str) {
        SemanticsProperties.INSTANCE.getStateDescription().setValue(sVar, f10214a[0], str);
    }

    public static final void setTestTag(@NotNull s sVar, @NotNull String str) {
        SemanticsProperties.INSTANCE.getTestTag().setValue(sVar, f10214a[11], str);
    }

    public static final void setText(@NotNull s sVar, @NotNull androidx.compose.ui.text.c cVar) {
        sVar.set(SemanticsProperties.INSTANCE.getText(), e0.listOf(cVar));
    }

    public static /* synthetic */ void setText$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        setText(sVar, str, function1);
    }

    /* JADX INFO: renamed from: setTextSelectionRange-FDrldGo, reason: not valid java name */
    public static final void m3263setTextSelectionRangeFDrldGo(@NotNull s sVar, long j10) {
        SemanticsProperties.INSTANCE.getTextSelectionRange().setValue(sVar, f10214a[15], d0.m3316boximpl(j10));
    }

    public static final void setTextSubstitution(@NotNull s sVar, @NotNull androidx.compose.ui.text.c cVar) {
        SemanticsProperties.INSTANCE.getTextSubstitution().setValue(sVar, f10214a[12], cVar);
    }

    public static /* synthetic */ void setTextSubstitution$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        setTextSubstitution(sVar, str, function1);
    }

    public static final void setToggleableState(@NotNull s sVar, @NotNull ToggleableState toggleableState) {
        SemanticsProperties.INSTANCE.getToggleableState().setValue(sVar, f10214a[20], toggleableState);
    }

    public static final void setTraversalGroup(@NotNull s sVar, boolean z10) {
        SemanticsProperties.INSTANCE.getIsTraversalGroup().setValue(sVar, f10214a[6], Boolean.valueOf(z10));
    }

    public static final void setTraversalIndex(@NotNull s sVar, float f10) {
        SemanticsProperties.INSTANCE.getTraversalIndex().setValue(sVar, f10214a[7], Float.valueOf(f10));
    }

    public static final void setVerticalScrollAxisRange(@NotNull s sVar, @NotNull j jVar) {
        SemanticsProperties.INSTANCE.getVerticalScrollAxisRange().setValue(sVar, f10214a[9], jVar);
    }

    public static final void showTextSubstitution(@NotNull s sVar, String str, Function1<? super Boolean, Boolean> function1) {
        sVar.set(k.INSTANCE.getShowTextSubstitution(), new a(str, function1));
    }

    public static /* synthetic */ void showTextSubstitution$default(s sVar, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        showTextSubstitution(sVar, str, function1);
    }

    @NotNull
    public static final <T> SemanticsPropertyKey AccessibilityKey(@NotNull String str, @NotNull Function2<? super T, ? super T, ? extends T> function2) {
        return new SemanticsPropertyKey(str, true, function2);
    }

    public static final void setText(@NotNull s sVar, String str, Function1<? super androidx.compose.ui.text.c, Boolean> function1) {
        sVar.set(k.INSTANCE.getSetText(), new a(str, function1));
    }

    public static final void setTextSubstitution(@NotNull s sVar, String str, Function1<? super androidx.compose.ui.text.c, Boolean> function1) {
        sVar.set(k.INSTANCE.getSetTextSubstitution(), new a(str, function1));
    }
}
