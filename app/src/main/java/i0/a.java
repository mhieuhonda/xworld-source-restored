package i0;

import java.io.File;
import k0.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final File f25580Suddo = new File("");

    public abstract String Suddo();

    public final boolean Suddo(e eVar) {
        if (Sudnew().equals(eVar.Sudfor) && !Sudnew().equals("") && !Sudfor().equals(f25580Suddo)) {
            if (Sudint().equals(eVar.Sudfloat)) {
                return true;
            }
            if (!Sudfor().equals(eVar.Sudshort)) {
                return false;
            }
            String strSuddo = Suddo();
            String str = eVar.Sudfinal.f46915Suddo;
            if (str != null && strSuddo != null && str.equals(strSuddo)) {
                return true;
            }
        }
        return false;
    }

    public abstract File Sudfor();

    public abstract int Sudif();

    public abstract File Sudint();

    public abstract String Sudnew();
}
