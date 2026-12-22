package bf;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public interface l extends c {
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

    void setComment(String str);

    void setDomain(String str);

    void setExpiryDate(Date date);

    void setPath(String str);

    void setSecure(boolean z10);

    void setValue(String str);

    void setVersion(int i10);
}
