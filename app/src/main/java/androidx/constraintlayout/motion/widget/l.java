package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R$styleable;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class l extends e {
    public static final String CROSS = "CROSS";
    public static final int KEY_TYPE = 5;
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11685e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11686f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f11688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f11689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f11692l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11693m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11696p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11701u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11702v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RectF f11703w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RectF f11704x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HashMap f11705y;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f11706a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f11706a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyTrigger_framePosition, 8);
            f11706a.append(R$styleable.KeyTrigger_onCross, 4);
            f11706a.append(R$styleable.KeyTrigger_onNegativeCross, 1);
            f11706a.append(R$styleable.KeyTrigger_onPositiveCross, 2);
            f11706a.append(R$styleable.KeyTrigger_motionTarget, 7);
            f11706a.append(R$styleable.KeyTrigger_triggerId, 6);
            f11706a.append(R$styleable.KeyTrigger_triggerSlack, 5);
            f11706a.append(R$styleable.KeyTrigger_motion_triggerOnCollision, 9);
            f11706a.append(R$styleable.KeyTrigger_motion_postLayoutCollision, 10);
            f11706a.append(R$styleable.KeyTrigger_triggerReceiver, 11);
            f11706a.append(R$styleable.KeyTrigger_viewTransitionOnCross, 12);
            f11706a.append(R$styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
            f11706a.append(R$styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        public static void read(l lVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f11706a.get(index)) {
                    case 1:
                        lVar.f11688h = typedArray.getString(index);
                        break;
                    case 2:
                        lVar.f11689i = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f11706a.get(index));
                        break;
                    case 4:
                        lVar.f11686f = typedArray.getString(index);
                        break;
                    case 5:
                        lVar.f11693m = typedArray.getFloat(index, lVar.f11693m);
                        break;
                    case 6:
                        lVar.f11690j = typedArray.getResourceId(index, lVar.f11690j);
                        break;
                    case 7:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, lVar.f11608b);
                            lVar.f11608b = resourceId;
                            if (resourceId == -1) {
                                lVar.f11609c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            lVar.f11609c = typedArray.getString(index);
                        } else {
                            lVar.f11608b = typedArray.getResourceId(index, lVar.f11608b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, lVar.f11607a);
                        lVar.f11607a = integer;
                        lVar.f11697q = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        lVar.f11691k = typedArray.getResourceId(index, lVar.f11691k);
                        break;
                    case 10:
                        lVar.f11699s = typedArray.getBoolean(index, lVar.f11699s);
                        break;
                    case 11:
                        lVar.f11687g = typedArray.getResourceId(index, lVar.f11687g);
                        break;
                    case 12:
                        lVar.f11702v = typedArray.getResourceId(index, lVar.f11702v);
                        break;
                    case 13:
                        lVar.f11700t = typedArray.getResourceId(index, lVar.f11700t);
                        break;
                    case 14:
                        lVar.f11701u = typedArray.getResourceId(index, lVar.f11701u);
                        break;
                }
            }
        }
    }

    public l() {
        int i10 = e.UNSET;
        this.f11687g = i10;
        this.f11688h = null;
        this.f11689i = null;
        this.f11690j = i10;
        this.f11691k = i10;
        this.f11692l = null;
        this.f11693m = 0.1f;
        this.f11694n = true;
        this.f11695o = true;
        this.f11696p = true;
        this.f11697q = Float.NaN;
        this.f11699s = false;
        this.f11700t = i10;
        this.f11701u = i10;
        this.f11702v = i10;
        this.f11703w = new RectF();
        this.f11704x = new RectF();
        this.f11705y = new HashMap();
        this.mType = 5;
        this.f11610d = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void addValues(HashMap<String, androidx.constraintlayout.motion.utils.d> map) {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void conditionallyFire(float r10, android.view.View r11) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.l.conditionallyFire(float, android.view.View):void");
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public e copy(e eVar) {
        super.copy(eVar);
        l lVar = (l) eVar;
        this.f11685e = lVar.f11685e;
        this.f11686f = lVar.f11686f;
        this.f11687g = lVar.f11687g;
        this.f11688h = lVar.f11688h;
        this.f11689i = lVar.f11689i;
        this.f11690j = lVar.f11690j;
        this.f11691k = lVar.f11691k;
        this.f11692l = lVar.f11692l;
        this.f11693m = lVar.f11693m;
        this.f11694n = lVar.f11694n;
        this.f11695o = lVar.f11695o;
        this.f11696p = lVar.f11696p;
        this.f11697q = lVar.f11697q;
        this.f11698r = lVar.f11698r;
        this.f11699s = lVar.f11699s;
        this.f11703w = lVar.f11703w;
        this.f11704x = lVar.f11704x;
        this.f11705y = lVar.f11705y;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void getAttributeNames(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void load(Context context, AttributeSet attributeSet) {
        a.read(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyTrigger), context);
    }

    public final void q(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(v8.a.JWT_DELIMITER)) {
            r(str, view);
            return;
        }
        if (this.f11705y.containsKey(str)) {
            method = (Method) this.f11705y.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f11705y.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f11705y.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + b.getName(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f11686f + "\"on class " + view.getClass().getSimpleName() + " " + b.getName(view));
        }
    }

    public final void r(String str, View view) {
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f11610d.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11610d.get(str2);
                if (constraintAttribute != null) {
                    constraintAttribute.applyCustom(view);
                }
            }
        }
    }

    public final void s(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.e
    public void setValue(String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1594793529:
                if (str.equals("positiveCross")) {
                    b10 = 0;
                }
                break;
            case -966421266:
                if (str.equals("viewTransitionOnPositiveCross")) {
                    b10 = 1;
                }
                break;
            case -786670827:
                if (str.equals("triggerCollisionId")) {
                    b10 = 2;
                }
                break;
            case -648752941:
                if (str.equals("triggerID")) {
                    b10 = 3;
                }
                break;
            case -638126837:
                if (str.equals("negativeCross")) {
                    b10 = 4;
                }
                break;
            case -76025313:
                if (str.equals("triggerCollisionView")) {
                    b10 = 5;
                }
                break;
            case -9754574:
                if (str.equals("viewTransitionOnNegativeCross")) {
                    b10 = 6;
                }
                break;
            case 64397344:
                if (str.equals("CROSS")) {
                    b10 = 7;
                }
                break;
            case 364489912:
                if (str.equals("triggerSlack")) {
                    b10 = 8;
                }
                break;
            case 1301930599:
                if (str.equals("viewTransitionOnCross")) {
                    b10 = 9;
                }
                break;
            case 1401391082:
                if (str.equals("postLayout")) {
                    b10 = 10;
                }
                break;
            case 1535404999:
                if (str.equals("triggerReceiver")) {
                    b10 = Ascii.VT;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.f11689i = obj.toString();
                break;
            case 1:
                this.f11701u = d(obj);
                break;
            case 2:
                this.f11691k = d(obj);
                break;
            case 3:
                this.f11690j = d(obj);
                break;
            case 4:
                this.f11688h = obj.toString();
                break;
            case 5:
                this.f11692l = (View) obj;
                break;
            case 6:
                this.f11700t = d(obj);
                break;
            case 7:
                this.f11686f = obj.toString();
                break;
            case 8:
                this.f11693m = c(obj);
                break;
            case 9:
                this.f11702v = d(obj);
                break;
            case 10:
                this.f11699s = b(obj);
                break;
            case 11:
                this.f11687g = d(obj);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    /* JADX INFO: renamed from: clone */
    public e mo3802clone() {
        return new l().copy(this);
    }
}
