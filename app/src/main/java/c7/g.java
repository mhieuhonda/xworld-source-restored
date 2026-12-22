package c7;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16488a;
    public final float durationFrames;
    public final float startFrame;

    public g(String str, float f10, float f11) {
        this.f16488a = str;
        this.durationFrames = f11;
        this.startFrame = f10;
    }

    public float getDurationFrames() {
        return this.durationFrames;
    }

    public String getName() {
        return this.f16488a;
    }

    public float getStartFrame() {
        return this.startFrame;
    }

    public boolean matchesName(String str) {
        if (this.f16488a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f16488a.endsWith("\r")) {
            String str2 = this.f16488a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
