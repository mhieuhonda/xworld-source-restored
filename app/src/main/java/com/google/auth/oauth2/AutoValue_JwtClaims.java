package com.google.auth.oauth2;

import com.google.auth.oauth2.JwtClaims;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_JwtClaims extends JwtClaims {
    private static final long serialVersionUID = 4974444151019426702L;
    private final Map<String, String> additionalClaims;
    private final String audience;
    private final String issuer;
    private final String subject;

    public static final class Builder extends JwtClaims.Builder {
        private Map<String, String> additionalClaims;
        private String audience;
        private String issuer;
        private String subject;

        @Override // com.google.auth.oauth2.JwtClaims.Builder
        public JwtClaims build() {
            Map<String, String> map = this.additionalClaims;
            if (map != null) {
                return new AutoValue_JwtClaims(this.audience, this.issuer, this.subject, map);
            }
            throw new IllegalStateException("Missing required properties: additionalClaims");
        }

        @Override // com.google.auth.oauth2.JwtClaims.Builder
        public JwtClaims.Builder setAdditionalClaims(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null additionalClaims");
            }
            this.additionalClaims = map;
            return this;
        }

        @Override // com.google.auth.oauth2.JwtClaims.Builder
        public JwtClaims.Builder setAudience(String str) {
            this.audience = str;
            return this;
        }

        @Override // com.google.auth.oauth2.JwtClaims.Builder
        public JwtClaims.Builder setIssuer(String str) {
            this.issuer = str;
            return this;
        }

        @Override // com.google.auth.oauth2.JwtClaims.Builder
        public JwtClaims.Builder setSubject(String str) {
            this.subject = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JwtClaims) {
            JwtClaims jwtClaims = (JwtClaims) obj;
            String str = this.audience;
            if (str != null ? str.equals(jwtClaims.getAudience()) : jwtClaims.getAudience() == null) {
                String str2 = this.issuer;
                if (str2 != null ? str2.equals(jwtClaims.getIssuer()) : jwtClaims.getIssuer() == null) {
                    String str3 = this.subject;
                    if (str3 != null ? str3.equals(jwtClaims.getSubject()) : jwtClaims.getSubject() == null) {
                        if (this.additionalClaims.equals(jwtClaims.getAdditionalClaims())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.auth.oauth2.JwtClaims
    public Map<String, String> getAdditionalClaims() {
        return this.additionalClaims;
    }

    @Override // com.google.auth.oauth2.JwtClaims
    public String getAudience() {
        return this.audience;
    }

    @Override // com.google.auth.oauth2.JwtClaims
    public String getIssuer() {
        return this.issuer;
    }

    @Override // com.google.auth.oauth2.JwtClaims
    public String getSubject() {
        return this.subject;
    }

    public int hashCode() {
        String str = this.audience;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.issuer;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.subject;
        return ((iHashCode2 ^ (str3 != null ? str3.hashCode() : 0)) * 1000003) ^ this.additionalClaims.hashCode();
    }

    public String toString() {
        return "JwtClaims{audience=" + this.audience + ", issuer=" + this.issuer + ", subject=" + this.subject + ", additionalClaims=" + this.additionalClaims + "}";
    }

    private AutoValue_JwtClaims(String str, String str2, String str3, Map<String, String> map) {
        this.audience = str;
        this.issuer = str2;
        this.subject = str3;
        this.additionalClaims = map;
    }
}
