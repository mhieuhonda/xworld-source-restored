package com.sensorsdata.analytics.android.sdk.core.business.timer;

import android.os.SystemClock;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class EventTimer {
    private long startTime;
    private final TimeUnit timeUnit;
    private boolean isPaused = false;
    private long eventAccumulatedDuration = 0;
    private long endTime = -1;

    public EventTimer(TimeUnit timeUnit, long j10) {
        this.startTime = j10;
        this.timeUnit = timeUnit;
    }

    public float duration() {
        float f10;
        float f11;
        if (this.isPaused) {
            this.endTime = this.startTime;
        } else {
            long jElapsedRealtime = this.endTime;
            if (jElapsedRealtime < 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            this.endTime = jElapsedRealtime;
        }
        long j10 = (this.endTime - this.startTime) + this.eventAccumulatedDuration;
        if (j10 >= 0 && j10 <= 86400000) {
            try {
                TimeUnit timeUnit = this.timeUnit;
                if (timeUnit == TimeUnit.MILLISECONDS) {
                    f11 = j10;
                } else if (timeUnit == TimeUnit.SECONDS) {
                    f11 = j10 / 1000.0f;
                } else {
                    if (timeUnit == TimeUnit.MINUTES) {
                        f10 = j10 / 1000.0f;
                    } else {
                        if (timeUnit == TimeUnit.HOURS) {
                            f10 = (j10 / 1000.0f) / 60.0f;
                        }
                        f11 = j10;
                    }
                    f11 = f10 / 60.0f;
                }
                if (f11 < 0.0f) {
                    return 0.0f;
                }
                return Math.round(f11 * 1000.0f) / 1000.0f;
            } catch (Exception e10) {
                SALog.printStackTrace(e10);
            }
        }
        return 0.0f;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getEventAccumulatedDuration() {
        return this.eventAccumulatedDuration;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public void setEndTime(long j10) {
        this.endTime = j10;
    }

    public void setEventAccumulatedDuration(long j10) {
        this.eventAccumulatedDuration = j10;
    }

    public void setStartTime(long j10) {
        this.startTime = j10;
    }

    public void setTimerState(boolean z10, long j10) {
        this.isPaused = z10;
        if (z10) {
            this.eventAccumulatedDuration = (this.eventAccumulatedDuration + j10) - this.startTime;
        }
        this.startTime = j10;
    }
}
