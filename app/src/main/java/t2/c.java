package t2;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static c of(androidx.camera.core.processing.util.e eVar, androidx.camera.core.processing.util.e eVar2) {
        return new a(eVar, eVar2);
    }

    public abstract androidx.camera.core.processing.util.e getPrimaryOutConfig();

    public abstract androidx.camera.core.processing.util.e getSecondaryOutConfig();
}
