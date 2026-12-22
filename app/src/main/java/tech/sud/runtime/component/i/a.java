package tech.sud.runtime.component.i;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
class a extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Button f46357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    WeakReference<c> f46358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f46359c;

    public a(Context context, c cVar) {
        super(context);
        this.f46359c = new View.OnClickListener() { // from class: tech.sud.runtime.component.i.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WeakReference<c> weakReference = a.this.f46358b;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                c cVar2 = a.this.f46358b.get();
                cVar2.b();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(1, 1);
                cVar2.setLayoutParams(layoutParams);
                a.this.setLayoutParams(layoutParams);
            }
        };
        setBackgroundColor(-16777216);
        Button button = new Button(context);
        this.f46357a = button;
        button.setBackgroundColor(-16777216);
        this.f46357a.setText("exit");
        this.f46357a.setTextSize(24.0f);
        this.f46357a.setTextColor(-12303292);
        this.f46357a.bringToFront();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 5;
        layoutParams.setMargins(0, 20, 20, 0);
        this.f46357a.setLayoutParams(layoutParams);
        this.f46357a.setOnClickListener(this.f46359c);
        addView(cVar);
        addView(this.f46357a);
        this.f46358b = new WeakReference<>(cVar);
    }

    public void a(boolean z10) {
        setLayoutParams(z10 ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2));
    }

    public void a() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }
}
