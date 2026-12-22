package com.github.razir.progressbutton;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ButtonTextAnimatorExtensionsKt {

    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f18258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f18259b;

        public a(TextView textView, h hVar) {
            this.f18258a = textView;
            this.f18259b = hVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            ButtonTextAnimatorExtensionsKt.d(this.f18258a);
            ButtonTextAnimatorExtensionsKt.b(this.f18258a, animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            ButtonTextAnimatorExtensionsKt.b(this.f18258a, animation);
            ButtonTextAnimatorExtensionsKt.d(this.f18258a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            ButtonTextAnimatorExtensionsKt.a(this.f18258a, animation);
        }
    }

    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f18260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f18261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SpannableString f18262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f18263d;

        public b(TextView textView, h hVar, SpannableString spannableString, ObjectAnimator objectAnimator) {
            this.f18260a = textView;
            this.f18261b = hVar;
            this.f18262c = spannableString;
            this.f18263d = objectAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            this.f18260a.setText(this.f18262c);
            ButtonTextAnimatorExtensionsKt.d(this.f18260a);
            ButtonTextAnimatorExtensionsKt.b(this.f18260a, animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            this.f18260a.setText(this.f18262c);
            this.f18263d.start();
            ButtonTextAnimatorExtensionsKt.b(this.f18260a, animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            ButtonTextAnimatorExtensionsKt.a(this.f18260a, animation);
        }
    }

    public static final void a(TextView textView, Animator animator) {
        if (!f.getActiveAnimations().containsKey(textView)) {
            f.getActiveAnimations().put(textView, f0.mutableListOf(animator));
            return;
        }
        List<Animator> list = f.getActiveAnimations().get(textView);
        if (list != null) {
            list.add(animator);
        }
    }

    public static final void animateTextChange(@NotNull TextView animateTextChange, String str) {
        Intrinsics.checkParameterIsNotNull(animateTextChange, "$this$animateTextChange");
        animateTextChange(animateTextChange, str != null ? new SpannableString(str) : null);
    }

    public static final void attachTextChangeAnimator(@NotNull TextView textView) {
        attachTextChangeAnimator$default(textView, null, 1, null);
    }

    public static /* synthetic */ void attachTextChangeAnimator$default(TextView textView, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new Function1<h, Unit>() { // from class: com.github.razir.progressbutton.ButtonTextAnimatorExtensionsKt.attachTextChangeAnimator.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
                    invoke2(hVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull h receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                }
            };
        }
        attachTextChangeAnimator(textView, (Function1<? super h, Unit>) function1);
    }

    public static final void b(TextView textView, Animator animator) {
        if (f.getActiveAnimations().containsKey(textView)) {
            List<Animator> list = f.getActiveAnimations().get(textView);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(list, "activeAnimations[this]!!");
            List<Animator> list2 = list;
            list2.remove(animator);
            if (list2.isEmpty()) {
                f.getActiveAnimations().remove(textView);
            }
        }
    }

    public static final int c(TextView textView) {
        h hVar = f.getAttachedViews().get(textView);
        if (hVar == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(hVar, "attachedViews[this]!!");
        h hVar2 = hVar;
        if (hVar2.getTextColorList() == null) {
            return hVar2.getTextColor();
        }
        int[] drawableState = textView.getDrawableState();
        ColorStateList textColorList = hVar2.getTextColorList();
        if (textColorList == null) {
            Intrinsics.throwNpe();
        }
        return textColorList.getColorForState(drawableState, -16777216);
    }

    public static final void cancelAnimations(@NotNull TextView cancelAnimations) {
        Intrinsics.checkParameterIsNotNull(cancelAnimations, "$this$cancelAnimations");
        if (f.getActiveAnimations().containsKey(cancelAnimations)) {
            List<Animator> list = f.getActiveAnimations().get(cancelAnimations);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(list, "activeAnimations[this]!!");
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
            f.getActiveAnimations().remove(cancelAnimations);
        }
    }

    public static final void d(TextView textView) {
        if (isAnimatorAttached(textView)) {
            h hVar = f.getAttachedViews().get(textView);
            if (hVar == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(hVar, "attachedViews[this]!!");
            h hVar2 = hVar;
            ColorStateList textColorList = hVar2.getTextColorList();
            if (textColorList != null) {
                textView.setTextColor(textColorList);
            } else {
                textView.setTextColor(hVar2.getTextColor());
            }
        }
    }

    public static final void detachTextChangeAnimator(@NotNull TextView detachTextChangeAnimator) {
        Intrinsics.checkParameterIsNotNull(detachTextChangeAnimator, "$this$detachTextChangeAnimator");
        if (f.getAttachedViews().containsKey(detachTextChangeAnimator)) {
            cancelAnimations(detachTextChangeAnimator);
            f.getAttachedViews().remove(detachTextChangeAnimator);
            f.removeTextAnimationAttachViewListener(detachTextChangeAnimator);
        }
    }

    public static final boolean isAnimatorAttached(@NotNull TextView isAnimatorAttached) {
        Intrinsics.checkParameterIsNotNull(isAnimatorAttached, "$this$isAnimatorAttached");
        return f.getAttachedViews().containsKey(isAnimatorAttached);
    }

    public static final void animateTextChange(@NotNull TextView animateTextChange, SpannableString spannableString) {
        Intrinsics.checkParameterIsNotNull(animateTextChange, "$this$animateTextChange");
        cancelAnimations(animateTextChange);
        h hVar = f.getAttachedViews().get(animateTextChange);
        if (hVar == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(hVar, "attachedViews[this]!!");
        h hVar2 = hVar;
        int iC = c(animateTextChange);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animateTextChange, "textColor", androidx.core.graphics.c.setAlphaComponent(iC, 0), iC);
        objectAnimatorOfInt.setDuration(hVar2.getFadeInMills());
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt.addListener(new a(animateTextChange, hVar2));
        objectAnimatorOfInt.start();
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(animateTextChange, "textColor", iC, androidx.core.graphics.c.setAlphaComponent(iC, 0));
        objectAnimatorOfInt2.setDuration(hVar2.getFadeOutMills());
        objectAnimatorOfInt2.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt2.addListener(new b(animateTextChange, hVar2, spannableString, objectAnimatorOfInt));
        objectAnimatorOfInt2.start();
    }

    public static final void attachTextChangeAnimator(@NotNull TextView attachTextChangeAnimator, @NotNull Function1<? super h, Unit> params) {
        Intrinsics.checkParameterIsNotNull(attachTextChangeAnimator, "$this$attachTextChangeAnimator");
        Intrinsics.checkParameterIsNotNull(params, "params");
        h hVar = new h();
        params.invoke(hVar);
        attachTextChangeAnimator(attachTextChangeAnimator, hVar);
    }

    public static final void attachTextChangeAnimator(@NotNull TextView attachTextChangeAnimator, h hVar) {
        Intrinsics.checkParameterIsNotNull(attachTextChangeAnimator, "$this$attachTextChangeAnimator");
        h hVar2 = hVar != null ? hVar : new h();
        if (hVar2.getUseCurrentTextColor()) {
            hVar2.setTextColorList(attachTextChangeAnimator.getTextColors());
        } else if (hVar2.getTextColorRes() != null) {
            Context context = attachTextChangeAnimator.getContext();
            Integer textColorRes = hVar2.getTextColorRes();
            if (textColorRes == null) {
                Intrinsics.throwNpe();
            }
            hVar2.setTextColor(ContextCompat.getColor(context, textColorRes.intValue()));
        }
        f.addTextAnimationAttachViewListener(attachTextChangeAnimator);
        f.getAttachedViews().put(attachTextChangeAnimator, hVar);
    }
}
