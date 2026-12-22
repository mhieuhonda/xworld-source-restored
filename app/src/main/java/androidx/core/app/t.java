package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f12344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f12347e;

    public static class a {
        public static NotificationChannelGroup a(String str, CharSequence charSequence) {
            return new NotificationChannelGroup(str, charSequence);
        }

        public static List<NotificationChannel> b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getChannels();
        }

        public static String c(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        public static String d(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        public static CharSequence e(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getName();
        }
    }

    public static class b {
        public static String a(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getDescription();
        }

        public static boolean b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.isBlocked();
        }

        public static void c(NotificationChannelGroup notificationChannelGroup, String str) {
            notificationChannelGroup.setDescription(str);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f12348a;

        public c(@NonNull String str) {
            this.f12348a = new t(str);
        }

        @NonNull
        public t build() {
            return this.f12348a;
        }

        @NonNull
        public c setDescription(String str) {
            this.f12348a.f12345c = str;
            return this;
        }

        @NonNull
        public c setName(CharSequence charSequence) {
            this.f12348a.f12344b = charSequence;
            return this;
        }
    }

    public t(String str) {
        this.f12347e = Collections.EMPTY_LIST;
        this.f12343a = (String) androidx.core.util.i.checkNotNull(str);
    }

    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NotificationChannel notificationChannelA = s.a(it.next());
            if (this.f12343a.equals(a.c(notificationChannelA))) {
                arrayList.add(new r(notificationChannelA));
            }
        }
        return arrayList;
    }

    public NotificationChannelGroup b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return null;
        }
        NotificationChannelGroup notificationChannelGroupA = a.a(this.f12343a, this.f12344b);
        if (i10 >= 28) {
            b.c(notificationChannelGroupA, this.f12345c);
        }
        return notificationChannelGroupA;
    }

    @NonNull
    public List<r> getChannels() {
        return this.f12347e;
    }

    public String getDescription() {
        return this.f12345c;
    }

    @NonNull
    public String getId() {
        return this.f12343a;
    }

    public CharSequence getName() {
        return this.f12344b;
    }

    public boolean isBlocked() {
        return this.f12346d;
    }

    @NonNull
    public c toBuilder() {
        return new c(this.f12343a).setName(this.f12344b).setDescription(this.f12345c);
    }

    public t(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    public t(NotificationChannelGroup notificationChannelGroup, List list) {
        this(a.d(notificationChannelGroup));
        this.f12344b = a.e(notificationChannelGroup);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f12345c = b.a(notificationChannelGroup);
        }
        if (i10 >= 28) {
            this.f12346d = b.b(notificationChannelGroup);
            this.f12347e = a(a.b(notificationChannelGroup));
        } else {
            this.f12347e = a(list);
        }
    }
}
