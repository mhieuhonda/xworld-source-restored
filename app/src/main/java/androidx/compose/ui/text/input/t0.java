package androidx.compose.ui.text.input;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements InputConnection {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f10577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextFieldValue f10580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f10583g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10584h = true;

    public t0(@NotNull TextFieldValue textFieldValue, @NotNull y yVar, boolean z10) {
        this.f10577a = yVar;
        this.f10578b = z10;
        this.f10580d = textFieldValue;
    }

    public final void a(o oVar) {
        b();
        try {
            this.f10583g.add(oVar);
        } finally {
            c();
        }
    }

    public final boolean b() {
        this.f10579c++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.f10584h;
        return z10 ? b() : z10;
    }

    public final boolean c() {
        int i10 = this.f10579c - 1;
        this.f10579c = i10;
        if (i10 == 0 && !this.f10583g.isEmpty()) {
            this.f10577a.onEditCommands(kotlin.collections.p0.toMutableList((Collection) this.f10583g));
            this.f10583g.clear();
        }
        return this.f10579c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f10584h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f10583g.clear();
        this.f10579c = 0;
        this.f10584h = false;
        this.f10577a.onConnectionClosed(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f10584h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@NotNull InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f10584h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f10584h;
        return z10 ? this.f10578b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f10584h;
        if (z10) {
            a(new b(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    public final void d(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f10584h;
        if (!z10) {
            return z10;
        }
        a(new m(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f10584h;
        if (!z10) {
            return z10;
        }
        a(new n(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return c();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.f10584h;
        if (!z10) {
            return z10;
        }
        a(new s());
        return true;
    }

    public final boolean getAutoCorrect() {
        return this.f10578b;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f10580d.getText(), androidx.compose.ui.text.d0.m3326getMinimpl(this.f10580d.m3468getSelectiond9O1mEE()), i10);
    }

    @NotNull
    public final y getEventCallback() {
        return this.f10577a;
    }

    @Override // android.view.inputmethod.InputConnection
    @NotNull
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f10582f = z10;
        if (z10) {
            this.f10581e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return a0.toExtractedText(this.f10580d);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @NotNull
    public final TextFieldValue getMTextFieldValue$ui_release() {
        return this.f10580d;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        if (androidx.compose.ui.text.d0.m3322getCollapsedimpl(this.f10580d.m3468getSelectiond9O1mEE())) {
            return null;
        }
        return x0.getSelectedText(this.f10580d).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @NotNull
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return x0.getTextAfterSelection(this.f10580d, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @NotNull
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return x0.getTextBeforeSelection(this.f10580d, i10).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.f10584h;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    a(new w0(0, this.f10580d.getText().length()));
                    break;
                case R.id.cut:
                    d(277);
                    break;
                case R.id.copy:
                    d(278);
                    break;
                case R.id.paste:
                    d(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iM3530getDefaulteUduSuo;
        boolean z10 = this.f10584h;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iM3530getDefaulteUduSuo = w.Companion.m3532getGoeUduSuo();
                    break;
                case 3:
                    iM3530getDefaulteUduSuo = w.Companion.m3536getSearcheUduSuo();
                    break;
                case 4:
                    iM3530getDefaulteUduSuo = w.Companion.m3537getSendeUduSuo();
                    break;
                case 5:
                    iM3530getDefaulteUduSuo = w.Companion.m3533getNexteUduSuo();
                    break;
                case 6:
                    iM3530getDefaulteUduSuo = w.Companion.m3531getDoneeUduSuo();
                    break;
                case 7:
                    iM3530getDefaulteUduSuo = w.Companion.m3535getPreviouseUduSuo();
                    break;
                default:
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i10);
                    iM3530getDefaulteUduSuo = w.Companion.m3530getDefaulteUduSuo();
                    break;
            }
        } else {
            iM3530getDefaulteUduSuo = w.Companion.m3530getDefaulteUduSuo();
        }
        this.f10577a.mo3469onImeActionKlQnJC8(iM3530getDefaulteUduSuo);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f10584h;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = this.f10584h;
        if (!z14) {
            return z14;
        }
        boolean z15 = false;
        boolean z16 = (i10 & 1) != 0;
        boolean z17 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            boolean z18 = (i10 & 16) != 0;
            boolean z19 = (i10 & 8) != 0;
            boolean z20 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z15 = true;
            }
            if (z18 || z19 || z20 || z15) {
                z11 = z15;
                z10 = z20;
                z13 = z19;
                z12 = z18;
            } else if (i11 >= 34) {
                z12 = true;
                z13 = true;
                z10 = true;
                z11 = true;
            } else {
                z11 = z15;
                z12 = true;
                z13 = true;
                z10 = true;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
            z13 = true;
        }
        this.f10577a.onRequestCursorAnchorInfo(z16, z17, z12, z13, z10, z11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@NotNull KeyEvent keyEvent) {
        boolean z10 = this.f10584h;
        if (!z10) {
            return z10;
        }
        this.f10577a.onKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f10584h;
        if (z10) {
            a(new u0(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f10584h;
        if (z10) {
            a(new v0(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    public final void setMTextFieldValue$ui_release(@NotNull TextFieldValue textFieldValue) {
        this.f10580d = textFieldValue;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.f10584h;
        if (!z10) {
            return z10;
        }
        a(new w0(i10, i11));
        return true;
    }

    public final void updateInputState(@NotNull TextFieldValue textFieldValue, @NotNull z zVar) {
        if (this.f10584h) {
            setMTextFieldValue$ui_release(textFieldValue);
            if (this.f10582f) {
                zVar.updateExtractedText(this.f10581e, a0.toExtractedText(textFieldValue));
            }
            androidx.compose.ui.text.d0 d0VarM3467getCompositionMzsxiRA = textFieldValue.m3467getCompositionMzsxiRA();
            int iM3326getMinimpl = d0VarM3467getCompositionMzsxiRA != null ? androidx.compose.ui.text.d0.m3326getMinimpl(d0VarM3467getCompositionMzsxiRA.m3332unboximpl()) : -1;
            androidx.compose.ui.text.d0 d0VarM3467getCompositionMzsxiRA2 = textFieldValue.m3467getCompositionMzsxiRA();
            zVar.updateSelection(androidx.compose.ui.text.d0.m3326getMinimpl(textFieldValue.m3468getSelectiond9O1mEE()), androidx.compose.ui.text.d0.m3325getMaximpl(textFieldValue.m3468getSelectiond9O1mEE()), iM3326getMinimpl, d0VarM3467getCompositionMzsxiRA2 != null ? androidx.compose.ui.text.d0.m3325getMaximpl(d0VarM3467getCompositionMzsxiRA2.m3332unboximpl()) : -1);
        }
    }
}
