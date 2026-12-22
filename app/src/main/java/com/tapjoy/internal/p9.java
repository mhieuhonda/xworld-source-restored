package com.tapjoy.internal;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class p9 implements k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Notification.Builder f23078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n9 f23079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RemoteViews f23080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RemoteViews f23081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Bundle> f23082e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f23083f = new Bundle();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RemoteViews f23085h;

    public p9(n9 n9Var) {
        this.f23079b = n9Var;
        if (Build.VERSION.SDK_INT >= 26) {
            y9.c.a();
            this.f23078a = y9.b.a(n9Var.f22976a, n9Var.f22975H);
        } else {
            this.f23078a = new Notification.Builder(n9Var.f22976a);
        }
        Notification notification = n9Var.M;
        this.f23078a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, n9Var.f22982g).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(n9Var.f22978c).setContentText(n9Var.f22979d).setContentInfo(n9Var.f22984i).setContentIntent(n9Var.f22980e).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(n9Var.f22981f, (notification.flags & 128) != 0).setLargeIcon(n9Var.f22983h).setNumber(n9Var.f22985j).setProgress(n9Var.f22992q, n9Var.f22993r, n9Var.f22994s);
        this.f23078a.setSubText(n9Var.f22990o).setUsesChronometer(n9Var.f22988m).setPriority(n9Var.f22986k);
        for (l9 l9Var : n9Var.f22977b) {
            Notification.Action.Builder builder = new Notification.Action.Builder(l9Var.b(), l9Var.c(), l9Var.a());
            r9[] r9VarArr = l9Var.f22899b;
            if (r9VarArr != null) {
                int length = r9VarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (r9VarArr.length > 0) {
                    r9 r9Var = r9VarArr[0];
                    throw null;
                }
                for (int i10 = 0; i10 < length; i10++) {
                    builder.addRemoteInput(remoteInputArr[i10]);
                }
            }
            Bundle bundle = l9Var.f22898a;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", l9Var.f22901d);
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(l9Var.f22901d);
            }
            builder.addExtras(bundle2);
            this.f23078a.addAction(builder.build());
        }
        Bundle bundle3 = n9Var.A;
        if (bundle3 != null) {
            this.f23083f.putAll(bundle3);
        }
        this.f23080c = n9Var.f22974E;
        this.f23081d = n9Var.F;
        this.f23078a.setShowWhen(n9Var.f22987l);
        this.f23078a.setLocalOnly(n9Var.f22998w).setGroup(n9Var.f22995t).setGroupSummary(n9Var.f22996u).setSortKey(n9Var.f22997v);
        this.f23084g = n9Var.L;
        this.f23078a.setCategory(n9Var.f23001z).setColor(n9Var.f22972B).setVisibility(n9Var.C).setPublicVersion(n9Var.f22973D).setSound(notification.sound, notification.audioAttributes);
        Iterator<String> it = n9Var.N.iterator();
        while (it.hasNext()) {
            this.f23078a.addPerson(it.next());
        }
        this.f23085h = n9Var.G;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            this.f23078a.setExtras(n9Var.A).setRemoteInputHistory(n9Var.f22991p);
            RemoteViews remoteViews = n9Var.f22974E;
            if (remoteViews != null) {
                this.f23078a.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = n9Var.F;
            if (remoteViews2 != null) {
                this.f23078a.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = n9Var.G;
            if (remoteViews3 != null) {
                this.f23078a.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i11 >= 26) {
            this.f23078a.setBadgeIconType(n9Var.I).setShortcutId(n9Var.J).setTimeoutAfter(n9Var.K).setGroupAlertBehavior(n9Var.L);
            if (n9Var.f23000y) {
                this.f23078a.setColorized(n9Var.f22999x);
            }
            if (TextUtils.isEmpty(n9Var.f22975H)) {
                return;
            }
            this.f23078a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
    }

    public final void a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }
}
