package ae;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes7.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Scroller f286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f288e;

    public e(d dVar, g gVar) {
        this.f286c = new Scroller(dVar.getImageView().getContext(), new AccelerateDecelerateInterpolator());
        this.f284a = dVar;
        this.f285b = gVar;
    }

    public void a() {
        this.f286c.forceFinished(true);
        this.f284a.getImageView().removeCallbacks(this);
    }

    public boolean b() {
        return !this.f286c.isFinished();
    }

    public void c(int i10, int i11, int i12, int i13) {
        this.f287d = i10;
        this.f288e = i11;
        this.f286c.startScroll(i10, i11, i12 - i10, i13 - i11, 300);
        ImageView imageView = this.f284a.getImageView();
        imageView.removeCallbacks(this);
        imageView.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f286c.isFinished()) {
            if (nd.e.isLoggable(524290)) {
                nd.e.d(d.NAME, "finished. location run");
                return;
            }
            return;
        }
        if (!this.f284a.isWorking()) {
            nd.e.w(d.NAME, "not working. location run");
            this.f286c.forceFinished(true);
            return;
        }
        if (!this.f286c.computeScrollOffset()) {
            if (nd.e.isLoggable(524290)) {
                nd.e.d(d.NAME, "scroll finished. location run");
                return;
            }
            return;
        }
        int currX = this.f286c.getCurrX();
        int currY = this.f286c.getCurrY();
        this.f285b.w(this.f287d - currX, this.f288e - currY);
        this.f287d = currX;
        this.f288e = currY;
        yd.f.postOnAnimation(this.f284a.getImageView(), this);
    }
}
