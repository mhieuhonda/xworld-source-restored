package com.appsflyer.internal;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFh1hSDK;
import com.tapjoy.TapjoyConstants;
import j$.util.concurrent.ConcurrentHashMap;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1gSDK implements AFh1fSDK {
    private static final BitSet afRDLog;
    final Runnable AFInAppEventParameterName;
    final Handler AFInAppEventType;
    final Runnable AFKeystoreWrapper;
    private final Map<AFh1eSDK, Map<String, Object>> AFLogger;
    private Runnable AFLogger$LogLevel;
    private final SensorManager afDebugLog;
    private boolean afErrorLog;
    private final Runnable afErrorLogForExcManagerOnly;
    private final Map<AFh1eSDK, AFh1eSDK> afInfoLog;
    private long afWarnLog;
    private int getLevel;
    boolean valueOf;
    final Object values;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFh1gSDK$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!AFh1gSDK.this.afInfoLog.isEmpty()) {
                    for (AFh1eSDK aFh1eSDK : AFh1gSDK.this.afInfoLog.values()) {
                        AFh1gSDK.this.afDebugLog.unregisterListener(aFh1eSDK);
                        aFh1eSDK.AFKeystoreWrapper(AFh1gSDK.this.AFLogger, true);
                    }
                }
            } catch (Throwable th2) {
                AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th2);
            }
            AFh1gSDK.this.getLevel = 0;
            AFh1gSDK.this.afErrorLog = false;
        }
    }

    static {
        BitSet bitSet = new BitSet(6);
        afRDLog = bitSet;
        bitSet.set(1);
        bitSet.set(2);
        bitSet.set(4);
    }

    private AFh1gSDK(@NonNull SensorManager sensorManager, Handler handler) {
        this.values = new Object();
        BitSet bitSet = afRDLog;
        this.afInfoLog = new HashMap(bitSet.size());
        this.AFLogger = new ConcurrentHashMap(bitSet.size());
        this.AFInAppEventParameterName = new Runnable() { // from class: com.appsflyer.internal.AFh1gSDK.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFh1gSDK.this.values) {
                    final AFh1gSDK aFh1gSDK = AFh1gSDK.this;
                    aFh1gSDK.AFInAppEventType.post(new Runnable() { // from class: com.appsflyer.internal.AFh1gSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                for (Sensor sensor : AFh1gSDK.this.afDebugLog.getSensorList(-1)) {
                                    if (AFh1gSDK.AFInAppEventType(sensor.getType())) {
                                        AFh1eSDK aFh1eSDK = new AFh1eSDK(sensor);
                                        if (!AFh1gSDK.this.afInfoLog.containsKey(aFh1eSDK)) {
                                            AFh1gSDK.this.afInfoLog.put(aFh1eSDK, aFh1eSDK);
                                        }
                                        AFh1gSDK.this.afDebugLog.registerListener((SensorEventListener) AFh1gSDK.this.afInfoLog.get(aFh1eSDK), sensor, 0, AFh1gSDK.this.AFInAppEventType);
                                    }
                                }
                            } catch (Throwable th2) {
                                AFLogger.afErrorLogForExcManagerOnly("registerListeners error", th2);
                            }
                            AFh1gSDK.this.afErrorLog = true;
                        }
                    });
                    AFh1gSDK aFh1gSDK2 = AFh1gSDK.this;
                    aFh1gSDK2.AFInAppEventType.postDelayed(aFh1gSDK2.afErrorLogForExcManagerOnly, 100L);
                    AFh1gSDK.this.valueOf = true;
                }
            }
        };
        this.AFKeystoreWrapper = new Runnable() { // from class: com.appsflyer.internal.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f17694a.afDebugLog();
            }
        };
        this.AFLogger$LogLevel = new Runnable() { // from class: com.appsflyer.internal.AFh1gSDK.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFh1gSDK.this.values) {
                    try {
                        AFh1gSDK aFh1gSDK = AFh1gSDK.this;
                        if (aFh1gSDK.valueOf) {
                            aFh1gSDK.AFInAppEventType.removeCallbacks(aFh1gSDK.AFInAppEventParameterName);
                            AFh1gSDK aFh1gSDK2 = AFh1gSDK.this;
                            aFh1gSDK2.AFInAppEventType.removeCallbacks(aFh1gSDK2.AFKeystoreWrapper);
                            AFh1gSDK aFh1gSDK3 = AFh1gSDK.this;
                            aFh1gSDK3.AFInAppEventType.post(aFh1gSDK3.new AnonymousClass2());
                            AFh1gSDK.this.valueOf = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.getLevel = 1;
        this.afWarnLog = 0L;
        this.afErrorLogForExcManagerOnly = new Runnable() { // from class: com.appsflyer.internal.AFh1gSDK.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFh1gSDK.this.values) {
                    try {
                        if (AFh1gSDK.this.getLevel == 0) {
                            AFh1gSDK.this.getLevel = 1;
                        }
                        AFh1gSDK aFh1gSDK = AFh1gSDK.this;
                        aFh1gSDK.AFInAppEventType.postDelayed(aFh1gSDK.AFKeystoreWrapper, ((long) aFh1gSDK.getLevel) * 500);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.afDebugLog = sensorManager;
        this.AFInAppEventType = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void afDebugLog() {
        synchronized (this.values) {
            this.AFInAppEventType.post(new AnonymousClass2());
        }
    }

    @NonNull
    private List<Map<String, Object>> afRDLog() {
        synchronized (this.values) {
            try {
                if (!this.afInfoLog.isEmpty() && this.afErrorLog) {
                    Iterator<AFh1eSDK> it = this.afInfoLog.values().iterator();
                    while (it.hasNext()) {
                        it.next().AFKeystoreWrapper(this.AFLogger, false);
                    }
                }
                if (this.AFLogger.isEmpty()) {
                    return new CopyOnWriteArrayList(Collections.EMPTY_LIST);
                }
                return new CopyOnWriteArrayList(this.AFLogger.values());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean AFInAppEventType(int i10) {
        return i10 >= 0 && afRDLog.get(i10);
    }

    @Override // com.appsflyer.internal.AFh1fSDK
    @NonNull
    public final Map<String, Object> AFKeystoreWrapper() throws ParseException {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        Iterator<Map<String, Object>> it;
        String str;
        String str2;
        Integer num;
        ArrayList arrayList;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        List<Map<String, Object>> listAFInAppEventType = AFInAppEventType();
        String str3 = "sensors";
        String str4 = "na";
        if (listAFInAppEventType.isEmpty()) {
            concurrentHashMap3.put("sensors", "na");
            return concurrentHashMap3;
        }
        new AFh1hSDK();
        HashMap map = new HashMap();
        Iterator<Map<String, Object>> it2 = listAFInAppEventType.iterator();
        while (true) {
            if (!it2.hasNext()) {
                concurrentHashMap = concurrentHashMap3;
                break;
            }
            Map<String, Object> next = it2.next();
            HashMap map2 = new HashMap();
            boolean z10 = next.get("sVS") != null;
            AFh1hSDK.AFa1ySDK aFa1ySDK = (z10 && (next.get("sVE") != null)) ? AFh1hSDK.AFa1ySDK.ALL : z10 ? AFh1hSDK.AFa1ySDK.FIRST : AFh1hSDK.AFa1ySDK.NONE;
            if (aFa1ySDK == AFh1hSDK.AFa1ySDK.NONE) {
                map = new HashMap();
                map.put("er", str4);
                concurrentHashMap = concurrentHashMap3;
                break;
            }
            Integer num2 = (Integer) next.get("sT");
            String str5 = (String) next.get("sN");
            if (str5 != null) {
                map2.put("n", str5);
            } else {
                map2.put("n", "uk");
            }
            AFh1hSDK.AFa1zSDK aFa1zSDK = AFh1hSDK.AFa1zSDK.values()[num2.intValue()];
            ArrayList arrayList2 = new ArrayList(AFh1hSDK.values(next.get("sVS")));
            if (aFa1ySDK == AFh1hSDK.AFa1ySDK.ALL) {
                arrayList2.addAll(AFh1hSDK.values(next.get("sVE")));
            }
            if (aFa1zSDK == AFh1hSDK.AFa1zSDK.MAGNETOMETER) {
                ArrayList arrayList3 = new ArrayList();
                num = num2;
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(Math.atan2(((BigDecimal) arrayList2.get(1)).doubleValue(), ((BigDecimal) arrayList2.get(0)).doubleValue()) * 57.29577951308232d);
                DecimalFormat decimalFormat = new DecimalFormat("##.#");
                RoundingMode roundingMode = RoundingMode.DOWN;
                decimalFormat.setRoundingMode(roundingMode);
                arrayList3.add(Double.valueOf(AFc1vSDK.values(decimalFormat.format(bigDecimalValueOf))));
                BigDecimal bigDecimal = (BigDecimal) arrayList2.get(2);
                DecimalFormat decimalFormat2 = new DecimalFormat("##.#");
                decimalFormat2.setRoundingMode(roundingMode);
                arrayList3.add(Double.valueOf(AFc1vSDK.values(decimalFormat2.format(bigDecimal))));
                ArrayList arrayList4 = new ArrayList();
                it = it2;
                if (arrayList2.size() > 5) {
                    concurrentHashMap2 = concurrentHashMap3;
                    str = str3;
                    str2 = str4;
                    BigDecimal bigDecimalSubtract = BigDecimal.valueOf(Math.atan2(((BigDecimal) arrayList2.get(4)).doubleValue(), ((BigDecimal) arrayList2.get(3)).doubleValue()) * 57.29577951308232d).subtract(bigDecimalValueOf);
                    DecimalFormat decimalFormat3 = new DecimalFormat("##.#");
                    decimalFormat3.setRoundingMode(roundingMode);
                    arrayList4.add(Double.valueOf(AFc1vSDK.values(decimalFormat3.format(bigDecimalSubtract))));
                    BigDecimal bigDecimalSubtract2 = ((BigDecimal) arrayList2.get(5)).subtract((BigDecimal) arrayList2.get(2));
                    DecimalFormat decimalFormat4 = new DecimalFormat("##.#");
                    decimalFormat4.setRoundingMode(roundingMode);
                    arrayList4.add(Double.valueOf(AFc1vSDK.values(decimalFormat4.format(bigDecimalSubtract2))));
                } else {
                    concurrentHashMap2 = concurrentHashMap3;
                    str = str3;
                    str2 = str4;
                }
                arrayList = new ArrayList();
                arrayList.add(arrayList3);
                arrayList.add(arrayList4);
            } else {
                concurrentHashMap2 = concurrentHashMap3;
                it = it2;
                str = str3;
                str2 = str4;
                num = num2;
                ArrayList arrayList5 = new ArrayList();
                if (arrayList2.size() > 5) {
                    BigDecimal bigDecimalSubtract3 = ((BigDecimal) arrayList2.get(3)).subtract((BigDecimal) arrayList2.get(0));
                    DecimalFormat decimalFormat5 = new DecimalFormat("##.#");
                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                    decimalFormat5.setRoundingMode(roundingMode2);
                    arrayList5.add(Double.valueOf(AFc1vSDK.values(decimalFormat5.format(bigDecimalSubtract3))));
                    BigDecimal bigDecimalSubtract4 = ((BigDecimal) arrayList2.get(4)).subtract((BigDecimal) arrayList2.get(1));
                    DecimalFormat decimalFormat6 = new DecimalFormat("##.#");
                    decimalFormat6.setRoundingMode(roundingMode2);
                    arrayList5.add(Double.valueOf(AFc1vSDK.values(decimalFormat6.format(bigDecimalSubtract4))));
                    BigDecimal bigDecimalSubtract5 = ((BigDecimal) arrayList2.get(5)).subtract((BigDecimal) arrayList2.get(2));
                    DecimalFormat decimalFormat7 = new DecimalFormat("##.#");
                    decimalFormat7.setRoundingMode(roundingMode2);
                    arrayList5.add(Double.valueOf(AFc1vSDK.values(decimalFormat7.format(bigDecimalSubtract5))));
                }
                ArrayList arrayList6 = new ArrayList();
                BigDecimal bigDecimal2 = (BigDecimal) arrayList2.get(0);
                DecimalFormat decimalFormat8 = new DecimalFormat("##.#");
                RoundingMode roundingMode3 = RoundingMode.DOWN;
                decimalFormat8.setRoundingMode(roundingMode3);
                arrayList6.add(Double.valueOf(AFc1vSDK.values(decimalFormat8.format(bigDecimal2))));
                BigDecimal bigDecimal3 = (BigDecimal) arrayList2.get(1);
                DecimalFormat decimalFormat9 = new DecimalFormat("##.#");
                decimalFormat9.setRoundingMode(roundingMode3);
                arrayList6.add(Double.valueOf(AFc1vSDK.values(decimalFormat9.format(bigDecimal3))));
                BigDecimal bigDecimal4 = (BigDecimal) arrayList2.get(2);
                DecimalFormat decimalFormat10 = new DecimalFormat("##.#");
                decimalFormat10.setRoundingMode(roundingMode3);
                arrayList6.add(Double.valueOf(AFc1vSDK.values(decimalFormat10.format(bigDecimal4))));
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(arrayList6);
                arrayList7.add(arrayList5);
                arrayList = arrayList7;
            }
            map2.put("v", arrayList);
            map.put(AFh1hSDK.AFa1uSDK.values()[num.intValue()].valueOf, map2);
            if (aFa1ySDK == AFh1hSDK.AFa1ySDK.FIRST) {
                map.put("er", "no_svs");
            }
            it2 = it;
            concurrentHashMap3 = concurrentHashMap2;
            str3 = str;
            str4 = str2;
        }
        concurrentHashMap.put(str3, map);
        return concurrentHashMap;
    }

    @Override // com.appsflyer.internal.AFh1fSDK
    public final synchronized void valueOf() {
        this.AFInAppEventType.post(this.AFLogger$LogLevel);
    }

    private List<Map<String, Object>> AFInAppEventType() {
        synchronized (this.values) {
            try {
                Iterator<AFh1eSDK> it = this.afInfoLog.values().iterator();
                while (it.hasNext()) {
                    it.next().AFKeystoreWrapper(this.AFLogger, true);
                }
                Map<AFh1eSDK, Map<String, Object>> map = this.AFLogger;
                if (map != null && !map.isEmpty()) {
                    return new CopyOnWriteArrayList(this.AFLogger.values());
                }
                return new CopyOnWriteArrayList(Collections.EMPTY_LIST);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.appsflyer.internal.AFh1fSDK
    @NonNull
    public final Map<String, Object> AFInAppEventParameterName() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> listAfRDLog = afRDLog();
        if (!listAfRDLog.isEmpty()) {
            concurrentHashMap.put("sensors", listAfRDLog);
            return concurrentHashMap;
        }
        List<Map<String, Object>> listAFInAppEventType = AFInAppEventType();
        if (!listAFInAppEventType.isEmpty()) {
            concurrentHashMap.put("sensors", listAFInAppEventType);
        }
        return concurrentHashMap;
    }

    @Override // com.appsflyer.internal.AFh1fSDK
    public final void values() {
        this.AFInAppEventType.post(this.AFLogger$LogLevel);
        this.AFInAppEventType.post(this.AFInAppEventParameterName);
    }

    public AFh1gSDK(@NonNull Context context) {
        SensorManager sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
        HandlerThread handlerThread = new HandlerThread(TapjoyConstants.LOG_LEVEL_INTERNAL);
        handlerThread.start();
        this(sensorManager, new Handler(handlerThread.getLooper()));
    }
}
