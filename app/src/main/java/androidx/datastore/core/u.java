package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface u {
    Object getDefaultValue();

    Object readFrom(@NotNull InputStream inputStream, @NotNull kotlin.coroutines.e<Object> eVar);

    Object writeTo(Object obj, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
