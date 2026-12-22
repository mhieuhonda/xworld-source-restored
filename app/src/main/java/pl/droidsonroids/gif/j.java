package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class j extends k {
    public j(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // pl.droidsonroids.gif.k
    public void doWork() {
        GifDrawable gifDrawable = this.f37662a;
        long jY = gifDrawable.f37610e.y(gifDrawable.mBuffer);
        if (jY >= 0) {
            this.f37662a.f37608c = SystemClock.uptimeMillis() + jY;
            if (this.f37662a.isVisible() && this.f37662a.f37607b) {
                GifDrawable gifDrawable2 = this.f37662a;
                if (!gifDrawable2.f37615j) {
                    gifDrawable2.f37606a.remove(this);
                    GifDrawable gifDrawable3 = this.f37662a;
                    gifDrawable3.f37619n = gifDrawable3.f37606a.schedule(this, jY, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.f37662a.f37611f.isEmpty() && this.f37662a.getCurrentFrameIndex() == this.f37662a.f37610e.n() - 1) {
                GifDrawable gifDrawable4 = this.f37662a;
                gifDrawable4.f37616k.sendEmptyMessageAtTime(gifDrawable4.getCurrentLoop(), this.f37662a.f37608c);
            }
        } else {
            GifDrawable gifDrawable5 = this.f37662a;
            gifDrawable5.f37608c = Long.MIN_VALUE;
            gifDrawable5.f37607b = false;
        }
        if (!this.f37662a.isVisible() || this.f37662a.f37616k.hasMessages(-1)) {
            return;
        }
        this.f37662a.f37616k.sendEmptyMessageAtTime(-1, 0L);
    }
}
