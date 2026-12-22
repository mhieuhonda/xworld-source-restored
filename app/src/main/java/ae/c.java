package ae;

import android.graphics.RectF;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes7.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverScroller f266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f268e;

    public c(d dVar, g gVar) {
        this.f266c = new OverScroller(dVar.getImageView().getContext());
        this.f264a = dVar;
        this.f265b = gVar;
    }

    public void a(int i10, int i11) {
        int i12;
        int iRound;
        int i13;
        int iRound2;
        if (!this.f264a.isWorking()) {
            nd.e.w(d.NAME, "not working. fling");
            return;
        }
        RectF rectF = new RectF();
        this.f265b.h(rectF);
        if (rectF.isEmpty()) {
            return;
        }
        h viewSize = this.f264a.getViewSize();
        int width = viewSize.getWidth();
        int height = viewSize.getHeight();
        int iRound3 = Math.round(-rectF.left);
        float f10 = width;
        if (f10 < rectF.width()) {
            iRound = Math.round(rectF.width() - f10);
            i12 = 0;
        } else {
            i12 = iRound3;
            iRound = i12;
        }
        int iRound4 = Math.round(-rectF.top);
        float f11 = height;
        if (f11 < rectF.height()) {
            iRound2 = Math.round(rectF.height() - f11);
            i13 = 0;
        } else {
            i13 = iRound4;
            iRound2 = i13;
        }
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "fling. start=%dx %d, min=%dx%d, max=%dx%d", Integer.valueOf(iRound3), Integer.valueOf(iRound4), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(iRound), Integer.valueOf(iRound2));
        }
        if (iRound3 != iRound || iRound4 != iRound2) {
            this.f267d = iRound3;
            this.f268e = iRound4;
            this.f266c.fling(iRound3, iRound4, i10, i11, i12, iRound, i13, iRound2, 0, 0);
        }
        ImageView imageView = this.f264a.getImageView();
        imageView.removeCallbacks(this);
        imageView.post(this);
    }

    public void cancelFling() {
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "cancel fling");
        }
        this.f266c.forceFinished(true);
        this.f264a.getImageView().removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f266c.isFinished()) {
            if (nd.e.isLoggable(524290)) {
                nd.e.d(d.NAME, "finished. fling run");
            }
        } else {
            if (!this.f264a.isWorking()) {
                nd.e.w(d.NAME, "not working. fling run");
                return;
            }
            if (!this.f266c.computeScrollOffset()) {
                if (nd.e.isLoggable(524290)) {
                    nd.e.d(d.NAME, "scroll finished. fling run");
                }
            } else {
                int currX = this.f266c.getCurrX();
                int currY = this.f266c.getCurrY();
                this.f265b.w(this.f267d - currX, this.f268e - currY);
                this.f267d = currX;
                this.f268e = currY;
                yd.f.postOnAnimation(this.f264a.getImageView(), this);
            }
        }
    }
}
