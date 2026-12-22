package androidx.camera.video;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f3975a = new e(w.f4031a, 0);

    public static abstract class b extends o {
        public b() {
            super();
        }

        public abstract w a();

        public abstract int b();
    }

    public static o higherQualityOrLowerThan(w wVar) {
        return new e(wVar, 1);
    }

    public static o higherQualityThan(w wVar) {
        return new e(wVar, 2);
    }

    public static o lowerQualityOrHigherThan(w wVar) {
        return new e(wVar, 3);
    }

    public static o lowerQualityThan(w wVar) {
        return new e(wVar, 4);
    }

    public o() {
    }
}
