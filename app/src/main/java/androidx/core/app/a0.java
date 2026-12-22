package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.v;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Notification.Builder f12228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v.m f12229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RemoteViews f12230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RemoteViews f12231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f12232f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f12233g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RemoteViews f12235i;

    public static class a {
        public static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        public static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        public static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        public static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        public static Notification.Action.Builder e(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i10, charSequence, pendingIntent);
        }

        public static String f(Notification notification) {
            return notification.getGroup();
        }

        public static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        public static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        public static Notification.Builder i(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        public static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    public static class b {
        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        public static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        public static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        public static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        public static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        public static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    public static class c {
        public static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        public static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        public static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    public static class d {
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        public static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        public static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        public static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        public static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    public static class e {
        public static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        public static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        public static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        public static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        public static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        public static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    public static class f {
        public static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        public static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    public static class g {
        public static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        public static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        public static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        public static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    public static class h {
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    public a0(v.m mVar) {
        int i10;
        this.f12229c = mVar;
        Context context = mVar.mContext;
        this.f12227a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f12228b = e.a(context, mVar.I);
        } else {
            this.f12228b = new Notification.Builder(mVar.mContext);
        }
        Notification notification = mVar.R;
        this.f12228b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, mVar.f12397f).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(mVar.f12393b).setContentText(mVar.f12394c).setContentInfo(mVar.f12399h).setContentIntent(mVar.f12395d).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(mVar.f12396e, (notification.flags & 128) != 0).setNumber(mVar.f12400i).setProgress(mVar.f12409r, mVar.f12410s, mVar.f12411t);
        Notification.Builder builder = this.f12228b;
        IconCompat iconCompat = mVar.f12398g;
        c.b(builder, iconCompat == null ? null : iconCompat.toIcon(context));
        this.f12228b.setSubText(mVar.f12406o).setUsesChronometer(mVar.f12403l).setPriority(mVar.f12401j);
        v.s sVar = mVar.f12405n;
        if (sVar instanceof v.n) {
            Iterator<v.b> it = ((v.n) sVar).getActionsListWithSystemActions().iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        } else {
            Iterator<v.b> it2 = mVar.mActions.iterator();
            while (it2.hasNext()) {
                a(it2.next());
            }
        }
        Bundle bundle = mVar.f12388B;
        if (bundle != null) {
            this.f12233g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f12230d = mVar.F;
        this.f12231e = mVar.G;
        this.f12228b.setShowWhen(mVar.f12402k);
        a.i(this.f12228b, mVar.f12415x);
        a.g(this.f12228b, mVar.f12412u);
        a.j(this.f12228b, mVar.f12414w);
        a.h(this.f12228b, mVar.f12413v);
        this.f12234h = mVar.N;
        b.b(this.f12228b, mVar.A);
        b.c(this.f12228b, mVar.C);
        b.f(this.f12228b, mVar.f12389D);
        b.d(this.f12228b, mVar.f12390E);
        b.e(this.f12228b, notification.sound, notification.audioAttributes);
        List listB = i11 < 28 ? b(d(mVar.mPersonList), mVar.mPeople) : mVar.mPeople;
        if (listB != null && !listB.isEmpty()) {
            Iterator it3 = listB.iterator();
            while (it3.hasNext()) {
                b.a(this.f12228b, (String) it3.next());
            }
        }
        this.f12235i = mVar.f12391H;
        if (mVar.f12392a.size() > 0) {
            Bundle bundle2 = mVar.getExtras().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < mVar.f12392a.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), b0.g((v.b) mVar.f12392a.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            mVar.getExtras().putBundle("android.car.EXTENSIONS", bundle2);
            this.f12233g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Object obj = mVar.T;
        if (obj != null) {
            c.c(this.f12228b, obj);
        }
        if (i13 >= 24) {
            this.f12228b.setExtras(mVar.f12388B);
            d.e(this.f12228b, mVar.f12408q);
            RemoteViews remoteViews = mVar.F;
            if (remoteViews != null) {
                d.c(this.f12228b, remoteViews);
            }
            RemoteViews remoteViews2 = mVar.G;
            if (remoteViews2 != null) {
                d.b(this.f12228b, remoteViews2);
            }
            RemoteViews remoteViews3 = mVar.f12391H;
            if (remoteViews3 != null) {
                d.d(this.f12228b, remoteViews3);
            }
        }
        if (i13 >= 26) {
            e.b(this.f12228b, mVar.J);
            e.e(this.f12228b, mVar.f12407p);
            e.f(this.f12228b, mVar.K);
            e.g(this.f12228b, mVar.M);
            e.d(this.f12228b, mVar.N);
            if (mVar.f12417z) {
                e.c(this.f12228b, mVar.f12416y);
            }
            if (!TextUtils.isEmpty(mVar.I)) {
                this.f12228b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i13 >= 28) {
            Iterator<k0> it4 = mVar.mPersonList.iterator();
            while (it4.hasNext()) {
                f.a(this.f12228b, it4.next().toAndroidPerson());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            g.a(this.f12228b, mVar.P);
            g.b(this.f12228b, v.l.toPlatform(mVar.Q));
            t4.a aVar = mVar.L;
            if (aVar != null) {
                g.d(this.f12228b, aVar.toLocusId());
            }
        }
        if (i14 >= 31 && (i10 = mVar.O) != 0) {
            h.b(this.f12228b, i10);
        }
        if (mVar.S) {
            if (this.f12229c.f12413v) {
                this.f12234h = 2;
            } else {
                this.f12234h = 1;
            }
            this.f12228b.setVibrate(null);
            this.f12228b.setSound(null);
            int i15 = notification.defaults & (-4);
            notification.defaults = i15;
            this.f12228b.setDefaults(i15);
            if (i14 >= 26) {
                if (TextUtils.isEmpty(this.f12229c.f12412u)) {
                    a.g(this.f12228b, v.GROUP_KEY_SILENT);
                }
                e.d(this.f12228b, this.f12234h);
            }
        }
    }

    public static List b(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        androidx.collection.b bVar = new androidx.collection.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    public static List d(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k0) it.next()).resolveToLegacyUri());
        }
        return arrayList;
    }

    public final void a(v.b bVar) {
        IconCompat iconCompat = bVar.getIconCompat();
        Notification.Action.Builder builderA = c.a(iconCompat != null ? iconCompat.toIcon() : null, bVar.getTitle(), bVar.getActionIntent());
        if (bVar.getRemoteInputs() != null) {
            for (RemoteInput remoteInput : m0.b(bVar.getRemoteInputs())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = bVar.getExtras() != null ? new Bundle(bVar.getExtras()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", bVar.getAllowGeneratedReplies());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 24) {
            d.a(builderA, bVar.getAllowGeneratedReplies());
        }
        bundle.putInt("android.support.action.semanticAction", bVar.getSemanticAction());
        if (i10 >= 28) {
            f.b(builderA, bVar.getSemanticAction());
        }
        if (i10 >= 29) {
            g.c(builderA, bVar.isContextual());
        }
        if (i10 >= 31) {
            h.a(builderA, bVar.isAuthenticationRequired());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", bVar.getShowsUserInterface());
        a.b(builderA, bundle);
        a.a(this.f12228b, a.d(builderA));
    }

    public Notification build() {
        Bundle extras;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        v.s sVar = this.f12229c.f12405n;
        if (sVar != null) {
            sVar.apply(this);
        }
        RemoteViews remoteViewsMakeContentView = sVar != null ? sVar.makeContentView(this) : null;
        Notification notificationBuildInternal = buildInternal();
        if (remoteViewsMakeContentView != null) {
            notificationBuildInternal.contentView = remoteViewsMakeContentView;
        } else {
            RemoteViews remoteViews = this.f12229c.F;
            if (remoteViews != null) {
                notificationBuildInternal.contentView = remoteViews;
            }
        }
        if (sVar != null && (remoteViewsMakeBigContentView = sVar.makeBigContentView(this)) != null) {
            notificationBuildInternal.bigContentView = remoteViewsMakeBigContentView;
        }
        if (sVar != null && (remoteViewsMakeHeadsUpContentView = this.f12229c.f12405n.makeHeadsUpContentView(this)) != null) {
            notificationBuildInternal.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (sVar != null && (extras = v.getExtras(notificationBuildInternal)) != null) {
            sVar.addCompatExtras(extras);
        }
        return notificationBuildInternal;
    }

    public Notification buildInternal() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return this.f12228b.build();
        }
        if (i10 >= 24) {
            Notification notificationBuild = this.f12228b.build();
            if (this.f12234h != 0) {
                if (a.f(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.f12234h == 2) {
                    e(notificationBuild);
                }
                if (a.f(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.f12234h == 1) {
                    e(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.f12228b.setExtras(this.f12233g);
        Notification notificationBuild2 = this.f12228b.build();
        RemoteViews remoteViews = this.f12230d;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f12231e;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f12235i;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.f12234h != 0) {
            if (a.f(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && this.f12234h == 2) {
                e(notificationBuild2);
            }
            if (a.f(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && this.f12234h == 1) {
                e(notificationBuild2);
            }
        }
        return notificationBuild2;
    }

    public Context c() {
        return this.f12227a;
    }

    public final void e(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.q
    public Notification.Builder getBuilder() {
        return this.f12228b;
    }
}
