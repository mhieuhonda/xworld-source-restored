package d1;

import java.io.File;
import java.util.Locale;
import tech.sud.gip.logger.SudLogger;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ h f23822Suddo;

    public c(h hVar) {
        this.f23822Suddo = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale = Locale.US;
        h hVar = this.f23822Suddo;
        String str = hVar.Sudfor;
        long j10 = hVar.Sudint;
        String str2 = "sud/mgp/user/" + str + "/" + j10 + "/data/" + str + "/" + j10 + "/tmp";
        h hVar2 = this.f23822Suddo;
        String str3 = "sud/mgp/user/" + hVar2.Sudfor + "/" + hVar2.Sudint + "/data_clean_tmp";
        String str4 = str3 + "/" + System.currentTimeMillis();
        String absolutePath = new File(this.f23822Suddo.f23827Suddo.getFilesDir(), str3).getAbsolutePath();
        t.a.Suddo(absolutePath);
        if (!new File(this.f23822Suddo.f23827Suddo.getFilesDir(), str2).renameTo(new File(this.f23822Suddo.f23827Suddo.getFilesDir(), str4))) {
            SudLogger.e(h.Sudgoto, "renameTo tmp failed");
        }
        h.Sudlong.execute(new d(absolutePath));
    }
}
