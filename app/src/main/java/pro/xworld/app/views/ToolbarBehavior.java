package pro.xworld.app.views;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes8.dex */
public class ToolbarBehavior extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42067a;

    public ToolbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42067a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull Toolbar toolbar, @NonNull View view) {
        return super.layoutDependsOn(coordinatorLayout, (View) toolbar, view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, @NonNull Toolbar toolbar, @NonNull View view) {
        if (this.f42067a == 0) {
            this.f42067a = toolbar.getBottom() * 2;
        }
        float y10 = view.getY() / this.f42067a;
        if (y10 >= 1.0f) {
            y10 = 1.0f;
        }
        toolbar.setBackgroundColor(Color.argb((int) ((((double) y10) < 0.1d ? 0.0f : 1.0f) * 255.0f), 255, 255, 255));
        return true;
    }
}
