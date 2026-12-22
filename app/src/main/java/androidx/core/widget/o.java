package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import j$.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements x0 {
    public static CharSequence a(Context context, ClipData.Item item, int i10) {
        if ((i10 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    public static void b(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // androidx.core.view.x0
    public androidx.core.view.e onReceiveContent(@NonNull View view, @NonNull androidx.core.view.e eVar) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Objects.toString(eVar);
        }
        if (eVar.getSource() == 2) {
            return eVar;
        }
        ClipData clip = eVar.getClip();
        int flags = eVar.getFlags();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < clip.getItemCount(); i10++) {
            CharSequence charSequenceA = a(context, clip.getItemAt(i10), flags);
            if (charSequenceA != null) {
                if (z10) {
                    editable.insert(Selection.getSelectionEnd(editable), he.f.LINE_SEPARATOR_UNIX);
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceA);
                } else {
                    b(editable, charSequenceA);
                    z10 = true;
                }
            }
        }
        return null;
    }
}
