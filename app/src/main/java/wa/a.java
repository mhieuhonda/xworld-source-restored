package wa;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import he.f;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f47376a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f47377b = 5000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f47378c = 20000;

    /* JADX INFO: renamed from: wa.a$a, reason: collision with other inner class name */
    public static class C0703a {
        public int RETRY_COUNT;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f47379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f47380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HashMap f47381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c[] f47382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InputStream f47383e;

        public C0703a() {
            this.RETRY_COUNT = 2;
            this.f47380b = null;
            HashMap map = new HashMap();
            this.f47381c = map;
            map.put(HttpHeaders.ACCEPT, "*/*");
            this.f47381c.put(HttpHeaders.ACCEPT_ENCODING, "gzip");
        }

        public static String b() {
            Random random = new Random(System.currentTimeMillis());
            StringBuffer stringBuffer = new StringBuffer(34);
            stringBuffer.append("----");
            for (int i10 = 0; i10 < 30; i10++) {
                stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
            }
            return stringBuffer.toString();
        }

        public final String a(String str, String str2) {
            if (str2 == null || "".equals(str2)) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder(2048);
            if (str.indexOf("?") != -1) {
                sb2.append(str);
                sb2.append("&");
                sb2.append(str2);
                return sb2.toString();
            }
            sb2.append(str);
            sb2.append("?");
            sb2.append(str2);
            return sb2.toString();
        }

        public C0703a appendqueryString(String... strArr) throws UnsupportedEncodingException {
            String str = this.f47380b;
            if (str == null || str.length() == 0) {
                return queryString(strArr);
            }
            StringBuilder sb2 = new StringBuilder(1024);
            for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                sb2.append("&");
                sb2.append(URLEncoder.encode(strArr[i10], "UTF-8"));
                sb2.append("=");
                String str2 = strArr[i10 + 1];
                if (str2 == null) {
                    str2 = "";
                }
                sb2.append(URLEncoder.encode(str2, "UTF-8"));
            }
            sb2.insert(0, this.f47380b);
            this.f47380b = sb2.toString();
            return this;
        }

        public C0703a body(byte[] bArr) {
            if (bArr != null) {
                this.f47383e = new ByteArrayInputStream(bArr);
            }
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0703a c0703a = (C0703a) obj;
            if (this.RETRY_COUNT != c0703a.RETRY_COUNT) {
                return false;
            }
            HashMap map = this.f47381c;
            if (map == null) {
                if (c0703a.f47381c != null) {
                    return false;
                }
            } else if (!map.equals(c0703a.f47381c)) {
                return false;
            }
            InputStream inputStream = this.f47383e;
            if (inputStream == null) {
                if (c0703a.f47383e != null) {
                    return false;
                }
            } else if (!inputStream.equals(c0703a.f47383e)) {
                return false;
            }
            if (!Arrays.equals(this.f47382d, c0703a.f47382d)) {
                return false;
            }
            String str = this.f47380b;
            if (str == null) {
                if (c0703a.f47380b != null) {
                    return false;
                }
            } else if (!str.equals(c0703a.f47380b)) {
                return false;
            }
            String str2 = this.f47379a;
            if (str2 == null) {
                if (c0703a.f47379a != null) {
                    return false;
                }
            } else if (!str2.equals(c0703a.f47379a)) {
                return false;
            }
            return true;
        }

        public C0703a formBody(String... strArr) throws UnsupportedEncodingException {
            StringBuilder sb2 = new StringBuilder(1024);
            for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                if (i10 != 0) {
                    sb2.append("&");
                }
                sb2.append(URLEncoder.encode(strArr[i10], "UTF-8"));
                sb2.append("=");
                String str = strArr[i10 + 1];
                if (str == null) {
                    str = "";
                }
                sb2.append(URLEncoder.encode(str, "UTF-8"));
            }
            this.f47383e = new ByteArrayInputStream(sb2.toString().getBytes("utf-8"));
            return this;
        }

        public String get() throws IOException {
            return (String) getExt().data;
        }

        public b getExt() throws IOException {
            IOException e10 = null;
            for (int i10 = this.RETRY_COUNT; i10 > 0; i10--) {
                try {
                    return a.c("GET", a(this.f47379a, this.f47380b), this.f47381c, this.f47383e, null);
                } catch (IOException e11) {
                    e10 = e11;
                    Log.e("Http", "", e10);
                }
            }
            throw e10;
        }

        public String getRequestHash() {
            return wa.b.compute(this.f47379a + hashCode());
        }

        public InputStream getStream() throws IOException {
            return (InputStream) getStreamExt().data;
        }

        public b getStreamExt() throws IOException {
            IOException e10 = null;
            for (int i10 = this.RETRY_COUNT; i10 > 0; i10--) {
                try {
                    return a.a("GET", a(this.f47379a, this.f47380b), this.f47381c, this.f47383e);
                } catch (IOException e11) {
                    e10 = e11;
                    Log.e("Http", "", e10);
                }
            }
            throw e10;
        }

        public int hashCode() {
            int i10 = (this.RETRY_COUNT + 31) * 31;
            HashMap map = this.f47381c;
            int iHashCode = (i10 + (map == null ? 0 : map.hashCode())) * 31;
            InputStream inputStream = this.f47383e;
            int iHashCode2 = (((iHashCode + (inputStream == null ? 0 : inputStream.hashCode())) * 31) + Arrays.hashCode(this.f47382d)) * 31;
            String str = this.f47380b;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f47379a;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public C0703a header(String str, String str2) {
            this.f47381c.put(str, str2);
            return this;
        }

        public b headerExt() throws IOException {
            IOException e10 = null;
            for (int i10 = this.RETRY_COUNT; i10 > 0; i10--) {
                try {
                    return a.c("HEAD", a(this.f47379a, this.f47380b), this.f47381c, this.f47383e, null);
                } catch (IOException e11) {
                    e10 = e11;
                    Log.e("Http", "", e10);
                }
            }
            throw e10;
        }

        public C0703a inputStreamBody(InputStream inputStream) {
            this.f47383e = inputStream;
            return this;
        }

        public C0703a multipartBody(c... cVarArr) {
            this.f47382d = cVarArr;
            return this;
        }

        public String post() throws IOException {
            return (String) postExt().data;
        }

        public b postExt() throws IOException {
            return postExt(null);
        }

        public b postMultipart() throws IOException {
            return postMultipart(null);
        }

        public InputStream postStream() throws IOException {
            return (InputStream) postStreamExt().data;
        }

        public b postStreamExt() throws IOException {
            IOException e10 = null;
            for (int i10 = this.RETRY_COUNT; i10 > 0; i10--) {
                try {
                    return a.a("POST", a(this.f47379a, this.f47380b), this.f47381c, this.f47383e);
                } catch (IOException e11) {
                    e10 = e11;
                    Log.e("Http", "", e10);
                }
            }
            throw e10;
        }

        public C0703a queryString(String... strArr) throws UnsupportedEncodingException {
            StringBuilder sb2 = new StringBuilder(1024);
            for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                if (i10 != 0) {
                    sb2.append("&");
                }
                sb2.append(URLEncoder.encode(strArr[i10], "UTF-8"));
                sb2.append("=");
                String str = strArr[i10 + 1];
                if (str == null) {
                    str = "";
                }
                sb2.append(URLEncoder.encode(str, "UTF-8"));
            }
            this.f47380b = sb2.toString();
            return this;
        }

        public C0703a url(String str) {
            this.f47379a = str;
            return this;
        }

        public String post(e eVar) throws IOException {
            return (String) postExt(eVar).data;
        }

        public b postExt(e eVar) throws IOException {
            IOException e10 = null;
            for (int i10 = this.RETRY_COUNT; i10 > 0; i10--) {
                try {
                    return a.c("POST", a(this.f47379a, this.f47380b), this.f47381c, this.f47383e, eVar);
                } catch (IOException e11) {
                    e10 = e11;
                    Log.e("Http", "", e10);
                }
            }
            throw e10;
        }

        public b postMultipart(e eVar) throws IOException {
            e eVar2;
            int i10 = this.RETRY_COUNT;
            String strB = b();
            this.f47381c.put("Content-Type", String.format("multipart/form-data; boundary=%s", strB));
            IOException iOException = null;
            int i11 = i10;
            while (i11 > 0) {
                try {
                    eVar2 = eVar;
                } catch (IOException e10) {
                    e = e10;
                    eVar2 = eVar;
                }
                try {
                    return a.b("POST", a(this.f47379a, this.f47380b), this.f47381c, strB, this.f47382d, eVar2);
                } catch (IOException e11) {
                    e = e11;
                    iOException = e;
                    Log.e("Http", "", iOException);
                    i11--;
                    eVar = eVar2;
                }
            }
            throw iOException;
        }

        public C0703a(String str) {
            this();
            this.f47379a = str;
        }

        public C0703a formBody(Map<String, String> map) throws UnsupportedEncodingException {
            String[] strArr = new String[map.size() * 2];
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                strArr[i10] = entry.getKey();
                strArr[i10 + 1] = entry.getValue();
                i10 += 2;
            }
            formBody(strArr);
            return this;
        }
    }

    public static class b {
        public int code;
        public Object data;
        public Map<String, List<String>> header;

        public b(Object obj, int i10, Map<String, List<String>> map) {
            this.data = obj;
            this.code = i10;
            this.header = map;
        }

        public String getETag() {
            List<String> list = this.header.get(HttpHeaders.ETAG);
            if ((list == null || list.size() == 0) && ((list = this.header.get("etag")) == null || list.size() == 0)) {
                return null;
            }
            return list.get(0);
        }
    }

    public interface c {
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47385b = 0;

        public d(int i10, e eVar) {
            this.f47384a = i10;
        }

        public void onFlowUpdate(int i10) {
            this.f47385b += i10;
        }
    }

    public interface e {
        void a(float f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0196 A[Catch: Exception -> 0x01a6, TryCatch #9 {Exception -> 0x01a6, blocks: (B:82:0x0191, B:84:0x0196, B:87:0x019d, B:89:0x01a2), top: B:107:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a2 A[Catch: Exception -> 0x01a6, TRY_LEAVE, TryCatch #9 {Exception -> 0x01a6, blocks: (B:82:0x0191, B:84:0x0196, B:87:0x019d, B:89:0x01a2), top: B:107:0x0191 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static wa.a.b a(java.lang.String r17, java.lang.String r18, java.util.HashMap r19, java.io.InputStream r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wa.a.a(java.lang.String, java.lang.String, java.util.HashMap, java.io.InputStream):wa.a$b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0225 A[Catch: Exception -> 0x022e, TryCatch #1 {Exception -> 0x022e, blocks: (B:91:0x0220, B:93:0x0225, B:95:0x022a), top: B:101:0x0220 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022a A[Catch: Exception -> 0x022e, TRY_LEAVE, TryCatch #1 {Exception -> 0x022e, blocks: (B:91:0x0220, B:93:0x0225, B:95:0x022a), top: B:101:0x0220 }] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v16, types: [java.io.BufferedReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static wa.a.b b(java.lang.String r16, java.lang.String r17, java.util.HashMap r18, java.lang.String r19, wa.a.c[] r20, wa.a.e r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wa.a.b(java.lang.String, java.lang.String, java.util.HashMap, java.lang.String, wa.a$c[], wa.a$e):wa.a$b");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01e1 A[Catch: Exception -> 0x01ef, TryCatch #1 {Exception -> 0x01ef, blocks: (B:78:0x01dc, B:80:0x01e1, B:82:0x01e6, B:84:0x01eb), top: B:88:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e6 A[Catch: Exception -> 0x01ef, TryCatch #1 {Exception -> 0x01ef, blocks: (B:78:0x01dc, B:80:0x01e1, B:82:0x01e6, B:84:0x01eb), top: B:88:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01eb A[Catch: Exception -> 0x01ef, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ef, blocks: (B:78:0x01dc, B:80:0x01e1, B:82:0x01e6, B:84:0x01eb), top: B:88:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static wa.a.b c(java.lang.String r17, java.lang.String r18, java.util.HashMap r19, java.io.InputStream r20, wa.a.e r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wa.a.c(java.lang.String, java.lang.String, java.util.HashMap, java.io.InputStream, wa.a$e):wa.a$b");
    }

    public static StringBuilder g(StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder(sb2.length());
        int i10 = 0;
        while (true) {
            int iIndexOf = sb2.indexOf(f.LINE_SEPARATOR_WINDOWS, i10);
            if (iIndexOf == -1) {
                break;
            }
            String strSubstring = sb2.substring(i10, iIndexOf);
            int i11 = iIndexOf + 2;
            int i12 = Integer.parseInt(strSubstring, 16);
            if (i12 == 0) {
                break;
            }
            sb3.append(sb2.subSequence(i11, i11 + i12));
            i10 = i12 + 2 + i11;
        }
        if (sb3.length() == 0 && sb2.length() > 0 && sb2.indexOf(f.LINE_SEPARATOR_WINDOWS) == -1) {
            sb3.append(sb2.toString());
        }
        return sb3;
    }
}
