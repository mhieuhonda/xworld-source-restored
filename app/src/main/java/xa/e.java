package xa;

import com.facebook.share.internal.ShareInternalUtility;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import okhttp3.EventListener;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import po.x;
import po.z;
import t.j;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static boolean f47719Suddo = true;

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Suddo(java.io.File r18) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xa.e.Suddo(java.io.File):void");
    }

    public static boolean Suddo(String str, String str2, File file, String str3, String str4) {
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        vo.d dVar = new vo.d();
        dVar.Sudfor = 3;
        dVar.f47227Sudif.f47222Suddo = "UploadHttpLoggingInterceptor";
        vo.a aVar = new vo.a();
        aVar.f47221Suddo = "UploadLoggingEventListener";
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(15L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(dVar).writeTimeout(30L, timeUnit).eventListenerFactory(aVar).dns(new z("UploadLoggingIpv4PreferredDns")).build();
        MultipartBody multipartBodyBuild = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(ShareInternalUtility.STAGING_PARAM, file.getName(), RequestBody.create(MediaType.get("application/octet-stream"), file)).addFormDataPart("app_id", str3).addFormDataPart("mg_id", str4).build();
        Request.Builder builderSuddo = x.Suddo(str2, new vo.e(), (EventListener) null);
        String str5 = d.c.f23803Suddo;
        try {
            Response responseExecute = okHttpClientBuild.newCall(builderSuddo.addHeader("sud-sdk-signature", d.a.Suddo(d.c.Sudcase, str2 + "&" + str3 + "&" + String.valueOf(2) + "&" + d.c.Sudif())).url(str).post(multipartBodyBuild).build()).execute();
            if (!responseExecute.getIsSuccessful()) {
                return false;
            }
            LogUtils.file("ReportCLogUtils", "upload response:" + (responseExecute.body() != null ? responseExecute.body().string() : null));
            return true;
        } catch (Exception e10) {
            LogUtils.file("ReportCLogUtils", LogUtils.getErrorInfo(e10));
            return false;
        }
    }

    public static File Suddo(File file, File file2) {
        Throwable th2;
        DataOutputStream dataOutputStream;
        Exception e10;
        FileInputStream fileInputStream;
        byte[] bArrDoFinal;
        FileInputStream fileInputStream2 = null;
        DataOutputStream dataOutputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e11) {
            e10 = e11;
            dataOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            th2 = th3;
            dataOutputStream = null;
            fileInputStream = fileInputStream2;
            dataOutputStream2 = dataOutputStream;
            h0.a.Suddo(fileInputStream);
            h0.a.Suddo(dataOutputStream2);
            throw th2;
        }
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(file2.getAbsolutePath()));
        } catch (Exception e12) {
            e10 = e12;
            dataOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            h0.a.Suddo(fileInputStream);
            h0.a.Suddo(dataOutputStream2);
            throw th2;
        }
        try {
            byte[] bytes = j.Suddo(UUID.randomUUID().toString()).getBytes(StandardCharsets.UTF_8);
            HashMap map = h.d.f25391Suddo;
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(h.a.Suddo("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA84624QluMte2OQf27WRmq4q3nVjVCQX0o+2lZm3ktKHG2PZf5AjxjZiCuNjqfWSo1gJDsyJZC4FSubhhjDSXrPcJRKS6lXt5DKuhABWWqgkUhcJX3/loigHG4Abyi/+b0NkKPaqTbJ64j9jylyXvO6fj1TMmOw+5zJ/6rV0FMVHosyTUX0zTCt6T5OooGiSt+wCvxlj1IT6vqJ4k8EyM6zYhPzQMK7xZniUyYfdl4OeS9NMT1wW62scuEQ5y2VVeHxFSeauGw9CaQLMIjZl2yj87N8gEtsRj5+hQWmG2kEQOZMv9jRwLGpsH0JoBdJwiThf0fYdB3T1jtgL5eyUnewIDAQAB")));
            if (bytes == null || bytes.length == 0) {
                bArrDoFinal = null;
            } else {
                Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
                cipher.init(1, publicKeyGeneratePublic);
                bArrDoFinal = cipher.doFinal(bytes);
            }
            dataOutputStream.writeInt(bArrDoFinal.length);
            dataOutputStream.write(bArrDoFinal);
            byte[] bArr = new byte[androidx.work.d.MAX_DATA_BYTES];
            int length = 0;
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 > 0) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        bArr[i11] = (byte) (bArr[i11] ^ bytes[length]);
                        length = (length + 1) % bytes.length;
                    }
                    dataOutputStream.write(bArr, 0, i10);
                } else {
                    h0.a.Suddo(fileInputStream);
                    h0.a.Suddo(dataOutputStream);
                    return file2;
                }
            }
        } catch (Exception e13) {
            e10 = e13;
            try {
                e10.printStackTrace();
                LogUtils.file("ReportCLogUtils", "encryptFile error:" + LogUtils.getErrorInfo(e10));
                h0.a.Suddo(fileInputStream);
                h0.a.Suddo(dataOutputStream);
                return null;
            } catch (Throwable th5) {
                th2 = th5;
                fileInputStream2 = fileInputStream;
                fileInputStream = fileInputStream2;
                dataOutputStream2 = dataOutputStream;
                h0.a.Suddo(fileInputStream);
                h0.a.Suddo(dataOutputStream2);
                throw th2;
            }
        } catch (Throwable th6) {
            th2 = th6;
            dataOutputStream2 = dataOutputStream;
            h0.a.Suddo(fileInputStream);
            h0.a.Suddo(dataOutputStream2);
            throw th2;
        }
    }
}
