package pro.xworld.usagewindow;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Lpro/xworld/usagewindow/ScoreInputView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "title", "type", "", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Pair;", "", "getValue", "()Lkotlin/Pair;", "a", "()V", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvTitle", "Landroidx/appcompat/widget/AppCompatEditText;", "b", "Landroidx/appcompat/widget/AppCompatEditText;", "edtNum", "c", "Ljava/lang/String;", "d", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScoreInputView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public TextView tvTitle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AppCompatEditText edtNum;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScoreInputView(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        a();
    }

    public final void a() {
        setOrientation(0);
    }

    public final Pair<String, Number> getValue() {
        Object objValueOf;
        if (this.title == null || this.type == null) {
            return null;
        }
        AppCompatEditText appCompatEditText = this.edtNum;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText = null;
        }
        String strValueOf = String.valueOf(appCompatEditText.getText());
        try {
            objValueOf = kotlin.text.z.equals("float", this.type, true) ? Float.valueOf(Float.parseFloat(strValueOf)) : Integer.valueOf(Integer.parseInt(strValueOf));
        } catch (Exception unused) {
            objValueOf = null;
        }
        if (objValueOf == null) {
            return null;
        }
        String str = this.title;
        Intrinsics.checkNotNull(str);
        return new Pair<>(str, objValueOf);
    }

    public final void show(@NotNull String title, @NotNull String type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = title;
        this.type = type;
        removeAllViews();
        TextView textView = new TextView(getContext());
        this.tvTitle = textView;
        textView.setTextSize(16.0f);
        TextView textView2 = this.tvTitle;
        AppCompatEditText appCompatEditText = null;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView2 = null;
        }
        textView2.setTextColor(-1);
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        textView3.setMaxLines(1);
        TextView textView4 = this.tvTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView4 = null;
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        TextView textView5 = this.tvTitle;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView5 = null;
        }
        textView5.getPaint().setFlags(33);
        View view = this.tvTitle;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            view = null;
        }
        addView(view);
        AppCompatEditText appCompatEditText2 = new AppCompatEditText(getContext());
        this.edtNum = appCompatEditText2;
        appCompatEditText2.setTextSize(14.0f);
        AppCompatEditText appCompatEditText3 = this.edtNum;
        if (appCompatEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText3 = null;
        }
        appCompatEditText3.setTextColor(-1);
        AppCompatEditText appCompatEditText4 = this.edtNum;
        if (appCompatEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText4 = null;
        }
        appCompatEditText4.setMaxLines(1);
        AppCompatEditText appCompatEditText5 = this.edtNum;
        if (appCompatEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText5 = null;
        }
        appCompatEditText5.setEllipsize(truncateAt);
        AppCompatEditText appCompatEditText6 = this.edtNum;
        if (appCompatEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText6 = null;
        }
        appCompatEditText6.getPaint().setFlags(33);
        AppCompatEditText appCompatEditText7 = this.edtNum;
        if (appCompatEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText7 = null;
        }
        appCompatEditText7.setBackgroundResource(R$drawable.bg_score_input);
        try {
            if (Build.VERSION.SDK_INT >= 35) {
                AppCompatEditText appCompatEditText8 = this.edtNum;
                if (appCompatEditText8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("edtNum");
                    appCompatEditText8 = null;
                }
                appCompatEditText8.setLocalePreferredLineHeightForMinimumUsed(false);
                AppCompatEditText appCompatEditText9 = this.edtNum;
                if (appCompatEditText9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("edtNum");
                    appCompatEditText9 = null;
                }
                appCompatEditText9.requestLayout();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 33.0f, getResources().getDisplayMetrics()));
        AppCompatEditText appCompatEditText10 = this.edtNum;
        if (appCompatEditText10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            appCompatEditText10 = null;
        }
        appCompatEditText10.setPadding(iApplyDimension2, 0, iApplyDimension2, 0);
        layoutParams.setMarginStart(iApplyDimension);
        View view2 = this.edtNum;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            view2 = null;
        }
        addView(view2, layoutParams);
        TextView textView6 = this.tvTitle;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView6 = null;
        }
        String upperCase = title.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        textView6.setText(upperCase);
        if (kotlin.text.z.equals("float", type, true)) {
            AppCompatEditText appCompatEditText11 = this.edtNum;
            if (appCompatEditText11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("edtNum");
                appCompatEditText11 = null;
            }
            appCompatEditText11.setInputType(8192);
            AppCompatEditText appCompatEditText12 = this.edtNum;
            if (appCompatEditText12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            } else {
                appCompatEditText = appCompatEditText12;
            }
            appCompatEditText.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
            return;
        }
        if (kotlin.text.z.equals(org.web3j.abi.datatypes.l.TYPE_NAME, type, true)) {
            AppCompatEditText appCompatEditText13 = this.edtNum;
            if (appCompatEditText13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("edtNum");
                appCompatEditText13 = null;
            }
            appCompatEditText13.setInputType(4096);
            AppCompatEditText appCompatEditText14 = this.edtNum;
            if (appCompatEditText14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("edtNum");
            } else {
                appCompatEditText = appCompatEditText14;
            }
            appCompatEditText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScoreInputView(@NotNull Context context, @NotNull AttributeSet attrs) {
        this(context, attrs, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoreInputView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        a();
    }
}
