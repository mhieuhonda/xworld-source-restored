package com.vk.id;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/vk/id/OAuth;", "", "serverName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getServerName$vkid_release", "()Ljava/lang/String;", "VK", "MAIL", "OK", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OAuth {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ OAuth[] $VALUES;

    @NotNull
    private final String serverName;
    public static final OAuth VK = new OAuth("VK", 0, "vk_id");
    public static final OAuth MAIL = new OAuth("MAIL", 1, "mail_ru");
    public static final OAuth OK = new OAuth("OK", 2, "ok_ru");

    private static final /* synthetic */ OAuth[] $values() {
        return new OAuth[]{VK, MAIL, OK};
    }

    static {
        OAuth[] oAuthArr$values = $values();
        $VALUES = oAuthArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(oAuthArr$values);
    }

    private OAuth(String str, int i10, String str2) {
        this.serverName = str2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static OAuth valueOf(String str) {
        return (OAuth) Enum.valueOf(OAuth.class, str);
    }

    public static OAuth[] values() {
        return (OAuth[]) $VALUES.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: getServerName$vkid_release, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }
}
