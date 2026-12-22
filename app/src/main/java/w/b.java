package w;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final String Sudbyte;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final HashMap f47230Suddo = new HashMap();
    public final int Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Map f47231Sudif;
    public final int Sudint;
    public final int Sudnew;
    public final int Sudtry;

    public b(LinkedHashMap linkedHashMap) {
        this.f47231Sudif = DesugarCollections.unmodifiableMap(linkedHashMap);
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int length = ((String) entry.getKey()).length();
            i10 = length > i10 ? length : i10;
            i11 = length < i11 ? length : i11;
            String str = (String) entry.getValue();
            int length2 = str.length();
            if (length2 > 0) {
                if (!this.f47230Suddo.containsKey(str)) {
                    this.f47230Suddo.put(str, (String) entry.getKey());
                }
                i13 = length2 > i13 ? length2 : i13;
                if (length2 < i12) {
                    i12 = length2;
                }
            }
        }
        this.Sudfor = i10;
        this.Sudnew = i13;
        this.Sudint = i11;
        this.Sudtry = i12;
        this.Sudbyte = ".gz";
    }
}
