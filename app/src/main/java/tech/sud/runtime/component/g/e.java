package tech.sud.runtime.component.g;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f46334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<f, d> f46335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f46336c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f46337d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f46338e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<String> f46339f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f46340g = "";

    private void b() {
        this.f46334a.c();
        int iF = this.f46334a.f();
        this.f46334a.b(6L);
        this.f46335b = new HashMap();
        d[] dVarArr = new d[iF];
        for (int i10 = 0; i10 < iF; i10++) {
            d dVar = new d();
            dVarArr[i10] = dVar;
            this.f46335b.put(f.a(dVar.a(this.f46334a)), dVarArr[i10]);
        }
        this.f46335b.put(f.f46341a, new d(0L, this.f46334a.a()));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c() {
        /*
            r15 = this;
            tech.sud.runtime.component.g.b r0 = r15.f46334a
            tech.sud.runtime.component.g.f r1 = tech.sud.runtime.component.g.f.f46342b
            r2 = 2
            r15.a(r0, r1, r2)
            tech.sud.runtime.component.g.b r0 = r15.f46334a
            int r0 = r0.a()
            tech.sud.runtime.component.g.b r1 = r15.f46334a
            int r1 = r1.f()
            tech.sud.runtime.component.g.b r2 = r15.f46334a
            int r2 = r2.f()
            int r2 = r2 + r0
            r3 = 2
            int r2 = r2 - r3
            r4 = 4
            int r0 = r0 + r4
        L20:
            int r5 = r1 + (-1)
            if (r1 <= 0) goto Lb8
            tech.sud.runtime.component.g.b r1 = r15.f46334a
            long r6 = (long) r0
            r1.a(r6)
            tech.sud.runtime.component.g.b r1 = r15.f46334a
            int r1 = r1.f()
            tech.sud.runtime.component.g.b r6 = r15.f46334a
            int r6 = r6.f()
            tech.sud.runtime.component.g.b r7 = r15.f46334a
            int r7 = r7.f()
            tech.sud.runtime.component.g.b r8 = r15.f46334a
            int r8 = r8.f()
            tech.sud.runtime.component.g.b r9 = r15.f46334a
            int r9 = r9.f()
            r10 = 3
            r11 = 1
            if (r1 == r11) goto L4e
            if (r1 != r10) goto Lb3
        L4e:
            if (r6 == 0) goto L52
            if (r6 != r11) goto Lb3
        L52:
            tech.sud.runtime.component.g.b r12 = r15.f46334a
            int r13 = r12.f()
            int r13 = r13 + r2
            long r13 = (long) r13
            r12.a(r13)
            if (r1 != r10) goto L66
            tech.sud.runtime.component.g.b r12 = r15.f46334a
            java.lang.String r6 = r12.a(r9, r6)
            goto L6c
        L66:
            tech.sud.runtime.component.g.b r6 = r15.f46334a
            java.lang.String r6 = r6.a(r9)
        L6c:
            if (r8 == 0) goto La9
            if (r8 == r11) goto La3
            if (r8 == r3) goto L98
            if (r8 == r4) goto L87
            r1 = 6
            if (r8 == r1) goto L7c
            r1 = 16
            if (r8 == r1) goto La3
            goto Lb3
        L7c:
            java.lang.String r1 = r15.f46336c
            int r1 = r1.length()
            if (r1 != 0) goto Lb3
            r15.f46336c = r6
            goto Lb3
        L87:
            java.lang.String r8 = r15.f46337d
            int r8 = r8.length()
            if (r8 == 0) goto L95
            if (r1 != r10) goto Lb3
            r1 = 1033(0x409, float:1.448E-42)
            if (r7 != r1) goto Lb3
        L95:
            r15.f46337d = r6
            goto Lb3
        L98:
            java.lang.String r1 = r15.f46340g
            int r1 = r1.length()
            if (r1 != 0) goto Lb3
            r15.f46340g = r6
            goto Lb3
        La3:
            java.util.Set<java.lang.String> r1 = r15.f46339f
            r1.add(r6)
            goto Lb3
        La9:
            java.lang.String r1 = r15.f46338e
            int r1 = r1.length()
            if (r1 != 0) goto Lb3
            r15.f46338e = r6
        Lb3:
            int r0 = r0 + 12
            r1 = r5
            goto L20
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.sud.runtime.component.g.e.c():void");
    }

    public String a() {
        return this.f46336c;
    }

    public void a(b bVar) {
        this.f46334a = bVar;
        b();
        c();
    }

    private boolean a(b bVar, f fVar, long j10) {
        d dVar = this.f46335b.get(fVar);
        if (dVar == null) {
            return false;
        }
        bVar.a(dVar.a() + j10);
        return true;
    }
}
