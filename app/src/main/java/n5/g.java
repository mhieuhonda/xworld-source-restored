package n5;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f33423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.f f33425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33426d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33427e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33428f = true;

    public static class a extends c.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Reference f33429a;

        public a(EditText editText) {
            this.f33429a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.c.f
        public void onInitialized() {
            super.onInitialized();
            g.b((EditText) this.f33429a.get(), 1);
        }
    }

    public g(EditText editText, boolean z10) {
        this.f33423a = editText;
        this.f33424b = z10;
    }

    public static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.c.get().process(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    public final c.f a() {
        if (this.f33425c == null) {
            this.f33425c = new a(this.f33423a);
        }
        return this.f33425c;
    }

    public void c(int i10) {
        this.f33427e = i10;
    }

    public void d(int i10) {
        this.f33426d = i10;
    }

    public final boolean e() {
        if (this.f33428f) {
            return (this.f33424b || androidx.emoji2.text.c.isConfigured()) ? false : true;
        }
        return true;
    }

    public boolean isEnabled() {
        return this.f33428f;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f33423a.isInEditMode() || e() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int loadState = androidx.emoji2.text.c.get().getLoadState();
        if (loadState != 0) {
            if (loadState == 1) {
                androidx.emoji2.text.c.get().process((Spannable) charSequence, i10, i10 + i12, this.f33426d, this.f33427e);
                return;
            } else if (loadState != 3) {
                return;
            }
        }
        androidx.emoji2.text.c.get().registerInitCallback(a());
    }

    public void setEnabled(boolean z10) {
        if (this.f33428f != z10) {
            if (this.f33425c != null) {
                androidx.emoji2.text.c.get().unregisterInitCallback(this.f33425c);
            }
            this.f33428f = z10;
            if (z10) {
                b(this.f33423a, androidx.emoji2.text.c.get().getLoadState());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
