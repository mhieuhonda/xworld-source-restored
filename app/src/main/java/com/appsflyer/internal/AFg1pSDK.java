package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFg1pSDK extends AFa1oSDK {
    private final boolean AFLogger$LogLevel;
    private final boolean AFVersionDeclaration;
    private boolean afErrorLogForExcManagerOnly;

    public AFg1pSDK() {
        this(null, null, null, null, null);
    }

    public final boolean AFLogger$LogLevel() {
        return this.AFLogger$LogLevel;
    }

    public final boolean AFVersionDeclaration() {
        return this.AFVersionDeclaration;
    }

    public final boolean afWarnLog() {
        return this.afErrorLogForExcManagerOnly;
    }

    public AFg1pSDK(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        super(str, str2, Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false));
        this.AFVersionDeclaration = bool != null ? bool.booleanValue() : true;
        this.AFLogger$LogLevel = bool2 != null ? bool2.booleanValue() : true;
    }
}
