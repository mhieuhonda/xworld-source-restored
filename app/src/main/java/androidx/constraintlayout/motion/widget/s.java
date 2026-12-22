package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes3.dex */
public class s {
    public static final int COMPLETE_MODE_CONTINUOUS_VELOCITY = 0;
    public static final int COMPLETE_MODE_SPRING = 1;
    public static final int DRAG_ANTICLOCKWISE = 7;
    public static final int DRAG_CLOCKWISE = 6;
    public static final int DRAG_DOWN = 1;
    public static final int DRAG_END = 5;
    public static final int DRAG_LEFT = 2;
    public static final int DRAG_RIGHT = 3;
    public static final int DRAG_START = 4;
    public static final int DRAG_UP = 0;
    public static final int FLAG_DISABLE_POST_SCROLL = 1;
    public static final int FLAG_DISABLE_SCROLL = 2;
    public static final int ON_UP_AUTOCOMPLETE = 0;
    public static final int ON_UP_AUTOCOMPLETE_TO_END = 2;
    public static final int ON_UP_AUTOCOMPLETE_TO_START = 1;
    public static final int ON_UP_DECELERATE = 4;
    public static final int ON_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int ON_UP_NEVER_TO_END = 7;
    public static final int ON_UP_NEVER_TO_START = 6;
    public static final int ON_UP_STOP = 3;
    public static final int SIDE_BOTTOM = 3;
    public static final int SIDE_END = 6;
    public static final int SIDE_LEFT = 1;
    public static final int SIDE_MIDDLE = 4;
    public static final int SIDE_RIGHT = 2;
    public static final int SIDE_START = 5;
    public static final int SIDE_TOP = 0;
    public static final int SPRING_BOUNDARY_BOUNCEBOTH = 3;
    public static final int SPRING_BOUNDARY_BOUNCEEND = 2;
    public static final int SPRING_BOUNDARY_BOUNCESTART = 1;
    public static final int SPRING_BOUNDARY_OVERSHOOT = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11829a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11830b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11831c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11832d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11833e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11834f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11835g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11836h = 4.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11837i = 1.2f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11838j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11839k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11840l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11841m = 10.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11842n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11843o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11844p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11845q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11846r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11847s = 0;

    public int getAutoCompleteMode() {
        return this.f11847s;
    }

    public int getDragDirection() {
        return this.f11829a;
    }

    public float getDragScale() {
        return this.f11839k;
    }

    public float getDragThreshold() {
        return this.f11841m;
    }

    public int getLimitBoundsTo() {
        return this.f11833e;
    }

    public float getMaxAcceleration() {
        return this.f11837i;
    }

    public float getMaxVelocity() {
        return this.f11836h;
    }

    public boolean getMoveWhenScrollAtTop() {
        return this.f11838j;
    }

    public int getNestedScrollFlags() {
        return this.f11840l;
    }

    public int getOnTouchUp() {
        return this.f11834f;
    }

    public int getRotationCenterId() {
        return this.f11835g;
    }

    public int getSpringBoundary() {
        return this.f11846r;
    }

    public float getSpringDamping() {
        return this.f11842n;
    }

    public float getSpringMass() {
        return this.f11843o;
    }

    public float getSpringStiffness() {
        return this.f11844p;
    }

    public float getSpringStopThreshold() {
        return this.f11845q;
    }

    public int getTouchAnchorId() {
        return this.f11831c;
    }

    public int getTouchAnchorSide() {
        return this.f11830b;
    }

    public int getTouchRegionId() {
        return this.f11832d;
    }

    public void setAutoCompleteMode(int i10) {
        this.f11847s = i10;
    }

    public s setDragDirection(int i10) {
        this.f11829a = i10;
        return this;
    }

    public s setDragScale(int i10) {
        this.f11839k = i10;
        return this;
    }

    public s setDragThreshold(int i10) {
        this.f11841m = i10;
        return this;
    }

    public s setLimitBoundsTo(int i10) {
        this.f11833e = i10;
        return this;
    }

    public s setMaxAcceleration(int i10) {
        this.f11837i = i10;
        return this;
    }

    public s setMaxVelocity(int i10) {
        this.f11836h = i10;
        return this;
    }

    public s setMoveWhenScrollAtTop(boolean z10) {
        this.f11838j = z10;
        return this;
    }

    public s setNestedScrollFlags(int i10) {
        this.f11840l = i10;
        return this;
    }

    public s setOnTouchUp(int i10) {
        this.f11834f = i10;
        return this;
    }

    public s setRotateCenter(int i10) {
        this.f11835g = i10;
        return this;
    }

    public s setSpringBoundary(int i10) {
        this.f11846r = i10;
        return this;
    }

    public s setSpringDamping(float f10) {
        this.f11842n = f10;
        return this;
    }

    public s setSpringMass(float f10) {
        this.f11843o = f10;
        return this;
    }

    public s setSpringStiffness(float f10) {
        this.f11844p = f10;
        return this;
    }

    public s setSpringStopThreshold(float f10) {
        this.f11845q = f10;
        return this;
    }

    public s setTouchAnchorId(int i10) {
        this.f11831c = i10;
        return this;
    }

    public s setTouchAnchorSide(int i10) {
        this.f11830b = i10;
        return this;
    }

    public s setTouchRegionId(int i10) {
        this.f11832d = i10;
        return this;
    }
}
