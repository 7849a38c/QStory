package p347;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import java.util.Arrays;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏哲子世楪兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C8850 {
    public static final C8851 Companion = new C8851();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f24958;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final byte[] f24959;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f24960;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f24961;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f24962;

    public /* synthetic */ C8850(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        if ((i & 1) == 0) {
            this.f24962 = 0;
        } else {
            this.f24962 = i2;
        }
        if ((i & 2) == 0) {
            this.f24961 = 0;
        } else {
            this.f24961 = i3;
        }
        if ((i & 4) == 0) {
            this.f24960 = 0;
        } else {
            this.f24960 = i4;
        }
        if ((i & 8) == 0) {
            this.f24959 = new byte[0];
        } else {
            this.f24959 = bArr;
        }
        if ((i & 16) == 0) {
            this.f24958 = 0;
        } else {
            this.f24958 = i5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C8850.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC3056.m6668(-3540781386537651891L);
        obj.getClass();
        C8850 c8850 = (C8850) obj;
        return this.f24962 == c8850.f24962 && this.f24961 == c8850.f24961 && Arrays.equals(this.f24959, c8850.f24959);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f24959) + (((this.f24962 * 31) + this.f24961) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540779380787924659L));
        AbstractC6133.m11533(sb, this.f24962, -3540779294888578739L);
        AbstractC6133.m11533(sb, this.f24961, -3540779780219883187L);
        AbstractC6133.m11533(sb, this.f24960, -3540779720090341043L);
        sb.append(Arrays.toString(this.f24959));
        sb.append(AbstractC3056.m6668(-3540779677140668083L));
        return AbstractC0053.m154(sb, this.f24958, ')');
    }

    public C8850(byte[] bArr) {
        AbstractC3056.m6668(-3540780944156020403L);
        this.f24962 = 36994;
        this.f24961 = 1;
        this.f24960 = 0;
        this.f24959 = bArr;
        this.f24958 = 1;
    }
}
