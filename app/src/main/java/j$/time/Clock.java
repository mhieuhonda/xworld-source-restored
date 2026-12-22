package j$.time;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Clock {
    public abstract Instant instant();

    public static Clock systemUTC() {
        return a.f28697b;
    }

    public static a a() {
        return new a(ZoneId.systemDefault());
    }

    public final /* synthetic */ class VivifiedWrapper extends Clock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.time.Clock f28658a;

        public static /* synthetic */ Clock convert(java.time.Clock clock) {
            if (clock == null) {
                return null;
            }
            return new VivifiedWrapper(clock);
        }

        public final /* synthetic */ boolean equals(Object obj) {
            java.time.Clock clock = this.f28658a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f28658a;
            }
            return clock.equals(obj);
        }

        public final /* synthetic */ int hashCode() {
            return this.f28658a.hashCode();
        }

        @Override // j$.time.Clock
        public final /* synthetic */ Instant instant() {
            return TimeConversions.convert(this.f28658a.instant());
        }

        @Override // j$.time.Clock
        public final /* synthetic */ long millis() {
            return this.f28658a.millis();
        }

        public VivifiedWrapper(java.time.Clock clock) {
            this.f28658a = clock;
        }
    }

    public long millis() {
        return instant().toEpochMilli();
    }
}
