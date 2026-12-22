package rd;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.util.Locale;
import nd.f;
import net.mikaelzero.mojito.view.sketch.core.drawable.d;
import net.mikaelzero.mojito.view.sketch.core.drawable.g;
import net.mikaelzero.mojito.view.sketch.core.drawable.k;

/* JADX INFO: loaded from: classes7.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f45209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f45210c;

    public c(int i10, boolean z10) {
        this.f45208a = i10;
        this.f45209b = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rd.b
    public void display(@NonNull f fVar, @NonNull Drawable drawable) {
        if (drawable instanceof d) {
            fVar.clearAnimation();
            fVar.setImageDrawable(drawable);
            return;
        }
        Drawable lastDrawable = yd.f.getLastDrawable(fVar.getDrawable());
        if (lastDrawable == null) {
            lastDrawable = new ColorDrawable(0);
        }
        if ((lastDrawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.c) && !(lastDrawable instanceof g) && (drawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.c) && ((net.mikaelzero.mojito.view.sketch.core.drawable.c) lastDrawable).getKey().equals(((net.mikaelzero.mojito.view.sketch.core.drawable.c) drawable).getKey())) {
            fVar.setImageDrawable(drawable);
            return;
        }
        k kVar = new k(lastDrawable, drawable);
        fVar.clearAnimation();
        fVar.setImageDrawable(kVar);
        kVar.setCrossFadeEnabled(!this.f45210c);
        kVar.startTransition(this.f45208a);
    }

    @Override // rd.b
    public int getDuration() {
        return this.f45208a;
    }

    @Override // rd.b
    public boolean isAlwaysUse() {
        return this.f45209b;
    }

    @NonNull
    public c setDisableCrossFade(boolean z10) {
        this.f45210c = z10;
        return this;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "%s(duration=%d,alwaysUse=%s)", "TransitionImageDisplayer", Integer.valueOf(this.f45208a), Boolean.valueOf(this.f45209b));
    }

    public c(int i10) {
        this(i10, false);
    }

    public c(boolean z10) {
        this(400, z10);
    }

    public c() {
        this(400, false);
    }
}
