package vm;

import android.content.Context;
import android.content.SharedPreferences;
import bo.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import lb.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final SharedPreferences f47217Suddo;

    public b(Context context) {
        this.f47217Suddo = context.getSharedPreferences("sudrt_sp_game_package", 0);
    }

    public final void Suddo(d dVar) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mgId", dVar.f32897Suddo);
            jSONObject.put("version", dVar.f32898Sudif);
            jSONObject.put("url", dVar.Sudfor);
            jSONObject.put("fNameMd5", dVar.Sudint);
            jSONObject.put("fTotalSize", dVar.Sudnew);
            jSONObject.put("lastUseTimestamp", dVar.Sudtry);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        SharedPreferences.Editor editorEdit = this.f47217Suddo.edit();
        if (string == null || string.isEmpty()) {
            editorEdit.remove(String.valueOf(dVar.f32897Suddo));
        } else {
            editorEdit.putString(String.valueOf(dVar.f32897Suddo), string);
        }
        editorEdit.apply();
        long j10 = dVar.f32897Suddo;
        SharedPreferences.Editor editorEdit2 = this.f47217Suddo.edit();
        String[] strArrSplit = this.f47217Suddo.getString("sudrt_package_game_id_list", "").split(";");
        String strValueOf = String.valueOf(j10);
        int length = strArrSplit.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                for (String str : strArrSplit) {
                    strValueOf = strValueOf + ";" + str;
                }
                editorEdit2.putString("sudrt_package_game_id_list", strValueOf);
            } else if (strValueOf.equals(strArrSplit[i10])) {
                break;
            } else {
                i10++;
            }
        }
        editorEdit2.apply();
    }

    public final void Suddo(long j10) {
        SharedPreferences.Editor editorEdit = this.f47217Suddo.edit();
        editorEdit.remove(String.valueOf(j10));
        String str = "";
        String[] strArrSplit = this.f47217Suddo.getString("sudrt_package_game_id_list", "").split(";");
        String strValueOf = String.valueOf(j10);
        for (String str2 : strArrSplit) {
            if (!strValueOf.equals(str2)) {
                str = str.isEmpty() ? str2 : str + ";" + str2;
            }
        }
        editorEdit.putString("sudrt_package_game_id_list", str);
        editorEdit.apply();
    }

    public final ArrayList Suddo() {
        ArrayList arrayList = new ArrayList(0);
        for (String str : this.f47217Suddo.getString("sudrt_package_game_id_list", "").split(";")) {
            d dVarSuddo = co.a.Suddo(this.f47217Suddo.getString(str, ""));
            if (dVarSuddo != null) {
                arrayList.add(dVarSuddo);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: vm.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.Suddo((d) obj, (d) obj2);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ int Suddo(d dVar, d dVar2) {
        long j10 = dVar.Sudtry - dVar2.Sudtry;
        if (0 == j10) {
            return 0;
        }
        return j10 > 0 ? 1 : -1;
    }

    public final void Suddo(cb.b bVar) {
        SharedPreferences.Editor editorEdit = this.f47217Suddo.edit();
        editorEdit.remove("sudrt_game_core_info");
        editorEdit.apply();
    }

    public final void Suddo(c cVar) {
        String string;
        String str = "ut_embbed_" + String.valueOf(cVar.f16337Suddo);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mgId", cVar.f16337Suddo);
            jSONObject.put("fGamePackageMd5", cVar.f16338Sudif);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        SharedPreferences.Editor editorEdit = this.f47217Suddo.edit();
        if (string != null && !string.isEmpty()) {
            editorEdit.putString(str, string);
        } else {
            editorEdit.remove(str);
        }
        editorEdit.apply();
    }

    public final void Suddo(ib.a aVar) {
        SharedPreferences.Editor editorEdit = this.f47217Suddo.edit();
        editorEdit.remove("sudrt_game_ut_core_info");
        editorEdit.apply();
    }
}
