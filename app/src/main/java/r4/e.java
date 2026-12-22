package r4;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.utils.w;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.constraintlayout.core.motion.utils.z;
import androidx.constraintlayout.core.state.k;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Set;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class e implements x {
    public static final int FILL_PARENT = -1;
    public static final int GONE_UNSET = Integer.MIN_VALUE;
    public static final int INVISIBLE = 0;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int MATCH_PARENT = -1;
    public static final int PARENT_ID = 0;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int UNSET = -1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 4;
    public static final int WRAP_CONTENT = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f45050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f45051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f45052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f45053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f45054e;

    public static class a {
        public int mAnimateRelativeTo = -1;
        public int mAnimateCircleAngleTo = 0;
        public String mTransitionEasing = null;
        public int mPathMotionArc = -1;
        public int mDrawPath = 0;
        public float mMotionStagger = Float.NaN;
        public int mPolarRelativeTo = -1;
        public float mPathRotate = Float.NaN;
        public float mQuantizeMotionPhase = Float.NaN;
        public int mQuantizeMotionSteps = -1;
        public String mQuantizeInterpolatorString = null;
        public int mQuantizeInterpolatorType = -3;
        public int mQuantizeInterpolatorID = -1;
    }

    public static class b {
        public int visibility = 4;
        public int mVisibilityMode = 0;
        public float alpha = 1.0f;
        public float mProgress = Float.NaN;
    }

    public e() {
        this.f45050a = new k();
        this.f45051b = new a();
        this.f45052c = new b();
    }

    public e findViewById(int i10) {
        return null;
    }

    public float getAlpha() {
        return this.f45052c.alpha;
    }

    public int getBottom() {
        return this.f45050a.bottom;
    }

    public r4.a getCustomAttribute(String str) {
        return this.f45050a.getCustomAttribute(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.f45050a.getCustomAttributeNames();
    }

    public int getHeight() {
        k kVar = this.f45050a;
        return kVar.bottom - kVar.top;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        int iA = w.a(str);
        return iA != -1 ? iA : z.a(str);
    }

    public int getLeft() {
        return this.f45050a.left;
    }

    public String getName() {
        return this.f45050a.getId();
    }

    public e getParent() {
        return null;
    }

    public float getPivotX() {
        return this.f45050a.pivotX;
    }

    public float getPivotY() {
        return this.f45050a.pivotY;
    }

    public int getRight() {
        return this.f45050a.right;
    }

    public float getRotationX() {
        return this.f45050a.rotationX;
    }

    public float getRotationY() {
        return this.f45050a.rotationY;
    }

    public float getRotationZ() {
        return this.f45050a.rotationZ;
    }

    public float getScaleX() {
        return this.f45050a.scaleX;
    }

    public float getScaleY() {
        return this.f45050a.scaleY;
    }

    public int getTop() {
        return this.f45050a.top;
    }

    public float getTranslationX() {
        return this.f45050a.translationX;
    }

    public float getTranslationY() {
        return this.f45050a.translationY;
    }

    public float getTranslationZ() {
        return this.f45050a.translationZ;
    }

    public float getValueAttributes(int i10) {
        switch (i10) {
            case 303:
                return this.f45050a.alpha;
            case 304:
                return this.f45050a.translationX;
            case 305:
                return this.f45050a.translationY;
            case 306:
                return this.f45050a.translationZ;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.f45050a.rotationX;
            case 309:
                return this.f45050a.rotationY;
            case 310:
                return this.f45050a.rotationZ;
            case 311:
                return this.f45050a.scaleX;
            case 312:
                return this.f45050a.scaleY;
            case 313:
                return this.f45050a.pivotX;
            case 314:
                return this.f45050a.pivotY;
            case 315:
                return this.f45053d;
            case x.a.TYPE_PATH_ROTATE /* 316 */:
                return this.f45054e;
        }
    }

    public int getVisibility() {
        return this.f45052c.visibility;
    }

    public k getWidgetFrame() {
        return this.f45050a;
    }

    public int getWidth() {
        k kVar = this.f45050a;
        return kVar.right - kVar.left;
    }

    public int getX() {
        return this.f45050a.left;
    }

    public int getY() {
        return this.f45050a.top;
    }

    public void layout(int i10, int i11, int i12, int i13) {
        setBounds(i10, i11, i12, i13);
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        if (this.f45050a == null) {
            this.f45050a = new k((ConstraintWidget) null);
        }
        k kVar = this.f45050a;
        kVar.top = i11;
        kVar.left = i10;
        kVar.right = i12;
        kVar.bottom = i13;
    }

    public void setCustomAttribute(String str, int i10, float f10) {
        this.f45050a.setCustomAttribute(str, i10, f10);
    }

    public void setInterpolatedValue(CustomAttribute customAttribute, float[] fArr) {
        this.f45050a.setCustomAttribute(customAttribute.f10968b, IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE, fArr[0]);
    }

    public void setPivotX(float f10) {
        this.f45050a.pivotX = f10;
    }

    public void setPivotY(float f10) {
        this.f45050a.pivotY = f10;
    }

    public void setRotationX(float f10) {
        this.f45050a.rotationX = f10;
    }

    public void setRotationY(float f10) {
        this.f45050a.rotationY = f10;
    }

    public void setRotationZ(float f10) {
        this.f45050a.rotationZ = f10;
    }

    public void setScaleX(float f10) {
        this.f45050a.scaleX = f10;
    }

    public void setScaleY(float f10) {
        this.f45050a.scaleY = f10;
    }

    public void setTranslationX(float f10) {
        this.f45050a.translationX = f10;
    }

    public void setTranslationY(float f10) {
        this.f45050a.translationY = f10;
    }

    public void setTranslationZ(float f10) {
        this.f45050a.translationZ = f10;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        return setValueAttributes(i10, i11);
    }

    public boolean setValueAttributes(int i10, float f10) {
        switch (i10) {
            case 303:
                this.f45050a.alpha = f10;
                return true;
            case 304:
                this.f45050a.translationX = f10;
                return true;
            case 305:
                this.f45050a.translationY = f10;
                return true;
            case 306:
                this.f45050a.translationZ = f10;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.f45050a.rotationX = f10;
                return true;
            case 309:
                this.f45050a.rotationY = f10;
                return true;
            case 310:
                this.f45050a.rotationZ = f10;
                return true;
            case 311:
                this.f45050a.scaleX = f10;
                return true;
            case 312:
                this.f45050a.scaleY = f10;
                return true;
            case 313:
                this.f45050a.pivotX = f10;
                return true;
            case 314:
                this.f45050a.pivotY = f10;
                return true;
            case 315:
                this.f45053d = f10;
                return true;
            case x.a.TYPE_PATH_ROTATE /* 316 */:
                this.f45054e = f10;
                return true;
        }
    }

    public boolean setValueMotion(int i10, int i11) {
        switch (i10) {
            case x.c.TYPE_ANIMATE_RELATIVE_TO /* 605 */:
                this.f45051b.mAnimateRelativeTo = i11;
                return true;
            case x.c.TYPE_ANIMATE_CIRCLEANGLE_TO /* 606 */:
                this.f45051b.mAnimateCircleAngleTo = i11;
                return true;
            case x.c.TYPE_PATHMOTION_ARC /* 607 */:
                this.f45051b.mPathMotionArc = i11;
                return true;
            case x.c.TYPE_DRAW_PATH /* 608 */:
                this.f45051b.mDrawPath = i11;
                return true;
            case x.c.TYPE_POLAR_RELATIVETO /* 609 */:
                this.f45051b.mPolarRelativeTo = i11;
                return true;
            case x.c.TYPE_QUANTIZE_MOTIONSTEPS /* 610 */:
                this.f45051b.mQuantizeMotionSteps = i11;
                return true;
            case x.c.TYPE_QUANTIZE_INTERPOLATOR_TYPE /* 611 */:
                this.f45051b.mQuantizeInterpolatorType = i11;
                return true;
            case x.c.TYPE_QUANTIZE_INTERPOLATOR_ID /* 612 */:
                this.f45051b.mQuantizeInterpolatorID = i11;
                return true;
            default:
                return false;
        }
    }

    public void setVisibility(int i10) {
        this.f45052c.visibility = i10;
    }

    public String toString() {
        return this.f45050a.left + ", " + this.f45050a.top + ", " + this.f45050a.right + ", " + this.f45050a.bottom;
    }

    public void setCustomAttribute(String str, int i10, int i11) {
        this.f45050a.setCustomAttribute(str, i10, i11);
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        if (setValueAttributes(i10, f10)) {
            return true;
        }
        return setValueMotion(i10, f10);
    }

    public void setCustomAttribute(String str, int i10, boolean z10) {
        this.f45050a.setCustomAttribute(str, i10, z10);
    }

    public void setCustomAttribute(String str, int i10, String str2) {
        this.f45050a.setCustomAttribute(str, i10, str2);
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        return setValueMotion(i10, str);
    }

    public e(k kVar) {
        this.f45050a = new k();
        this.f45051b = new a();
        this.f45052c = new b();
        this.f45050a = kVar;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, boolean z10) {
        return false;
    }

    public boolean setValueMotion(int i10, String str) {
        if (i10 == 603) {
            this.f45051b.mTransitionEasing = str;
            return true;
        }
        if (i10 != 604) {
            return false;
        }
        this.f45051b.mQuantizeInterpolatorString = str;
        return true;
    }

    public boolean setValueMotion(int i10, float f10) {
        switch (i10) {
            case 600:
                this.f45051b.mMotionStagger = f10;
                return true;
            case x.c.TYPE_PATH_ROTATE /* 601 */:
                this.f45051b.mPathRotate = f10;
                return true;
            case x.c.TYPE_QUANTIZE_MOTION_PHASE /* 602 */:
                this.f45051b.mQuantizeMotionPhase = f10;
                return true;
            default:
                return false;
        }
    }
}
