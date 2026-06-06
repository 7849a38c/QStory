package android.support.v4.os;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.C3162;
import p174.BinderC7731;
import p174.InterfaceC7732;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C3162(5);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public InterfaceC7732 f0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.f0 == null) {
                    BinderC7731 binderC7731 = new BinderC7731();
                    binderC7731.attachInterface(binderC7731, InterfaceC7732.f20999);
                    this.f0 = binderC7731;
                }
                parcel.writeStrongBinder(this.f0.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
