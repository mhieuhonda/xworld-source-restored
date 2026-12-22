package v0;

import c.h;
import c.k;
import c.p;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import t.j;
import tech.sud.base.utils.SudStopwatch;
import tech.sud.base.utils.Utils;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a1.b {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public boolean f46934Sudbreak;
    public boolean Sudbyte;
    public boolean Sudcase;
    public long Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public boolean f46935Sudchar;
    public boolean Sudclass;
    public boolean Sudconst;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public e.a f46936Suddo;
    public Object Sudfinal;
    public long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public ArrayList f46937Sudif;
    public a Sudint;
    public final n0.c Sudnew;
    public boolean Sudtry;
    public int Sudvoid;
    public final SudStopwatch Sudelse = new SudStopwatch();
    public final SudStopwatch Sudgoto = new SudStopwatch();
    public final SudStopwatch Sudlong = new SudStopwatch();
    public final ArrayList Sudthis = new ArrayList();

    public e(n0.c cVar) {
        this.Sudnew = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        r0.add(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo(e.a r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = r12.Sudthis
            int r0 = r0.size()
            r1 = 0
            if (r0 == 0) goto L55
            if (r13 != 0) goto Lc
            goto L55
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r2 = r12.Sudthis
            int r3 = r2.size()
            r4 = r1
        L18:
            if (r4 >= r3) goto L4b
            java.lang.Object r5 = r2.get(r4)
            int r4 = r4 + 1
            g1.c r5 = (g1.c) r5
            java.util.Iterator r6 = r0.iterator()
        L26:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L47
            java.lang.Object r7 = r6.next()
            g1.c r7 = (g1.c) r7
            java.lang.String r8 = r7.f24968Suddo
            java.lang.String r9 = r5.f24968Suddo
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L26
            long r8 = r5.f24969Sudif
            long r10 = r7.f24969Sudif
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 <= 0) goto L18
            r6.remove()
        L47:
            r0.add(r5)
            goto L18
        L4b:
            java.util.ArrayList r2 = r12.Sudthis
            r2.clear()
            java.util.ArrayList r2 = r12.Sudthis
            r2.addAll(r0)
        L55:
            java.util.ArrayList r0 = r12.Sudthis
            int r0 = r0.size()
            if (r0 == 0) goto La6
            if (r13 != 0) goto L60
            goto La6
        L60:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.ArrayList r2 = r12.Sudthis
            int r3 = r2.size()
        L6b:
            if (r1 >= r3) goto L9f
            java.lang.Object r4 = r2.get(r1)
            int r1 = r1 + 1
            g1.c r4 = (g1.c) r4
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9a
            r5.<init>()     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = "name"
            java.lang.String r7 = r4.f24968Suddo     // Catch: java.lang.Exception -> L9a
            r5.put(r6, r7)     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = "mg_timestamp"
            long r7 = r4.f24969Sudif     // Catch: java.lang.Exception -> L9a
            r5.put(r6, r7)     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = "app_timestamp"
            long r7 = r4.Sudfor     // Catch: java.lang.Exception -> L9a
            r5.put(r6, r7)     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = "cost_time"
            long r7 = r4.Sudint     // Catch: java.lang.Exception -> L9a
            r5.put(r6, r7)     // Catch: java.lang.Exception -> L9a
            r0.put(r5)     // Catch: java.lang.Exception -> L9a
            goto L6b
        L9a:
            r4 = move-exception
            r4.printStackTrace()
            goto L6b
        L9f:
            java.util.HashMap r13 = r13.Sudelse
            java.lang.String r1 = "local_info_transfer"
            r13.put(r1, r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.Suddo(e.a):void");
    }

    public final void Sudfor() {
        a aVar = this.Sudint;
        if (aVar != null) {
            synchronized (aVar) {
                if (aVar.Sudnew) {
                    aVar.Sudnew = false;
                    aVar.Sudint.removeCallbacks(aVar.Sudbyte);
                }
            }
        }
    }

    public final JSONArray Sudif() {
        if (this.f46937Sudif == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = this.f46937Sudif;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            g1.a aVar = (g1.a) obj;
            try {
                aVar.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("step", aVar.f24964Suddo);
                jSONObject.put("percent", aVar.f24965Sudif);
                jSONObject.put("extra", aVar.Sudfor);
                jSONObject.put("cost_time", aVar.Sudint);
                jSONObject.put("pause_cost_time", aVar.Sudnew);
                jSONArray.put(jSONObject);
            } catch (Exception e10) {
                e10.printStackTrace();
                LogUtils.file("LoadGameStatsManager", "getStepsJSONArray fail:" + LogUtils.getErrorInfo(e10));
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sudint() {
        /*
            r4 = this;
            e.a r0 = r4.f46936Suddo
            if (r0 != 0) goto L5
            return
        L5:
            tech.sud.base.utils.SudStopwatch r1 = r4.Sudelse
            long r1 = r1.getElapsedTimeInMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.f24277Sudbreak = r1
            e.a r0 = r4.f46936Suddo
            int r1 = r4.Sudvoid
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.Sudcatch = r1
            e.a r0 = r4.f46936Suddo
            tech.sud.base.utils.SudStopwatch r1 = r4.Sudlong
            long r1 = r1.getElapsedTimeInMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.Sudclass = r1
            e.a r0 = r4.f46936Suddo
            java.lang.String r1 = t.e.Sudnew
            t.e r1 = t.c.f45803Suddo
            int r1 = r1.f45805Suddo
            r2 = 3
            if (r1 != r2) goto L35
            goto L40
        L35:
            r2 = 2
            r3 = 1
            if (r1 != r2) goto L3a
            goto L41
        L3a:
            if (r1 != r3) goto L41
            boolean r1 = r4.Sudconst
            if (r1 == 0) goto L41
        L40:
            r3 = 0
        L41:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.Sudconst = r1
            android.app.Application r0 = tech.sud.base.utils.Utils.getApp()
            java.io.File r0 = r0.getFilesDir()
            e.a r1 = r4.f46936Suddo
            long r2 = r0.getTotalSpace()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.Sudfinal = r2
            e.a r1 = r4.f46936Suddo
            long r2 = r0.getUsableSpace()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.Sudfloat = r0
            e.a r0 = r4.f46936Suddo
            r4.Suddo(r0)
            e.a r0 = r4.f46936Suddo
            java.lang.String r0 = r0.f24279Suddo
            java.lang.String r1 = "loadGameFinished"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L95
            e.a r0 = r4.f46936Suddo
            r0.f24279Suddo = r1
            java.lang.String r1 = e.c.Suddo(r1)
            r0.f24280Sudif = r1
            e.a r0 = r4.f46936Suddo
            r0.getClass()
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = t.j.Suddo(r1)
            r0.Sudfor = r1
        L95:
            e.a r0 = r4.f46936Suddo
            org.json.JSONArray r1 = r4.Sudif()
            if (r1 == 0) goto La5
            java.util.HashMap r0 = r0.Sudelse
            java.lang.String r2 = "loadGame"
            r0.put(r2, r1)
            goto La8
        La5:
            r0.getClass()
        La8:
            e.a r0 = r4.f46936Suddo
            e.c.Suddo(r0)
            r0 = 0
            r4.f46936Suddo = r0
            r4.f46937Sudif = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.Sudint():void");
    }

    public final void Suddo(int i10) {
        k kVar;
        h hVar;
        e.a aVar = this.f46936Suddo;
        if (aVar == null) {
            return;
        }
        p pVar = d.c.Sudnew;
        int i11 = 1;
        if ((pVar == null || (kVar = pVar.Sudfor) == null || (hVar = kVar.Sudlong) == null) ? true : hVar.f16351Suddo) {
            g1.d dVar = new g1.d();
            dVar.f24970Suddo = d.c.Sudbyte;
            dVar.f24971Sudif = this.Sudcatch;
            dVar.Sudfor = aVar.Sudfor;
            dVar.Sudint = this.f46934Sudbreak;
            xa.d.f47718Suddo.execute(new xa.c(dVar));
        }
        this.f46936Suddo.f24277Sudbreak = Long.valueOf(this.Sudelse.getElapsedTimeInMillis());
        this.f46936Suddo.Sudcatch = Integer.valueOf(this.Sudvoid);
        this.f46936Suddo.Sudclass = Long.valueOf(this.Sudlong.getElapsedTimeInMillis());
        e.a aVar2 = this.f46936Suddo;
        String str = t.e.Sudnew;
        int i12 = t.c.f45803Suddo.f45805Suddo;
        if (i12 == 3 || (i12 != 2 && i12 == 1 && this.Sudconst)) {
            i11 = 0;
        }
        aVar2.Sudconst = Integer.valueOf(i11);
        File filesDir = Utils.getApp().getFilesDir();
        this.f46936Suddo.Sudfinal = Long.valueOf(filesDir.getTotalSpace());
        this.f46936Suddo.Sudfloat = Long.valueOf(filesDir.getUsableSpace());
        Suddo(this.f46936Suddo);
        if (i10 == 80) {
            e.a aVar3 = this.f46936Suddo;
            aVar3.Sudnew = -10303;
            aVar3.Sudthis = -10303;
            this.f46936Suddo.Sudtry = "引擎加载超时";
        } else {
            if (i10 < 85 || i10 >= 100) {
                return;
            }
            e.a aVar4 = this.f46936Suddo;
            aVar4.Sudnew = -10304;
            aVar4.Sudthis = -10304;
            this.f46936Suddo.Sudtry = "游戏加载超时";
        }
        e.a aVar5 = this.f46936Suddo;
        aVar5.f24279Suddo = "loadGameTimeout";
        aVar5.f24280Sudif = e.c.Suddo("loadGameTimeout");
        e.a aVar6 = this.f46936Suddo;
        JSONArray jSONArraySudif = Sudif();
        if (jSONArraySudif != null) {
            aVar6.Sudelse.put("loadGame", jSONArraySudif);
        } else {
            aVar6.getClass();
        }
        e.c.Suddo(this.f46936Suddo);
        e.a aVar7 = this.f46936Suddo;
        aVar7.f24279Suddo = "loadGameFinished";
        aVar7.f24280Sudif = e.c.Suddo("loadGameFinished");
        e.a aVar8 = this.f46936Suddo;
        aVar8.getClass();
        aVar8.Sudfor = j.Suddo(UUID.randomUUID().toString());
    }

    public final void Suddo(String str, int i10, JSONObject jSONObject) {
        if (this.f46937Sudif == null) {
            return;
        }
        try {
            this.Sudgoto.stop();
            long elapsedTimeInMillis = this.Sudgoto.getElapsedTimeInMillis();
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
            g1.a aVar = new g1.a();
            aVar.f24964Suddo = str;
            aVar.f24965Sudif = i10;
            aVar.Sudfor = jSONObject;
            aVar.Sudint = (millis - this.Sudfor) - elapsedTimeInMillis;
            aVar.Sudnew = elapsedTimeInMillis;
            this.f46937Sudif.add(aVar);
            this.Sudfor = millis;
            this.Sudgoto.reset();
            StringBuilder sb2 = new StringBuilder("putStatsEvent:");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("step", aVar.f24964Suddo);
            jSONObject2.put("percent", aVar.f24965Sudif);
            jSONObject2.put("extra", aVar.Sudfor);
            jSONObject2.put("cost_time", aVar.Sudint);
            jSONObject2.put("pause_cost_time", aVar.Sudnew);
            sb2.append(jSONObject2);
            LogUtils.file("LoadGameStatsManager", sb2.toString());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002a, code lost:
    
        if (r0.Sudint == r4.Sudfinal) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo(boolean r5) {
        /*
            r4 = this;
            boolean r0 = r4.Sudtry
            if (r0 == 0) goto Lb7
            boolean r0 = r4.f46935Sudchar
            if (r0 != 0) goto Lb7
            boolean r0 = r4.Sudcase
            if (r0 == 0) goto Le
            goto Lb7
        Le:
            boolean r0 = r4.Sudclass
            if (r0 == 0) goto L98
            boolean r0 = r4.Sudbyte
            if (r0 == 0) goto L18
            goto L98
        L18:
            boolean r0 = r4.Sudconst
            if (r0 == 0) goto L1d
            goto L2c
        L1d:
            java.lang.String r0 = t.e.Sudnew
            t.e r0 = t.c.f45803Suddo
            int r1 = r0.f45805Suddo
            r2 = 3
            if (r1 != r2) goto L98
            android.app.Activity r0 = r0.Sudint
            java.lang.Object r1 = r4.Sudfinal
            if (r0 != r1) goto L98
        L2c:
            java.lang.String r0 = "LoadGameStatsManager"
            java.lang.String r1 = "onLoadGameStateChanged 停止算暂停时间 游戏正常run"
            tech.sud.logger.LogUtils.file(r0, r1)
            tech.sud.base.utils.SudStopwatch r0 = r4.Sudelse
            r0.stop()
            tech.sud.base.utils.SudStopwatch r0 = r4.Sudgoto
            r0.stop()
            tech.sud.base.utils.SudStopwatch r0 = r4.Sudlong
            r0.start()
            r0 = 1000(0x3e8, double:4.94E-321)
            r2 = 0
            if (r5 == 0) goto L66
            v0.a r5 = r4.Sudint
            if (r5 != 0) goto L60
            c.p r5 = d.c.Sudnew
            if (r5 == 0) goto L55
            c.k r5 = r5.Sudfor
            if (r5 == 0) goto L55
            int r2 = r5.Sudelse
        L55:
            long r2 = (long) r2
            long r2 = r2 * r0
            v0.a r5 = new v0.a
            n0.c r0 = r4.Sudnew
            r5.<init>(r2, r0)
            r4.Sudint = r5
        L60:
            v0.a r5 = r4.Sudint
            r5.Sudif()
            return
        L66:
            v0.a r5 = r4.Sudint
            if (r5 != 0) goto L82
            c.p r5 = d.c.Sudnew
            if (r5 == 0) goto L74
            c.k r5 = r5.Sudfor
            if (r5 == 0) goto L74
            int r2 = r5.Sudelse
        L74:
            long r2 = (long) r2
            long r2 = r2 * r0
            v0.a r5 = new v0.a
            n0.c r0 = r4.Sudnew
            r5.<init>(r2, r0)
            r4.Sudint = r5
            r5.Sudif()
        L82:
            v0.a r5 = r4.Sudint
            if (r5 == 0) goto Lb7
            monitor-enter(r5)
            boolean r0 = r5.Sudnew     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L8d
            monitor-exit(r5)
            return
        L8d:
            r0 = 1
            r5.Sudnew = r0     // Catch: java.lang.Throwable -> L95
            r5.Suddo()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            return
        L95:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L98:
            java.lang.String r0 = "LoadGameStatsManager"
            java.lang.String r1 = "onLoadGameStateChanged 开始算暂停时间"
            tech.sud.logger.LogUtils.file(r0, r1)
            tech.sud.base.utils.SudStopwatch r0 = r4.Sudelse
            r0.start()
            tech.sud.base.utils.SudStopwatch r0 = r4.Sudgoto
            r0.start()
            tech.sud.base.utils.SudStopwatch r0 = r4.Sudlong
            r0.stop()
            if (r5 == 0) goto Lb4
            r4.Suddo()
            return
        Lb4:
            r4.Sudfor()
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.Suddo(boolean):void");
    }

    public final void Suddo() {
        a aVar = this.Sudint;
        if (aVar != null) {
            synchronized (aVar) {
                if (aVar.Sudnew) {
                    aVar.Sudnew = false;
                    aVar.Sudint.removeCallbacks(aVar.Sudbyte);
                }
            }
        }
    }
}
