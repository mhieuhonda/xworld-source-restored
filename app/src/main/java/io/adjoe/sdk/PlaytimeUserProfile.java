package io.adjoe.sdk;

import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000e\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lio/adjoe/sdk/PlaytimeUserProfile;", "", "Lio/adjoe/sdk/PlaytimeGender;", "gender", "Ljava/util/Date;", "birthday", "<init>", "(Lio/adjoe/sdk/PlaytimeGender;Ljava/util/Date;)V", "getBirthday", "()Ljava/util/Date;", "", "toString", "()Ljava/lang/String;", "getBackendGender", "backendGender", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeUserProfile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PlaytimeGender f27649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Date f27650b;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/adjoe/sdk/PlaytimeUserProfile$Companion;", "", "()V", "BACKEND_GENDER_FEMALE", "", "BACKEND_GENDER_MALE", "BACKEND_GENDER_UNKNOWN", "getGenderFromBackendResponse", "Lio/adjoe/sdk/PlaytimeGender;", "gender", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PlaytimeGender getGenderFromBackendResponse(String gender) {
            return Intrinsics.areEqual(gender, "female") ? PlaytimeGender.FEMALE : Intrinsics.areEqual(gender, "male") ? PlaytimeGender.MALE : PlaytimeGender.UNKNOWN;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlaytimeGender.values().length];
            try {
                iArr[PlaytimeGender.MALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaytimeGender.FEMALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PlaytimeUserProfile(PlaytimeGender playtimeGender, Date date) {
        this.f27649a = playtimeGender;
        this.f27650b = date;
    }

    @NotNull
    public final String getBackendGender() {
        PlaytimeGender playtimeGender = this.f27649a;
        int i10 = playtimeGender == null ? -1 : WhenMappings.$EnumSwitchMapping$0[playtimeGender.ordinal()];
        return i10 != 1 ? i10 != 2 ? "unknown" : "female" : "male";
    }

    public final Date getBirthday() {
        if (this.f27650b == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.f27650b);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    @NotNull
    public String toString() {
        return "PlaytimeUserProfile(gender=" + this.f27649a + ", birthday=" + this.f27650b + ')';
    }
}
