package com.alphawallet.app.web3;

import android.content.Context;
import android.text.TextUtils;
import com.alphawallet.app.repository.EthereumNetworkBase;
import com.alphawallet.app.util.Utils;
import com.alphawallet.app.web3.entity.Address;
import java.math.BigInteger;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import pro.xworld.app.R$raw;

/* JADX INFO: loaded from: classes3.dex */
public class JsInjectorClient {
    private static final String DEFAULT_CHARSET = "utf-8";
    private static final String DEFAULT_MIME_TYPE = "text/html";
    private static final String JS_TAG_TEMPLATE = "<script type=\"text/javascript\">%1$s%2$s</script>";
    private final Context context;
    private Address walletAddress;
    private long chainId = 1;
    private String rpcUrl = EthereumNetworkBase.getDefaultNodeURL(1);
    private final OkHttpClient httpClient = createHttpClient();

    public JsInjectorClient(Context context) {
        this.context = context;
    }

    private Request buildRequest(String str, Map<String, String> map) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return null;
        }
        Request.Builder builderUrl = new Request.Builder().get().url(httpUrl);
        for (String str2 : map.keySet()) {
            builderUrl.addHeader(str2, map.get(str2));
        }
        return builderUrl.build();
    }

    private OkHttpClient createHttpClient() {
        return new OkHttpClient.Builder().cookieJar(new WebViewCookieJar()).build();
    }

    private String getCharset(String str) {
        Matcher matcher = Pattern.compile("charset=([a-zA-Z0-9-]+)").matcher(str);
        return (!matcher.find() || matcher.groupCount() < 2) ? DEFAULT_CHARSET : matcher.group(1);
    }

    private String getContentTypeHeader(Response response) {
        Headers headers = response.headers();
        String str = TextUtils.isEmpty(headers.get("Content-Type")) ? TextUtils.isEmpty(headers.get("content-Type")) ? "text/data; charset=utf-8" : headers.get("content-Type") : headers.get("Content-Type");
        return str != null ? str.trim() : str;
    }

    private int getEndInjectionPosition(String str) {
        String lowerCase = str.toLowerCase();
        return lowerCase.indexOf("</script", lowerCase.indexOf("web3", lowerCase.indexOf("<script")));
    }

    private int getInjectionPosition(String str) {
        String lowerCase = str.toLowerCase();
        int iIndexOf = lowerCase.indexOf("<!--[if");
        int iIndexOf2 = lowerCase.indexOf("<script");
        if (iIndexOf >= 0) {
            iIndexOf2 = Math.min(iIndexOf2, iIndexOf);
        }
        if (iIndexOf2 < 0) {
            iIndexOf2 = lowerCase.indexOf("</head");
        }
        if (iIndexOf2 < 0) {
            return 0;
        }
        return iIndexOf2;
    }

    private String getMimeType(String str) {
        Matcher matcher = Pattern.compile("^.*(?=;)").matcher(str);
        return matcher.find() ? matcher.group() : DEFAULT_MIME_TYPE;
    }

    private String loadInitJs(Context context) {
        String strLoadFile = Utils.loadFile(context, R$raw.init);
        Address address = this.walletAddress;
        return String.format(strLoadFile, address == null ? Address.EMPTY.toString() : org.web3j.crypto.d.toChecksumAddress(address.toString()), this.rpcUrl, Long.valueOf(this.chainId));
    }

    public long getChainId() {
        return this.chainId;
    }

    public String getRpcUrl() {
        return this.rpcUrl;
    }

    public Address getWalletAddress() {
        return this.walletAddress;
    }

    public String initJs(Context context) {
        return loadInitJs(context);
    }

    public String injectJS(String str, String str2) {
        int injectionPosition;
        if (TextUtils.isEmpty(str) || (injectionPosition = getInjectionPosition(str)) < 0) {
            return str;
        }
        return str.substring(0, injectionPosition) + str2 + str.substring(injectionPosition);
    }

    public String injectJSAtEnd(String str, String str2) {
        int endInjectionPosition = getEndInjectionPosition(str);
        if (endInjectionPosition < 0) {
            return str;
        }
        return str.substring(0, endInjectionPosition) + str2 + str.substring(endInjectionPosition);
    }

    public String injectStyleAndWrap(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        return "<head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1, maximum-scale=1, shrink-to-fit=no\" />" + ("<style type=\"text/css\">\n" + str2 + ".token-card {\npadding: 0pt;\nmargin: 0pt;\n}</style></head><body>\n") + str + "</div></body>";
    }

    public String injectWeb3TokenInit(Context context, String str, String str2, BigInteger bigInteger) {
        return injectJS(str, "<script>\n" + String.format(Utils.loadFile(context, R$raw.init_token), str2, this.walletAddress, EthereumNetworkBase.getDefaultNodeURL(this.chainId), Long.valueOf(this.chainId), "token-card-" + bigInteger.toString(10)) + "</script>\n" + ("<div id=\"token-card-" + bigInteger.toString(10) + "\" class=\"token-card\">"));
    }

    public String providerJs(Context context) {
        return Utils.loadFile(context, R$raw.alphawallet_min);
    }

    public void setChainId(long j10) {
        this.chainId = j10;
    }

    public void setRpcUrl(String str) {
        this.rpcUrl = str;
    }

    public void setWalletAddress(Address address) {
        this.walletAddress = address;
    }
}
