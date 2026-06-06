package p149;

import android.os.Parcel;
import android.util.SparseIntArray;
import androidx.activity.AbstractC0053;
import androidx.collection.C0257;

/* JADX INFO: renamed from: 飘花落叶言子兰苏楪世哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7570 extends AbstractC7571 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f20501;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Parcel f20502;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final SparseIntArray f20503;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final String f20504;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int f20505;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f20506;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f20507;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f20508;

    public C7570(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0257(0), new C0257(0), new C0257(0));
    }

    @Override // p149.AbstractC7571
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean mo12756(int i) {
        while (true) {
            int i2 = this.f20508;
            int i3 = this.f20506;
            if (i2 >= this.f20505) {
                return i3 == i;
            }
            if (i3 == i) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i4 = this.f20508;
            Parcel parcel = this.f20502;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f20506 = parcel.readInt();
            this.f20508 += i5;
        }
    }

    @Override // p149.AbstractC7571
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7570 mo12757() {
        Parcel parcel = this.f20502;
        int iDataPosition = parcel.dataPosition();
        int i = this.f20508;
        if (i == this.f20501) {
            i = this.f20505;
        }
        return new C7570(parcel, iDataPosition, i, AbstractC0053.m146(new StringBuilder(), this.f20504, "  "), this.f20511, this.f20510, this.f20509);
    }

    @Override // p149.AbstractC7571
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void mo12758(int i) {
        int i2 = this.f20507;
        SparseIntArray sparseIntArray = this.f20503;
        Parcel parcel = this.f20502;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.f20507 = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public C7570(Parcel parcel, int i, int i2, String str, C0257 c0257, C0257 c02572, C0257 c02573) {
        super(c0257, c02572, c02573);
        this.f20503 = new SparseIntArray();
        this.f20507 = -1;
        this.f20506 = -1;
        this.f20502 = parcel;
        this.f20501 = i;
        this.f20505 = i2;
        this.f20508 = i;
        this.f20504 = str;
    }
}
