package v;

import Sudchar.Suddo;
import com.google.common.net.HttpHeaders;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final Pattern Sudbyte = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
    public static final Pattern Sudcase = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final k0.e f46920Suddo;
    public long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public boolean f46921Sudif;
    public String Sudint;
    public String Sudnew;
    public int Sudtry;

    public f(k0.e eVar, o0.g gVar) {
        this.f46920Suddo = eVar;
    }

    public static String Suddo(h1.d dVar) throws Suddo {
        String strGroup;
        String strSuddo = dVar.Suddo(HttpHeaders.CONTENT_DISPOSITION);
        if (strSuddo == null) {
            return null;
        }
        try {
            Matcher matcher = Sudbyte.matcher(strSuddo);
            if (matcher.find()) {
                strGroup = matcher.group(1);
            } else {
                Matcher matcher2 = Sudcase.matcher(strSuddo);
                strGroup = matcher2.find() ? matcher2.group(1) : null;
            }
            if (strGroup != null && strGroup.contains("../")) {
                throw new Suddo("The filename [" + strGroup + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
            }
            return strGroup;
        } catch (IllegalStateException unused) {
            return null;
        }
    }
}
