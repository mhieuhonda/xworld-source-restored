package tech.sud.base.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SudCustomCountdownTimer {
    private static int MSG = 1;
    private boolean isRunning;
    private long mCountdownInterval;
    private final Handler mHandler;
    private long mStopTimeInFuture;
    private int mTotalCount;

    public SudCustomCountdownTimer(int i10) {
        this(i10, 1000L);
    }

    public synchronized void cancel() {
        this.isRunning = false;
        this.mHandler.removeMessages(MSG);
    }

    public int getCurrentCount() {
        return this.mTotalCount;
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    public abstract void onFinish();

    public abstract void onTick(int i10);

    public synchronized SudCustomCountdownTimer start() {
        this.isRunning = true;
        if (this.mTotalCount > 0 && this.mCountdownInterval > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i10 = this.mTotalCount;
            long j10 = i10;
            long j11 = this.mCountdownInterval;
            Long.signum(j10);
            this.mStopTimeInFuture = (j10 * j11) + jElapsedRealtime;
            onTick(i10);
            this.mHandler.removeMessages(MSG);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(MSG), this.mCountdownInterval);
            return this;
        }
        onFinish();
        return this;
    }

    public SudCustomCountdownTimer(int i10, long j10) {
        this.isRunning = false;
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: tech.sud.base.utils.SudCustomCountdownTimer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                synchronized (SudCustomCountdownTimer.this) {
                    try {
                        SudCustomCountdownTimer sudCustomCountdownTimer = SudCustomCountdownTimer.this;
                        if (sudCustomCountdownTimer.isRunning) {
                            int i11 = sudCustomCountdownTimer.mTotalCount - 1;
                            sudCustomCountdownTimer.mTotalCount = i11;
                            if (i11 <= 0) {
                                sudCustomCountdownTimer.isRunning = false;
                                sudCustomCountdownTimer.onFinish();
                            } else {
                                long j11 = sudCustomCountdownTimer.mCountdownInterval;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                SudCustomCountdownTimer sudCustomCountdownTimer2 = SudCustomCountdownTimer.this;
                                long j12 = sudCustomCountdownTimer2.mTotalCount;
                                long j13 = sudCustomCountdownTimer2.mCountdownInterval;
                                Long.signum(j12);
                                long j14 = (j12 * j13) + jElapsedRealtime;
                                long j15 = sudCustomCountdownTimer2.mStopTimeInFuture;
                                if (j14 - j15 > 1000) {
                                    long j16 = j15 - jElapsedRealtime;
                                    sudCustomCountdownTimer2.mTotalCount = (int) (j16 / j13);
                                    j11 += j16 % j13;
                                }
                                sudCustomCountdownTimer2.onTick(sudCustomCountdownTimer2.mTotalCount);
                                sendMessageDelayed(obtainMessage(SudCustomCountdownTimer.MSG), j11);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.mTotalCount = i10;
        this.mCountdownInterval = j10;
    }
}
