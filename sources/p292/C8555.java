package p292;

import androidx.activity.AbstractC0053;
import com.esotericsoftware.kryo.util.DefaultClassResolver;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8555 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final byte[] f23862;

    public C8555(byte[] bArr) {
        this.f23862 = bArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        byte[] bArr = this.f23862;
        sb.append(Integer.toHexString(bArr[0] & DefaultClassResolver.NAME));
        sb.append("...(");
        return AbstractC0053.m147(sb, ")", bArr.length);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int compareTo(C8555 c8555) {
        int length;
        int length2;
        byte[] bArr = this.f23862;
        int length3 = bArr.length;
        byte[] bArr2 = c8555.f23862;
        byte[] bArr3 = c8555.f23862;
        int iMin = Math.min(length3, bArr2.length);
        int i = 0;
        while (true) {
            if (i >= iMin) {
                length = bArr.length;
                length2 = bArr3.length;
                break;
            }
            byte b = bArr[i];
            byte b2 = bArr3[i];
            if (b != b2) {
                length = b & DefaultClassResolver.NAME;
                length2 = b2 & DefaultClassResolver.NAME;
                break;
            }
            i++;
        }
        return length - length2;
    }
}
