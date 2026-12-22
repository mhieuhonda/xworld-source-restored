package wd;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import nd.f;
import net.mikaelzero.mojito.view.sketch.core.drawable.j;
import net.mikaelzero.mojito.view.sketch.core.request.c0;
import net.mikaelzero.mojito.view.sketch.core.request.e;

/* JADX INFO: loaded from: classes7.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f47396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47397b;

    public a(@NonNull Drawable drawable) {
        this.f47397b = -1;
        this.f47396a = drawable;
    }

    @Override // wd.b
    public Drawable getDrawable(@NonNull Context context, @NonNull f fVar, @NonNull e eVar) {
        Drawable drawable = this.f47396a;
        if (drawable == null && this.f47397b != -1) {
            drawable = context.getResources().getDrawable(this.f47397b);
        }
        c0 shapeSize = eVar.getShapeSize();
        eVar.getShaper();
        return (shapeSize != null && (drawable instanceof BitmapDrawable)) ? new j(context, (BitmapDrawable) drawable, shapeSize, null) : drawable;
    }

    public Drawable getOriginDrawable() {
        return this.f47396a;
    }

    public int getResId() {
        return this.f47397b;
    }

    public a(int i10) {
        this.f47397b = i10;
    }
}
