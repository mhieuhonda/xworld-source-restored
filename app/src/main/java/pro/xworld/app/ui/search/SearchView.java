package pro.xworld.app.ui.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;

/* JADX INFO: loaded from: classes8.dex */
public class SearchView extends EditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f40803a;

    public interface a {
        void onSoftKeyboardHide();
    }

    public SearchView(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        a aVar;
        if (i10 == 4 && keyEvent.getAction() == 1 && (aVar = this.f40803a) != null) {
            aVar.onSoftKeyboardHide();
        }
        return super.onKeyPreIme(i10, keyEvent);
    }

    public void setOnActionListener(a aVar) {
        this.f40803a = aVar;
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
