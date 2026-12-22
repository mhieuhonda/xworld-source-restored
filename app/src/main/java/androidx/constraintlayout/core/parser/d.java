package androidx.constraintlayout.core.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ArrayList f11221d;

    static {
        ArrayList arrayList = new ArrayList();
        f11221d = arrayList;
        arrayList.add("ConstraintSets");
        f11221d.add("Variables");
        f11221d.add("Generate");
        f11221d.add("Transitions");
        f11221d.add("KeyFrames");
        f11221d.add("KeyAttributes");
        f11221d.add("KeyPositions");
        f11221d.add("KeyCycles");
    }

    public d(char[] cArr) {
        super(cArr);
    }

    public static c allocate(char[] cArr) {
        return new d(cArr);
    }

    public String getName() {
        return content();
    }

    public c getValue() {
        if (this.f11218c.size() > 0) {
            return (c) this.f11218c.get(0);
        }
        return null;
    }

    public void set(c cVar) {
        if (this.f11218c.size() > 0) {
            this.f11218c.set(0, cVar);
        } else {
            this.f11218c.add(cVar);
        }
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(getDebugName());
        addIndent(sb2, i10);
        String strContent = content();
        if (this.f11218c.size() <= 0) {
            return strContent + ": <> ";
        }
        sb2.append(strContent);
        sb2.append(": ");
        if (f11221d.contains(strContent)) {
            i11 = 3;
        }
        if (i11 > 0) {
            sb2.append(((c) this.f11218c.get(0)).toFormattedJSON(i10, i11 - 1));
        } else {
            String json = ((c) this.f11218c.get(0)).toJSON();
            if (json.length() + i10 < c.MAX_LINE) {
                sb2.append(json);
            } else {
                sb2.append(((c) this.f11218c.get(0)).toFormattedJSON(i10, i11 - 1));
            }
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        if (this.f11218c.size() <= 0) {
            return getDebugName() + content() + ": <> ";
        }
        return getDebugName() + content() + ": " + ((c) this.f11218c.get(0)).toJSON();
    }

    public static c allocate(String str, c cVar) {
        d dVar = new d(str.toCharArray());
        dVar.setStart(0L);
        dVar.setEnd(str.length() - 1);
        dVar.set(cVar);
        return dVar;
    }
}
