package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    final String mPropertyName;

    public static class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatProperty f13666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, FloatProperty floatProperty) {
            super(str);
            this.f13666a = floatProperty;
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(Object obj) {
            return ((Float) this.f13666a.get(obj)).floatValue();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(Object obj, float f10) {
            this.f13666a.setValue(obj, f10);
        }
    }

    public f(String str) {
        this.mPropertyName = str;
    }

    public static <T> f createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        return new a(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f10);
}
