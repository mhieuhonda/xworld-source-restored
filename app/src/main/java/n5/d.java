package n5;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f33412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.f f33413b;

    public static class a extends c.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Reference f33414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Reference f33415b;

        public a(TextView textView, d dVar) {
            this.f33414a = new WeakReference(textView);
            this.f33415b = new WeakReference(dVar);
        }

        public final boolean a(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.c.f
        public void onInitialized() {
            CharSequence text;
            CharSequence charSequenceProcess;
            super.onInitialized();
            TextView textView = (TextView) this.f33414a.get();
            if (a(textView, (InputFilter) this.f33415b.get()) && textView.isAttachedToWindow() && text != (charSequenceProcess = androidx.emoji2.text.c.get().process((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceProcess);
                int selectionEnd = Selection.getSelectionEnd(charSequenceProcess);
                textView.setText(charSequenceProcess);
                if (charSequenceProcess instanceof Spannable) {
                    d.b((Spannable) charSequenceProcess, selectionStart, selectionEnd);
                }
            }
        }
    }

    public d(TextView textView) {
        this.f33412a = textView;
    }

    public static void b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    public final c.f a() {
        if (this.f33413b == null) {
            this.f33413b = new a(this.f33412a, this);
        }
        return this.f33413b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f33412a.isInEditMode()) {
            return charSequence;
        }
        int loadState = androidx.emoji2.text.c.get().getLoadState();
        if (loadState != 0) {
            if (loadState == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f33412a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return androidx.emoji2.text.c.get().process(charSequence, 0, charSequence.length());
            }
            if (loadState != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.c.get().registerInitCallback(a());
        return charSequence;
    }
}
