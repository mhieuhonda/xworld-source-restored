package io.adjoe.protection.core;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import fe.f1;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CountDownLatch f27484a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Pattern f27485b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<byte[]> f27486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<byte[]> f27487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<byte[]> f27488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f27489f = 0;

    static {
        HashSet hashSet = new HashSet(Arrays.asList(new byte[]{c.a.FLOAT32, 94, c.a.FIXEXT2, 82, 19, -31, c.a.ARRAY16, com.fasterxml.jackson.core.json.a.UTF8_BOM_2, c.a.INT64, -74, 108, -118, 116, Ascii.DC2, 81, 61, 62, c.a.FALSE, -127, c.a.STR8, -108, -3, 32, 103, Ascii.GS, -90, -125, c.a.FIXEXT1, 84, -124, -86, 45}, new byte[]{c.a.FIXEXT16, -80, 46, 110, 48, -6, 52, 35, -100, 113, 108, Ascii.ETB, 6, 78, 96, 7, Ascii.NAK, 50, -105, -124, -8, -71, 44, 117, 52, c.a.ARRAY16, -4, c.a.UINT64, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, 3, -123, 113}, new byte[]{c.a.UINT64, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, -27, 57, 96, 77, c.a.STR32, c.a.FIXEXT8, com.fasterxml.jackson.core.json.a.UTF8_BOM_2, 78, 41, 104, 40, 36, -13, -92, 10, c.a.UINT32, -87, 49, -121, 103, 115, c.a.ARRAY16, -95, -23, -103, -5, c.a.MAP16, c.a.MAP16, 102, -108}, new byte[]{65, -72, -105, 4, 119, 75, c.a.EXT8, 60, 94, -107, SignedBytes.MAX_POWER_OF_TWO, -20, 71, c.a.STR16, 78, -70, -12, 58, 98, c.a.EXT8, 73, 53, c.a.NEGFIXINT_PREFIX, 78, c.a.BIN16, -20, -123, 87, c.a.FIXSTR_PREFIX, 41, -3, 1}, new byte[]{60, -85, c.a.BIN32, c.a.MAP32, 41, 99, 37, 119, -20, -99, -119, -88, 120, -109, -71, -90, c.a.NIL, -4, 9, 53, -72, -12, 52, -114, 9, -1, c.a.UINT32, c.a.MAP16, 80, c.a.FIXEXT8, -76, c.a.STR16}, new byte[]{-108, -28, 5, 95, 111, 5, 54, 8, -108, -126, -72, 17, 49, 92, 38, 90, -24, -27, -117, -3, 121, -90, -8, -70, -120, 86, -21, -13, 10, 19, c.a.EXT32, 47}, new byte[]{99, Ascii.VT, -119, 115, 41, 3, 109, Ascii.CAN, 79, Ascii.ETB, 36, 65, 5, c.a.STR16, c.a.FIXSTR_PREFIX, 96, -15, -4, -30, 80, -90, -111, 105, 6, -116, 43, -13, c.a.FLOAT64, Ascii.FS, 125, 47, 69}, new byte[]{120, -120, 85, 33, 33, Ascii.DC4, -128, -83, c.a.INT16, -6, 116, c.a.EXT32, -7, 49, c.a.FIXEXT2, -67, f1.REPLACEMENT_BYTE, -3, c.a.FIXEXT1, Ascii.SO, -1, 44, c.a.STR16, -101, 82, 56, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, 7, -67, -66, 119, Ascii.FS}, new byte[]{-87, -66, 98, Ascii.SUB, 54, 112, -124, 73, 102, -29, 92, -73, 50, 110, -107, -9, c.a.INT8, c.a.FALSE, 45, 62, 114, c.a.BIN32, -104, Ascii.US, -14, 4, -85, 117, c.a.NIL, -101, c.a.STR8, -11}, new byte[]{-116, 101, -11, 65, 61, 78, -103, -110, 107, 106, -93, -116, 37, -19, Ascii.CR, c.a.UINT64, 112, c.a.UINT16, 124, 74, -83, 106, c.a.NIL, -105, 46, -71, -87, c.a.FIXSTR_PREFIX, Ascii.CAN, -74, -105, 117}, new byte[]{-3, c.a.EXT8, 122, -128, 58, 10, 48, -16, -72, -10, -8, Ascii.FF, -23, 7, -128, 113, 83, 61, -75, -30, 102, Ascii.DC4, -99, -15, c.a.FIXEXT8, 17, -27, Ascii.SI, 51, 60, -85, 117}, new byte[]{-126, 2, 61, 94, -30, -107, c.a.EXT32, 117, 39, -74, c.a.FIXARRAY_PREFIX, -18, 122, 56, 106, 56, 47, 4, 106, 96, -66, -87, -16, -90, 105, 126, Ascii.SI, -116, 48, c.a.NIL, 5, -4}, new byte[]{115, 119, c.a.FIXEXT16, 126, 71, Ascii.RS, 108, -119, -23, Ascii.FF, -105, 104, -22, 9, 107, 9, 39, 126, com.fasterxml.jackson.core.json.a.UTF8_BOM_2, Ascii.SUB, -3, -94, 59, -71, 61, 88, -94, c.a.EXT16, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, -125, -101, -72}, new byte[]{81, Ascii.FS, Ascii.US, -78, 6, -123, c.a.INT16, 33, -107, -21, -1, -7, -86, 110, 56, -75, 36, 111, 2, c.a.MAP16, c.a.FIXEXT8, 104, 76, -11, c.a.STR32, Ascii.DC4, 74, -76, -13, -22, 92, Ascii.ESC}, new byte[]{99, c.a.FIXEXT1, 40, 80, 78, 85, -18, -100, -18, -14, 61, c.a.UINT16, 76, Ascii.SI, -15, 110, 104, 124, -13, 122, c.a.FLOAT64, -82, -8, -30, 118, -67, -100, -77, Ascii.NAK, -27, -28, -101}, new byte[]{-3, -90, c.a.MAP16, -75, 93, 9, c.a.INT32, -24, 48, c.a.FIXEXT2, 125, Ascii.EM, -10, c.a.BIN16, 116, -1, 83, 43, 100, 121, -71, c.a.FIXEXT2, -90, 121, 60, -107, Ascii.FS, c.a.FIXEXT8, c.a.EXT8, -98, 57, 98}, new byte[]{117, -94, f1.REPLACEMENT_BYTE, 92, Ascii.VT, 102, -8, 41, 49, 19, 40, 75, -120, -70, 65, -87, 110, 38, c.a.EXT8, c.a.FIXEXT2, 47, 47, 53, 3, Ascii.VT, 108, c.a.FLOAT64, Ascii.FF, c.a.ARRAY16, -16, 61, 44}, new byte[]{Ascii.SUB, -121, -82, -110, 89, 61, 99, 110, Ascii.ESC, 70, 110, -107, 5, 69, -6, -5, 34, 116, -7, -82, 78, -122, 106, Ascii.RS, 95, -107, 50, c.a.FIXEXT1, 56, 70, -83, 122}, new byte[]{-10, Ascii.CAN, Ascii.US, 56, 97, Ascii.US, 19, 108, Ascii.DC4, -108, c.a.MAP32, 41, -102, -99, 124, c.a.EXT32, 77, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, f1.REPLACEMENT_BYTE, -8, c.a.BIN16, -85, 4, -66, -120, Ascii.SYN, 19, c.a.TRUE, c.a.FLOAT64, c.a.ARRAY16, Ascii.EM, 100}, new byte[]{121, c.a.FIXARRAY_PREFIX, -29, -109, Ascii.SYN, 7, 95, -77, c.a.UINT64, -6, 94, c.a.INT8, 119, -89, 0, 41, 104, 124, Ascii.ESC, -78, 111, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, -115, Ascii.NAK, 79, 103, -111, 49, Ascii.ESC, 7, 71, -66}, new byte[]{Ascii.DC2, 70, Ascii.DC4, Ascii.ETB, -30, 101, 66, -101, 127, -85, 71, -127, 125, c.a.STR16, -71, 86, 56, 52, c.a.FIXEXT8, -22, Ascii.FF, c.a.FALSE, -72, Ascii.CR, -113, 113, 111, -75, c.a.ARRAY16, c.a.STR16, 122, -88}, new byte[]{107, c.a.BIN8, Ascii.GS, 57, -23, c.a.STR32, 125, 105, c.a.FLOAT32, 59, -14, 36, -116, Ascii.ESC, 62, c.a.INT64, Ascii.ETB, c.a.FIXEXT16, Ascii.SO, -21, c.a.FIXEXT4, Ascii.CAN, 89, 124, 124, 72, -105, 34, 39, SignedBytes.MAX_POWER_OF_TWO, 34, 127}));
        f27486c = hashSet;
        f27487d = new HashSet(Arrays.asList(new byte[]{-31, Ascii.SYN, 70, 111, 79, c.a.NEGFIXINT_PREFIX, 2, -109, -123, 102, -9, -78, 82, -104, 93, -75, -66, 97, 67, -7, 36, 124, 113, Ascii.VT, 127, -13, 105, c.a.FIXSTR_PREFIX, c.a.FALSE, c.a.EXT32, 5, 5}, new byte[]{-111, 87, 88, 79, 120, 2, 112, c.a.UINT8, -80, 83, -107, 8, 123, 7, 98, 120, 5, -128, -80, -2, 4, 16, c.a.BIN8, -123, -82, 93, -126, 77, -94, -117, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, 34}, new byte[]{-18, c.a.NEGFIXINT_PREFIX, 96, c.a.BIN32, f1.REPLACEMENT_BYTE, Ascii.GS, 100, -71, 61, 51, -72, -120, -74, -9, 86, f1.REPLACEMENT_BYTE, -1, 10, 79, 86, c.a.INT32, 97, 40, -104, f1.REPLACEMENT_BYTE, 126, 41, -15, c.a.FLOAT32, 33, 83, -110}, new byte[]{-122, -100, 104, -97, -82, c.a.EXT32, 45, 116, 82, 77, 50, 48, 101, -111, Ascii.FS, c.a.FIXEXT16, 66, -68, 36, -115, 68, -79, -97, 71, 89, -125, 102, -4, -127, c.a.FALSE, c.a.UINT16, -67}, new byte[]{-125, -119, -99, -18, 60, c.a.NEVER_USED, 107, -120, -66, 55, 109, -92, 93, -121, -124, -114, -25, -110, 108, 33, 40, -120, Ascii.DC4, 125, 92, c.a.FLOAT32, 51, 58, 100, -108, -83, 55}, new byte[]{Ascii.SYN, c.a.INT64, 59, -105, -89, -1, -110, -93, -103, 17, -28, -98, -19, 100, 65, 55, Ascii.DC2, 61, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, 112, 116, -98, -113, 109, 122, 125, c.a.FIXSTR_PREFIX, 59, Ascii.SUB, -80, 114, -80}, new byte[]{127, 2, 16, 50, 83, -70, 57, 61, f1.REPLACEMENT_BYTE, 50, -83, 54, -71, -82, -104, 68, 17, -86, 104, 113, -26, 10, -101, c.a.UINT64, -99, 54, 35, c.a.UINT32, c.a.FLOAT32, -24, 17, 100}, new byte[]{c.a.STR8, 77, -19, -9, 70, 37, -7, -74, -6, -109, 120, -124, 124, 47, -28, 106, -103, -102, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, c.a.INT32, 101, -122, Ascii.SYN, -126, 7, 52, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, -25, -115, c.a.TRUE, 87, c.a.STR32}, new byte[]{Ascii.CR, Ascii.US, -68, -114, c.a.BIN8, -100, 88, c.a.FIXEXT2, -24, 88, -26, -127, c.a.UINT64, 34, Ascii.DC2, -122, -82, -19, -98, -77, 41, 71, 62, 111, 56, -101, Ascii.RS, 118, -124, 106, -122, -21}, new byte[]{-24, c.a.MAP16, -21, c.a.BIN8, 84, -125, -73, -31, -75, -109, 75, c.a.NEGFIXINT_PREFIX, c.a.UINT64, 16, -13, c.a.MAP32, -106, 121, -27, 0, c.a.UINT8, -22, -84, 110, 111, 94, 121, Ascii.SI, 106, c.a.MAP16, 52, 65}, new byte[]{-76, -124, 52, Ascii.FS, -120, 74, -3, c.a.FIXSTR_PREFIX, Ascii.NAK, -126, c.a.FLOAT32, c.a.UINT16, 55, -2, 55, -19, Ascii.SI, c.a.MAP16, 54, -89, Ascii.EM, Ascii.ETB, -120, 1, -31, 36, 17, -87, -18, Ascii.SYN, c.a.BIN16, -68}, new byte[]{6, c.a.FLOAT32, -126, -86, 8, 81, -8, 109, 65, 40, 74, -11, -26, -77, c.a.INT16, 0, c.a.BIN16, -5, -94, 84, -83, 93, -108, 61, -24, 87, 126, 94, 119, 56, -21, c.a.FIXSTR_PREFIX}, new byte[]{-116, -77, c.a.EXT16, 118, Ascii.SUB, -119, c.a.INT8, 109, 44, 121, 105, -127, c.a.EXT32, -66, -4, 57, 46, 33, 76, 40, -111, -97, Ascii.RS, -22, -15, -1, 38, -81, -22, 50, -119, c.a.FIXEXT1}, new byte[]{Ascii.EM, c.a.MAP16, 51, Ascii.SI, 84, Ascii.SO, -18, 116, -75, 56, 102, 9, 116, 61, 124, c.a.INT8, 110, 42, 55, -108, 45, -68, -26, Ascii.EM, 117, Ascii.ETB, 113, c.a.INT16, c.a.FLOAT64, -97, 43, 48}));
        f27488e = DesugarCollections.synchronizedSet(new HashSet(hashSet));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashSet, java.util.Set<byte[]>] */
    public static void b(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            if (p.f27473a.matcher(lowerCase).matches()) {
                f27486c.add(j.a(lowerCase));
            }
        }
        f27488e.addAll(f27486c);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashSet, java.util.Set<byte[]>] */
    public static void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            if (p.f27473a.matcher(lowerCase).matches()) {
                f27487d.add(j.a(lowerCase));
            }
        }
    }

    private static Pattern b() {
        return Pattern.compile(p.a(new byte[]{c.a.FIXEXT1, -22, 106, -28, c.a.ARRAY16, 77, 75, -118, com.fasterxml.jackson.core.json.a.UTF8_BOM_2, c.a.STR32, -70, Ascii.EM, -80, -70, 123, 103, 123, -127, 3, c.a.UINT8, 94, 76, 46, Ascii.DC2, 96, 40, 9, 47, -113, Ascii.CAN, Ascii.SI, -22, 80, -90, c.a.FIXEXT4, 33, -29, 84, 102}, new byte[]{10, 36, c.a.BIN32, 48, -123, 102, c.a.STR16, 59, 99, 74, 125, -106, -99, c.a.FIXARRAY_PREFIX, -77, -110, -118, -30, c.a.INT16, 9, -66, c.a.BIN16, -72, Ascii.SO, 65, 66, 36, -28, c.a.INT16, -6, c.a.INT8, -67, 56, -92, 124, -21, 102, 91, 1}));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashSet, java.util.Set<byte[]>] */
    public static boolean a(String str) {
        try {
            f27484a.await();
        } catch (InterruptedException unused) {
            f27484a.countDown();
        }
        String lowerCase = str.trim().toLowerCase();
        byte[] bArrA = p.a(lowerCase);
        if (f27487d.contains(bArrA)) {
            return false;
        }
        Set<byte[]> set = f27488e;
        if (set.contains(bArrA)) {
            return true;
        }
        if (!f27485b.matcher(lowerCase).find()) {
            return false;
        }
        set.add(bArrA);
        return true;
    }

    public static class a {
        public final void a(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allow_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i10);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        arrayList.add(strOptString);
                    }
                }
                w.a(arrayList);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("deny_list");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray2.length());
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i11);
                    if (strOptString2 != null && !strOptString2.isEmpty()) {
                        arrayList2.add(strOptString2);
                    }
                }
                w.b(arrayList2);
            }
            try {
                String strOptString3 = jSONObject.optString("regex");
                if (!strOptString3.isEmpty()) {
                    String[] strArrSplit = strOptString3.split(":");
                    if (strArrSplit.length == 2) {
                        String str = strArrSplit[0];
                        Pattern unused = w.f27485b = Pattern.compile(p.a(j.a(strArrSplit[1]), j.a(str)));
                    }
                }
            } catch (IllegalArgumentException e10) {
                if (e10 instanceof PatternSyntaxException) {
                    int i12 = w.f27489f;
                }
            }
            w.f27484a.countDown();
        }

        public final void a(Exception exc) {
            int i10 = w.f27489f;
            Objects.toString(exc);
            w.f27484a.countDown();
        }
    }
}
