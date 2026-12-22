package c;

import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String Suddo(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("retCode", -1);
            jSONObject.put("retMsg", str);
            return jSONObject.toString();
        } catch (Exception e10) {
            return e10.toString();
        }
    }

    public static int Suddo(Throwable th2) {
        if (th2 instanceof SocketTimeoutException) {
            return -10402;
        }
        if ((th2 instanceof InterruptedIOException) || (th2 instanceof SocketException)) {
            return -10403;
        }
        if (th2 instanceof SSLHandshakeException) {
            return -10404;
        }
        if (th2 instanceof UnknownHostException) {
            return -10405;
        }
        return ((th2 instanceof ConnectException) || (th2 instanceof SSLException)) ? -10406 : -1;
    }
}
