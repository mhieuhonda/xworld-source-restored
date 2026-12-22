package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.NonNull;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import j$.util.Objects;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {
    public static final String ACTION_BIND_SIDE_CHANNEL = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
    public static final String EXTRA_USE_SIDE_CHANNEL = "android.support.useSideChannel";
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MAX = 5;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;
    public static final int INTERRUPTION_FILTER_ALARMS = 4;
    public static final int INTERRUPTION_FILTER_ALL = 1;
    public static final int INTERRUPTION_FILTER_NONE = 3;
    public static final int INTERRUPTION_FILTER_PRIORITY = 2;
    public static final int INTERRUPTION_FILTER_UNKNOWN = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f12261d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j f12264g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f12266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f12260c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Set f12262e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f12263f = new Object();

    public static class a {
        public static List<StatusBarNotification> a(NotificationManager notificationManager) {
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            return activeNotifications == null ? new ArrayList() : Arrays.asList(activeNotifications);
        }

        public static int b(NotificationManager notificationManager) {
            return notificationManager.getCurrentInterruptionFilter();
        }
    }

    public static class b {
        public static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        public static int b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    public static class c {
        public static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        public static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        public static void c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        public static void d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        public static void e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        public static void f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        public static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        public static String h(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        public static NotificationChannel i(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        public static List<NotificationChannelGroup> j(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        public static List<NotificationChannel> k(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    public static class d {
        public static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    public static class e {
        public static NotificationChannel a(NotificationManager notificationManager, String str, String str2) {
            return notificationManager.getNotificationChannel(str, str2);
        }

        public static String b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }
    }

    public static class f {
        public static boolean a(NotificationManager notificationManager) {
            return notificationManager.canUseFullScreenIntent();
        }
    }

    public static class h implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Notification f12273d;

        public h(String str, int i10, String str2, Notification notification) {
            this.f12270a = str;
            this.f12271b = i10;
            this.f12272c = str2;
            this.f12273d = notification;
        }

        @Override // androidx.core.app.d0.k
        public void send(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f12270a, this.f12271b, this.f12272c, this.f12273d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[packageName:" + this.f12270a + ", id:" + this.f12271b + ", tag:" + this.f12272c + "]";
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f12274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IBinder f12275b;

        public i(ComponentName componentName, IBinder iBinder) {
            this.f12274a = componentName;
            this.f12275b = iBinder;
        }
    }

    public static class j implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f12276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HandlerThread f12277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Handler f12278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f12279d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Set f12280e = new HashSet();

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ComponentName f12281a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public INotificationSideChannel f12283c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f12282b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public ArrayDeque f12284d = new ArrayDeque();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f12285e = 0;

            public a(ComponentName componentName) {
                this.f12281a = componentName;
            }
        }

        public j(Context context) {
            this.f12276a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f12277b = handlerThread;
            handlerThread.start();
            this.f12278c = new Handler(handlerThread.getLooper(), this);
        }

        public final boolean a(a aVar) {
            if (aVar.f12282b) {
                return true;
            }
            boolean zBindService = this.f12276a.bindService(new Intent(d0.ACTION_BIND_SIDE_CHANNEL).setComponent(aVar.f12281a), this, 33);
            aVar.f12282b = zBindService;
            if (zBindService) {
                aVar.f12285e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f12281a);
                this.f12276a.unbindService(this);
            }
            return aVar.f12282b;
        }

        public final void b(a aVar) {
            if (aVar.f12282b) {
                this.f12276a.unbindService(this);
                aVar.f12282b = false;
            }
            aVar.f12283c = null;
        }

        public final void c(k kVar) {
            i();
            for (a aVar : this.f12279d.values()) {
                aVar.f12284d.add(kVar);
                g(aVar);
            }
        }

        public final void d(ComponentName componentName) {
            a aVar = (a) this.f12279d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        public final void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f12279d.get(componentName);
            if (aVar != null) {
                aVar.f12283c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.f12285e = 0;
                g(aVar);
            }
        }

        public final void f(ComponentName componentName) {
            a aVar = (a) this.f12279d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        public final void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(aVar.f12281a);
                aVar.f12284d.size();
            }
            if (aVar.f12284d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f12283c == null) {
                h(aVar);
                return;
            }
            while (true) {
                k kVar = (k) aVar.f12284d.peek();
                if (kVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        kVar.toString();
                    }
                    kVar.send(aVar.f12283c);
                    aVar.f12284d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(aVar.f12281a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f12281a, e10);
                }
            }
            if (aVar.f12284d.isEmpty()) {
                return;
            }
            h(aVar);
        }

        public final void h(a aVar) {
            if (this.f12278c.hasMessages(3, aVar.f12281a)) {
                return;
            }
            int i10 = aVar.f12285e + 1;
            aVar.f12285e = i10;
            if (i10 <= 6) {
                Log.isLoggable("NotifManCompat", 3);
                this.f12278c.sendMessageDelayed(this.f12278c.obtainMessage(3, aVar.f12281a), (1 << r0) * 1000);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f12284d.size() + " tasks to " + aVar.f12281a + " after " + aVar.f12285e + " retries");
            aVar.f12284d.clear();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((k) message.obj);
                return true;
            }
            if (i10 == 1) {
                i iVar = (i) message.obj;
                e(iVar.f12274a, iVar.f12275b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        public final void i() {
            Set<String> enabledListenerPackages = d0.getEnabledListenerPackages(this.f12276a);
            if (enabledListenerPackages.equals(this.f12280e)) {
                return;
            }
            this.f12280e = enabledListenerPackages;
            List<ResolveInfo> listQueryIntentServices = this.f12276a.getPackageManager().queryIntentServices(new Intent().setAction(d0.ACTION_BIND_SIDE_CHANNEL), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (enabledListenerPackages.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f12279d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName2);
                    }
                    this.f12279d.put(componentName2, new a(componentName2));
                }
            }
            Iterator it = this.f12279d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(entry.getKey());
                    }
                    b((a) entry.getValue());
                    it.remove();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f12278c.obtainMessage(1, new i(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f12278c.obtainMessage(2, componentName).sendToTarget();
        }

        public void queueTask(k kVar) {
            this.f12278c.obtainMessage(0, kVar).sendToTarget();
        }
    }

    public interface k {
        void send(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    public d0(Context context) {
        this.f12265a = context;
        this.f12266b = (NotificationManager) context.getSystemService("notification");
    }

    public static boolean b(Notification notification) {
        Bundle extras = v.getExtras(notification);
        return extras != null && extras.getBoolean(EXTRA_USE_SIDE_CHANNEL);
    }

    @NonNull
    public static d0 from(@NonNull Context context) {
        return new d0(context);
    }

    @NonNull
    public static Set<String> getEnabledListenerPackages(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f12260c) {
            if (string != null) {
                try {
                    if (!string.equals(f12261d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f12262e = hashSet;
                        f12261d = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            set = f12262e;
        }
        return set;
    }

    public final void a(k kVar) {
        synchronized (f12263f) {
            try {
                if (f12264g == null) {
                    f12264g = new j(this.f12265a.getApplicationContext());
                }
                f12264g.queueTask(kVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean areNotificationsEnabled() {
        if (Build.VERSION.SDK_INT >= 24) {
            return b.a(this.f12266b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f12265a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f12265a.getApplicationInfo();
        String packageName = this.f12265a.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public boolean canUseFullScreenIntent() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29) {
            return true;
        }
        return i10 < 34 ? this.f12265a.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0 : f.a(this.f12266b);
    }

    public void cancel(int i10) {
        cancel(null, i10);
    }

    public void cancelAll() {
        this.f12266b.cancelAll();
    }

    public void createNotificationChannel(@NonNull NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.a(this.f12266b, notificationChannel);
        }
    }

    public void createNotificationChannelGroup(@NonNull NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.b(this.f12266b, notificationChannelGroup);
        }
    }

    public void createNotificationChannelGroups(@NonNull List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.c(this.f12266b, list);
        }
    }

    public void createNotificationChannelGroupsCompat(@NonNull List<t> list) {
        if (Build.VERSION.SDK_INT < 26 || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<t> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        c.c(this.f12266b, arrayList);
    }

    public void createNotificationChannels(@NonNull List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.d(this.f12266b, list);
        }
    }

    public void createNotificationChannelsCompat(@NonNull List<r> list) {
        if (Build.VERSION.SDK_INT < 26 || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<r> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        c.d(this.f12266b, arrayList);
    }

    public void deleteNotificationChannel(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.e(this.f12266b, str);
        }
    }

    public void deleteNotificationChannelGroup(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.f(this.f12266b, str);
        }
    }

    public void deleteUnlistedNotificationChannels(@NonNull Collection<String> collection) {
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator<NotificationChannel> it = c.k(this.f12266b).iterator();
            while (it.hasNext()) {
                NotificationChannel notificationChannelA = s.a(it.next());
                if (!collection.contains(c.g(notificationChannelA)) && (Build.VERSION.SDK_INT < 30 || !collection.contains(e.b(notificationChannelA)))) {
                    c.e(this.f12266b, c.g(notificationChannelA));
                }
            }
        }
    }

    @NonNull
    public List<StatusBarNotification> getActiveNotifications() {
        return a.a(this.f12266b);
    }

    public int getCurrentInterruptionFilter() {
        return a.b(this.f12266b);
    }

    public int getImportance() {
        if (Build.VERSION.SDK_INT >= 24) {
            return b.b(this.f12266b);
        }
        return -1000;
    }

    public NotificationChannel getNotificationChannel(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return c.i(this.f12266b, str);
        }
        return null;
    }

    public r getNotificationChannelCompat(@NonNull String str) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT < 26 || (notificationChannel = getNotificationChannel(str)) == null) {
            return null;
        }
        return new r(notificationChannel);
    }

    public NotificationChannelGroup getNotificationChannelGroup(@NonNull String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return d.a(this.f12266b, str);
        }
        if (i10 >= 26) {
            Iterator<NotificationChannelGroup> it = getNotificationChannelGroups().iterator();
            while (it.hasNext()) {
                NotificationChannelGroup notificationChannelGroupA = c0.a(it.next());
                if (c.h(notificationChannelGroupA).equals(str)) {
                    return notificationChannelGroupA;
                }
            }
        }
        return null;
    }

    public t getNotificationChannelGroupCompat(@NonNull String str) {
        NotificationChannelGroup notificationChannelGroup;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            NotificationChannelGroup notificationChannelGroup2 = getNotificationChannelGroup(str);
            if (notificationChannelGroup2 != null) {
                return new t(notificationChannelGroup2);
            }
            return null;
        }
        if (i10 < 26 || (notificationChannelGroup = getNotificationChannelGroup(str)) == null) {
            return null;
        }
        return new t(notificationChannelGroup, getNotificationChannels());
    }

    @NonNull
    public List<NotificationChannelGroup> getNotificationChannelGroups() {
        return Build.VERSION.SDK_INT >= 26 ? c.j(this.f12266b) : Collections.EMPTY_LIST;
    }

    @NonNull
    public List<t> getNotificationChannelGroupsCompat() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            List<NotificationChannelGroup> notificationChannelGroups = getNotificationChannelGroups();
            if (!notificationChannelGroups.isEmpty()) {
                List<NotificationChannel> notificationChannels = i10 >= 28 ? Collections.EMPTY_LIST : getNotificationChannels();
                ArrayList arrayList = new ArrayList(notificationChannelGroups.size());
                Iterator<NotificationChannelGroup> it = notificationChannelGroups.iterator();
                while (it.hasNext()) {
                    NotificationChannelGroup notificationChannelGroupA = c0.a(it.next());
                    if (Build.VERSION.SDK_INT >= 28) {
                        arrayList.add(new t(notificationChannelGroupA));
                    } else {
                        arrayList.add(new t(notificationChannelGroupA, notificationChannels));
                    }
                }
                return arrayList;
            }
        }
        return Collections.EMPTY_LIST;
    }

    @NonNull
    public List<NotificationChannel> getNotificationChannels() {
        return Build.VERSION.SDK_INT >= 26 ? c.k(this.f12266b) : Collections.EMPTY_LIST;
    }

    @NonNull
    public List<r> getNotificationChannelsCompat() {
        if (Build.VERSION.SDK_INT >= 26) {
            List<NotificationChannel> notificationChannels = getNotificationChannels();
            if (!notificationChannels.isEmpty()) {
                ArrayList arrayList = new ArrayList(notificationChannels.size());
                Iterator<NotificationChannel> it = notificationChannels.iterator();
                while (it.hasNext()) {
                    arrayList.add(new r(s.a(it.next())));
                }
                return arrayList;
            }
        }
        return Collections.EMPTY_LIST;
    }

    public void notify(int i10, @NonNull Notification notification) {
        notify(null, i10, notification);
    }

    public void cancel(String str, int i10) {
        this.f12266b.cancel(str, i10);
    }

    public void notify(String str, int i10, @NonNull Notification notification) {
        if (b(notification)) {
            a(new h(this.f12265a.getPackageName(), i10, str, notification));
            this.f12266b.cancel(str, i10);
        } else {
            NotificationManager notificationManager = this.f12266b;
            notificationManager.notify(str, i10, notification);
            PushAutoTrackHelper.onNotify(notificationManager, str, i10, notification);
        }
    }

    public void createNotificationChannel(@NonNull r rVar) {
        createNotificationChannel(rVar.a());
    }

    public void createNotificationChannelGroup(@NonNull t tVar) {
        createNotificationChannelGroup(tVar.b());
    }

    public NotificationChannel getNotificationChannel(@NonNull String str, @NonNull String str2) {
        if (Build.VERSION.SDK_INT >= 30) {
            return e.a(this.f12266b, str, str2);
        }
        return getNotificationChannel(str);
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Notification f12269c;

        public g(String str, int i10, @NonNull Notification notification) {
            this.f12267a = str;
            this.f12268b = i10;
            this.f12269c = notification;
        }

        public g(int i10, @NonNull Notification notification) {
            this(null, i10, notification);
        }
    }

    public r getNotificationChannelCompat(@NonNull String str, @NonNull String str2) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT < 26 || (notificationChannel = getNotificationChannel(str, str2)) == null) {
            return null;
        }
        return new r(notificationChannel);
    }

    public void notify(@NonNull List<g> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = list.get(i10);
            notify(gVar.f12267a, gVar.f12268b, gVar.f12269c);
        }
    }
}
