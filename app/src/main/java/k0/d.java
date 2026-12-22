package k0;

import android.database.Cursor;
import android.net.Uri;
import androidx.credentials.o;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public Integer f29818Sudbreak;
    public int Sudbyte;
    public int Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public int f29819Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final String f29820Suddo;
    public boolean Sudelse;
    public volatile HashMap Sudfor;
    public int Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Uri f29821Sudif;
    public HashMap Sudint;
    public final String Sudlong;
    public int Sudnew;
    public boolean Sudthis;
    public int Sudtry;
    public final Boolean Sudvoid;

    public d(String str, String str2, String str3) {
        String string;
        Uri uriFromFile = Uri.fromFile(new File(str2));
        this.Sudtry = 4096;
        this.Sudbyte = 16384;
        this.Sudcase = 65536;
        this.f29819Sudchar = o.PRIORITY_DEFAULT;
        this.Sudelse = true;
        this.Sudgoto = 3000;
        this.Sudthis = true;
        this.f29820Suddo = str;
        this.f29821Sudif = uriFromFile;
        if (uriFromFile.getScheme().equals(FirebaseAnalytics.Param.CONTENT)) {
            Cursor cursorQuery = f.Suddo().Sudcase.getContentResolver().query(uriFromFile, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                } finally {
                    cursorQuery.close();
                }
            } else {
                string = null;
            }
            this.Sudlong = string;
        }
        if (i0.d.Suddo(str3)) {
            this.Sudvoid = Boolean.TRUE;
        } else {
            this.Sudlong = str3;
        }
    }

    public final synchronized void Suddo(String str, String str2) {
        try {
            if (this.Sudfor == null) {
                this.Sudfor = new HashMap();
            }
            List arrayList = (List) this.Sudfor.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.Sudfor.put(str, arrayList);
            }
            arrayList.add(str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
