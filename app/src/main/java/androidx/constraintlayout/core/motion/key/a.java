package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.x;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements x {
    public static final String ALPHA = "alpha";
    public static final String CUSTOM = "CUSTOM";
    public static final String ELEVATION = "elevation";
    public static final String ROTATION = "rotationZ";
    public static final String ROTATION_X = "rotationX";
    public static final String SCALE_X = "scaleX";
    public static final String SCALE_Y = "scaleY";
    public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
    public static final String TRANSLATION_X = "translationX";
    public static final String TRANSLATION_Y = "translationY";
    public static int UNSET = -1;
    public static final String VISIBILITY = "visibility";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10977b;
    public HashMap<String, r4.a> mCustom;
    public int mFramePosition;
    public int mType;

    public a() {
        int i10 = UNSET;
        this.mFramePosition = i10;
        this.f10976a = i10;
        this.f10977b = null;
    }

    public float a(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public abstract void addValues(HashMap<String, p> map);

    public int b(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract a mo3801clone();

    public a copy(a aVar) {
        this.mFramePosition = aVar.mFramePosition;
        this.f10976a = aVar.f10976a;
        this.f10977b = aVar.f10977b;
        this.mType = aVar.mType;
        return this;
    }

    public abstract void getAttributeNames(HashSet<String> hashSet);

    public int getFramePosition() {
        return this.mFramePosition;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public abstract /* synthetic */ int getId(String str);

    public void setCustomAttribute(String str, int i10, float f10) {
        this.mCustom.put(str, new r4.a(str, i10, f10));
    }

    public void setFramePosition(int i10) {
        this.mFramePosition = i10;
    }

    public void setInterpolation(HashMap<String, Integer> map) {
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        return false;
    }

    public a setViewId(int i10) {
        this.f10976a = i10;
        return this;
    }

    public void setCustomAttribute(String str, int i10, int i11) {
        this.mCustom.put(str, new r4.a(str, i10, i11));
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, boolean z10) {
        return false;
    }

    public void setCustomAttribute(String str, int i10, boolean z10) {
        this.mCustom.put(str, new r4.a(str, i10, z10));
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 != 100) {
            return false;
        }
        this.mFramePosition = i11;
        return true;
    }

    public void setCustomAttribute(String str, int i10, String str2) {
        this.mCustom.put(str, new r4.a(str, i10, str2));
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (i10 != 101) {
            return false;
        }
        this.f10977b = str;
        return true;
    }
}
