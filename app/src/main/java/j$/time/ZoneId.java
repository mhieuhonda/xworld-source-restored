package j$.time;

import com.google.common.net.HttpHeaders;
import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ZoneId implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f28687a;
    private static final long serialVersionUID = 8352817235686L;

    public abstract j$.time.zone.f J();

    public abstract void N(DataOutput dataOutput);

    public abstract String getId();

    static {
        Map.Entry[] entryArr = {j$.com.android.tools.r8.a.J("ACT", "Australia/Darwin"), j$.com.android.tools.r8.a.J("AET", "Australia/Sydney"), j$.com.android.tools.r8.a.J("AGT", "America/Argentina/Buenos_Aires"), j$.com.android.tools.r8.a.J("ART", "Africa/Cairo"), j$.com.android.tools.r8.a.J("AST", "America/Anchorage"), j$.com.android.tools.r8.a.J("BET", "America/Sao_Paulo"), j$.com.android.tools.r8.a.J("BST", "Asia/Dhaka"), j$.com.android.tools.r8.a.J("CAT", "Africa/Harare"), j$.com.android.tools.r8.a.J("CNT", "America/St_Johns"), j$.com.android.tools.r8.a.J("CST", "America/Chicago"), j$.com.android.tools.r8.a.J("CTT", "Asia/Shanghai"), j$.com.android.tools.r8.a.J("EAT", "Africa/Addis_Ababa"), j$.com.android.tools.r8.a.J(HttpHeaders.ECT, "Europe/Paris"), j$.com.android.tools.r8.a.J("IET", "America/Indiana/Indianapolis"), j$.com.android.tools.r8.a.J("IST", "Asia/Kolkata"), j$.com.android.tools.r8.a.J("JST", "Asia/Tokyo"), j$.com.android.tools.r8.a.J("MIT", "Pacific/Apia"), j$.com.android.tools.r8.a.J("NET", "Asia/Yerevan"), j$.com.android.tools.r8.a.J("NST", "Pacific/Auckland"), j$.com.android.tools.r8.a.J("PLT", "Asia/Karachi"), j$.com.android.tools.r8.a.J("PNT", "America/Phoenix"), j$.com.android.tools.r8.a.J("PRT", "America/Puerto_Rico"), j$.com.android.tools.r8.a.J("PST", "America/Los_Angeles"), j$.com.android.tools.r8.a.J("SST", "Pacific/Guadalcanal"), j$.com.android.tools.r8.a.J("VST", "Asia/Ho_Chi_Minh"), j$.com.android.tools.r8.a.J("EST", "-05:00"), j$.com.android.tools.r8.a.J("MST", "-07:00"), j$.com.android.tools.r8.a.J("HST", "-10:00")};
        HashMap map = new HashMap(28);
        for (int i10 = 0; i10 < 28; i10++) {
            Map.Entry entry = entryArr[i10];
            Object objRequireNonNull = Objects.requireNonNull(entry.getKey());
            if (map.put(objRequireNonNull, Objects.requireNonNull(entry.getValue())) != null) {
                throw new IllegalArgumentException("duplicate key: " + objRequireNonNull);
            }
        }
        f28687a = Collections.unmodifiableMap(map);
    }

    public static ZoneId systemDefault() {
        String id2 = TimeZone.getDefault().getID();
        Map map = f28687a;
        Objects.requireNonNull(id2, "zoneId");
        Objects.requireNonNull(map, "aliasMap");
        Object objRequireNonNull = (String) map.get(id2);
        if (objRequireNonNull == null) {
            objRequireNonNull = Objects.requireNonNull(id2, "defaultObj");
        }
        return of((String) objRequireNonNull);
    }

    public static ZoneId of(String str) {
        return K(str, true);
    }

    public static ZoneId L(String str, ZoneOffset zoneOffset) {
        Objects.requireNonNull(str, "prefix");
        Objects.requireNonNull(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: ".concat(str));
        }
        if (zoneOffset.f28692b != 0) {
            str = str.concat(zoneOffset.f28693c);
        }
        return new t(str, zoneOffset.J());
    }

    public static ZoneId K(String str, boolean z10) {
        Objects.requireNonNull(str, "zoneId");
        if (str.length() <= 1 || str.startsWith(Marker.ANY_NON_NULL_MARKER) || str.startsWith("-")) {
            return ZoneOffset.P(str);
        }
        if (str.startsWith("UTC") || str.startsWith("GMT")) {
            return M(str, 3, z10);
        }
        if (str.startsWith("UT")) {
            return M(str, 2, z10);
        }
        return t.O(str, z10);
    }

    public static ZoneId M(String str, int i10, boolean z10) {
        String strSubstring = str.substring(0, i10);
        if (str.length() == i10) {
            return L(strSubstring, ZoneOffset.UTC);
        }
        if (str.charAt(i10) != '+' && str.charAt(i10) != '-') {
            return t.O(str, z10);
        }
        try {
            ZoneOffset zoneOffsetP = ZoneOffset.P(str.substring(i10));
            if (zoneOffsetP == ZoneOffset.UTC) {
                return L(strSubstring, zoneOffsetP);
            }
            return L(strSubstring, zoneOffsetP);
        } catch (b e10) {
            throw new b("Invalid ID for offset-based ZoneId: ".concat(str), e10);
        }
    }

    public static ZoneId I(j$.time.temporal.m mVar) {
        ZoneId zoneId = (ZoneId) mVar.w(j$.time.temporal.q.f28937e);
        if (zoneId != null) {
            return zoneId;
        }
        throw new b("Unable to obtain ZoneId from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    public ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != t.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return getId().equals(((ZoneId) obj).getId());
        }
        return false;
    }

    public int hashCode() {
        return getId().hashCode();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public String toString() {
        return getId();
    }

    private Object writeReplace() {
        return new o((byte) 7, this);
    }
}
