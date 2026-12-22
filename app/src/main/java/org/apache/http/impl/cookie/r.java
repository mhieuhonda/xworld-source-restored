package org.apache.http.impl.cookie;

import j$.util.DesugarTimeZone;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.BitSet;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class r extends a implements bf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f34812a = DesugarTimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f34813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f34814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f34815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f34816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f34817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f34818g;

    static {
        BitSet bitSet = new BitSet();
        bitSet.set(9);
        for (int i10 = 32; i10 <= 47; i10++) {
            bitSet.set(i10);
        }
        for (int i11 = 59; i11 <= 64; i11++) {
            bitSet.set(i11);
        }
        for (int i12 = 91; i12 <= 96; i12++) {
            bitSet.set(i12);
        }
        for (int i13 = 123; i13 <= 126; i13++) {
            bitSet.set(i13);
        }
        f34813b = bitSet;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(12);
        concurrentHashMap.put("jan", 0);
        concurrentHashMap.put("feb", 1);
        concurrentHashMap.put("mar", 2);
        concurrentHashMap.put("apr", 3);
        concurrentHashMap.put("may", 4);
        concurrentHashMap.put("jun", 5);
        concurrentHashMap.put("jul", 6);
        concurrentHashMap.put("aug", 7);
        concurrentHashMap.put("sep", 8);
        concurrentHashMap.put("oct", 9);
        concurrentHashMap.put("nov", 10);
        concurrentHashMap.put("dec", 11);
        f34814c = concurrentHashMap;
        f34815d = Pattern.compile("^([0-9]{1,2}):([0-9]{1,2}):([0-9]{1,2})([^0-9].*)?$");
        f34816e = Pattern.compile("^([0-9]{1,2})([^0-9].*)?$");
        f34817f = Pattern.compile("^(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)(.*)?$", 2);
        f34818g = Pattern.compile("^([0-9]{2,4})([^0-9].*)?$");
    }

    public final void a(CharSequence charSequence, org.apache.http.message.q qVar, StringBuilder sb2) {
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        for (int pos2 = qVar.getPos(); pos2 < upperBound; pos2++) {
            char cCharAt = charSequence.charAt(pos2);
            if (f34813b.get(cCharAt)) {
                break;
            }
            pos++;
            sb2.append(cCharAt);
        }
        qVar.updatePos(pos);
    }

    public final void b(CharSequence charSequence, org.apache.http.message.q qVar) {
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        for (int pos2 = qVar.getPos(); pos2 < upperBound; pos2++) {
            if (!f34813b.get(charSequence.charAt(pos2))) {
                break;
            }
            pos++;
        }
        qVar.updatePos(pos);
    }

    @Override // bf.b
    public String getAttributeName() {
        return bf.a.EXPIRES_ATTR;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    @Override // org.apache.http.impl.cookie.a, bf.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parse(bf.l r21, java.lang.String r22) throws org.apache.http.cookie.MalformedCookieException {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.cookie.r.parse(bf.l, java.lang.String):void");
    }
}
