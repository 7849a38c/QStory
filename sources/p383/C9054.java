package p383;

import com.bumptech.glide.AbstractC3056;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9054 {
    public static final C9018 Companion = new C9018();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final byte[] f25359;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9057 f25360;

    public /* synthetic */ C9054(int i, C9057 c9057, byte[] bArr) {
        this.f25360 = (i & 1) == 0 ? null : c9057;
        if ((i & 2) == 0) {
            this.f25359 = new byte[0];
        } else {
            this.f25359 = bArr;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C9054 m14590(C9054 c9054, byte[] bArr) {
        C9057 c9057 = c9054.f25360;
        c9054.getClass();
        AbstractC3056.m6668(-3540643518087450291L);
        return new C9054(c9057, bArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C9054.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC3056.m6668(-3540648066457816755L);
        obj.getClass();
        C9054 c9054 = (C9054) obj;
        return AbstractC4394.m8917(this.f25360, c9054.f25360) && Arrays.equals(this.f25359, c9054.f25359);
    }

    public final int hashCode() {
        C9057 c9057 = this.f25360;
        return Arrays.hashCode(this.f25359) + ((c9057 != null ? c9057.f25365.hashCode() : 0) * 31);
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540648259731345075L) + this.f25360 + AbstractC3056.m6668(-3540648169537031859L) + Arrays.toString(this.f25359) + ')';
    }

    public C9054(C9057 c9057, byte[] bArr) {
        AbstractC3056.m6668(-3540643518087450291L);
        this.f25360 = c9057;
        this.f25359 = bArr;
    }
}
