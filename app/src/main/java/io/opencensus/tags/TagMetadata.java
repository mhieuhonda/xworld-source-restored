package io.opencensus.tags;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TagMetadata {

    public enum TagTtl {
        NO_PROPAGATION(0),
        UNLIMITED_PROPAGATION(-1);

        private final int hops;

        TagTtl(int i10) {
            this.hops = i10;
        }
    }

    public static TagMetadata create(TagTtl tagTtl) {
        return new AutoValue_TagMetadata(tagTtl);
    }

    public abstract TagTtl getTagTtl();
}
