package com.google.auth.oauth2;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
final class ActingParty {
    private final String actorToken;
    private final String actorTokenType;

    public ActingParty(String str, String str2) {
        this.actorToken = (String) Preconditions.checkNotNull(str);
        this.actorTokenType = (String) Preconditions.checkNotNull(str2);
    }

    public String getActorToken() {
        return this.actorToken;
    }

    public String getActorTokenType() {
        return this.actorTokenType;
    }
}
