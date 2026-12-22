package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import pro.xworld.app.widget.a;

/* JADX INFO: loaded from: classes8.dex */
public class AspectRatioImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.C0620a f43119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f43120b;

    public AspectRatioImageView(@NonNull Context context) {
        super(context);
        this.f43119a = new a.C0620a();
        this.f43120b = 0.0f;
    }

    public float getAspectRatio() {
        return this.f43120b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        a.C0620a c0620a = this.f43119a;
        c0620a.width = i10;
        c0620a.height = i11;
        a.updateMeasureSpec(c0620a, this.f43120b, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        a.C0620a c0620a2 = this.f43119a;
        super.onMeasure(c0620a2.width, c0620a2.height);
    }

    public void setAspectRatio(float f10) {
        if (f10 == this.f43120b) {
            return;
        }
        this.f43120b = f10;
        requestLayout();
    }

    public AspectRatioImageView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43119a = new a.C0620a();
        this.f43120b = 0.0f;
    }

    public AspectRatioImageView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43119a = new a.C0620a();
        this.f43120b = 0.0f;
    }
}
