package b0;

import android.graphics.drawable.Animatable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class h extends v {
    public h(b bVar, ImageView imageView, f0 f0Var, int i10, String str) {
        super(bVar, imageView, f0Var, i10, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b0.v
    public final void Suddo() {
        ImageView imageView = (ImageView) this.Sudfor.get();
        if (imageView == null) {
            return;
        }
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
    }
}
