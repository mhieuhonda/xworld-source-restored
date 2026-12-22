package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes3.dex */
public interface ResourceTranscoder<Z, R> {
    Resource<R> transcode(@NonNull Resource<Z> resource, @NonNull Options options);
}
