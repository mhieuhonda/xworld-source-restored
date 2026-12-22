package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    public static final String DEFAULT_CHANNEL_ID = "miscellaneous";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f12325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f12330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioAttributes f12331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f12335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f12336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f12337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12341r;

    public static class a {
        public static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        public static boolean b(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        public static NotificationChannel c(String str, CharSequence charSequence, int i10) {
            return new NotificationChannel(str, charSequence, i10);
        }

        public static void d(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableLights(z10);
        }

        public static void e(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableVibration(z10);
        }

        public static AudioAttributes f(NotificationChannel notificationChannel) {
            return notificationChannel.getAudioAttributes();
        }

        public static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getDescription();
        }

        public static String h(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        public static String i(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        public static int j(NotificationChannel notificationChannel) {
            return notificationChannel.getImportance();
        }

        public static int k(NotificationChannel notificationChannel) {
            return notificationChannel.getLightColor();
        }

        public static int l(NotificationChannel notificationChannel) {
            return notificationChannel.getLockscreenVisibility();
        }

        public static CharSequence m(NotificationChannel notificationChannel) {
            return notificationChannel.getName();
        }

        public static Uri n(NotificationChannel notificationChannel) {
            return notificationChannel.getSound();
        }

        public static long[] o(NotificationChannel notificationChannel) {
            return notificationChannel.getVibrationPattern();
        }

        public static void p(NotificationChannel notificationChannel, String str) {
            notificationChannel.setDescription(str);
        }

        public static void q(NotificationChannel notificationChannel, String str) {
            notificationChannel.setGroup(str);
        }

        public static void r(NotificationChannel notificationChannel, int i10) {
            notificationChannel.setLightColor(i10);
        }

        public static void s(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.setShowBadge(z10);
        }

        public static void t(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
            notificationChannel.setSound(uri, audioAttributes);
        }

        public static void u(NotificationChannel notificationChannel, long[] jArr) {
            notificationChannel.setVibrationPattern(jArr);
        }

        public static boolean v(NotificationChannel notificationChannel) {
            return notificationChannel.shouldShowLights();
        }

        public static boolean w(NotificationChannel notificationChannel) {
            return notificationChannel.shouldVibrate();
        }
    }

    public static class b {
        public static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBubble();
        }
    }

    public static class c {
        public static String a(NotificationChannel notificationChannel) {
            return notificationChannel.getConversationId();
        }

        public static String b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }

        public static boolean c(NotificationChannel notificationChannel) {
            return notificationChannel.isImportantConversation();
        }

        public static void d(NotificationChannel notificationChannel, String str, String str2) {
            notificationChannel.setConversationId(str, str2);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f12342a;

        public d(@NonNull String str, int i10) {
            this.f12342a = new r(str, i10);
        }

        @NonNull
        public r build() {
            return this.f12342a;
        }

        @NonNull
        public d setConversationId(@NonNull String str, @NonNull String str2) {
            if (Build.VERSION.SDK_INT >= 30) {
                r rVar = this.f12342a;
                rVar.f12336m = str;
                rVar.f12337n = str2;
            }
            return this;
        }

        @NonNull
        public d setDescription(String str) {
            this.f12342a.f12327d = str;
            return this;
        }

        @NonNull
        public d setGroup(String str) {
            this.f12342a.f12328e = str;
            return this;
        }

        @NonNull
        public d setImportance(int i10) {
            this.f12342a.f12326c = i10;
            return this;
        }

        @NonNull
        public d setLightColor(int i10) {
            this.f12342a.f12333j = i10;
            return this;
        }

        @NonNull
        public d setLightsEnabled(boolean z10) {
            this.f12342a.f12332i = z10;
            return this;
        }

        @NonNull
        public d setName(CharSequence charSequence) {
            this.f12342a.f12325b = charSequence;
            return this;
        }

        @NonNull
        public d setShowBadge(boolean z10) {
            this.f12342a.f12329f = z10;
            return this;
        }

        @NonNull
        public d setSound(Uri uri, AudioAttributes audioAttributes) {
            r rVar = this.f12342a;
            rVar.f12330g = uri;
            rVar.f12331h = audioAttributes;
            return this;
        }

        @NonNull
        public d setVibrationEnabled(boolean z10) {
            this.f12342a.f12334k = z10;
            return this;
        }

        @NonNull
        public d setVibrationPattern(long[] jArr) {
            r rVar = this.f12342a;
            rVar.f12334k = jArr != null && jArr.length > 0;
            rVar.f12335l = jArr;
            return this;
        }
    }

    public r(String str, int i10) {
        this.f12329f = true;
        this.f12330g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f12333j = 0;
        this.f12324a = (String) androidx.core.util.i.checkNotNull(str);
        this.f12326c = i10;
        this.f12331h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    public NotificationChannel a() {
        String str;
        String str2;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return null;
        }
        NotificationChannel notificationChannelC = a.c(this.f12324a, this.f12325b, this.f12326c);
        a.p(notificationChannelC, this.f12327d);
        a.q(notificationChannelC, this.f12328e);
        a.s(notificationChannelC, this.f12329f);
        a.t(notificationChannelC, this.f12330g, this.f12331h);
        a.d(notificationChannelC, this.f12332i);
        a.r(notificationChannelC, this.f12333j);
        a.u(notificationChannelC, this.f12335l);
        a.e(notificationChannelC, this.f12334k);
        if (i10 >= 30 && (str = this.f12336m) != null && (str2 = this.f12337n) != null) {
            c.d(notificationChannelC, str, str2);
        }
        return notificationChannelC;
    }

    public boolean canBubble() {
        return this.f12340q;
    }

    public boolean canBypassDnd() {
        return this.f12338o;
    }

    public boolean canShowBadge() {
        return this.f12329f;
    }

    public AudioAttributes getAudioAttributes() {
        return this.f12331h;
    }

    public String getConversationId() {
        return this.f12337n;
    }

    public String getDescription() {
        return this.f12327d;
    }

    public String getGroup() {
        return this.f12328e;
    }

    @NonNull
    public String getId() {
        return this.f12324a;
    }

    public int getImportance() {
        return this.f12326c;
    }

    public int getLightColor() {
        return this.f12333j;
    }

    public int getLockscreenVisibility() {
        return this.f12339p;
    }

    public CharSequence getName() {
        return this.f12325b;
    }

    public String getParentChannelId() {
        return this.f12336m;
    }

    public Uri getSound() {
        return this.f12330g;
    }

    public long[] getVibrationPattern() {
        return this.f12335l;
    }

    public boolean isImportantConversation() {
        return this.f12341r;
    }

    public boolean shouldShowLights() {
        return this.f12332i;
    }

    public boolean shouldVibrate() {
        return this.f12334k;
    }

    @NonNull
    public d toBuilder() {
        return new d(this.f12324a, this.f12326c).setName(this.f12325b).setDescription(this.f12327d).setGroup(this.f12328e).setShowBadge(this.f12329f).setSound(this.f12330g, this.f12331h).setLightsEnabled(this.f12332i).setLightColor(this.f12333j).setVibrationEnabled(this.f12334k).setVibrationPattern(this.f12335l).setConversationId(this.f12336m, this.f12337n);
    }

    public r(NotificationChannel notificationChannel) {
        this(a.i(notificationChannel), a.j(notificationChannel));
        this.f12325b = a.m(notificationChannel);
        this.f12327d = a.g(notificationChannel);
        this.f12328e = a.h(notificationChannel);
        this.f12329f = a.b(notificationChannel);
        this.f12330g = a.n(notificationChannel);
        this.f12331h = a.f(notificationChannel);
        this.f12332i = a.v(notificationChannel);
        this.f12333j = a.k(notificationChannel);
        this.f12334k = a.w(notificationChannel);
        this.f12335l = a.o(notificationChannel);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f12336m = c.b(notificationChannel);
            this.f12337n = c.a(notificationChannel);
        }
        this.f12338o = a.a(notificationChannel);
        this.f12339p = a.l(notificationChannel);
        if (i10 >= 29) {
            this.f12340q = b.a(notificationChannel);
        }
        if (i10 >= 30) {
            this.f12341r = c.c(notificationChannel);
        }
    }
}
