package k3;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final a AUDIO_DISABLED = new a(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29989a;

    public a(boolean z10) {
        this.f29989a = z10;
    }

    public static a create(boolean z10) {
        return new a(z10);
    }

    public boolean getAudioEnabled() {
        return this.f29989a;
    }
}
