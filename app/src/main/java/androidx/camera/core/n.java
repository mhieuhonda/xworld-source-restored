package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {
    public static boolean a(o oVar, boolean z10, UseCase... useCaseArr) {
        return true;
    }

    public static boolean b(o oVar, UseCase... useCaseArr) {
        return oVar.isUseCasesCombinationSupported(true, useCaseArr);
    }

    public static boolean c(o oVar, UseCase... useCaseArr) {
        return oVar.isUseCasesCombinationSupported(false, useCaseArr);
    }
}
