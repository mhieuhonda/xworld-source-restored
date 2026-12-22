package vn;

import android.graphics.Paint;
import android.graphics.Path;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f47218a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f47219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f47220c;

    public b() {
        Paint paint = new Paint(1);
        this.f47219b = paint;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(1.0f);
    }

    public final Path createClipPath(int i10, int i11) {
        a aVar = this.f47220c;
        if (aVar != null) {
            return aVar.createClipPath(i10, i11);
        }
        return null;
    }

    @Override // vn.c
    @NotNull
    public Path createMask(int i10, int i11) {
        return this.f47218a;
    }

    @Override // vn.c
    @NotNull
    public Paint getPaint() {
        return this.f47219b;
    }

    @NotNull
    public final Path getPath() {
        return this.f47218a;
    }

    @Override // vn.c
    public Path getShadowConvexPath() {
        return this.f47218a;
    }

    @Override // vn.c
    public boolean requiresBitmap() {
        a aVar = this.f47220c;
        return aVar != null && aVar.requiresBitmap();
    }

    public final void setClipPathCreator(a aVar) {
        this.f47220c = aVar;
    }

    @Override // vn.c
    public void setupClipLayout(int i10, int i11) {
        this.f47218a.reset();
        Path pathCreateClipPath = createClipPath(i10, i11);
        if (pathCreateClipPath != null) {
            this.f47218a.set(pathCreateClipPath);
        }
    }
}
