package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public class d0 {
    public int bottom;
    public int left;
    public int right;
    public float rotation;
    public int top;

    public void getState(r4.e eVar) {
        this.left = eVar.getLeft();
        this.top = eVar.getTop();
        this.right = eVar.getRight();
        this.bottom = eVar.getBottom();
        this.rotation = (int) eVar.getRotationZ();
    }

    public int height() {
        return this.bottom - this.top;
    }

    public int width() {
        return this.right - this.left;
    }
}
