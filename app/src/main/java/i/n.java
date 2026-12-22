package i;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends k {
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // i.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo(org.json.JSONObject r13) {
        /*
            r12 = this;
            r1 = r12
            m1.a r1 = (m1.a) r1
            java.lang.String r2 = ""
            java.lang.String r0 = "cmd"
            java.lang.String r3 = r13.getString(r0)     // Catch: org.json.JSONException -> L32
            java.lang.String r0 = "param"
            java.lang.String r4 = r13.getString(r0)     // Catch: org.json.JSONException -> L2d
            java.lang.String r0 = "state"
            java.lang.String r5 = r13.getString(r0)     // Catch: org.json.JSONException -> L29
            java.lang.String r0 = "dataJson"
            org.json.JSONObject r13 = r13.getJSONObject(r0)     // Catch: org.json.JSONException -> L26
            java.lang.String r2 = r13.toString()     // Catch: org.json.JSONException -> L26
        L21:
            r10 = r2
            r7 = r3
            r8 = r4
            r9 = r5
            goto L3b
        L26:
            r0 = move-exception
            r13 = r0
            goto L37
        L29:
            r0 = move-exception
            r13 = r0
            r5 = r2
            goto L37
        L2d:
            r0 = move-exception
            r13 = r0
            r4 = r2
        L30:
            r5 = r4
            goto L37
        L32:
            r0 = move-exception
            r13 = r0
            r3 = r2
            r4 = r3
            goto L30
        L37:
            r13.printStackTrace()
            goto L21
        L3b:
            m1.b r13 = r1.Sudfor
            d1.a r11 = new d1.a
            m1.a r0 = r13.f33043Sudif
            r11.<init>(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "handleCmd cmd = "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = ", param = "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", state = "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", dataJson = "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "SUDGameCustomCommandHandler"
            tech.sud.logger.LogUtils.file(r1, r0)
            java.lang.String r1 = m1.b.Sudfor
            tech.sud.gip.logger.SudLogger.d(r1, r0)
            oo.h r13 = r13.f33042Suddo
            oo.u r13 = (oo.u) r13
            r13.getClass()
            java.lang.String r0 = "game"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L9f
            java.lang.String r0 = "player"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L8c
            goto L9f
        L8c:
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lb2
            java.lang.String r0 = "cmd not equals game or player"
            java.lang.String r0 = c.a.Suddo(r0)     // Catch: org.json.JSONException -> Lb2
            r13.<init>(r0)     // Catch: org.json.JSONException -> Lb2
            java.lang.String r13 = r13.toString()     // Catch: org.json.JSONException -> Lb2
            r11.success(r13)     // Catch: org.json.JSONException -> Lb2
            goto Lb2
        L9f:
            java.util.HashMap r0 = r13.f34411Suddo
            java.lang.Object r0 = r0.get(r9)
            r6 = r0
            a1.c r6 = (a1.c) r6
            if (r6 == 0) goto Lae
            r6.Suddo(r7, r8, r9, r10, r11)
            goto Lb2
        Lae:
            r6 = r13
            r6.Suddo(r7, r8, r9, r10, r11)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.n.Suddo(org.json.JSONObject):void");
    }

    @Override // i.t
    public final void Suddo() {
    }
}
