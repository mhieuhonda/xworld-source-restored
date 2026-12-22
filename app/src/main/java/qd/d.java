package qd;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.decode.NotFoundGifLibraryException;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    File getFile(File file, String str) throws IOException;

    @NonNull
    ImageFrom getImageFrom();

    @NonNull
    InputStream getInputStream() throws IOException;

    long getLength() throws IOException;

    @NonNull
    net.mikaelzero.mojito.view.sketch.core.drawable.d makeGifDrawable(@NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) throws NotFoundGifLibraryException, IOException;
}
