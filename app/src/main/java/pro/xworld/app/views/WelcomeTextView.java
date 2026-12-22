package pro.xworld.app.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 /2\u00020\u0001:\u0003\u000b\u001e\u000fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0018\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,¨\u00060"}, d2 = {"Lpro/xworld/app/views/WelcomeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "c", "()V", "length", "", "b", "(I)Z", "Lpro/xworld/app/views/WelcomeTextView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setAnimationListener", "(Lpro/xworld/app/views/WelcomeTextView$a;)V", "", "text", "speed", "needEnd", "animateText", "(Ljava/lang/CharSequence;IZ)V", "pauseView", "onDetachedFromWindow", "Ljava/util/Random;", "a", "Ljava/util/Random;", "random", "Ljava/lang/CharSequence;", "welcomeText", "Lpro/xworld/app/views/WelcomeTextView$c;", "Lpro/xworld/app/views/WelcomeTextView$c;", "handler", "d", "I", "charIncrease", "e", "typerSpeed", "f", "Z", "endText", "g", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WelcomeTextView extends AppCompatTextView {
    public static final int INVALIDATE = 1895;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Random random;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public CharSequence welcomeText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final c handler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int charIncrease;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int typerSpeed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean endText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean needEnd;

    public interface a {
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f42094a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull WelcomeTextView view) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(view, "view");
            this.f42094a = new WeakReference(view);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            removeMessages(1895);
            WelcomeTextView welcomeTextView = (WelcomeTextView) this.f42094a.get();
            if (welcomeTextView != null && msg.what == 1895) {
                welcomeTextView.c();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WelcomeTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void animateText$default(WelcomeTextView welcomeTextView, CharSequence charSequence, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 100;
        }
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        welcomeTextView.animateText(charSequence, i10, z10);
    }

    private final boolean b(int length) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        int iNextInt;
        int length = getText().length();
        if (this.endText) {
            iNextInt = 600;
        } else {
            if (b(length)) {
                length = getText().length();
            }
            int i10 = this.typerSpeed;
            iNextInt = i10 + this.random.nextInt(i10);
        }
        if (length < this.welcomeText.length()) {
            if (this.charIncrease + length > this.welcomeText.length()) {
                this.charIncrease = this.welcomeText.length() - length;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) this.welcomeText.subSequence(length, this.charIncrease + length));
            sb2.append('_');
            append(sb2.toString());
        } else {
            this.endText = true;
            if (!this.needEnd) {
                pauseView();
            } else if (!b(length)) {
                append("_");
            }
        }
        this.handler.sendEmptyMessageDelayed(1895, iNextInt);
    }

    public final void animateText(@NotNull CharSequence text, int speed, boolean needEnd) {
        Intrinsics.checkNotNullParameter(text, "text");
        pauseView();
        this.needEnd = needEnd;
        this.typerSpeed = speed;
        this.welcomeText = text;
        setText("_");
        this.handler.sendEmptyMessageDelayed(1895, this.typerSpeed);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pauseView();
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void pauseView() {
        this.endText = false;
        this.handler.removeMessages(1895);
    }

    public final void setAnimationListener(a listener) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WelcomeTextView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WelcomeTextView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.random = new Random();
        CharSequence text = getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this.welcomeText = text;
        this.handler = new c(this);
        this.charIncrease = 1;
        this.typerSpeed = 100;
        this.needEnd = true;
    }

    public /* synthetic */ WelcomeTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
