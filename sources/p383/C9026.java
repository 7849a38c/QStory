package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9026 {
    public static final C9040 Companion = new C9040();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final byte[] f25322;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C9034 f25323;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final byte[] f25324;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f25325;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f25326;

    public /* synthetic */ C9026(int i, int i2, int i3, byte[] bArr, C9034 c9034, byte[] bArr2) {
        if ((i & 1) == 0) {
            this.f25326 = 0;
        } else {
            this.f25326 = i2;
        }
        if ((i & 2) == 0) {
            this.f25325 = 0;
        } else {
            this.f25325 = i3;
        }
        if ((i & 4) == 0) {
            this.f25324 = null;
        } else {
            this.f25324 = bArr;
        }
        if ((i & 8) == 0) {
            this.f25323 = null;
        } else {
            this.f25323 = c9034;
        }
        if ((i & 16) == 0) {
            this.f25322 = null;
        } else {
            this.f25322 = bArr2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9026)) {
            return false;
        }
        C9026 c9026 = (C9026) obj;
        return this.f25326 == c9026.f25326 && this.f25325 == c9026.f25325 && AbstractC4394.m8917(this.f25324, c9026.f25324) && AbstractC4394.m8917(this.f25323, c9026.f25323) && AbstractC4394.m8917(this.f25322, c9026.f25322);
    }

    public final int hashCode() {
        int iM143 = AbstractC0053.m143(this.f25325, Integer.hashCode(this.f25326) * 31, 31);
        byte[] bArr = this.f25324;
        int iHashCode = (iM143 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        C9034 c9034 = this.f25323;
        int iHashCode2 = (iHashCode + (c9034 == null ? 0 : c9034.hashCode())) * 31;
        byte[] bArr2 = this.f25322;
        return iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540644596124241587L));
        AbstractC6133.m11533(sb, this.f25326, -3540641516632690355L);
        AbstractC6133.m11533(sb, this.f25325, -3540641456503148211L);
        sb.append(Arrays.toString(this.f25324));
        sb.append(AbstractC3056.m6668(-3540641409258507955L));
        sb.append(this.f25323);
        sb.append(AbstractC3056.m6668(-3540645085750513331L));
        sb.append(Arrays.toString(this.f25322));
        sb.append(')');
        return sb.toString();
    }

    public C9026(int i, int i2, byte[] bArr, C9034 c9034, byte[] bArr2) {
        this.f25326 = i;
        this.f25325 = i2;
        this.f25324 = bArr;
        this.f25323 = c9034;
        this.f25322 = bArr2;
    }
}
