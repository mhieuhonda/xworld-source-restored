package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f12771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f12772f;

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ void c(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.f12769c = false;
        if (contentLoadingProgressBar.f12770d) {
            return;
        }
        contentLoadingProgressBar.f12767a = System.currentTimeMillis();
        contentLoadingProgressBar.setVisibility(0);
    }

    public static /* synthetic */ void d(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.f12768b = false;
        contentLoadingProgressBar.f12767a = -1L;
        contentLoadingProgressBar.setVisibility(8);
    }

    public final void e() {
        this.f12770d = true;
        removeCallbacks(this.f12772f);
        this.f12769c = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f12767a;
        long j11 = jCurrentTimeMillis - j10;
        if (j11 >= 500 || j10 == -1) {
            setVisibility(8);
        } else {
            if (this.f12768b) {
                return;
            }
            postDelayed(this.f12771e, 500 - j11);
            this.f12768b = true;
        }
    }

    public final void f() {
        removeCallbacks(this.f12771e);
        removeCallbacks(this.f12772f);
    }

    public final void g() {
        this.f12767a = -1L;
        this.f12770d = false;
        removeCallbacks(this.f12771e);
        this.f12768b = false;
        if (this.f12769c) {
            return;
        }
        postDelayed(this.f12772f, 500L);
        this.f12769c = true;
    }

    public void hide() {
        post(new Runnable() { // from class: androidx.core.widget.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f12835a.e();
            }
        });
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    public void show() {
        post(new Runnable() { // from class: androidx.core.widget.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f12834a.g();
            }
        });
    }

    public ContentLoadingProgressBar(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f12767a = -1L;
        this.f12768b = false;
        this.f12769c = false;
        this.f12770d = false;
        this.f12771e = new Runnable() { // from class: androidx.core.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.d(this.f12832a);
            }
        };
        this.f12772f = new Runnable() { // from class: androidx.core.widget.f
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.c(this.f12833a);
            }
        };
    }
}
