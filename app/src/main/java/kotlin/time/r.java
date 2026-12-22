package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface r {

    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f32595b;

        public a(@NotNull String error, @NotNull CharSequence input) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(input, "input");
            this.f32594a = error;
            this.f32595b = input;
        }

        @NotNull
        public final String getError() {
            return this.f32594a;
        }

        @NotNull
        public final CharSequence getInput() {
            return this.f32595b;
        }

        @Override // kotlin.time.r
        @NotNull
        public Instant toInstant() {
            throw new InstantFormatException(this.f32594a + " when parsing an Instant from \"" + q.t(this.f32595b, 64) + '\"');
        }

        @Override // kotlin.time.r
        public Instant toInstantOrNull() {
            return null;
        }
    }

    public static final class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f32596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32597b;

        public b(long j10, int i10) {
            this.f32596a = j10;
            this.f32597b = i10;
        }

        public final long getEpochSeconds() {
            return this.f32596a;
        }

        public final int getNanosecondsOfSecond() {
            return this.f32597b;
        }

        @Override // kotlin.time.r
        @NotNull
        public Instant toInstant() {
            long j10 = this.f32596a;
            Instant.Companion companion = Instant.INSTANCE;
            if (j10 >= companion.getMIN$kotlin_stdlib().getEpochSeconds() && this.f32596a <= companion.getMAX$kotlin_stdlib().getEpochSeconds()) {
                return companion.fromEpochSeconds(this.f32596a, this.f32597b);
            }
            throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + this.f32596a + ')');
        }

        @Override // kotlin.time.r
        public Instant toInstantOrNull() {
            long j10 = this.f32596a;
            Instant.Companion companion = Instant.INSTANCE;
            if (j10 < companion.getMIN$kotlin_stdlib().getEpochSeconds() || this.f32596a > companion.getMAX$kotlin_stdlib().getEpochSeconds()) {
                return null;
            }
            return companion.fromEpochSeconds(this.f32596a, this.f32597b);
        }
    }

    @NotNull
    Instant toInstant();

    Instant toInstantOrNull();
}
