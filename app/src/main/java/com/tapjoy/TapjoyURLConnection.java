package com.tapjoy;

import com.google.common.net.HttpHeaders;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.internal.k5;
import com.tapjoy.internal.w1;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyURLConnection {
    public static final int TYPE_GET = 0;
    public static final int TYPE_POST = 1;

    public String getContentLength(String str) {
        String headerField;
        try {
            String strReplaceAll = str.replaceAll(" ", "%20");
            TapjoyLog.d("TapjoyURLConnection", "requestURL: " + strReplaceAll);
            HttpURLConnection httpURLConnection = (HttpURLConnection) k5.b(new URL(strReplaceAll));
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(30000);
            headerField = httpURLConnection.getHeaderField("content-length");
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("Exception: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyURLConnection", sbA.toString());
            headerField = null;
        }
        TapjoyLog.d("TapjoyURLConnection", "content-length: " + headerField);
        return headerField;
    }

    public TapjoyHttpURLResponse getRedirectFromURL(String str) {
        return getResponseFromURL(str, "", 0, true, null, null, null);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, Map<String, String> map) {
        return getResponseFromURL(str, TapjoyUtil.convertURLParams(map, false), 0);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, Map<String, String> map, int i10) {
        return getResponseFromURL(str, TapjoyUtil.convertURLParams(map, false), i10);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str) {
        return getResponseFromURL(str, "", 0);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, String str2) {
        return getResponseFromURL(str, str2, 0);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, String str2, int i10) {
        return getResponseFromURL(str, str2, i10, false, null, null, null);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return getResponseFromURL(str, map != null ? TapjoyUtil.convertURLParams(map, false) : "", 1, false, map2, "application/x-www-form-urlencoded", TapjoyUtil.convertURLParams(map3, false));
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, Map<String, String> map, Map<String, String> map2, String str2) {
        return getResponseFromURL(str, map != null ? TapjoyUtil.convertURLParams(map, false) : "", 1, false, map2, "application/json;charset=utf-8", str2);
    }

    public TapjoyHttpURLResponse getResponseFromURL(String str, String str2, int i10, boolean z10, Map<String, String> map, String str3, String str4) {
        TapjoyHttpURLResponse tapjoyHttpURLResponse = new TapjoyHttpURLResponse();
        HttpURLConnection httpURLConnection = null;
        try {
            String str5 = str + str2;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("http ");
            sb2.append(i10 == 0 ? "get" : "post");
            sb2.append(": ");
            sb2.append(str5);
            TapjoyLog.i("TapjoyURLConnection", sb2.toString());
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) k5.b(new URL(str5));
            if (z10) {
                try {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                } catch (Exception e10) {
                    e = e10;
                    httpURLConnection = httpURLConnection2;
                    StringBuilder sbA = w1.a("Exception: ");
                    sbA.append(e.toString());
                    TapjoyLog.e("TapjoyURLConnection", sbA.toString());
                    tapjoyHttpURLResponse.statusCode = 0;
                    if (httpURLConnection != null) {
                        try {
                            if (tapjoyHttpURLResponse.response == null) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
                                StringBuilder sb3 = new StringBuilder();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    sb3.append(line + '\n');
                                }
                                tapjoyHttpURLResponse.response = sb3.toString();
                            }
                        } catch (Exception e11) {
                            StringBuilder sbA2 = w1.a("Exception trying to get error code/content: ");
                            sbA2.append(e11.toString());
                            TapjoyLog.e("TapjoyURLConnection", sbA2.toString());
                        }
                    }
                }
            }
            httpURLConnection2.setConnectTimeout(15000);
            httpURLConnection2.setReadTimeout(30000);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (i10 == 1) {
                httpURLConnection2.setRequestMethod("POST");
                if (str4 != null) {
                    TapjoyLog.i("TapjoyURLConnection", "Content-Type: " + str3);
                    TapjoyLog.i("TapjoyURLConnection", "Content:");
                    TapjoyLog.i("TapjoyURLConnection", str4);
                    httpURLConnection2.setRequestProperty("Content-Type", str3);
                    httpURLConnection2.setRequestProperty("Connection", TJAdUnitConstants.String.CLOSE);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setFixedLengthStreamingMode(str4.length());
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection2.getOutputStream());
                    outputStreamWriter.write(str4);
                    outputStreamWriter.close();
                }
            }
            httpURLConnection2.connect();
            tapjoyHttpURLResponse.statusCode = httpURLConnection2.getResponseCode();
            tapjoyHttpURLResponse.headerFields = httpURLConnection2.getHeaderFields();
            tapjoyHttpURLResponse.date = httpURLConnection2.getDate();
            tapjoyHttpURLResponse.expires = httpURLConnection2.getExpiration();
            BufferedReader bufferedReader2 = z10 ? null : new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
            if (!z10) {
                StringBuilder sb4 = new StringBuilder();
                while (true) {
                    String line2 = bufferedReader2.readLine();
                    if (line2 == null) {
                        break;
                    }
                    sb4.append(line2 + '\n');
                }
                tapjoyHttpURLResponse.response = sb4.toString();
            }
            if (tapjoyHttpURLResponse.statusCode == 302) {
                tapjoyHttpURLResponse.redirectURL = httpURLConnection2.getHeaderField(HttpHeaders.LOCATION);
            }
            String headerField = httpURLConnection2.getHeaderField("content-length");
            if (headerField != null) {
                try {
                    tapjoyHttpURLResponse.contentLength = Integer.valueOf(headerField).intValue();
                } catch (Exception e12) {
                    TapjoyLog.e("TapjoyURLConnection", "Exception: " + e12.toString());
                }
            }
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
        } catch (Exception e13) {
            e = e13;
        }
        TapjoyLog.i("TapjoyURLConnection", "--------------------");
        TapjoyLog.i("TapjoyURLConnection", "response status: " + tapjoyHttpURLResponse.statusCode);
        StringBuilder sb5 = new StringBuilder();
        sb5.append("response size: ");
        String str6 = tapjoyHttpURLResponse.response;
        sb5.append(str6 != null ? str6.length() : 0);
        TapjoyLog.i("TapjoyURLConnection", sb5.toString());
        String str7 = tapjoyHttpURLResponse.redirectURL;
        if (str7 != null && str7.length() > 0) {
            StringBuilder sbA3 = w1.a("redirectURL: ");
            sbA3.append(tapjoyHttpURLResponse.redirectURL);
            TapjoyLog.i("TapjoyURLConnection", sbA3.toString());
        }
        TapjoyLog.i("TapjoyURLConnection", "--------------------");
        return tapjoyHttpURLResponse;
    }
}
