package androidx.camera.video.internal.encoder;

/* JADX INFO: loaded from: classes.dex */
public interface n {
    public static final n EMPTY = new a();

    public class a implements n {
        @Override // androidx.camera.video.internal.encoder.n
        public void onEncodeError(EncodeException encodeException) {
        }

        @Override // androidx.camera.video.internal.encoder.n
        public /* bridge */ /* synthetic */ void onEncodePaused() {
            m.a(this);
        }

        @Override // androidx.camera.video.internal.encoder.n
        public void onEncodeStart() {
        }

        @Override // androidx.camera.video.internal.encoder.n
        public void onEncodeStop() {
        }

        @Override // androidx.camera.video.internal.encoder.n
        public void onEncodedData(i iVar) {
        }

        @Override // androidx.camera.video.internal.encoder.n
        public void onOutputConfigUpdate(k1 k1Var) {
        }
    }

    void onEncodeError(EncodeException encodeException);

    void onEncodePaused();

    void onEncodeStart();

    void onEncodeStop();

    void onEncodedData(i iVar);

    void onOutputConfigUpdate(k1 k1Var);
}
