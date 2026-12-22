package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.p;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class f extends a {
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
    public static final int TYPE_CROSS = 312;
    public static final int TYPE_NEGATIVE_CROSS = 310;
    public static final int TYPE_POSITIVE_CROSS = 309;
    public static final int TYPE_POST_LAYOUT = 304;
    public static final int TYPE_TRIGGER_COLLISION_ID = 307;
    public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
    public static final int TYPE_TRIGGER_ID = 308;
    public static final int TYPE_TRIGGER_RECEIVER = 311;
    public static final int TYPE_TRIGGER_SLACK = 305;
    public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
    public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
    public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11034c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11035d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11050s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.e f11051t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.e f11052u;

    public f() {
        int i10 = a.UNSET;
        this.f11036e = i10;
        this.f11037f = null;
        this.f11038g = null;
        this.f11039h = i10;
        this.f11040i = i10;
        this.f11041j = 0.1f;
        this.f11042k = true;
        this.f11043l = true;
        this.f11044m = true;
        this.f11045n = Float.NaN;
        this.f11047p = false;
        this.f11048q = i10;
        this.f11049r = i10;
        this.f11050s = i10;
        this.f11051t = new androidx.constraintlayout.core.motion.utils.e();
        this.f11052u = new androidx.constraintlayout.core.motion.utils.e();
        this.mType = 5;
        this.mCustom = new HashMap<>();
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void addValues(HashMap<String, p> map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void getAttributeNames(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        str.getClass();
        switch (str) {
            case "positiveCross":
                return 309;
            case "viewTransitionOnPositiveCross":
                return 302;
            case "triggerCollisionId":
                return 307;
            case "triggerID":
                return 308;
            case "negativeCross":
                return 310;
            case "triggerCollisionView":
                return 306;
            case "viewTransitionOnNegativeCross":
                return 303;
            case "triggerSlack":
                return 305;
            case "viewTransitionOnCross":
                return 301;
            case "postLayout":
                return 304;
            case "triggerReceiver":
                return 311;
            default:
                return -1;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 == 307) {
            this.f11040i = i11;
            return true;
        }
        if (i10 == 308) {
            this.f11039h = b(Integer.valueOf(i11));
            return true;
        }
        if (i10 == 311) {
            this.f11036e = i11;
            return true;
        }
        switch (i10) {
            case 301:
                this.f11050s = i11;
                return true;
            case 302:
                this.f11049r = i11;
                return true;
            case 303:
                this.f11048q = i11;
                return true;
            default:
                return super.setValue(i10, i11);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    /* JADX INFO: renamed from: clone */
    public a mo3801clone() {
        return new f().copy((a) this);
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public f copy(a aVar) {
        super.copy(aVar);
        f fVar = (f) aVar;
        this.f11034c = fVar.f11034c;
        this.f11035d = fVar.f11035d;
        this.f11036e = fVar.f11036e;
        this.f11037f = fVar.f11037f;
        this.f11038g = fVar.f11038g;
        this.f11039h = fVar.f11039h;
        this.f11040i = fVar.f11040i;
        this.f11041j = fVar.f11041j;
        this.f11042k = fVar.f11042k;
        this.f11043l = fVar.f11043l;
        this.f11044m = fVar.f11044m;
        this.f11045n = fVar.f11045n;
        this.f11046o = fVar.f11046o;
        this.f11047p = fVar.f11047p;
        this.f11051t = fVar.f11051t;
        this.f11052u = fVar.f11052u;
        return this;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        if (i10 != 305) {
            return super.setValue(i10, f10);
        }
        this.f11041j = f10;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (i10 == 309) {
            this.f11038g = str;
            return true;
        }
        if (i10 == 310) {
            this.f11037f = str;
            return true;
        }
        if (i10 != 312) {
            return super.setValue(i10, str);
        }
        this.f11035d = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, boolean z10) {
        if (i10 != 304) {
            return super.setValue(i10, z10);
        }
        this.f11047p = z10;
        return true;
    }

    public void conditionallyFire(float f10, r4.e eVar) {
    }
}
