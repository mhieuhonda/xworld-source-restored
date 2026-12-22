package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class AFe1jSDK {
    public Executor AFInAppEventParameterName;
    final Timer AFInAppEventType;
    final ExecutorService AFKeystoreWrapper;
    final NavigableSet<AFe1oSDK<?>> AFLogger;
    final List<AFe1oSDK<?>> afDebugLog;
    final Set<AFe1kSDK> afErrorLog;
    final Set<AFe1oSDK<?>> afInfoLog;
    final NavigableSet<AFe1oSDK<?>> afRDLog;
    public final List<AFe1nSDK> valueOf;
    final Set<AFe1kSDK> values;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1jSDK$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AFe1jSDK.this.afRDLog) {
                try {
                    final AFe1oSDK<?> aFe1oSDKPollFirst = AFe1jSDK.this.afRDLog.pollFirst();
                    if (aFe1oSDKPollFirst == null) {
                        return;
                    }
                    AFe1jSDK.this.afInfoLog.add(aFe1oSDKPollFirst);
                    long jValueOf = aFe1oSDKPollFirst.valueOf();
                    AFe1gSDK aFe1gSDK = new AFe1gSDK(Thread.currentThread());
                    if (jValueOf > 0) {
                        AFe1jSDK.this.AFInAppEventType.schedule(aFe1gSDK, jValueOf);
                    }
                    final AFe1jSDK aFe1jSDK = AFe1jSDK.this;
                    aFe1jSDK.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1jSDK.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Iterator<AFe1nSDK> it = AFe1jSDK.this.valueOf.iterator();
                            while (it.hasNext()) {
                                it.next().AFInAppEventType(aFe1oSDKPollFirst);
                            }
                        }
                    });
                    if (!AFe1jSDK.this.afRDLog.isEmpty()) {
                        AFe1jSDK aFe1jSDK2 = AFe1jSDK.this;
                        aFe1jSDK2.AFKeystoreWrapper.submit(aFe1jSDK2.new AnonymousClass2());
                    }
                    try {
                        AFLogger.afDebugLog("QUEUE: starting task execution: ".concat(String.valueOf(aFe1oSDKPollFirst)));
                        final AFe1pSDK aFe1pSDKCall = aFe1oSDKPollFirst.call();
                        aFe1gSDK.cancel();
                        final AFe1jSDK aFe1jSDK3 = AFe1jSDK.this;
                        aFe1jSDK3.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1jSDK.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb2 = new StringBuilder("QUEUE: execution finished for ");
                                sb2.append(aFe1oSDKPollFirst);
                                sb2.append(", result: ");
                                sb2.append(aFe1pSDKCall);
                                AFLogger.afDebugLog(sb2.toString());
                                AFe1jSDK.this.afInfoLog.remove(aFe1oSDKPollFirst);
                                Iterator<AFe1nSDK> it = AFe1jSDK.this.valueOf.iterator();
                                while (it.hasNext()) {
                                    it.next().values(aFe1oSDKPollFirst, aFe1pSDKCall);
                                }
                                if (aFe1pSDKCall == AFe1pSDK.SUCCESS) {
                                    AFe1jSDK.this.values.add(aFe1oSDKPollFirst.values);
                                    AFe1jSDK.AFInAppEventParameterName(AFe1jSDK.this);
                                    return;
                                }
                                if (!aFe1oSDKPollFirst.values()) {
                                    AFe1jSDK.this.values.add(aFe1oSDKPollFirst.values);
                                    AFe1jSDK.AFInAppEventParameterName(AFe1jSDK.this);
                                } else if (AFe1jSDK.valueOf(aFe1oSDKPollFirst)) {
                                    synchronized (AFe1jSDK.this.afRDLog) {
                                        try {
                                            AFe1jSDK.this.afDebugLog.add(aFe1oSDKPollFirst);
                                            for (AFe1nSDK aFe1nSDK : AFe1jSDK.this.valueOf) {
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        });
                    } catch (InterruptedIOException | InterruptedException unused) {
                        AFLogger.afDebugLog("QUEUE: task was interrupted: ".concat(String.valueOf(aFe1oSDKPollFirst)));
                        final AFe1pSDK aFe1pSDK = AFe1pSDK.TIMEOUT;
                        aFe1oSDKPollFirst.valueOf = aFe1pSDK;
                        final AFe1jSDK aFe1jSDK4 = AFe1jSDK.this;
                        aFe1jSDK4.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1jSDK.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb2 = new StringBuilder("QUEUE: execution finished for ");
                                sb2.append(aFe1oSDKPollFirst);
                                sb2.append(", result: ");
                                sb2.append(aFe1pSDK);
                                AFLogger.afDebugLog(sb2.toString());
                                AFe1jSDK.this.afInfoLog.remove(aFe1oSDKPollFirst);
                                Iterator<AFe1nSDK> it = AFe1jSDK.this.valueOf.iterator();
                                while (it.hasNext()) {
                                    it.next().values(aFe1oSDKPollFirst, aFe1pSDK);
                                }
                                if (aFe1pSDK == AFe1pSDK.SUCCESS) {
                                    AFe1jSDK.this.values.add(aFe1oSDKPollFirst.values);
                                    AFe1jSDK.AFInAppEventParameterName(AFe1jSDK.this);
                                    return;
                                }
                                if (!aFe1oSDKPollFirst.values()) {
                                    AFe1jSDK.this.values.add(aFe1oSDKPollFirst.values);
                                    AFe1jSDK.AFInAppEventParameterName(AFe1jSDK.this);
                                } else if (AFe1jSDK.valueOf(aFe1oSDKPollFirst)) {
                                    synchronized (AFe1jSDK.this.afRDLog) {
                                        try {
                                            AFe1jSDK.this.afDebugLog.add(aFe1oSDKPollFirst);
                                            for (AFe1nSDK aFe1nSDK : AFe1jSDK.this.valueOf) {
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        });
                    } catch (Throwable unused2) {
                        aFe1gSDK.cancel();
                        final AFe1jSDK aFe1jSDK5 = AFe1jSDK.this;
                        final AFe1pSDK aFe1pSDK2 = AFe1pSDK.FAILURE;
                        aFe1jSDK5.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1jSDK.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb2 = new StringBuilder("QUEUE: execution finished for ");
                                sb2.append(aFe1oSDKPollFirst);
                                sb2.append(", result: ");
                                sb2.append(aFe1pSDK2);
                                AFLogger.afDebugLog(sb2.toString());
                                AFe1jSDK.this.afInfoLog.remove(aFe1oSDKPollFirst);
                                Iterator<AFe1nSDK> it = AFe1jSDK.this.valueOf.iterator();
                                while (it.hasNext()) {
                                    it.next().values(aFe1oSDKPollFirst, aFe1pSDK2);
                                }
                                if (aFe1pSDK2 == AFe1pSDK.SUCCESS) {
                                    AFe1jSDK.this.values.add(aFe1oSDKPollFirst.values);
                                    AFe1jSDK.AFInAppEventParameterName(AFe1jSDK.this);
                                    return;
                                }
                                if (!aFe1oSDKPollFirst.values()) {
                                    AFe1jSDK.this.values.add(aFe1oSDKPollFirst.values);
                                    AFe1jSDK.AFInAppEventParameterName(AFe1jSDK.this);
                                } else if (AFe1jSDK.valueOf(aFe1oSDKPollFirst)) {
                                    synchronized (AFe1jSDK.this.afRDLog) {
                                        try {
                                            AFe1jSDK.this.afDebugLog.add(aFe1oSDKPollFirst);
                                            for (AFe1nSDK aFe1nSDK : AFe1jSDK.this.valueOf) {
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1jSDK$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        private /* synthetic */ AFe1oSDK values;

        public AnonymousClass4(AFe1oSDK aFe1oSDK) {
            this.values = aFe1oSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zAdd;
            synchronized (AFe1jSDK.this.afRDLog) {
                try {
                    if (AFe1jSDK.this.afInfoLog.contains(this.values)) {
                        StringBuilder sb2 = new StringBuilder("QUEUE: tried to add already running task: ");
                        sb2.append(this.values);
                        AFLogger.afDebugLog(sb2.toString());
                        return;
                    }
                    if (!AFe1jSDK.this.afRDLog.contains(this.values) && !AFe1jSDK.this.AFLogger.contains(this.values)) {
                        AFe1jSDK aFe1jSDK = AFe1jSDK.this;
                        AFe1oSDK aFe1oSDK = this.values;
                        for (AFe1kSDK aFe1kSDK : aFe1oSDK.AFInAppEventParameterName) {
                            if (aFe1jSDK.afErrorLog.contains(aFe1kSDK)) {
                                aFe1oSDK.AFKeystoreWrapper.add(aFe1kSDK);
                            }
                        }
                        if (AFe1jSDK.this.AFKeystoreWrapper((AFe1oSDK<?>) this.values)) {
                            zAdd = AFe1jSDK.this.afRDLog.add(this.values);
                        } else {
                            zAdd = AFe1jSDK.this.AFLogger.add(this.values);
                            if (zAdd) {
                                StringBuilder sb3 = new StringBuilder("QUEUE: new task was blocked: ");
                                sb3.append(this.values);
                                AFLogger.afDebugLog(sb3.toString());
                                this.values.AFInAppEventType();
                            }
                        }
                        if (zAdd) {
                            AFe1jSDK aFe1jSDK2 = AFe1jSDK.this;
                            aFe1jSDK2.afRDLog.addAll(aFe1jSDK2.afDebugLog);
                            AFe1jSDK.this.afDebugLog.clear();
                        } else {
                            StringBuilder sb4 = new StringBuilder("QUEUE: task not added, it's already in the queue: ");
                            sb4.append(this.values);
                            AFLogger.afDebugLog(sb4.toString());
                        }
                        if (!zAdd) {
                            StringBuilder sb5 = new StringBuilder("QUEUE: tried to add already pending task: ");
                            sb5.append(this.values);
                            AFLogger.afWarnLog(sb5.toString());
                            return;
                        }
                        AFe1jSDK.this.afErrorLog.add(this.values.values);
                        StringBuilder sb6 = new StringBuilder("QUEUE: new task added: ");
                        sb6.append(this.values);
                        AFLogger.afDebugLog(sb6.toString());
                        for (AFe1nSDK aFe1nSDK : AFe1jSDK.this.valueOf) {
                        }
                        AFe1jSDK aFe1jSDK3 = AFe1jSDK.this;
                        aFe1jSDK3.AFKeystoreWrapper.submit(aFe1jSDK3.new AnonymousClass2());
                        AFe1jSDK aFe1jSDK4 = AFe1jSDK.this;
                        synchronized (aFe1jSDK4.afRDLog) {
                            try {
                                for (int size = (aFe1jSDK4.afRDLog.size() + aFe1jSDK4.AFLogger.size()) - 40; size > 0; size--) {
                                    boolean zIsEmpty = aFe1jSDK4.AFLogger.isEmpty();
                                    boolean zIsEmpty2 = aFe1jSDK4.afRDLog.isEmpty();
                                    if (zIsEmpty2 || zIsEmpty) {
                                        if (!zIsEmpty2) {
                                            aFe1jSDK4.AFKeystoreWrapper(aFe1jSDK4.afRDLog);
                                        } else if (!zIsEmpty) {
                                            aFe1jSDK4.AFKeystoreWrapper(aFe1jSDK4.AFLogger);
                                        }
                                    } else if (aFe1jSDK4.afRDLog.first().compareTo(aFe1jSDK4.AFLogger.first()) > 0) {
                                        aFe1jSDK4.AFKeystoreWrapper(aFe1jSDK4.afRDLog);
                                    } else {
                                        aFe1jSDK4.AFKeystoreWrapper(aFe1jSDK4.AFLogger);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        return;
                    }
                    StringBuilder sb7 = new StringBuilder("QUEUE: tried to add already scheduled task: ");
                    sb7.append(this.values);
                    AFLogger.afDebugLog(sb7.toString());
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public AFe1jSDK(ExecutorService executorService) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
        this.AFInAppEventParameterName = executorServiceNewSingleThreadExecutor;
        this.AFInAppEventType = new Timer(true);
        this.valueOf = new CopyOnWriteArrayList();
        this.values = new CopyOnWriteArraySet();
        this.afErrorLog = Collections.newSetFromMap(new ConcurrentHashMap());
        this.afRDLog = new ConcurrentSkipListSet();
        this.AFLogger = new ConcurrentSkipListSet();
        this.afDebugLog = new ArrayList();
        this.afInfoLog = Collections.newSetFromMap(new ConcurrentHashMap());
        this.AFKeystoreWrapper = executorService;
    }

    public static boolean valueOf(AFe1oSDK<?> aFe1oSDK) {
        return ((aFe1oSDK instanceof AFf1uSDK) && aFe1oSDK.values == AFe1kSDK.ARS_VALIDATE) ? false : true;
    }

    public final void AFKeystoreWrapper(NavigableSet<AFe1oSDK<?>> navigableSet) {
        AFe1oSDK<?> aFe1oSDKPollFirst = navigableSet.pollFirst();
        this.values.add(aFe1oSDKPollFirst.values);
        Iterator<AFe1nSDK> it = this.valueOf.iterator();
        while (it.hasNext()) {
            it.next().values(aFe1oSDKPollFirst);
        }
    }

    public static /* synthetic */ void AFInAppEventParameterName(AFe1jSDK aFe1jSDK) {
        synchronized (aFe1jSDK.afRDLog) {
            try {
                Iterator<AFe1oSDK<?>> it = aFe1jSDK.AFLogger.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    AFe1oSDK<?> next = it.next();
                    if (aFe1jSDK.AFKeystoreWrapper(next)) {
                        it.remove();
                        aFe1jSDK.afRDLog.add(next);
                        z10 = true;
                    }
                }
                if (z10) {
                    aFe1jSDK.AFKeystoreWrapper.submit(aFe1jSDK.new AnonymousClass2());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean AFKeystoreWrapper(AFe1oSDK<?> aFe1oSDK) {
        return this.values.containsAll(aFe1oSDK.AFKeystoreWrapper);
    }
}
