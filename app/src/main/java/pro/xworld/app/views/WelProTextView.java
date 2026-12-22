package pro.xworld.app.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0002\u0017\u001aB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010!¨\u0006$"}, d2 = {"Lpro/xworld/app/views/WelProTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "c", "()V", "", "progress", "animateText", "(Ljava/lang/String;)V", TJAdUnitConstants.String.BEACON_SHOW_PATH, "hide", "onAttachedToWindow", "onDetachedFromWindow", "length", "", "b", "(I)Z", "Landroid/graphics/LinearGradient;", "a", "Landroid/graphics/LinearGradient;", "linearGradient", "Lpro/xworld/app/views/WelProTextView$b;", "Lpro/xworld/app/views/WelProTextView$b;", "handler", "", "J", "typerSpeed", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WelProTextView extends AppCompatTextView {
    public static final int INVALIDATE = 1895;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public LinearGradient linearGradient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final b handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final long typerSpeed;

    public static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f42086a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull WelProTextView view) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(view, "view");
            this.f42086a = new WeakReference(view);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            removeMessages(1895);
            WelProTextView welProTextView = (WelProTextView) this.f42086a.get();
            if (welProTextView != null && msg.what == 1895) {
                welProTextView.c();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WelProTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (!b(getText().length())) {
            append("_");
        }
        this.handler.sendEmptyMessageDelayed(1895, this.typerSpeed);
    }

    public final void animateText(@NotNull String progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        String string = getText().toString();
        if (kotlin.text.e0.contains$default((CharSequence) string, (CharSequence) progress, false, 2, (Object) null)) {
            return;
        }
        if (kotlin.text.e0.contains$default((CharSequence) string, '_', false, 2, (Object) null)) {
            progress = progress + '_';
        }
        setText(progress);
        if (kotlin.text.e0.contains$default((CharSequence) progress, '_', false, 2, (Object) null)) {
            this.linearGradient = new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{Color.parseColor("#FFDCFF5C"), Color.parseColor("#FF41F2FF")}, (float[]) null, Shader.TileMode.CLAMP);
            getPaint().setShader(this.linearGradient);
        }
    }

    public final boolean b(int length) {
        if (length > 0) {
            int i10 = length - 1;
            if (getText().charAt(i10) == '_') {
                Editable editableText = getEditableText();
                if (editableText != null) {
                    editableText.delete(i10, length);
                    return true;
                }
                String strSubstring = getText().toString().substring(0, i10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                setText(strSubstring);
                return true;
            }
        }
        return false;
    }

    public final void hide() {
        setVisibility(8);
        setText("");
        this.handler.removeMessages(1895);
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.handler.sendEmptyMessageDelayed(1895, this.typerSpeed);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hide();
    }

    public final void show() {
        setText("");
        setVisibility(0);
        this.handler.removeMessages(1895);
        this.handler.sendEmptyMessageDelayed(1895, this.typerSpeed);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WelProTextView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WelProTextView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handler = new b(this);
        this.typerSpeed = 600L;
    }

    public /* synthetic */ WelProTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
