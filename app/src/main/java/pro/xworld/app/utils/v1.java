package pro.xworld.app.utils;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import java.util.ArrayList;
import java.util.Arrays;
import pro.xworld.app.net.bean.MediaType;
import pro.xworld.app.net.bean.PostMedia;
import pro.xworld.app.net.bean.RichGif;
import pro.xworld.app.net.bean.RichImage;
import pro.xworld.app.net.bean.RichVideo;
import pro.xworld.app.net.bean.rich.RichContent;
import pro.xworld.app.net.bean.rich.RichGifContent;
import pro.xworld.app.net.bean.rich.RichImageContent;
import pro.xworld.app.net.bean.rich.RichTextContent;
import pro.xworld.app.net.bean.rich.RichVideoContent;

/* JADX INFO: loaded from: classes8.dex */
public class v1 {
    public static final String LOCALFILE_URL = "https://localfile.ilikeba.net";

    public static String formatUrl(String str) {
        if (str == null) {
            return str;
        }
        if (str.startsWith(LOCALFILE_URL)) {
            return j2.getQueryParameter(Uri.parse(str), ShareConstants.MEDIA_URI, "");
        }
        if (!str.startsWith("/")) {
            return str;
        }
        return xd.m.SCHEME + str;
    }

    public static String realUrl(String str) {
        return (str == null || !str.startsWith(LOCALFILE_URL)) ? str : j2.getQueryParameter(Uri.parse(str), ShareConstants.MEDIA_URI, "");
    }

    public static PostMedia richContent2PostMedia(RichContent richContent) {
        if (richContent instanceof RichImageContent) {
            return richContent2PostMedia((RichImageContent) richContent);
        }
        if (richContent instanceof RichGifContent) {
            return richContent2PostMedia((RichGifContent) richContent);
        }
        if (richContent instanceof RichVideoContent) {
            return richContent2PostMedia((RichVideoContent) richContent);
        }
        return null;
    }

    public static PostMedia[] richContent2PostMedias(RichContent[] richContentArr) {
        PostMedia postMediaRichContent2PostMedia;
        ArrayList arrayList = new ArrayList();
        for (RichContent richContent : richContentArr) {
            if (richContent instanceof RichImageContent) {
                PostMedia postMediaRichContent2PostMedia2 = richContent2PostMedia((RichImageContent) richContent);
                if (postMediaRichContent2PostMedia2 != null) {
                    arrayList.add(postMediaRichContent2PostMedia2);
                }
            } else if (richContent instanceof RichGifContent) {
                PostMedia postMediaRichContent2PostMedia3 = richContent2PostMedia((RichGifContent) richContent);
                if (postMediaRichContent2PostMedia3 != null) {
                    arrayList.add(postMediaRichContent2PostMedia3);
                }
            } else if ((richContent instanceof RichVideoContent) && (postMediaRichContent2PostMedia = richContent2PostMedia((RichVideoContent) richContent)) != null) {
                arrayList.add(postMediaRichContent2PostMedia);
            }
        }
        return (PostMedia[]) arrayList.toArray(new PostMedia[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] richContentMedias(pro.xworld.app.net.bean.rich.RichContent[] r7) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r7.length
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L63
            r4 = r7[r3]
            boolean r5 = r4 instanceof pro.xworld.app.net.bean.rich.RichImageContent
            if (r5 == 0) goto L2f
            r5 = r4
            pro.xworld.app.net.bean.rich.RichImageContent r5 = (pro.xworld.app.net.bean.rich.RichImageContent) r5
            pro.xworld.app.net.bean.RichImage r5 = r5.getData()
            if (r5 != 0) goto L1a
            goto L60
        L1a:
            pro.xworld.app.net.bean.RichImage$ImageMeta r6 = r5.getOrigin()
            if (r6 == 0) goto L2f
            pro.xworld.app.net.bean.RichImage$ImageMeta r5 = r5.getOrigin()
            java.lang.String r5 = r5.getUrl()
            java.lang.String r5 = realUrl(r5)
            r0.add(r5)
        L2f:
            boolean r5 = r4 instanceof pro.xworld.app.net.bean.rich.RichGifContent
            if (r5 == 0) goto L48
            r5 = r4
            pro.xworld.app.net.bean.rich.RichGifContent r5 = (pro.xworld.app.net.bean.rich.RichGifContent) r5
            pro.xworld.app.net.bean.RichGif r5 = r5.getData()
            if (r5 != 0) goto L3d
            goto L60
        L3d:
            java.lang.String r5 = r5.getUrl()
            java.lang.String r5 = realUrl(r5)
            r0.add(r5)
        L48:
            boolean r5 = r4 instanceof pro.xworld.app.net.bean.rich.RichVideoContent
            if (r5 == 0) goto L60
            pro.xworld.app.net.bean.rich.RichVideoContent r4 = (pro.xworld.app.net.bean.rich.RichVideoContent) r4
            pro.xworld.app.net.bean.RichVideo r4 = r4.getData()
            if (r4 != 0) goto L55
            goto L60
        L55:
            java.lang.String r4 = r4.getUrl()
            java.lang.String r4 = realUrl(r4)
            r0.add(r4)
        L60:
            int r3 = r3 + 1
            goto L8
        L63:
            java.lang.String[] r7 = new java.lang.String[r2]
            java.lang.Object[] r7 = r0.toArray(r7)
            java.lang.String[] r7 = (java.lang.String[]) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.utils.v1.richContentMedias(pro.xworld.app.net.bean.rich.RichContent[]):java.lang.String[]");
    }

    public static String richContentTexts(RichContent[] richContentArr) {
        StringBuilder sb2 = new StringBuilder();
        for (RichContent richContent : richContentArr) {
            if (richContent instanceof RichTextContent) {
                if (sb2.length() > 0) {
                    sb2.append(he.f.LINE_SEPARATOR_UNIX);
                }
                RichTextContent.RichText[] data = ((RichTextContent) richContent).getData();
                if (data != null) {
                    for (RichTextContent.RichText richText : data) {
                        sb2.append(richText.getContent());
                    }
                }
            }
        }
        return sb2.toString();
    }

    public static PostMedia richContent2PostMedia(RichImageContent richImageContent) {
        RichImage data = richImageContent.getData();
        if (data == null) {
            return null;
        }
        RichImage.ImageMeta medium = data.getMedium();
        if (medium == null && data.getOrigin() != null) {
            medium = data.getOrigin();
        }
        if (medium == null) {
            return null;
        }
        PostMedia postMedia = new PostMedia();
        postMedia.setType(MediaType.IMAGE);
        postMedia.setCover(formatUrl(medium.getUrl()));
        postMedia.setUrl(formatUrl(medium.getUrl()));
        postMedia.setW(medium.getW());
        postMedia.setH(medium.getH());
        return postMedia;
    }

    public static PostMedia richContent2PostMedia(RichGifContent richGifContent) {
        RichGif data = richGifContent.getData();
        if (data == null) {
            return null;
        }
        PostMedia postMedia = new PostMedia();
        postMedia.setType(MediaType.GIF);
        RichImage cover = data.getCover();
        if (cover != null) {
            if (cover.getMedium() != null) {
                postMedia.setCover(formatUrl(cover.getMedium().getUrl()));
            } else if (cover.getOrigin() != null) {
                postMedia.setCover(formatUrl(cover.getOrigin().getUrl()));
            }
        } else {
            postMedia.setCover(formatUrl(data.getUrl()));
        }
        postMedia.setUrl(formatUrl(data.getUrl()));
        postMedia.setW(data.getW());
        postMedia.setH(data.getH());
        return postMedia;
    }

    public static PostMedia richContent2PostMedia(RichVideoContent richVideoContent) {
        RichVideo data = richVideoContent.getData();
        if (data == null) {
            return null;
        }
        RichImage cover = data.getCover();
        PostMedia postMedia = new PostMedia();
        postMedia.setType(MediaType.VIDEO);
        if (cover != null) {
            if (cover.getMedium() != null) {
                postMedia.setCover(formatUrl(cover.getMedium().getUrl()));
            } else if (cover.getOrigin() != null) {
                postMedia.setCover(formatUrl(cover.getOrigin().getUrl()));
            }
        } else {
            postMedia.setCover(formatUrl(data.getUrl()));
        }
        postMedia.setUrl(formatUrl(data.getUrl()));
        if (data.getStandbyUrl() != null) {
            postMedia.setStandbyUrl(Arrays.asList(data.getStandbyUrl()));
        }
        postMedia.setW(data.getW());
        postMedia.setH(data.getH());
        postMedia.setHeaders(data.getHeaders());
        return postMedia;
    }
}
