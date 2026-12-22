package x0;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f47663Suddo;
    public final String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final e.a f47664Sudif = new e.a("matchASRInfo");
    public Boolean Sudint;

    public e() {
        this.Sudint = Boolean.FALSE;
        String str = new SimpleDateFormat(TimeUtils.YYYY_MM_DD).format(new Date(System.currentTimeMillis()));
        this.Sudfor = str;
        String string = a0.a.Suddo("TechSudMGPGlobal.sp").f82Suddo.getString("key_sud_mgp_match_asr_last_date", "");
        if (TextUtils.isEmpty(string) || !str.equals(string)) {
            return;
        }
        this.Sudint = Boolean.TRUE;
    }
}
