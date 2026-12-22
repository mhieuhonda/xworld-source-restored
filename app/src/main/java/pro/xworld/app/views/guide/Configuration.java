package pro.xworld.app.views.guide;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$color;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0016\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0016\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011¨\u0006\""}, d2 = {"Lpro/xworld/app/views/guide/Configuration;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/view/View;", "targetView", "Landroid/view/View;", "padding", "I", "paddingLeft", "paddingTop", "paddingRight", "paddingBottom", "graphStyle", "corner", "fullingColorId", "alpha", "", "outsideTouchable", "Z", "autoDismiss", "overlayTarget", "singularType", "CREATOR", "a", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Configuration implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public int corner;
    public int graphStyle;
    public boolean outsideTouchable;
    public boolean overlayTarget;
    public int padding;
    public int paddingBottom;
    public int paddingLeft;
    public int paddingRight;
    public int paddingTop;
    public int singularType;
    public View targetView;
    public int fullingColorId = R$color.black;
    public int alpha = 100;
    public boolean autoDismiss = true;

    /* JADX INFO: renamed from: pro.xworld.app.views.guide.Configuration$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public Configuration createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            Configuration configuration = new Configuration();
            configuration.padding = source.readInt();
            configuration.paddingLeft = source.readInt();
            configuration.paddingTop = source.readInt();
            configuration.paddingRight = source.readInt();
            configuration.paddingBottom = source.readInt();
            configuration.graphStyle = source.readInt();
            configuration.corner = source.readInt();
            configuration.fullingColorId = source.readInt();
            configuration.alpha = source.readInt();
            configuration.outsideTouchable = source.readByte() == 1;
            configuration.autoDismiss = source.readByte() == 1;
            configuration.overlayTarget = source.readByte() == 1;
            configuration.singularType = source.readInt();
            return configuration;
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public Configuration[] newArray(int i10) {
            return new Configuration[i10];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.padding);
        dest.writeInt(this.paddingLeft);
        dest.writeInt(this.paddingTop);
        dest.writeInt(this.paddingRight);
        dest.writeInt(this.paddingBottom);
        dest.writeInt(this.graphStyle);
        dest.writeInt(this.corner);
        dest.writeInt(this.fullingColorId);
        dest.writeInt(this.alpha);
        dest.writeByte(this.outsideTouchable ? (byte) 1 : (byte) 0);
        dest.writeByte(this.autoDismiss ? (byte) 1 : (byte) 0);
        dest.writeByte(this.overlayTarget ? (byte) 1 : (byte) 0);
        dest.writeInt(this.singularType);
    }
}
