package bf;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends c {
    public static final String COMMENTURL_ATTR = "commenturl";
    public static final String COMMENT_ATTR = "comment";
    public static final String DISCARD_ATTR = "discard";
    public static final String DOMAIN_ATTR = "domain";
    public static final String EXPIRES_ATTR = "expires";
    public static final String MAX_AGE_ATTR = "max-age";
    public static final String PATH_ATTR = "path";
    public static final String PORT_ATTR = "port";
    public static final String SECURE_ATTR = "secure";
    public static final String VERSION_ATTR = "version";

    boolean containsAttribute(String str);

    String getAttribute(String str);

    @Override // bf.c
    /* synthetic */ String getComment();

    @Override // bf.c
    /* synthetic */ String getCommentURL();

    @Override // bf.c
    /* synthetic */ String getDomain();

    @Override // bf.c
    /* synthetic */ Date getExpiryDate();

    @Override // bf.c
    /* synthetic */ String getName();

    @Override // bf.c
    /* synthetic */ String getPath();

    @Override // bf.c
    /* synthetic */ int[] getPorts();

    @Override // bf.c
    /* synthetic */ String getValue();

    @Override // bf.c
    /* synthetic */ int getVersion();

    @Override // bf.c
    /* synthetic */ boolean isExpired(Date date);

    @Override // bf.c
    /* synthetic */ boolean isPersistent();

    @Override // bf.c
    /* synthetic */ boolean isSecure();
}
