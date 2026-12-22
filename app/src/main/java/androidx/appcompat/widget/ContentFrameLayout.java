package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f1183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f1184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f1185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f1186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f1187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f1188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f1189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f1190h;

    public interface a {
        void onAttachedFromWindow();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    public void dispatchFitSystemWindows(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1187e == null) {
            this.f1187e = new TypedValue();
        }
        return this.f1187e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1188f == null) {
            this.f1188f = new TypedValue();
        }
        return this.f1188f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1185c == null) {
            this.f1185c = new TypedValue();
        }
        return this.f1185c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1186d == null) {
            this.f1186d = new TypedValue();
        }
        return this.f1186d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1183a == null) {
            this.f1183a = new TypedValue();
        }
        return this.f1183a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1184b == null) {
            this.f1184b = new TypedValue();
        }
        return this.f1184b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f1190h;
        if (aVar != null) {
            aVar.onAttachedFromWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f1190h;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f1190h = aVar;
    }

    public void setDecorPadding(int i10, int i11, int i12, int i13) {
        this.f1189g.set(i10, i11, i12, i13);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1189g = new Rect();
    }
}
