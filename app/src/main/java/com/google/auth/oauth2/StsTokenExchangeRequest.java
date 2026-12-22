package com.google.auth.oauth2;

import com.google.common.base.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class StsTokenExchangeRequest {
    private static final String GRANT_TYPE = "urn:ietf:params:oauth:grant-type:token-exchange";
    private final ActingParty actingParty;
    private final String audience;
    private final String internalOptions;
    private final String requestedTokenType;
    private final String resource;
    private final List<String> scopes;
    private final String subjectToken;
    private final String subjectTokenType;

    public static class Builder {
        private ActingParty actingParty;
        private String audience;
        private String internalOptions;
        private String requestedTokenType;
        private String resource;
        private List<String> scopes;
        private final String subjectToken;
        private final String subjectTokenType;

        public StsTokenExchangeRequest build() {
            return new StsTokenExchangeRequest(this.subjectToken, this.subjectTokenType, this.actingParty, this.scopes, this.resource, this.audience, this.requestedTokenType, this.internalOptions);
        }

        public Builder setActingParty(ActingParty actingParty) {
            this.actingParty = actingParty;
            return this;
        }

        public Builder setAudience(String str) {
            this.audience = str;
            return this;
        }

        public Builder setInternalOptions(String str) {
            this.internalOptions = str;
            return this;
        }

        public Builder setRequestTokenType(String str) {
            this.requestedTokenType = str;
            return this;
        }

        public Builder setResource(String str) {
            this.resource = str;
            return this;
        }

        public Builder setScopes(List<String> list) {
            this.scopes = list;
            return this;
        }

        private Builder(String str, String str2) {
            this.subjectToken = str;
            this.subjectTokenType = str2;
        }
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    public ActingParty getActingParty() {
        return this.actingParty;
    }

    public String getAudience() {
        return this.audience;
    }

    public String getGrantType() {
        return GRANT_TYPE;
    }

    public String getInternalOptions() {
        return this.internalOptions;
    }

    public String getRequestedTokenType() {
        return this.requestedTokenType;
    }

    public String getResource() {
        return this.resource;
    }

    public List<String> getScopes() {
        return this.scopes;
    }

    public String getSubjectToken() {
        return this.subjectToken;
    }

    public String getSubjectTokenType() {
        return this.subjectTokenType;
    }

    public boolean hasActingParty() {
        return this.actingParty != null;
    }

    public boolean hasAudience() {
        String str = this.audience;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public boolean hasRequestedTokenType() {
        String str = this.requestedTokenType;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public boolean hasResource() {
        String str = this.resource;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public boolean hasScopes() {
        List<String> list = this.scopes;
        return (list == null || list.isEmpty()) ? false : true;
    }

    private StsTokenExchangeRequest(String str, String str2, ActingParty actingParty, List<String> list, String str3, String str4, String str5, String str6) {
        this.subjectToken = (String) Preconditions.checkNotNull(str);
        this.subjectTokenType = (String) Preconditions.checkNotNull(str2);
        this.actingParty = actingParty;
        this.scopes = list;
        this.resource = str3;
        this.audience = str4;
        this.requestedTokenType = str5;
        this.internalOptions = str6;
    }
}
