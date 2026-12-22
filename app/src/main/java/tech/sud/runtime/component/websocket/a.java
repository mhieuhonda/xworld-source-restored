package tech.sud.runtime.component.websocket;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f46405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f46407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f46408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f46409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f46410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f46411g;

    public a(String str) {
        String strSubstring = null;
        this.f46406b = null;
        this.f46407c = null;
        this.f46408d = null;
        this.f46409e = null;
        this.f46410f = null;
        this.f46411g = -1;
        try {
            this.f46405a = str;
            int iIndexOf = str.indexOf(58);
            this.f46406b = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            this.f46408d = strSubstring2;
            if (strSubstring2.startsWith("//")) {
                this.f46408d = this.f46408d.substring(2);
            }
            int iIndexOf2 = this.f46408d.indexOf(35);
            if (iIndexOf2 != -1) {
                this.f46408d = this.f46408d.substring(0, iIndexOf2);
            }
            int iIndexOf3 = this.f46408d.indexOf(63);
            if (iIndexOf3 != -1) {
                this.f46410f = this.f46408d.substring(iIndexOf3 + 1);
                this.f46408d = this.f46408d.substring(0, iIndexOf3);
            }
            int iIndexOf4 = this.f46408d.indexOf(47);
            if (iIndexOf4 != -1) {
                this.f46409e = this.f46408d.substring(iIndexOf4);
                this.f46408d = this.f46408d.substring(0, iIndexOf4);
            }
            int iIndexOf5 = this.f46408d.indexOf(64);
            if (iIndexOf5 != -1) {
                this.f46407c = this.f46408d.substring(0, iIndexOf5);
                this.f46408d = this.f46408d.substring(iIndexOf5 + 1);
            }
            if (this.f46408d.indexOf(91) == 0) {
                int iIndexOf6 = this.f46408d.indexOf(93);
                if (iIndexOf6 != -1) {
                    int i10 = iIndexOf6 + 1;
                    if (this.f46408d.indexOf(58, i10) == i10) {
                        strSubstring = this.f46408d.substring(iIndexOf6 + 2);
                        this.f46408d = this.f46408d.substring(0, i10);
                    }
                }
            } else {
                int iIndexOf7 = this.f46408d.indexOf(58);
                if (iIndexOf7 != -1 && iIndexOf7 == this.f46408d.lastIndexOf(58)) {
                    strSubstring = this.f46408d.substring(iIndexOf7 + 1);
                    this.f46408d = this.f46408d.substring(0, iIndexOf7);
                }
            }
            if (strSubstring != null) {
                this.f46411g = Integer.parseInt(strSubstring);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public String a() {
        return this.f46406b;
    }

    public String b() {
        return this.f46408d;
    }

    public String c() {
        return this.f46409e;
    }

    public String d() {
        return this.f46410f;
    }

    public int e() {
        return this.f46411g;
    }
}
