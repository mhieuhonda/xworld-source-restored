package pro.xworld.app.pay;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l0;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010-¨\u00060"}, d2 = {"Lpro/xworld/app/pay/DigitBoardView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lpro/xworld/app/pay/CodeInputView;", "civ", "", "addCodeInputView", "(Lpro/xworld/app/pay/CodeInputView;)V", "clearInput", "()V", "d", "k", "layout", "i", "e", "(Landroid/widget/LinearLayout;I)V", "Landroid/widget/TextView;", "textView", "(Landroid/widget/TextView;I)V", "f", "a", "I", "keyHeight", "b", "textColor", "c", "textS", "bgColor", "dp1", "", "F", "dp20", "g", "dp49", "h", "Lpro/xworld/app/pay/CodeInputView;", "codeInputView", "", "Ljava/lang/String;", FirebaseAnalytics.Param.CONTENT, "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DigitBoardView extends LinearLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int keyHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int textS;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int bgColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int dp1;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public float dp20;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public float dp49;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public CodeInputView codeInputView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public String content;

    /* JADX INFO: renamed from: pro.xworld.app.pay.DigitBoardView$a, reason: from kotlin metadata */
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
    public DigitBoardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void g(DigitBoardView digitBoardView, String str, View view) {
        CodeInputView codeInputView = digitBoardView.codeInputView;
        if (codeInputView == null || digitBoardView.content.length() >= codeInputView.getInputNum()) {
            return;
        }
        String str2 = digitBoardView.content + str;
        digitBoardView.content = str2;
        codeInputView.addCode(str2);
    }

    public static final void h(DigitBoardView digitBoardView, View view) {
        String strDropLast = digitBoardView.content.length() > 1 ? l0.dropLast(digitBoardView.content, 1) : "";
        digitBoardView.content = strDropLast;
        CodeInputView codeInputView = digitBoardView.codeInputView;
        if (codeInputView != null) {
            codeInputView.addCode(strDropLast);
        }
    }

    public static final void j(DigitBoardView digitBoardView, String str, View view) {
        CodeInputView codeInputView = digitBoardView.codeInputView;
        if (codeInputView == null || digitBoardView.content.length() >= codeInputView.getInputNum()) {
            return;
        }
        String str2 = digitBoardView.content + str;
        digitBoardView.content = str2;
        codeInputView.addCode(str2);
    }

    public final void addCodeInputView(CodeInputView civ) {
        this.codeInputView = civ;
    }

    public final void clearInput() {
        this.content = "";
    }

    public final void d(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R$styleable.DigitKeyboardView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.keyHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.DigitKeyboardView_keyHeight, this.dp49);
        this.textColor = typedArrayObtainStyledAttributes.getColor(R$styleable.DigitKeyboardView_keyTxtColor, Color.parseColor("#000000"));
        this.textS = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.DigitKeyboardView_keyTxtSize, this.dp20);
        this.bgColor = typedArrayObtainStyledAttributes.getColor(R$styleable.DigitKeyboardView_keyBgColor, Color.parseColor("#EDF2FB"));
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        setBackgroundColor(this.bgColor);
        k();
    }

    public final void e(LinearLayout layout, int i10) {
        for (int i11 = 0; i11 < 3; i11++) {
            TextView textView = new TextView(getContext());
            i(textView, (3 * i10) + i11);
            layout.addView(textView);
        }
    }

    public final void f() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.keyHeight);
        layoutParams.topMargin = this.dp1;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(layoutParams);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        layoutParams2.weight = 1.0f;
        view.setLayoutParams(layoutParams2);
        linearLayout.addView(view);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -1);
        layoutParams3.setMarginStart(this.dp1);
        layoutParams3.weight = 1.0f;
        textView.setLayoutParams(layoutParams3);
        textView.setBackgroundColor(Color.parseColor("#FFFFFF"));
        textView.setGravity(17);
        textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
        textView.setId(0);
        textView.setTextAlignment(4);
        textView.setIncludeFontPadding(false);
        textView.getPaint().setFakeBoldText(true);
        textView.setTextColor(this.textColor);
        textView.setTextSize(0, this.textS);
        textView.setPadding(0, 0, 0, 0);
        final String str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        textView.setText(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        textView.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.pay.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DigitBoardView.g(this.f38293a, str, view2);
            }
        });
        linearLayout.addView(textView);
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -1);
        layoutParams4.setMarginStart(this.dp1);
        layoutParams4.weight = 1.0f;
        imageView.setLayoutParams(layoutParams4);
        imageView.setImageResource(R$mipmap.ic_delete);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.pay.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DigitBoardView.h(this.f38296a, view2);
            }
        });
        linearLayout.addView(imageView);
        addView(linearLayout);
    }

    public final void i(TextView textView, int i10) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        if (i10 % 3 != 0) {
            layoutParams.setMarginStart(this.dp1);
        }
        layoutParams.weight = 1.0f;
        textView.setLayoutParams(layoutParams);
        textView.setBackgroundColor(Color.parseColor("#FFFFFF"));
        textView.setGravity(17);
        textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
        int i11 = i10 + 1;
        textView.setId(i11);
        textView.setTextAlignment(4);
        textView.setIncludeFontPadding(false);
        textView.getPaint().setFakeBoldText(true);
        textView.setTextColor(this.textColor);
        textView.setTextSize(0, this.textS);
        textView.setPadding(0, 0, 0, 0);
        final String strValueOf = String.valueOf(i11);
        textView.setText(strValueOf);
        textView.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.pay.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DigitBoardView.j(this.f38298a, strValueOf, view);
            }
        });
    }

    public final void k() {
        removeAllViews();
        for (int i10 = 0; i10 < 3; i10++) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.keyHeight);
            layoutParams.topMargin = this.dp1;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setLayoutParams(layoutParams);
            e(linearLayout, i10);
            addView(linearLayout);
        }
        f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DigitBoardView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitBoardView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.content = "";
        this.dp1 = INSTANCE.dp2px(1.0f);
        this.dp20 = r0.dp2px(20.0f);
        this.dp49 = r0.dp2px(49.0f);
        d(context, attributeSet, i10);
    }

    public /* synthetic */ DigitBoardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
