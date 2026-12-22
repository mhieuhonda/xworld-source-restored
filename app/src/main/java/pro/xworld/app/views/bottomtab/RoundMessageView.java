package pro.xworld.app.views.bottomtab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import cn.u3;
import com.google.android.material.timepicker.TimeModel;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0011¨\u0006!"}, d2 = {"Lpro/xworld/app/views/bottomtab/RoundMessageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "hasMessage", "", "setHasMessage", "(Z)V", "color", "setMessageNumberColor", "(I)V", "()Z", "a", "I", "mMessageNumber", "b", "Z", "Lcn/u3;", "c", "Lcn/u3;", "binding", "number", "getMessageNumber", "()I", "setMessageNumber", "messageNumber", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RoundMessageView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int mMessageNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public boolean hasMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final u3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundMessageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: getMessageNumber, reason: from getter */
    public final int getMMessageNumber() {
        return this.mMessageNumber;
    }

    /* JADX INFO: renamed from: hasMessage, reason: from getter */
    public final boolean getHasMessage() {
        return this.hasMessage;
    }

    public final void setHasMessage(boolean hasMessage) {
        this.hasMessage = hasMessage;
        if (!hasMessage) {
            this.binding.oval.setVisibility(4);
            this.binding.msg.setVisibility(4);
        } else if (this.mMessageNumber <= 0) {
            this.binding.oval.setVisibility(0);
        } else {
            this.binding.msg.setVisibility(0);
            this.binding.oval.setVisibility(4);
        }
    }

    public final void setMessageNumber(int i10) {
        this.mMessageNumber = i10;
        if (i10 <= 0) {
            this.binding.msg.setVisibility(4);
            if (this.hasMessage) {
                this.binding.oval.setVisibility(0);
                return;
            }
            return;
        }
        this.binding.oval.setVisibility(4);
        this.binding.msg.setVisibility(0);
        int i11 = this.mMessageNumber;
        if (i11 < 10) {
            this.binding.msg.setTextSize(1, 12.0f);
        } else if (i11 > 99) {
            this.binding.msg.setTextSize(1, 8.0f);
        } else {
            this.binding.msg.setTextSize(1, 10.0f);
        }
        int i12 = this.mMessageNumber;
        if (i12 <= 99) {
            TextView textView = this.binding.msg;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ENGLISH, TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            return;
        }
        TextView textView2 = this.binding.msg;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.ENGLISH, "%d+", Arrays.copyOf(new Object[]{99}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
    }

    public final void setMessageNumberColor(int color) {
        this.binding.msg.setTextColor(color);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundMessageView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundMessageView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        u3 u3VarInflate = u3.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(u3VarInflate, "inflate(...)");
        this.binding = u3VarInflate;
        u3VarInflate.msg.setTextSize(1, 10.0f);
    }

    public /* synthetic */ RoundMessageView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
