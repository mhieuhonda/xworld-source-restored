package bf;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public interface k extends l {
    @Override // bf.l, bf.c
    /* synthetic */ String getComment();

    @Override // bf.l, bf.c
    /* synthetic */ String getCommentURL();

    @Override // bf.l, bf.c
    /* synthetic */ String getDomain();

    @Override // bf.l, bf.c
    /* synthetic */ Date getExpiryDate();

    @Override // bf.l, bf.c
    /* synthetic */ String getName();

    @Override // bf.l, bf.c
    /* synthetic */ String getPath();

    @Override // bf.l, bf.c
    /* synthetic */ int[] getPorts();

    @Override // bf.l, bf.c
    /* synthetic */ String getValue();

    @Override // bf.l, bf.c
    /* synthetic */ int getVersion();

    @Override // bf.l, bf.c
    /* synthetic */ boolean isExpired(Date date);

    @Override // bf.l, bf.c
    /* synthetic */ boolean isPersistent();

    @Override // bf.l, bf.c
    /* synthetic */ boolean isSecure();

    @Override // bf.l
    /* synthetic */ void setComment(String str);

    void setCommentURL(String str);

    void setDiscard(boolean z10);

    @Override // bf.l
    /* synthetic */ void setDomain(String str);

    @Override // bf.l
    /* synthetic */ void setExpiryDate(Date date);

    @Override // bf.l
    /* synthetic */ void setPath(String str);

    void setPorts(int[] iArr);

    @Override // bf.l
    /* synthetic */ void setSecure(boolean z10);

    @Override // bf.l
    /* synthetic */ void setValue(String str);

    @Override // bf.l
    /* synthetic */ void setVersion(int i10);
}
