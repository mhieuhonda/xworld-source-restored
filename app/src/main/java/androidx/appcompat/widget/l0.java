package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class l0 extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f1462b;

    public l0(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f1462b = new WeakReference(context);
    }

    @Override // androidx.appcompat.widget.f0, android.content.res.Resources
    public Drawable getDrawable(int i10) throws Resources.NotFoundException {
        Drawable drawableA = a(i10);
        Context context = (Context) this.f1462b.get();
        if (drawableA != null && context != null) {
            e0.get().s(context, i10, drawableA);
        }
        return drawableA;
    }
}
