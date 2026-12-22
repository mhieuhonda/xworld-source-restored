package pro.xworld.app.views;

import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.views.z0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f42924a = false;

    public static final class a extends androidx.transition.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f42925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CharSequence f42926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function1 f42927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CharSequence f42928d;

        public a(TextView textView, CharSequence charSequence, Function1 function1, CharSequence charSequence2) {
            this.f42925a = textView;
            this.f42926b = charSequence;
            this.f42927c = function1;
            this.f42928d = charSequence2;
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionCancel(androidx.transition.n transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            transition.removeListener(this);
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionEnd(androidx.transition.n transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            transition.removeListener(this);
            this.f42925a.getLayoutParams().height = -2;
            TextView textView = this.f42925a;
            textView.setLayoutParams(textView.getLayoutParams());
            this.f42925a.setText(this.f42926b);
            Function1 function1 = this.f42927c;
            if (function1 != null) {
                function1.invoke(this.f42928d);
            }
        }
    }

    public static final class b extends androidx.transition.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f42929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CharSequence f42930b;

        public b(TextView textView, CharSequence charSequence) {
            this.f42929a = textView;
            this.f42930b = charSequence;
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionCancel(androidx.transition.n transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            transition.removeListener(this);
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionEnd(androidx.transition.n transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            transition.removeListener(this);
            this.f42929a.getLayoutParams().height = -2;
            TextView textView = this.f42929a;
            textView.setLayoutParams(textView.getLayoutParams());
            this.f42929a.setText(this.f42930b);
        }
    }

    public static final class c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f42931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f42932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CharSequence f42933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CharSequence f42934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f42935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ub.n f42936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ CharSequence f42937g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Function1 f42938h;

        public c(TextView textView, Function1 function1, CharSequence charSequence, CharSequence charSequence2, int i10, ub.n nVar, CharSequence charSequence3, Function1 function12) {
            this.f42931a = textView;
            this.f42932b = function1;
            this.f42933c = charSequence;
            this.f42934d = charSequence2;
            this.f42935e = i10;
            this.f42936f = nVar;
            this.f42937g = charSequence3;
            this.f42938h = function12;
        }

        public static final void b(TextView textView, CharSequence charSequence, CharSequence charSequence2, int i10, ub.n nVar, Function1 function1, CharSequence charSequence3, Function1 function12) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            z0.j(function1, charSequence3, textView, charSequence, charSequence2, nVar, function12, z0.e(textView, charSequence, charSequence2, i10, nVar));
            z0.i(">>>>>performance: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f42931a.removeOnLayoutChangeListener(this);
            if (this.f42931a.getLayout() == null) {
                Function1 function1 = this.f42932b;
                CharSequence text = this.f42931a.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                function1.invoke(text);
                return;
            }
            final TextView textView = this.f42931a;
            final CharSequence charSequence = this.f42933c;
            final CharSequence charSequence2 = this.f42934d;
            final int i18 = this.f42935e;
            final ub.n nVar = this.f42936f;
            final Function1 function12 = this.f42932b;
            final CharSequence charSequence3 = this.f42937g;
            final Function1 function13 = this.f42938h;
            textView.post(new Runnable() { // from class: pro.xworld.app.views.a1
                @Override // java.lang.Runnable
                public final void run() {
                    z0.c.b(textView, charSequence, charSequence2, i18, nVar, function12, charSequence3, function13);
                }
            });
        }
    }

    public static final void collapse(@NotNull final TextView textView, @NotNull final CharSequence mainContent, @NotNull CharSequence suffix, final int i10, final androidx.transition.n nVar, @NotNull final ViewGroup sceneRoot, final Function1<? super CharSequence, Unit> function1, final Function1<? super CharSequence, Unit> function12, ub.n nVar2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mainContent, "mainContent");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        final CharSequence text = textView.getText();
        setTextWithSuffix(textView, mainContent, suffix, i10, new Function1() { // from class: pro.xworld.app.views.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z0.g(nVar, function1, textView, text, sceneRoot, (CharSequence) obj);
            }
        }, new Function1() { // from class: pro.xworld.app.views.w0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z0.h(textView, mainContent, i10, function12, (CharSequence) obj);
            }
        }, nVar2);
    }

    public static /* synthetic */ void collapse$default(TextView textView, CharSequence charSequence, CharSequence charSequence2, int i10, androidx.transition.n nVar, ViewGroup viewGroup, Function1 function1, Function1 function12, ub.n nVar2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            nVar = new androidx.transition.c();
        }
        androidx.transition.n nVar3 = nVar;
        if ((i11 & 16) != 0) {
            ViewParent parent = textView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) parent;
        }
        collapse(textView, charSequence, charSequence2, i10, nVar3, viewGroup, (i11 & 32) != 0 ? null : function1, (i11 & 64) != 0 ? null : function12, nVar2);
    }

    public static final int e(TextView textView, CharSequence charSequence, CharSequence charSequence2, int i10, ub.n nVar) {
        Ref.IntRef intRef = new Ref.IntRef();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (textView.getLayout() == null) {
            i("layout is null");
            return -1;
        }
        int iF = f(linkedHashMap, intRef, charSequence, charSequence2, textView, nVar, 0, charSequence.length());
        if (iF <= i10) {
            i("verify <= targetLineCount, verify = " + iF + ", targetLineCount = " + i10);
            textView.setText(charSequence);
            return charSequence.length();
        }
        int length = charSequence.length();
        i("left = 0, right = " + length);
        int i11 = 0;
        while (true) {
            if (i11 > length) {
                break;
            }
            int i12 = (i11 + length) / 2;
            int iF2 = f(linkedHashMap, intRef, charSequence, charSequence2, textView, nVar, 0, i12);
            String str = "binarySearch: (" + i11 + ", " + i12 + ", " + length + "), pLineCount = " + iF2;
            if (iF2 < i10) {
                str = str + ", targetLineCount = " + i10 + ", pLineCount < targetLineCount";
                i11 = i12 + 1;
            } else if (iF2 == i10) {
                int i13 = i12 + 1;
                int iF3 = f(linkedHashMap, intRef, charSequence, charSequence2, textView, nVar, 0, i13);
                str = str + ", nLineCount = " + iF3;
                int i14 = i10 + 1;
                if (iF3 < i14) {
                    i11 = i13;
                } else {
                    if (iF3 == i14) {
                        i("success = " + i12 + ", verifyCount = " + intRef.element);
                        return i12;
                    }
                    i("impossible");
                }
            } else {
                length = i12 - 1;
            }
            i(str + ", text = " + charSequence.subSequence(0, i12).toString() + ((Object) charSequence2));
        }
        i("failed, verifyCount = " + intRef.element);
        return -1;
    }

    public static final void expand(@NotNull TextView textView, @NotNull CharSequence mainContent, androidx.transition.n nVar, @NotNull ViewGroup sceneRoot) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mainContent, "mainContent");
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        textView.setMaxLines(Integer.MAX_VALUE);
        textView.setText(mainContent);
        if (nVar != null) {
            androidx.transition.p.beginDelayedTransition(sceneRoot, nVar);
        }
    }

    public static /* synthetic */ void expand$default(TextView textView, CharSequence charSequence, androidx.transition.n nVar, ViewGroup viewGroup, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.transition.c();
        }
        if ((i10 & 4) != 0) {
            ViewParent parent = textView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) parent;
        }
        expand(textView, charSequence, nVar, viewGroup);
    }

    public static final int f(Map map, Ref.IntRef intRef, CharSequence charSequence, CharSequence charSequence2, TextView textView, ub.n nVar, int i10, int i11) {
        CharSequence charSequence3;
        int i12 = (i10 << 16) | i11;
        Integer num = (Integer) map.get(Integer.valueOf(i12));
        if (num != null) {
            i("verify: " + i11 + " cached");
            return num.intValue();
        }
        intRef.element++;
        CharSequence charSequence4 = charSequence.subSequence(i10, i11).toString() + ((Object) charSequence2);
        if (nVar != null && (charSequence3 = (CharSequence) nVar.invoke(charSequence4, charSequence2, Integer.valueOf(i11))) != null) {
            charSequence4 = charSequence3;
        }
        textView.setText(charSequence4);
        int lineCount = textView.getLineCount();
        i("verify: " + i11 + ", lineCount = " + lineCount);
        map.put(Integer.valueOf(i12), Integer.valueOf(lineCount));
        return lineCount;
    }

    public static final Unit g(androidx.transition.n nVar, Function1 function1, TextView textView, CharSequence charSequence, ViewGroup viewGroup, CharSequence result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (nVar != null) {
            CharSequence text = textView.getText();
            int height = textView.getLayout().getHeight() + textView.getPaddingTop() + textView.getPaddingBottom();
            textView.setText(charSequence);
            textView.getLayoutParams().height = height;
            textView.setLayoutParams(textView.getLayoutParams());
            nVar.addListener(new a(textView, text, function1, result));
            androidx.transition.p.beginDelayedTransition(viewGroup, nVar);
        } else if (function1 != null) {
            function1.invoke(result);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(TextView textView, CharSequence charSequence, int i10, Function1 function1, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        textView.setText(charSequence);
        textView.setMaxLines(i10);
        if (function1 != null) {
            function1.invoke(charSequence);
        }
        return Unit.INSTANCE;
    }

    public static final void i(Object obj) {
        if (f42924a) {
            String.valueOf(obj);
        }
    }

    public static final void j(Function1 function1, CharSequence charSequence, TextView textView, CharSequence charSequence2, CharSequence charSequence3, ub.n nVar, Function1 function12, int i10) {
        CharSequence charSequence4;
        if (i10 < 0) {
            Intrinsics.checkNotNull(charSequence);
            function1.invoke(charSequence);
            return;
        }
        if (i10 < charSequence2.length()) {
            charSequence2 = charSequence2.subSequence(0, i10).toString() + ((Object) charSequence3);
            if (nVar != null && (charSequence4 = (CharSequence) nVar.invoke(charSequence2, charSequence3, Integer.valueOf(i10))) != null) {
                charSequence2 = charSequence4;
            }
        }
        textView.setText(charSequence2);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        function12.invoke(text);
    }

    public static final Unit k(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Unit l(TextView textView, int i10, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        textView.setText(text);
        textView.setMaxLines(i10);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return Unit.INSTANCE;
    }

    public static final void setTextWithAnimator(@NotNull TextView textView, @NotNull CharSequence content) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        setTextWithAnimator$default(textView, content, null, null, 6, null);
    }

    public static /* synthetic */ void setTextWithAnimator$default(TextView textView, CharSequence charSequence, androidx.transition.n nVar, ViewGroup viewGroup, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.transition.c();
        }
        if ((i10 & 4) != 0) {
            ViewParent parent = textView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) parent;
        }
        setTextWithAnimator(textView, charSequence, nVar, viewGroup);
    }

    public static final void setTextWithSuffix(@NotNull TextView textView, @NotNull CharSequence mainContent, @NotNull CharSequence suffix, int i10, @NotNull Function1<? super CharSequence, Unit> onSuccess, @NotNull Function1<? super CharSequence, Unit> onFailed, ub.n nVar) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mainContent, "mainContent");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        CharSequence text = textView.getText();
        if (textView.getLayout() == null) {
            textView.addOnLayoutChangeListener(new c(textView, onFailed, mainContent, suffix, i10, nVar, text, onSuccess));
            textView.requestLayout();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        j(onFailed, text, textView, mainContent, suffix, nVar, onSuccess, e(textView, mainContent, suffix, i10, nVar));
        i(">>>>>performance: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
    }

    public static /* synthetic */ void setTextWithSuffix$default(final TextView textView, CharSequence charSequence, CharSequence charSequence2, final int i10, Function1 function1, Function1 function12, ub.n nVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function1 = new Function1() { // from class: pro.xworld.app.views.x0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return z0.k((CharSequence) obj2);
                }
            };
        }
        Function1 function13 = function1;
        if ((i11 & 16) != 0) {
            function12 = new Function1() { // from class: pro.xworld.app.views.y0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return z0.l(textView, i10, (CharSequence) obj2);
                }
            };
        }
        setTextWithSuffix(textView, charSequence, charSequence2, i10, function13, function12, nVar);
    }

    public static final void setTextWithAnimator(@NotNull TextView textView, @NotNull CharSequence content, @NotNull androidx.transition.n transition) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(transition, "transition");
        setTextWithAnimator$default(textView, content, transition, null, 4, null);
    }

    public static final void setTextWithAnimator(@NotNull TextView textView, @NotNull CharSequence content, @NotNull androidx.transition.n transition, @NotNull ViewGroup sceneRoot) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(transition, "transition");
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        CharSequence text = textView.getText();
        textView.setText(content);
        Layout layout = textView.getLayout();
        if (layout != null) {
            int height = layout.getHeight() + textView.getPaddingTop() + textView.getPaddingBottom();
            textView.setText(text);
            textView.getLayoutParams().height = height;
            textView.setLayoutParams(textView.getLayoutParams());
            transition.addListener(new b(textView, content));
        }
        androidx.transition.p.beginDelayedTransition(sceneRoot, transition);
    }
}
