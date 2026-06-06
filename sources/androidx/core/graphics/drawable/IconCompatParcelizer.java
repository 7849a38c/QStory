package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p149.AbstractC7571;
import p149.C7570;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC7571 abstractC7571) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.f6438;
        if (abstractC7571.mo12756(1)) {
            i = ((C7570) abstractC7571).f20502.readInt();
        }
        iconCompat.f6438 = i;
        byte[] bArr = iconCompat.f6436;
        if (abstractC7571.mo12756(2)) {
            Parcel parcel = ((C7570) abstractC7571).f20502;
            int i2 = parcel.readInt();
            if (i2 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f6436 = bArr;
        iconCompat.f6435 = abstractC7571.m12759(iconCompat.f6435, 3);
        int i3 = iconCompat.f6434;
        if (abstractC7571.mo12756(4)) {
            i3 = ((C7570) abstractC7571).f20502.readInt();
        }
        iconCompat.f6434 = i3;
        int i4 = iconCompat.f6433;
        if (abstractC7571.mo12756(5)) {
            i4 = ((C7570) abstractC7571).f20502.readInt();
        }
        iconCompat.f6433 = i4;
        iconCompat.f6440 = (ColorStateList) abstractC7571.m12759(iconCompat.f6440, 6);
        String string = iconCompat.f6441;
        if (abstractC7571.mo12756(7)) {
            string = ((C7570) abstractC7571).f20502.readString();
        }
        iconCompat.f6441 = string;
        String string2 = iconCompat.f6442;
        if (abstractC7571.mo12756(8)) {
            string2 = ((C7570) abstractC7571).f20502.readString();
        }
        iconCompat.f6442 = string2;
        iconCompat.f6439 = PorterDuff.Mode.valueOf(iconCompat.f6441);
        switch (iconCompat.f6438) {
            case -1:
                Parcelable parcelable = iconCompat.f6435;
                if (parcelable != null) {
                    iconCompat.f6437 = parcelable;
                    return iconCompat;
                }
                C5880.m11230("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f6435;
                if (parcelable2 != null) {
                    iconCompat.f6437 = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f6436;
                iconCompat.f6437 = bArr3;
                iconCompat.f6438 = 3;
                iconCompat.f6434 = 0;
                iconCompat.f6433 = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f6436, Charset.forName("UTF-16"));
                iconCompat.f6437 = str;
                if (iconCompat.f6438 == 2 && iconCompat.f6442 == null) {
                    iconCompat.f6442 = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f6437 = iconCompat.f6436;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC7571 abstractC7571) {
        abstractC7571.getClass();
        iconCompat.f6441 = iconCompat.f6439.name();
        switch (iconCompat.f6438) {
            case -1:
                iconCompat.f6435 = (Parcelable) iconCompat.f6437;
                break;
            case 1:
            case 5:
                iconCompat.f6435 = (Parcelable) iconCompat.f6437;
                break;
            case 2:
                iconCompat.f6436 = ((String) iconCompat.f6437).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f6436 = (byte[]) iconCompat.f6437;
                break;
            case 4:
            case 6:
                iconCompat.f6436 = iconCompat.f6437.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f6438;
        if (-1 != i) {
            abstractC7571.mo12758(1);
            ((C7570) abstractC7571).f20502.writeInt(i);
        }
        byte[] bArr = iconCompat.f6436;
        if (bArr != null) {
            abstractC7571.mo12758(2);
            Parcel parcel = ((C7570) abstractC7571).f20502;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f6435;
        if (parcelable != null) {
            abstractC7571.mo12758(3);
            ((C7570) abstractC7571).f20502.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.f6434;
        if (i2 != 0) {
            abstractC7571.mo12758(4);
            ((C7570) abstractC7571).f20502.writeInt(i2);
        }
        int i3 = iconCompat.f6433;
        if (i3 != 0) {
            abstractC7571.mo12758(5);
            ((C7570) abstractC7571).f20502.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.f6440;
        if (colorStateList != null) {
            abstractC7571.mo12758(6);
            ((C7570) abstractC7571).f20502.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f6441;
        if (str != null) {
            abstractC7571.mo12758(7);
            ((C7570) abstractC7571).f20502.writeString(str);
        }
        String str2 = iconCompat.f6442;
        if (str2 != null) {
            abstractC7571.mo12758(8);
            ((C7570) abstractC7571).f20502.writeString(str2);
        }
    }
}
