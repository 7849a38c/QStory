package p176;

import android.os.Parcel;
import androidx.compose.ui.graphics.C1599;
import p205.C7894;
import p205.C7896;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7737 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Parcel f21003;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public void m13057(long j) {
        long jM13303 = C7894.m13303(j);
        byte b = 0;
        if (!C7896.m13305(jM13303, 0L)) {
            if (C7896.m13305(jM13303, 4294967296L)) {
                b = 1;
            } else if (C7896.m13305(jM13303, 8589934592L)) {
                b = 2;
            }
        }
        m13059(b);
        if (C7896.m13305(C7894.m13303(j), 0L)) {
            return;
        }
        m13058(C7894.m13302(j));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public void m13058(float f) {
        this.f21003.writeFloat(f);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public void m13059(byte b) {
        this.f21003.writeByte(b);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public long m13060() {
        Parcel parcel = this.f21003;
        byte b = parcel.readByte();
        long j = b == 1 ? 4294967296L : b == 2 ? 8589934592L : 0L;
        return C7896.m13305(j, 0L) ? C7894.f21867 : AbstractC9121.m14665(parcel.readFloat(), j);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public long m13061() {
        int i = C1599.f4698;
        long j = this.f21003.readLong();
        long j2 = 63 & j;
        return j2 < 16 ? j : (j & (-64)) | (j2 + 1);
    }
}
