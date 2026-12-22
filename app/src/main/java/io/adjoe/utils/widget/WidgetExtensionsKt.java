package io.adjoe.utils.widget;

import android.net.Uri;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import io.adjoe.utils.widget.WidgetExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001aP\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006\u001a#\u0010\t\u001a\u00020\u0001*\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0014¨\u0006\u0015"}, d2 = {"enableSwipeUpToDismiss", "", "Landroid/view/View;", "dismissThresholdDp", "", "onDismiss", "Lkotlin/Function1;", "onPanningStart", "onPanningEnd", "loadImageOrHide", "Landroid/widget/ImageView;", "imageUri", "Landroid/net/Uri;", "fallbackRes", "", "(Landroid/widget/ImageView;Landroid/net/Uri;Ljava/lang/Integer;)V", "setTextOrHide", "Landroid/widget/TextView;", "value", "Landroid/text/SpannableString;", "", "foundation_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetExtensions.kt\nio/adjoe/utils/widget/WidgetExtensionsKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,109:1\n254#2,2:110\n*S KotlinDebug\n*F\n+ 1 WidgetExtensions.kt\nio/adjoe/utils/widget/WidgetExtensionsKt\n*L\n41#1:110,2\n*E\n"})
public final class WidgetExtensionsKt {
    public static final boolean a(Ref.FloatRef downY, Ref.FloatRef startTranslationY, Ref.BooleanRef dragging, float f10, Function1 onPanningStart, float f11, Function1 onPanningEnd, final Function1 onDismiss, final View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(downY, "$downY");
        Intrinsics.checkNotNullParameter(startTranslationY, "$startTranslationY");
        Intrinsics.checkNotNullParameter(dragging, "$dragging");
        Intrinsics.checkNotNullParameter(onPanningStart, "$onPanningStart");
        Intrinsics.checkNotNullParameter(onPanningEnd, "$onPanningEnd");
        Intrinsics.checkNotNullParameter(onDismiss, "$onDismiss");
        view.performClick();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            downY.element = motionEvent.getRawY();
            startTranslationY.element = view.getTranslationY();
            dragging.element = false;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawY = motionEvent.getRawY() - downY.element;
                float f12 = startTranslationY.element;
                view.setTranslationY(Math.min(f12 + rawY, f12));
                if (!dragging.element && Math.abs(rawY) > 6 * f10) {
                    dragging.element = true;
                }
                Intrinsics.checkNotNull(view);
                onPanningStart.invoke(view);
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        boolean z10 = startTranslationY.element - view.getTranslationY() > f11;
        Intrinsics.checkNotNull(view);
        onPanningEnd.invoke(view);
        if (z10) {
            view.animate().translationY(startTranslationY.element - (view.getHeight() * 1.2f)).alpha(0.0f).setDuration(160L).withEndAction(new Runnable() { // from class: hb.a
                @Override // java.lang.Runnable
                public final void run() {
                    WidgetExtensionsKt.a(onDismiss, view);
                }
            }).start();
        } else {
            view.animate().translationY(startTranslationY.element).setDuration(140L).start();
        }
        return true;
    }

    public static final void enableSwipeUpToDismiss(@NotNull View view, float f10, @NotNull final Function1<? super View, Unit> onDismiss, @NotNull final Function1<? super View, Unit> onPanningStart, @NotNull final Function1<? super View, Unit> onPanningEnd) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onPanningStart, "onPanningStart");
        Intrinsics.checkNotNullParameter(onPanningEnd, "onPanningEnd");
        final float f11 = view.getResources().getDisplayMetrics().density;
        final float f12 = f10 * f11;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        view.setOnTouchListener(new View.OnTouchListener() { // from class: hb.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return WidgetExtensionsKt.a(floatRef, floatRef2, booleanRef, f11, onPanningStart, f12, onPanningEnd, onDismiss, view2, motionEvent);
            }
        });
    }

    public static /* synthetic */ void enableSwipeUpToDismiss$default(View view, float f10, Function1 function1, Function1 function12, Function1 function13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 24.0f;
        }
        enableSwipeUpToDismiss(view, f10, function1, function12, function13);
    }

    public static final void loadImageOrHide(@NotNull ImageView imageView, Uri uri, Integer num) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (uri != null) {
            imageView.setImageURI(uri);
        } else if (num != null) {
            imageView.setImageResource(num.intValue());
        } else {
            imageView.setVisibility(8);
        }
    }

    public static final void setTextOrHide(@NotNull TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || e0.isBlank(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    public static final void setTextOrHide(@NotNull TextView textView, SpannableString spannableString) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (spannableString != null && !e0.isBlank(spannableString)) {
            textView.setText(spannableString);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public static final void a(Function1 onDismiss, View view) {
        Intrinsics.checkNotNullParameter(onDismiss, "$onDismiss");
        Intrinsics.checkNotNull(view);
        onDismiss.invoke(view);
    }
}
