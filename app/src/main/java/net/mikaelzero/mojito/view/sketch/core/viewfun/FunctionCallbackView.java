package net.mikaelzero.mojito.view.sketch.core.viewfun;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import nd.f;
import net.mikaelzero.mojito.view.sketch.core.request.b;
import net.mikaelzero.mojito.view.sketch.core.request.d;
import net.mikaelzero.mojito.view.sketch.core.request.e;
import net.mikaelzero.mojito.view.sketch.core.request.j;
import net.mikaelzero.mojito.view.sketch.core.request.y;
import xd.p;
import zd.a;
import zd.c;
import zd.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FunctionCallbackView extends AppCompatImageView implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View.OnClickListener f33758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View.OnLongClickListener f33759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f33760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f33761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f33762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zd.d f33763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f33764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f33765h;

    public FunctionCallbackView(@NonNull Context context) {
        this(context, null, 0);
    }

    public final void a(String str, Drawable drawable, Drawable drawable2) {
        if (drawable2 == null) {
            getFunctions().f48178a.clean();
        }
        if (drawable == drawable2 || !getFunctions().h(str, drawable, drawable2)) {
            return;
        }
        invalidate();
    }

    public void b() {
        setClickable(this.f33765h.a());
    }

    public abstract /* synthetic */ net.mikaelzero.mojito.view.sketch.core.request.f displayAssetImage(@NonNull String str);

    public abstract /* synthetic */ net.mikaelzero.mojito.view.sketch.core.request.f displayContentImage(@NonNull String str);

    public abstract /* synthetic */ net.mikaelzero.mojito.view.sketch.core.request.f displayImage(@NonNull String str);

    public abstract /* synthetic */ net.mikaelzero.mojito.view.sketch.core.request.f displayResourceImage(int i10);

    @Override // nd.f
    public b getDisplayCache() {
        return getFunctions().f48178a.getDisplayCache();
    }

    @Override // nd.f
    public d getDisplayListener() {
        return this.f33764g;
    }

    @Override // nd.f
    public j getDownloadProgressListener() {
        if (this.f33761d != null) {
            return this.f33763f;
        }
        return null;
    }

    public g getFunctions() {
        if (this.f33762e == null) {
            synchronized (this) {
                try {
                    if (this.f33762e == null) {
                        this.f33762e = new g(this);
                    }
                } finally {
                }
            }
        }
        return this.f33762e;
    }

    public View.OnClickListener getOnClickListener() {
        return this.f33765h;
    }

    public View.OnLongClickListener getOnLongClickListener() {
        return this.f33759b;
    }

    @Override // nd.f
    @NonNull
    public e getOptions() {
        return getFunctions().f48178a.getDisplayOptions();
    }

    @Override // nd.f
    public boolean isUseSmallerThumbnails() {
        return false;
    }

    @Override // nd.f
    public abstract /* synthetic */ boolean isZoomEnabled();

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getFunctions().a();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getFunctions().b()) {
            super.setImageDrawable(null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getFunctions().g(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        getFunctions().i(z10, i10, i11, i12, i13);
    }

    @Override // nd.f
    public void onReadyDisplay(p pVar) {
        if (getFunctions().j(pVar)) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        getFunctions().k(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return getFunctions().l(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public abstract /* synthetic */ boolean redisplay(y yVar);

    @Override // nd.f
    public void setDisplayCache(@NonNull b bVar) {
        getFunctions().f48178a.setDisplayCache(bVar);
    }

    @Override // nd.f
    public void setDisplayListener(d dVar) {
        this.f33760c = dVar;
    }

    @Override // nd.f
    public void setDownloadProgressListener(j jVar) {
        this.f33761d = jVar;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        super.setImageDrawable(drawable);
        a("setImageDrawable", drawable2, getDrawable());
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        Drawable drawable = getDrawable();
        super.setImageResource(i10);
        a("setImageResource", drawable, getDrawable());
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        Drawable drawable = getDrawable();
        super.setImageURI(uri);
        a("setImageURI", drawable, getDrawable());
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f33758a = onClickListener;
        b();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.f33759b = onLongClickListener;
    }

    @Override // nd.f
    public void setOptions(e eVar) {
        if (eVar == null) {
            getFunctions().f48178a.getDisplayOptions().reset();
        } else {
            getFunctions().f48178a.getDisplayOptions().copy(eVar);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        zd.b bVar = getFunctions().f48179b;
        if (bVar == null || !bVar.getZoomer().isWorking() || scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            bVar.setScaleType(scaleType);
        }
    }

    public FunctionCallbackView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FunctionCallbackView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33764g = new a(this);
        this.f33763f = new zd.d(this);
        c cVar = new c(this);
        this.f33765h = cVar;
        super.setOnClickListener(cVar);
        b();
    }
}
