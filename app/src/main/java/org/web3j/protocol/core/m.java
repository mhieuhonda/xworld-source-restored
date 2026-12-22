package org.web3j.protocol.core;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f37334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f37336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f37337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f37338e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f37340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f37341c;

        public a() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (getCode() != aVar.getCode()) {
                return false;
            }
            if (getMessage() == null ? aVar.getMessage() == null : getMessage().equals(aVar.getMessage())) {
                return getData() != null ? getData().equals(aVar.getData()) : aVar.getData() == null;
            }
            return false;
        }

        public int getCode() {
            return this.f37339a;
        }

        public String getData() {
            return this.f37341c;
        }

        public String getMessage() {
            return this.f37340b;
        }

        public int hashCode() {
            return (((getCode() * 31) + (getMessage() != null ? getMessage().hashCode() : 0)) * 31) + (getData() != null ? getData().hashCode() : 0);
        }

        public void setCode(int i10) {
            this.f37339a = i10;
        }

        public void setData(String str) {
            this.f37341c = str;
        }

        public void setMessage(String str) {
            this.f37340b = str;
        }

        public a(int i10, String str) {
            this.f37339a = i10;
            this.f37340b = str;
        }
    }

    public a getError() {
        return this.f37337d;
    }

    public long getId() {
        return this.f37334a;
    }

    public String getJsonrpc() {
        return this.f37335b;
    }

    public String getRawResponse() {
        return this.f37338e;
    }

    public Object getResult() {
        return this.f37336c;
    }

    public boolean hasError() {
        return this.f37337d != null;
    }

    public void setError(a aVar) {
        this.f37337d = aVar;
    }

    public void setId(long j10) {
        this.f37334a = j10;
    }

    public void setJsonrpc(String str) {
        this.f37335b = str;
    }

    public void setRawResponse(String str) {
        this.f37338e = str;
    }

    public void setResult(Object obj) {
        this.f37336c = obj;
    }
}
