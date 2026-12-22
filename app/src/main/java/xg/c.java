package xg;

import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.Signature;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static OutputStream createStream(MessageDigest messageDigest) {
        return new a(messageDigest);
    }

    public static OutputStream createStream(Signature signature) {
        return new d(signature);
    }

    public static OutputStream createStream(Mac mac) {
        return new b(mac);
    }
}
