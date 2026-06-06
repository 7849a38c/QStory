package p056;

import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏兰哲世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6711 implements InterfaceC6792 {
    public static final C6712 Companion = new C6712();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7148 f18146;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6717 f18147;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6757 f18148;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18149;

    public C6711(int i, String str, C6757 c6757, C6717 c6717, C7148 c7148) {
        if (4 != (i & 4)) {
            AbstractC7140.m12394(i, 4, C6709.f18140.getDescriptor());
            throw null;
        }
        this.f18149 = (i & 1) == 0 ? "2024-11-05" : str;
        if ((i & 2) == 0) {
            this.f18148 = new C6757(null, null, null, 63);
        } else {
            this.f18148 = c6757;
        }
        this.f18147 = c6717;
        if ((i & 8) == 0) {
            this.f18146 = AbstractC6598.f17980;
        } else {
            this.f18146 = c7148;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6711)) {
            return false;
        }
        C6711 c6711 = (C6711) obj;
        return AbstractC4394.m8917(this.f18149, c6711.f18149) && AbstractC4394.m8917(this.f18148, c6711.f18148) && AbstractC4394.m8917(this.f18147, c6711.f18147) && AbstractC4394.m8917(this.f18146, c6711.f18146);
    }

    public final int hashCode() {
        return this.f18146.f19120.hashCode() + ((this.f18147.hashCode() + ((this.f18148.hashCode() + (this.f18149.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitializeResult(protocolVersion=");
        sb.append(this.f18149);
        sb.append(", capabilities=");
        sb.append(this.f18148);
        sb.append(", serverInfo=");
        sb.append(this.f18147);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18146, ')');
    }

    public C6711(String str, C6757 c6757, C6717 c6717) {
        C7148 c7148 = AbstractC6598.f17980;
        str.getClass();
        c6757.getClass();
        c6717.getClass();
        c7148.getClass();
        this.f18149 = str;
        this.f18148 = c6757;
        this.f18147 = c6717;
        this.f18146 = c7148;
    }
}
