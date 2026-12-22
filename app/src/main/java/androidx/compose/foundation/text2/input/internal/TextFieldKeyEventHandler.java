package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.ui.platform.c5;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldKeyEventHandler {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f6496a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.text.b f6497b = new androidx.compose.foundation.text.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.text.f f6498c = androidx.compose.foundation.text.g.getPlatformDefaultKeyMapping();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyCommand.values().length];
            try {
                iArr[KeyCommand.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeyCommand.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KeyCommand.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KeyCommand.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KeyCommand.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KeyCommand.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[KeyCommand.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[KeyCommand.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[KeyCommand.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[KeyCommand.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[KeyCommand.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[KeyCommand.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[KeyCommand.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[KeyCommand.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[KeyCommand.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[KeyCommand.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[KeyCommand.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[KeyCommand.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[KeyCommand.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[KeyCommand.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[KeyCommand.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[KeyCommand.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[KeyCommand.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[KeyCommand.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[KeyCommand.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[KeyCommand.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[KeyCommand.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[KeyCommand.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[KeyCommand.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[KeyCommand.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[KeyCommand.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[KeyCommand.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[KeyCommand.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[KeyCommand.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[KeyCommand.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[KeyCommand.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[KeyCommand.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[KeyCommand.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[KeyCommand.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[KeyCommand.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[KeyCommand.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[KeyCommand.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[KeyCommand.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[KeyCommand.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Float a(androidx.compose.foundation.text2.input.internal.TextLayoutState r5) {
        /*
            r4 = this;
            androidx.compose.ui.layout.s r0 = r5.getTextLayoutNodeCoordinates()
            r1 = 0
            if (r0 == 0) goto L38
            boolean r2 = r0.isAttached()
            if (r2 == 0) goto Le
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L38
            androidx.compose.ui.layout.s r5 = r5.getDecoratorNodeCoordinates()
            if (r5 == 0) goto L28
            boolean r2 = r5.isAttached()
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            r5 = r1
        L1f:
            if (r5 == 0) goto L28
            r2 = 0
            r3 = 2
            z3.h r5 = androidx.compose.ui.layout.r.c(r5, r0, r2, r3, r1)
            goto L29
        L28:
            r5 = r1
        L29:
            if (r5 == 0) goto L38
            long r0 = r5.m6880getSizeNHjbRc()
            float r5 = z3.l.m6913getHeightimpl(r0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler.a(androidx.compose.foundation.text2.input.internal.TextLayoutState):java.lang.Float");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: onKeyEvent-6ptp14s, reason: not valid java name */
    public boolean m1028onKeyEvent6ptp14s(@NotNull KeyEvent keyEvent, @NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextLayoutState textLayoutState, @NotNull TextFieldSelectionState textFieldSelectionState, boolean z10, boolean z11, @NotNull Function0<Unit> function0) {
        Float fA;
        d0 d0VarM3316boximpl;
        Integer numM866consumeZmokQxo;
        boolean z12 = false;
        if (!d4.c.m4678equalsimpl0(d4.d.m4686getTypeZmokQxo(keyEvent), d4.c.Companion.m4682getKeyDownCS__XNY())) {
            return false;
        }
        if (androidx.compose.foundation.text.u.m1009isTypedEventZmokQxo(keyEvent) && (numM866consumeZmokQxo = this.f6497b.m866consumeZmokQxo(keyEvent)) != null) {
            String string = androidx.compose.foundation.text.o.appendCodePointX(new StringBuilder(2), numM866consumeZmokQxo.intValue()).toString();
            if (!z10) {
                return false;
            }
            androidx.compose.foundation.text2.input.r rVar = transformedTextFieldState.f6514a;
            androidx.compose.foundation.text2.input.g gVar = transformedTextFieldState.f6515b;
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            androidx.compose.foundation.text2.input.n text = rVar.getText();
            rVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
            l mainBuffer$foundation_release = rVar.getMainBuffer$foundation_release();
            mainBuffer$foundation_release.commitComposition();
            k.commitText(mainBuffer$foundation_release, string, 1);
            if (rVar.getMainBuffer$foundation_release().getChangeTracker().getChangeCount() != 0 || !d0.m3321equalsimpl0(text.mo1103getSelectionInCharsd9O1mEE(), rVar.getMainBuffer$foundation_release().m1049getSelectiond9O1mEE()) || !Intrinsics.areEqual(text.mo1102getCompositionInCharsMzsxiRA(), rVar.getMainBuffer$foundation_release().m1048getCompositionMzsxiRA())) {
                rVar.a(text, gVar, true, textFieldEditUndoBehavior);
            }
            this.f6496a.resetCachedX();
            return true;
        }
        KeyCommand keyCommandMo838mapZmokQxo = this.f6498c.mo838mapZmokQxo(keyEvent);
        if (keyCommandMo838mapZmokQxo == null || (keyCommandMo838mapZmokQxo.getEditsText() && !z10)) {
            return false;
        }
        androidx.compose.ui.text.b0 layoutResult = textLayoutState.getLayoutResult();
        if (layoutResult == null || (fA = a(textLayoutState)) == null) {
            return true;
        }
        x xVar = new x(transformedTextFieldState, layoutResult, fA.floatValue(), this.f6496a);
        switch (a.$EnumSwitchMapping$0[keyCommandMo838mapZmokQxo.ordinal()]) {
            case 1:
                textFieldSelectionState.copy(false);
                z12 = true;
                break;
            case 2:
                textFieldSelectionState.paste();
                z12 = true;
                break;
            case 3:
                textFieldSelectionState.cut();
                z12 = true;
                break;
            case 4:
                xVar.collapseLeftOr(new Function1<x, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(x xVar2) {
                        invoke2(xVar2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull x xVar2) {
                        xVar2.moveCursorLeft();
                    }
                });
                z12 = true;
                break;
            case 5:
                xVar.collapseRightOr(new Function1<x, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(x xVar2) {
                        invoke2(xVar2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull x xVar2) {
                        xVar2.moveCursorRight();
                    }
                });
                z12 = true;
                break;
            case 6:
                xVar.moveCursorLeftByWord();
                z12 = true;
                break;
            case 7:
                xVar.moveCursorRightByWord();
                z12 = true;
                break;
            case 8:
                xVar.moveCursorPrevByParagraph();
                z12 = true;
                break;
            case 9:
                xVar.moveCursorNextByParagraph();
                z12 = true;
                break;
            case 10:
                xVar.moveCursorUpByLine();
                z12 = true;
                break;
            case 11:
                xVar.moveCursorDownByLine();
                z12 = true;
                break;
            case 12:
                xVar.moveCursorUpByPage();
                z12 = true;
                break;
            case 13:
                xVar.moveCursorDownByPage();
                z12 = true;
                break;
            case 14:
                xVar.moveCursorToLineStart();
                z12 = true;
                break;
            case 15:
                xVar.moveCursorToLineEnd();
                z12 = true;
                break;
            case 16:
                xVar.moveCursorToLineLeftSide();
                z12 = true;
                break;
            case 17:
                xVar.moveCursorToLineRightSide();
                z12 = true;
                break;
            case 18:
                xVar.moveCursorToHome();
                z12 = true;
                break;
            case 19:
                xVar.moveCursorToEnd();
                z12 = true;
                break;
            case 20:
                if (d0.m3322getCollapsedimpl(xVar.m1094getSelectiond9O1mEE())) {
                    Integer numValueOf = Integer.valueOf(xVar.getPrecedingCharacterIndex());
                    if (numValueOf.intValue() == -1) {
                        numValueOf = null;
                    }
                    d0VarM3316boximpl = numValueOf != null ? d0.m3316boximpl(e0.TextRange(numValueOf.intValue(), d0.m3323getEndimpl(xVar.m1094getSelectiond9O1mEE()))) : null;
                    if (d0VarM3316boximpl != null) {
                        TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", d0VarM3316boximpl.m3332unboximpl(), null, 4, null);
                    }
                } else {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", xVar.m1094getSelectiond9O1mEE(), null, 4, null);
                }
                z12 = true;
                break;
            case 21:
                if (d0.m3322getCollapsedimpl(xVar.m1094getSelectiond9O1mEE())) {
                    Integer numValueOf2 = Integer.valueOf(xVar.getNextCharacterIndex());
                    if (numValueOf2.intValue() == -1) {
                        numValueOf2 = null;
                    }
                    d0VarM3316boximpl = numValueOf2 != null ? d0.m3316boximpl(e0.TextRange(d0.m3328getStartimpl(xVar.m1094getSelectiond9O1mEE()), numValueOf2.intValue())) : null;
                    if (d0VarM3316boximpl != null) {
                        TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", d0VarM3316boximpl.m3332unboximpl(), null, 4, null);
                    }
                } else {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", xVar.m1094getSelectiond9O1mEE(), null, 4, null);
                }
                z12 = true;
                break;
            case 22:
                if (d0.m3322getCollapsedimpl(xVar.m1094getSelectiond9O1mEE())) {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", e0.TextRange(xVar.getPreviousWordOffset(), d0.m3323getEndimpl(xVar.m1094getSelectiond9O1mEE())), null, 4, null);
                } else {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", xVar.m1094getSelectiond9O1mEE(), null, 4, null);
                }
                z12 = true;
                break;
            case 23:
                if (d0.m3322getCollapsedimpl(xVar.m1094getSelectiond9O1mEE())) {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", e0.TextRange(d0.m3328getStartimpl(xVar.m1094getSelectiond9O1mEE()), xVar.getNextWordOffset()), null, 4, null);
                } else {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", xVar.m1094getSelectiond9O1mEE(), null, 4, null);
                }
                z12 = true;
                break;
            case 24:
                if (d0.m3322getCollapsedimpl(xVar.m1094getSelectiond9O1mEE())) {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", e0.TextRange(xVar.getLineStartByOffset(), d0.m3323getEndimpl(xVar.m1094getSelectiond9O1mEE())), null, 4, null);
                } else {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", xVar.m1094getSelectiond9O1mEE(), null, 4, null);
                }
                z12 = true;
                break;
            case 25:
                if (d0.m3322getCollapsedimpl(xVar.m1094getSelectiond9O1mEE())) {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", e0.TextRange(d0.m3328getStartimpl(xVar.m1094getSelectiond9O1mEE()), xVar.getLineEndByOffset()), null, 4, null);
                } else {
                    TransformedTextFieldState.m1036replaceTextSbBc2M$default(xVar.f6624a, "", xVar.m1094getSelectiond9O1mEE(), null, 4, null);
                }
                z12 = true;
                break;
            case 26:
                if (z11) {
                    function0.invoke();
                } else {
                    androidx.compose.foundation.text2.input.r rVar2 = transformedTextFieldState.f6514a;
                    androidx.compose.foundation.text2.input.g gVar2 = transformedTextFieldState.f6515b;
                    TextFieldEditUndoBehavior textFieldEditUndoBehavior2 = TextFieldEditUndoBehavior.MergeIfPossible;
                    androidx.compose.foundation.text2.input.n text2 = rVar2.getText();
                    rVar2.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                    l mainBuffer$foundation_release2 = rVar2.getMainBuffer$foundation_release();
                    mainBuffer$foundation_release2.commitComposition();
                    k.commitText(mainBuffer$foundation_release2, he.f.LINE_SEPARATOR_UNIX, 1);
                    if (rVar2.getMainBuffer$foundation_release().getChangeTracker().getChangeCount() != 0 || !d0.m3321equalsimpl0(text2.mo1103getSelectionInCharsd9O1mEE(), rVar2.getMainBuffer$foundation_release().m1049getSelectiond9O1mEE()) || !Intrinsics.areEqual(text2.mo1102getCompositionInCharsMzsxiRA(), rVar2.getMainBuffer$foundation_release().m1048getCompositionMzsxiRA())) {
                        rVar2.a(text2, gVar2, true, textFieldEditUndoBehavior2);
                    }
                }
                z12 = true;
                break;
            case 27:
                if (!z11) {
                    androidx.compose.foundation.text2.input.r rVar3 = transformedTextFieldState.f6514a;
                    androidx.compose.foundation.text2.input.g gVar3 = transformedTextFieldState.f6515b;
                    TextFieldEditUndoBehavior textFieldEditUndoBehavior3 = TextFieldEditUndoBehavior.MergeIfPossible;
                    androidx.compose.foundation.text2.input.n text3 = rVar3.getText();
                    rVar3.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                    l mainBuffer$foundation_release3 = rVar3.getMainBuffer$foundation_release();
                    mainBuffer$foundation_release3.commitComposition();
                    k.commitText(mainBuffer$foundation_release3, "\t", 1);
                    if (rVar3.getMainBuffer$foundation_release().getChangeTracker().getChangeCount() != 0 || !d0.m3321equalsimpl0(text3.mo1103getSelectionInCharsd9O1mEE(), rVar3.getMainBuffer$foundation_release().m1049getSelectiond9O1mEE()) || !Intrinsics.areEqual(text3.mo1102getCompositionInCharsMzsxiRA(), rVar3.getMainBuffer$foundation_release().m1048getCompositionMzsxiRA())) {
                        rVar3.a(text3, gVar3, true, textFieldEditUndoBehavior3);
                    }
                    z12 = true;
                }
                break;
            case 28:
                xVar.selectAll();
                z12 = true;
                break;
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                xVar.moveCursorLeft().selectMovement();
                z12 = true;
                break;
            case 30:
                xVar.moveCursorRight().selectMovement();
                z12 = true;
                break;
            case 31:
                xVar.moveCursorLeftByWord().selectMovement();
                z12 = true;
                break;
            case 32:
                xVar.moveCursorRightByWord().selectMovement();
                z12 = true;
                break;
            case 33:
                xVar.moveCursorPrevByParagraph().selectMovement();
                z12 = true;
                break;
            case 34:
                xVar.moveCursorNextByParagraph().selectMovement();
                z12 = true;
                break;
            case 35:
                xVar.moveCursorToLineStart().selectMovement();
                z12 = true;
                break;
            case 36:
                xVar.moveCursorToLineEnd().selectMovement();
                z12 = true;
                break;
            case 37:
                xVar.moveCursorToLineLeftSide().selectMovement();
                z12 = true;
                break;
            case 38:
                xVar.moveCursorToLineRightSide().selectMovement();
                z12 = true;
                break;
            case 39:
                xVar.moveCursorUpByLine().selectMovement();
                z12 = true;
                break;
            case 40:
                xVar.moveCursorDownByLine().selectMovement();
                z12 = true;
                break;
            case 41:
                xVar.moveCursorUpByPage().selectMovement();
                z12 = true;
                break;
            case 42:
                xVar.moveCursorDownByPage().selectMovement();
                z12 = true;
                break;
            case 43:
                xVar.moveCursorToHome().selectMovement();
                z12 = true;
                break;
            case 44:
                xVar.moveCursorToEnd().selectMovement();
                z12 = true;
                break;
            case 45:
                xVar.deselect();
                z12 = true;
                break;
            case 46:
                transformedTextFieldState.undo();
                z12 = true;
                break;
            case 47:
                transformedTextFieldState.redo();
                z12 = true;
                break;
            case 48:
                androidx.compose.foundation.text.e.showCharacterPalette();
                z12 = true;
                break;
            default:
                z12 = true;
                break;
        }
        if (!d0.m3321equalsimpl0(xVar.m1094getSelectiond9O1mEE(), xVar.getInitialValue().mo1103getSelectionInCharsd9O1mEE())) {
            transformedTextFieldState.m1041selectCharsIn5zctL8(xVar.m1094getSelectiond9O1mEE());
        }
        return z12;
    }

    /* JADX INFO: renamed from: onPreKeyEvent-MyFupTE, reason: not valid java name */
    public boolean mo1029onPreKeyEventMyFupTE(@NotNull KeyEvent keyEvent, @NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull androidx.compose.ui.focus.h hVar, @NotNull c5 c5Var) {
        if (d0.m3322getCollapsedimpl(transformedTextFieldState.getText().mo1103getSelectionInCharsd9O1mEE()) || !androidx.compose.foundation.text.e.m867cancelsTextSelectionZmokQxo(keyEvent)) {
            return false;
        }
        textFieldSelectionState.deselect();
        return true;
    }
}
