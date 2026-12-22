package pro.xworld.app.pay;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 J2\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u000fJ)\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\tJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001a\u0010 R\"\u0010'\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\rR\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010#R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010#R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010#R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010#R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010#R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010I\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lpro/xworld/app/pay/CodeInputView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "number", "", "setCursorColor", "(I)V", "onDetachedFromWindow", "()V", "", "inputCodes", "addCode", "(Ljava/lang/String;)V", "clearInput", "clearData", "d", "h", "Landroid/widget/TextView;", "textView", "i", "g", "(Landroid/widget/TextView;I)V", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "f", "(Landroid/view/View;)V", "e", "a", "I", "getInputNum", "()I", "setInputNum", "inputNum", "b", "inputHeight", "c", "textColor", "textS", "cursorColor", "bgRes", "", "F", "dp40", "dp16", "dp1", "j", "dp2", "k", "dp26", "", "l", "Ljava/util/List;", "cursorViewList", "m", "textViewList", "Landroid/animation/ValueAnimator;", "n", "Landroid/animation/ValueAnimator;", "valueAnimator", "Lpro/xworld/app/pay/g;", "o", "Lpro/xworld/app/pay/g;", "getListener", "()Lpro/xworld/app/pay/g;", "setListener", "(Lpro/xworld/app/pay/g;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CodeInputView extends LinearLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int inputNum;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int inputHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int textS;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int cursorColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int bgRes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public float dp40;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public float dp16;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int dp1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public int dp2;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int dp26;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public List cursorViewList;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public List textViewList;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator valueAnimator;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public g listener;

    /* JADX INFO: renamed from: pro.xworld.app.pay.CodeInputView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int dp2px(float f10) {
            return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CodeInputView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void c(TextView textView) {
        CharSequence text = textView.getText();
        if (text == null || text.length() == 0) {
            return;
        }
        textView.setText("•");
    }

    public static final Object j(float f10, Object obj, Object obj2) {
        return f10 <= 0.5f ? obj : obj2;
    }

    private final void setCursorColor(int number) {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        List list = this.cursorViewList;
        if (list != null) {
            int i10 = this.inputNum;
            for (int i11 = 0; i11 < i10; i11++) {
                ((View) list.get(i11)).setBackgroundColor(0);
            }
            if (number < this.inputNum) {
                i((View) list.get(number));
            }
        }
    }

    public final void addCode(String inputCodes) {
        if (inputCodes == null) {
            return;
        }
        g gVar = this.listener;
        if (gVar != null) {
            if (inputCodes.length() >= this.inputNum) {
                gVar.onComplete(inputCodes);
            } else {
                gVar.onInput(inputCodes.length());
            }
        }
        if (inputCodes.length() > this.inputNum) {
            return;
        }
        List list = this.textViewList;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                final TextView textView = (TextView) list.get(i10);
                if (i10 >= inputCodes.length()) {
                    textView.setText("");
                } else if (!Intrinsics.areEqual("•", textView.getText())) {
                    textView.setText(String.valueOf(inputCodes.charAt(i10)));
                    textView.postDelayed(new Runnable() { // from class: pro.xworld.app.pay.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            CodeInputView.c(textView);
                        }
                    }, 200L);
                }
            }
        }
        setCursorColor(inputCodes.length());
    }

    public final void clearData() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.valueAnimator = null;
        this.listener = null;
        this.cursorViewList = null;
        this.textViewList = null;
    }

    public final void clearInput() {
        setCursorColor(0);
        List list = this.textViewList;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((TextView) list.get(i10)).setText("");
            }
        }
    }

    public final void d(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R$styleable.CodeInputView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.inputNum = typedArrayObtainStyledAttributes.getInteger(R$styleable.CodeInputView_inputNum, 6);
        this.inputHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CodeInputView_inputHeight, this.dp40);
        this.textColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CodeInputView_inputTxtColor, Color.parseColor("#333333"));
        this.textS = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CodeInputView_inputTxtSize, this.dp16);
        this.cursorColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CodeInputView_inputCursorColor, Color.parseColor("#333333"));
        this.bgRes = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CodeInputView_inputBg, R$drawable.bg_input_code);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(0);
        setBackground(context.getResources().getDrawable(this.bgRes, null));
        h();
    }

    public final void e(View view) {
        view.setLayoutParams(new LinearLayout.LayoutParams(this.dp1, this.inputHeight));
        view.setBackgroundColor(Color.parseColor("#DDE5F3"));
    }

    public final void f(View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.dp2, this.dp26);
        layoutParams.addRule(13);
        view.setLayoutParams(layoutParams);
    }

    public final void g(TextView textView, int i10) {
        textView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        textView.setGravity(17);
        textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
        textView.setId(i10);
        textView.setTextAlignment(4);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(this.textColor);
        textView.setTextSize(0, this.textS);
        textView.setPadding(0, 0, 0, 0);
    }

    public final int getInputNum() {
        return this.inputNum;
    }

    public final g getListener() {
        return this.listener;
    }

    public final void h() {
        removeAllViews();
        this.textViewList = new ArrayList(this.inputNum);
        this.cursorViewList = new ArrayList(this.inputNum);
        int i10 = this.inputNum;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.inputHeight;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i12 - this.dp1, i12);
            if (i11 == 0) {
                layoutParams.setMarginStart(this.dp1);
            }
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(layoutParams);
            TextView textView = new TextView(getContext());
            g(textView, i11);
            relativeLayout.addView(textView);
            View view = new View(getContext());
            f(view);
            relativeLayout.addView(view);
            addView(relativeLayout);
            if (i11 < this.inputNum - 1) {
                View view2 = new View(getContext());
                e(view2);
                addView(view2);
            }
            List list = this.textViewList;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<android.widget.TextView>");
            ((ArrayList) list).add(textView);
            List list2 = this.cursorViewList;
            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>");
            ((ArrayList) list2).add(view);
        }
        setCursorColor(0);
    }

    public final void i(View view) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view, TJAdUnitConstants.String.BACKGROUND_COLOR, this.cursorColor, R.color.transparent);
        this.valueAnimator = objectAnimatorOfInt;
        Intrinsics.checkNotNull(objectAnimatorOfInt);
        objectAnimatorOfInt.setDuration(1000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.setRepeatMode(1);
        objectAnimatorOfInt.setEvaluator(new TypeEvaluator() { // from class: pro.xworld.app.pay.c
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f10, Object obj, Object obj2) {
                return CodeInputView.j(f10, obj, obj2);
            }
        });
        ValueAnimator valueAnimator = this.valueAnimator;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void setInputNum(int i10) {
        this.inputNum = i10;
    }

    public final void setListener(g gVar) {
        this.listener = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CodeInputView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CodeInputView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.inputNum = 6;
        Companion companion = INSTANCE;
        this.dp40 = companion.dp2px(40.0f);
        this.dp16 = companion.dp2px(16.0f);
        this.dp1 = companion.dp2px(1.0f);
        this.dp2 = companion.dp2px(2.0f);
        this.dp26 = companion.dp2px(26.0f);
        d(context, attributeSet, i10);
    }

    public /* synthetic */ CodeInputView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
