package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p149.AbstractC7571;
import p149.C7570;
import p149.InterfaceC7569;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC7571 abstractC7571) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC7569 interfaceC7569M12763 = remoteActionCompat.f6427;
        boolean z = true;
        if (abstractC7571.mo12756(1)) {
            interfaceC7569M12763 = abstractC7571.m12763();
        }
        remoteActionCompat.f6427 = (IconCompat) interfaceC7569M12763;
        CharSequence charSequence = remoteActionCompat.f6426;
        if (abstractC7571.mo12756(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C7570) abstractC7571).f20502);
        }
        remoteActionCompat.f6426 = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f6425;
        if (abstractC7571.mo12756(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C7570) abstractC7571).f20502);
        }
        remoteActionCompat.f6425 = charSequence2;
        remoteActionCompat.f6424 = (PendingIntent) abstractC7571.m12759(remoteActionCompat.f6424, 4);
        boolean z2 = remoteActionCompat.f6423;
        if (abstractC7571.mo12756(5)) {
            z2 = ((C7570) abstractC7571).f20502.readInt() != 0;
        }
        remoteActionCompat.f6423 = z2;
        boolean z3 = remoteActionCompat.f6422;
        if (!abstractC7571.mo12756(6)) {
            z = z3;
        } else if (((C7570) abstractC7571).f20502.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f6422 = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC7571 abstractC7571) {
        abstractC7571.getClass();
        IconCompat iconCompat = remoteActionCompat.f6427;
        abstractC7571.mo12758(1);
        abstractC7571.m12764(iconCompat);
        CharSequence charSequence = remoteActionCompat.f6426;
        abstractC7571.mo12758(2);
        Parcel parcel = ((C7570) abstractC7571).f20502;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f6425;
        abstractC7571.mo12758(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f6424;
        abstractC7571.mo12758(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.f6423;
        abstractC7571.mo12758(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f6422;
        abstractC7571.mo12758(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
