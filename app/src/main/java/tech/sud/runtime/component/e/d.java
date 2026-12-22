package tech.sud.runtime.component.e;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.core.view.a0;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;
import tech.sud.runtime.component.e.c;
import tech.sud.runtime.component.h.f;
import tech.sud.runtime.core.g;

/* JADX INFO: loaded from: classes8.dex */
public class d extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f46289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f46291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f46292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f46293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f46294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c.a f46295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46296h;

    public d(Context context, g gVar) {
        super(context);
        this.f46290b = 0;
        this.f46295g = new c.a();
        this.f46296h = false;
        this.f46294f = gVar;
        this.f46293e = context.getApplicationContext().getResources().getDisplayMetrics().density;
        c cVar = new c(context, gVar);
        this.f46289a = cVar;
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        setVerticalScrollBarEnabled(false);
        addView(cVar);
        setVisibility(4);
    }

    public void a() {
    }

    public void b() {
        if (this.f46296h) {
            this.f46296h = false;
            ((InputMethodManager) this.f46289a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f46289a.getWindowToken(), 0);
            setVisibility(4);
            this.f46294f.b(7, this.f46290b);
        }
    }

    public boolean c() {
        return this.f46296h;
    }

    private void a(double d10, double d11) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins((getPaddingLeft() * (-1)) + ((int) (d10 + 0.5d)), (getPaddingTop() * (-1)) + ((int) d11), -1, -1);
        setLayoutParams(layoutParams);
    }

    public void a(String str, int i10, float f10, float f11, boolean z10) {
        int i11;
        int i12;
        this.f46290b = i10;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f46295g.f46286f = jSONObject.getString("inputType");
            this.f46295g.f46287g = jSONObject.getInt("maxLength");
            String string = jSONObject.getString("text");
            this.f46291c = jSONObject.getDouble("x") * ((double) this.f46293e);
            this.f46292d = jSONObject.getDouble("y") * ((double) this.f46293e);
            this.f46295g.f46281a = ((float) jSONObject.getDouble("w")) * this.f46293e;
            this.f46295g.f46282b = ((float) jSONObject.getDouble("h")) * this.f46293e;
            this.f46295g.f46283c = ((float) jSONObject.getDouble(ViewHierarchyConstants.TEXT_SIZE)) * this.f46293e;
            int i13 = jSONObject.getInt("font_color");
            if ((i13 & (-16777216)) == 0) {
                i13 |= -16777216;
            }
            String string2 = jSONObject.getString("textAlign");
            String string3 = jSONObject.getString("verticalAlign");
            if (string2.equals("center")) {
                i11 = 1;
            } else {
                i11 = string2.equals(TJAdUnitConstants.String.RIGHT) ? a0.END : a0.START;
            }
            if (string3.equals("middle")) {
                i12 = i11 | 16;
            } else {
                i12 = string3.equals(TJAdUnitConstants.String.BOTTOM) ? i11 | 80 : i11 | 48;
            }
            c.a aVar = this.f46295g;
            aVar.f46284d = i12;
            aVar.f46285e = z10;
            aVar.f46288h = (float) (jSONObject.getDouble("lineHeight") * ((double) this.f46293e));
            f.e("lineHeight", this.f46295g.f46288h + "");
            a(this.f46291c, this.f46292d);
            this.f46289a.a(string, this.f46295g);
            this.f46289a.setTextColor(i13);
            setVisibility(0);
            this.f46289a.requestFocus();
            ((InputMethodManager) this.f46289a.getContext().getSystemService("input_method")).showSoftInput(this.f46289a, 0);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f46296h = true;
    }

    public void a(String str, int i10) {
        if ((i10 & (-16777216)) == 0) {
            i10 |= -16777216;
        }
        this.f46289a.setTextColor(i10);
        this.f46289a.a(str);
        this.f46289a.setSelection(str.length());
    }

    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            double dOptDouble = jSONObject.optDouble("y") * ((double) this.f46293e);
            jSONObject.optDouble("height");
            a(this.f46291c, dOptDouble);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
