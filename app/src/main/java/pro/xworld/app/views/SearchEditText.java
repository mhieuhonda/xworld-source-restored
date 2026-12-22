package pro.xworld.app.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u000eB'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020#H\u0017¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J1\u0010.\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J1\u00103\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010/J!\u00104\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b4\u00105R\u0016\u00107\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00106R\u0016\u00108\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00106R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lpro/xworld/app/views/SearchEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/view/View$OnFocusChangeListener;", "Landroid/view/View$OnKeyListener;", "Landroid/text/TextWatcher;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "()V", "Lpro/xworld/app/views/SearchEditText$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSearchClickListener", "(Lpro/xworld/app/views/SearchEditText$a;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/View;", "v", "", "hasFocus", "onFocusChange", "(Landroid/view/View;Z)V", "keyCode", "Landroid/view/KeyEvent;", "event", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/text/Editable;", "s", "afterTextChanged", "(Landroid/text/Editable;)V", "", TJAdUnitConstants.String.VIDEO_START, "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "text", "lengthBefore", "lengthAfter", "onTextChanged", "b", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Z", "isIconLeft", "pressSearch", "", "Landroid/graphics/drawable/Drawable;", "c", "[Landroid/graphics/drawable/Drawable;", "drawables", "d", "Landroid/graphics/drawable/Drawable;", "drawableLeft", "e", "drawableDel", "f", "drawable", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "rect", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchEditText extends AppCompatEditText implements View.OnFocusChangeListener, View.OnKeyListener, TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public boolean isIconLeft;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public boolean pressSearch;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Drawable[] drawables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Drawable drawableLeft;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Drawable drawableDel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Drawable drawable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Rect rect;

    public interface a {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchEditText(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void a() {
        setOnFocusChangeListener(this);
        setOnKeyListener(this);
        addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s10) {
        this.drawableDel = length() < 1 ? null : this.drawable;
    }

    public final void b(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.SearchEditText);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SearchEditText_drawableDel)) {
            this.drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SearchEditText_drawableDel);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.isIconLeft) {
            if (length() < 1) {
                this.drawableDel = null;
            }
            setCompoundDrawablesWithIntrinsicBounds(this.drawableLeft, (Drawable) null, this.drawableDel, (Drawable) null);
        } else {
            if (this.drawables == null) {
                this.drawables = getCompoundDrawables();
            }
            if (this.drawableLeft == null) {
                Drawable[] drawableArr = this.drawables;
                Intrinsics.checkNotNull(drawableArr);
                this.drawableLeft = drawableArr[0];
            }
            float fMeasureText = getPaint().measureText(getHint().toString());
            int compoundDrawablePadding = getCompoundDrawablePadding();
            Intrinsics.checkNotNull(this.drawableLeft);
            canvas.translate((((getWidth() - ((fMeasureText + r2.getIntrinsicWidth()) + compoundDrawablePadding)) - getPaddingLeft()) - getPaddingRight()) / 2, 0.0f);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(@NotNull View v10, boolean hasFocus) {
        Editable text;
        String string;
        Intrinsics.checkNotNullParameter(v10, "v");
        if (this.pressSearch || (text = getText()) == null || (string = text.toString()) == null || string.length() != 0) {
            return;
        }
        this.isIconLeft = hasFocus;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(@NotNull View v10, int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z10 = keyCode == 66;
        this.pressSearch = z10;
        if (z10 && event.getAction() == 0) {
            Object systemService = v10.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(v10.getWindowToken(), 0);
            }
            getText();
        }
        return false;
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.drawableDel != null && event.getAction() == 1) {
            int rawX = (int) event.getRawX();
            int rawY = (int) event.getRawY();
            if (this.rect == null) {
                this.rect = new Rect();
            }
            getGlobalVisibleRect(this.rect);
            Rect rect = this.rect;
            Intrinsics.checkNotNull(rect);
            Rect rect2 = this.rect;
            Intrinsics.checkNotNull(rect2);
            int i10 = rect2.right;
            Drawable drawable = this.drawableDel;
            Intrinsics.checkNotNull(drawable);
            rect.left = ((i10 - drawable.getIntrinsicWidth()) - getPaddingEnd()) - getCompoundDrawablePadding();
            Rect rect3 = this.rect;
            Intrinsics.checkNotNull(rect3);
            if (rect3.contains(rawX, rawY)) {
                setText("");
            }
            Rect rect4 = this.rect;
            Intrinsics.checkNotNull(rect4);
            rect4.left = 0;
            Rect rect5 = this.rect;
            Intrinsics.checkNotNull(rect5);
            int paddingStart = getPaddingStart();
            Drawable drawable2 = this.drawableLeft;
            Intrinsics.checkNotNull(drawable2);
            rect5.right = paddingStart + drawable2.getIntrinsicWidth() + getCompoundDrawablePadding();
            Rect rect6 = this.rect;
            Intrinsics.checkNotNull(rect6);
            if (rect6.contains(rawX, rawY)) {
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setOnSearchClickListener(a listener) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchEditText(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchEditText(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        b(context, attributeSet);
        a();
    }

    public /* synthetic */ SearchEditText(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
