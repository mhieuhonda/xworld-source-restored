package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.transition.a;
import androidx.transition.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p0 extends n {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private int mMode;
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    public class a extends o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f15383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f15384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f15385c;

        public a(ViewGroup viewGroup, View view, View view2) {
            this.f15383a = viewGroup;
            this.f15384b = view;
            this.f15385c = view2;
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionEnd(@NonNull n nVar) {
            this.f15385c.setTag(R$id.save_overlay_view, null);
            z.a(this.f15383a).remove(this.f15384b);
            nVar.removeListener(this);
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionPause(@NonNull n nVar) {
            z.a(this.f15383a).remove(this.f15384b);
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionResume(@NonNull n nVar) {
            if (this.f15384b.getParent() == null) {
                z.a(this.f15383a).add(this.f15384b);
            } else {
                p0.this.cancel();
            }
        }
    }

    public static class b extends AnimatorListenerAdapter implements n.g, a.InterfaceC0226a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f15387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f15389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f15390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f15392f = false;

        public b(View view, int i10, boolean z10) {
            this.f15387a = view;
            this.f15388b = i10;
            this.f15389c = (ViewGroup) view.getParent();
            this.f15390d = z10;
            b(true);
        }

        public final void a() {
            if (!this.f15392f) {
                c0.h(this.f15387a, this.f15388b);
                ViewGroup viewGroup = this.f15389c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        public final void b(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f15390d || this.f15391e == z10 || (viewGroup = this.f15389c) == null) {
                return;
            }
            this.f15391e = z10;
            z.c(viewGroup, z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15392f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0226a
        public void onAnimationPause(Animator animator) {
            if (this.f15392f) {
                return;
            }
            c0.h(this.f15387a, this.f15388b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0226a
        public void onAnimationResume(Animator animator) {
            if (this.f15392f) {
                return;
            }
            c0.h(this.f15387a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.n.g
        public void onTransitionCancel(@NonNull n nVar) {
        }

        @Override // androidx.transition.n.g
        public void onTransitionEnd(@NonNull n nVar) {
            a();
            nVar.removeListener(this);
        }

        @Override // androidx.transition.n.g
        public void onTransitionPause(@NonNull n nVar) {
            b(false);
        }

        @Override // androidx.transition.n.g
        public void onTransitionResume(@NonNull n nVar) {
            b(true);
        }

        @Override // androidx.transition.n.g
        public void onTransitionStart(@NonNull n nVar) {
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f15397e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f15398f;
    }

    public p0() {
        this.mMode = 3;
    }

    private void captureValues(u uVar) {
        uVar.values.put(PROPNAME_VISIBILITY, Integer.valueOf(uVar.view.getVisibility()));
        uVar.values.put(PROPNAME_PARENT, uVar.view.getParent());
        int[] iArr = new int[2];
        uVar.view.getLocationOnScreen(iArr);
        uVar.values.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    @Override // androidx.transition.n
    public void captureEndValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    @Override // androidx.transition.n
    public void captureStartValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    @Override // androidx.transition.n
    public Animator createAnimator(@NonNull ViewGroup viewGroup, u uVar, u uVar2) {
        c cVarS = s(uVar, uVar2);
        if (!cVarS.f15393a) {
            return null;
        }
        if (cVarS.f15397e == null && cVarS.f15398f == null) {
            return null;
        }
        return cVarS.f15394b ? onAppear(viewGroup, uVar, cVarS.f15395c, uVar2, cVarS.f15396d) : onDisappear(viewGroup, uVar, cVarS.f15395c, uVar2, cVarS.f15396d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.n
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.n
    public boolean isTransitionRequired(u uVar, u uVar2) {
        if (uVar == null && uVar2 == null) {
            return false;
        }
        if (uVar != null && uVar2 != null && uVar2.values.containsKey(PROPNAME_VISIBILITY) != uVar.values.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        c cVarS = s(uVar, uVar2);
        return cVarS.f15393a && (cVarS.f15395c == 0 || cVarS.f15396d == 0);
    }

    public boolean isVisible(u uVar) {
        if (uVar == null) {
            return false;
        }
        return ((Integer) uVar.values.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) uVar.values.get(PROPNAME_PARENT)) != null;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, u uVar, u uVar2) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, u uVar, u uVar2) {
        return null;
    }

    public final c s(u uVar, u uVar2) {
        c cVar = new c();
        cVar.f15393a = false;
        cVar.f15394b = false;
        if (uVar == null || !uVar.values.containsKey(PROPNAME_VISIBILITY)) {
            cVar.f15395c = -1;
            cVar.f15397e = null;
        } else {
            cVar.f15395c = ((Integer) uVar.values.get(PROPNAME_VISIBILITY)).intValue();
            cVar.f15397e = (ViewGroup) uVar.values.get(PROPNAME_PARENT);
        }
        if (uVar2 == null || !uVar2.values.containsKey(PROPNAME_VISIBILITY)) {
            cVar.f15396d = -1;
            cVar.f15398f = null;
        } else {
            cVar.f15396d = ((Integer) uVar2.values.get(PROPNAME_VISIBILITY)).intValue();
            cVar.f15398f = (ViewGroup) uVar2.values.get(PROPNAME_PARENT);
        }
        if (uVar != null && uVar2 != null) {
            int i10 = cVar.f15395c;
            int i11 = cVar.f15396d;
            if (i10 != i11 || cVar.f15397e != cVar.f15398f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f15394b = false;
                        cVar.f15393a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f15394b = true;
                        cVar.f15393a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f15398f == null) {
                        cVar.f15394b = false;
                        cVar.f15393a = true;
                        return cVar;
                    }
                    if (cVar.f15397e == null) {
                        cVar.f15394b = true;
                        cVar.f15393a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (uVar == null && cVar.f15396d == 0) {
                cVar.f15394b = true;
                cVar.f15393a = true;
                return cVar;
            }
            if (uVar2 == null && cVar.f15395c == 0) {
                cVar.f15394b = false;
                cVar.f15393a = true;
            }
        }
        return cVar;
    }

    public void setMode(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.mMode = i10;
    }

    public Animator onAppear(ViewGroup viewGroup, u uVar, int i10, u uVar2, int i11) {
        if ((this.mMode & 1) != 1 || uVar2 == null) {
            return null;
        }
        if (uVar == null) {
            View view = (View) uVar2.view.getParent();
            if (s(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).f15393a) {
                return null;
            }
        }
        return onAppear(viewGroup, uVar2.view, uVar, uVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[PHI: r2
      0x0069: PHI (r2v3 android.view.View) = 
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v6 android.view.View)
     binds: [B:26:0x003e, B:31:0x004d, B:37:0x0076, B:39:0x0079, B:41:0x007f, B:43:0x0083, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator onDisappear(android.view.ViewGroup r10, androidx.transition.u r11, int r12, androidx.transition.u r13, int r14) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.p0.onDisappear(android.view.ViewGroup, androidx.transition.u, int, androidx.transition.u, int):android.animation.Animator");
    }

    @SuppressLint({"RestrictedApi"})
    public p0(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f15353e);
        int namedInt = v4.k.getNamedInt(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (namedInt != 0) {
            setMode(namedInt);
        }
    }
}
