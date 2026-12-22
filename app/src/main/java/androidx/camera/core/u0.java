package androidx.camera.core;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.z1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3392a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f3393b = new HashSet();
    protected final z1 mImage;

    public interface a {
        void onImageClose(z1 z1Var);
    }

    public u0(z1 z1Var) {
        this.mImage = z1Var;
    }

    public void addOnImageCloseListener(a aVar) {
        synchronized (this.f3392a) {
            this.f3393b.add(aVar);
        }
    }

    @Override // androidx.camera.core.z1, java.lang.AutoCloseable
    public void close() {
        this.mImage.close();
        notifyOnImageCloseListeners();
    }

    @Override // androidx.camera.core.z1
    public Rect getCropRect() {
        return this.mImage.getCropRect();
    }

    @Override // androidx.camera.core.z1
    public int getFormat() {
        return this.mImage.getFormat();
    }

    @Override // androidx.camera.core.z1
    public int getHeight() {
        return this.mImage.getHeight();
    }

    @Override // androidx.camera.core.z1
    public Image getImage() {
        return this.mImage.getImage();
    }

    @Override // androidx.camera.core.z1
    public u1 getImageInfo() {
        return this.mImage.getImageInfo();
    }

    @Override // androidx.camera.core.z1
    public z1.a[] getPlanes() {
        return this.mImage.getPlanes();
    }

    @Override // androidx.camera.core.z1
    public int getWidth() {
        return this.mImage.getWidth();
    }

    public void notifyOnImageCloseListeners() {
        HashSet hashSet;
        synchronized (this.f3392a) {
            hashSet = new HashSet(this.f3393b);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onImageClose(this);
        }
    }

    @Override // androidx.camera.core.z1
    public void setCropRect(Rect rect) {
        this.mImage.setCropRect(rect);
    }

    @Override // androidx.camera.core.z1
    public /* bridge */ /* synthetic */ Bitmap toBitmap() {
        return y1.a(this);
    }
}
