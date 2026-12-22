package io.adjoe.utils;

import a2.k;
import com.facebook.appevents.AppEventsConstants;
import io.adjoe.joshi.FromJson;
import io.adjoe.joshi.ToJson;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lio/adjoe/utils/Time;", "", "", "time", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(JLjava/util/concurrent/TimeUnit;)V", "", "(ILjava/util/concurrent/TimeUnit;)V", "toMillis", "()J", "toSeconds", "toMinutes", "toHours", "toDays", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "plus", "(Lio/adjoe/utils/Time;)Lio/adjoe/utils/Time;", "minus", "compareTo", "(Lio/adjoe/utils/Time;)I", "bestRepresentation", "a", "J", "getTime", "b", "Ljava/util/concurrent/TimeUnit;", "getTimeUnit", "()Ljava/util/concurrent/TimeUnit;", "JsonAdapter", "utils_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Time {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final long time;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final TimeUnit timeUnit;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/utils/Time$JsonAdapter;", "", "Lio/adjoe/utils/Time;", "value", "", "toJson", "(Lio/adjoe/utils/Time;)Ljava/lang/Long;", "fromJson", "(Ljava/lang/Long;)Lio/adjoe/utils/Time;", "utils_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class JsonAdapter {
        public static final JsonAdapter INSTANCE = new JsonAdapter();

        @FromJson
        public final Time fromJson(Long value) {
            if (value != null) {
                return new Time(value.longValue(), TimeUnit.MILLISECONDS);
            }
            return null;
        }

        @ToJson
        public final Long toJson(Time value) {
            if (value != null) {
                return Long.valueOf(value.toMillis());
            }
            return null;
        }
    }

    public Time(long j10, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.time = j10;
        this.timeUnit = timeUnit;
    }

    public final String bestRepresentation() {
        String str;
        long millis = toMillis();
        if (millis == 0) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        long j10 = 86400000;
        long j11 = millis / j10;
        if (j11 > 0) {
            str = j11 + " days";
        } else {
            str = "";
        }
        long j12 = millis % j10;
        long j13 = 3600000;
        long j14 = j12 / j13;
        if (j14 > 0) {
            str = str + r.SP + j14 + " hours";
        }
        long j15 = j12 % j13;
        long j16 = 60000;
        long j17 = j15 / j16;
        if (j17 > 0) {
            str = str + r.SP + j17 + " minutes";
        }
        long j18 = j15 % j16;
        long j19 = 1000;
        long j20 = j18 / j19;
        if (j20 > 0) {
            str = str + r.SP + j20 + " seconds";
        }
        long j21 = j18 % j19;
        if (j21 <= 0) {
            return str;
        }
        return str + r.SP + j21 + " milliseconds";
    }

    public final int compareTo(Time other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(toMillis(), other.toMillis());
    }

    public boolean equals(Object other) {
        return (other instanceof Time) && toMillis() == ((Time) other).toMillis();
    }

    public final long getTime() {
        return this.time;
    }

    public final TimeUnit getTimeUnit() {
        return this.timeUnit;
    }

    public int hashCode() {
        return k.a(toMillis());
    }

    public final Time minus(Time other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new Time(toMillis() - other.toMillis(), TimeUnit.MILLISECONDS);
    }

    public final Time plus(Time other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new Time(other.toMillis() + toMillis(), TimeUnit.MILLISECONDS);
    }

    public final long toDays() {
        return this.timeUnit.toDays(this.time);
    }

    public final long toHours() {
        return this.timeUnit.toHours(this.time);
    }

    public final long toMillis() {
        return this.timeUnit.toMillis(this.time);
    }

    public final long toMinutes() {
        return this.timeUnit.toMinutes(this.time);
    }

    public final long toSeconds() {
        return this.timeUnit.toSeconds(this.time);
    }

    public String toString() {
        return String.valueOf(toMillis());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Time(int i10, TimeUnit timeUnit) {
        this(i10, timeUnit);
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
    }
}
