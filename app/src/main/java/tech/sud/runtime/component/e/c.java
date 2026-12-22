package tech.sud.runtime.component.e;

import android.content.Context;
import android.graphics.Paint;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.alphawallet.app.C;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import tech.sud.runtime.core.g;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes8.dex */
class c extends EditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f46278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextWatcher f46279e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f46281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f46282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f46283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f46285e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f46286f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f46287g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f46288h;
    }

    public c(Context context, g gVar) {
        super(context);
        this.f46275a = false;
        this.f46276b = "";
        this.f46277c = false;
        this.f46279e = new TextWatcher() { // from class: tech.sud.runtime.component.e.c.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String string = c.this.getText().toString();
                if (c.this.f46277c || string.equals(c.this.f46276b)) {
                    return;
                }
                c.this.f46276b = string;
                c.this.f46278d.a(6, string);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        };
        this.f46278d = gVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        setLayoutParams(layoutParams);
        setImeOptions(SQLiteDatabase.CREATE_IF_NECESSARY);
        setLineSpacing(0.0f, 1.0f);
    }

    public void a(String str, a aVar) {
        int i10;
        setTextSize(0, aVar.f46283c);
        if (aVar.f46287g > 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(aVar.f46287g)});
        } else {
            setFilters(new InputFilter[0]);
        }
        setIncludeFontPadding(false);
        setPadding(0, 0, 0, 0);
        setBackground(null);
        if (!this.f46275a) {
            this.f46275a = true;
            addTextChangedListener(this.f46279e);
        }
        setWidth((int) aVar.f46281a);
        a(str);
        this.f46277c = true;
        if (aVar.f46285e) {
            setImeOptions(1);
            setInputType(IjkMediaPlayer.OnNativeInvokeListener.CTRL_WILL_TCP_OPEN);
            setMaxHeight((int) aVar.f46282b);
        } else {
            setImeOptions(6);
            if (aVar.f46286f.equals("password")) {
                i10 = 129;
            } else {
                i10 = aVar.f46286f.equals(C.DAPP_PREFIX_TELEPHONE) ? 12290 : 1;
            }
            setInputType(i10);
            setMaxLines(1);
        }
        setHeight((int) aVar.f46282b);
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        float f10 = fontMetrics.bottom - fontMetrics.top;
        float f11 = aVar.f46288h;
        setLineSpacing(f11 < f10 ? 0.0f : f11 - f10, 1.0f);
        setGravity(aVar.f46284d);
        this.f46277c = false;
    }

    public void a(String str) {
        String string = getText().toString();
        this.f46276b = string;
        if (string.equals(str)) {
            return;
        }
        this.f46276b = str;
        this.f46277c = true;
        setText(str);
        this.f46277c = false;
    }
}
