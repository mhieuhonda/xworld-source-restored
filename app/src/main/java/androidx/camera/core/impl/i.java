package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Config.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f2744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2745c;

    public i(String str, Class cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f2743a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f2744b = cls;
        this.f2745c = obj;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Config.a) {
            Config.a aVar = (Config.a) obj;
            if (this.f2743a.equals(aVar.getId()) && this.f2744b.equals(aVar.getValueClass()) && ((obj2 = this.f2745c) != null ? obj2.equals(aVar.getToken()) : aVar.getToken() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.Config.a
    public String getId() {
        return this.f2743a;
    }

    @Override // androidx.camera.core.impl.Config.a
    public Object getToken() {
        return this.f2745c;
    }

    @Override // androidx.camera.core.impl.Config.a
    public Class<Object> getValueClass() {
        return this.f2744b;
    }

    public int hashCode() {
        int iHashCode = (((this.f2743a.hashCode() ^ 1000003) * 1000003) ^ this.f2744b.hashCode()) * 1000003;
        Object obj = this.f2745c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f2743a + ", valueClass=" + this.f2744b + ", token=" + this.f2745c + "}";
    }
}
