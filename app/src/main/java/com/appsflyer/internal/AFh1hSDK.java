package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1hSDK {

    public enum AFa1uSDK {
        UNKNOWN("uk"),
        ACCELEROMETER("am"),
        MAGNETOMETER("mm"),
        RESERVED("rs"),
        GYROSCOPE("gs");

        String valueOf;

        AFa1uSDK(String str) {
            this.valueOf = str;
        }
    }

    public enum AFa1ySDK {
        NONE,
        FIRST,
        ALL
    }

    public enum AFa1zSDK {
        UNKNOWN(0),
        ACCELEROMETER(1),
        MAGNETOMETER(2),
        RESERVED(3),
        GYROSCOPE(4);

        private int afRDLog;

        AFa1zSDK(int i10) {
            this.afRDLog = i10;
        }
    }

    public static List<BigDecimal> values(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        Float f10 = (Float) arrayList.get(0);
        Float f11 = (Float) arrayList.get(1);
        Float f12 = (Float) arrayList.get(2);
        ArrayList arrayList2 = new ArrayList();
        try {
            arrayList2.add(BigDecimal.valueOf(AFc1vSDK.values(f10.toString())));
            arrayList2.add(BigDecimal.valueOf(AFc1vSDK.values(f11.toString())));
            arrayList2.add(BigDecimal.valueOf(AFc1vSDK.values(f12.toString())));
            return arrayList2;
        } catch (ParseException e10) {
            AFLogger.afErrorLogForExcManagerOnly("failed to parse string to number", e10);
            return arrayList2;
        }
    }
}
