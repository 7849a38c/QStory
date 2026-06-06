package p056;

import androidx.window.area.C2558;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6689 implements InterfaceC6792 {
    public static final C6685 Companion = new C6685();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18106 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C2558(27)), null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7148 f18107;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18108;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Boolean f18109;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18110;

    public C6689(int i, List list, Boolean bool, C7148 c7148, C7148 c71482) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6686.f18104.getDescriptor());
            throw null;
        }
        this.f18110 = list;
        if ((i & 2) == 0) {
            this.f18109 = Boolean.FALSE;
        } else {
            this.f18109 = bool;
        }
        if ((i & 4) == 0) {
            this.f18108 = AbstractC6598.f17980;
        } else {
            this.f18108 = c7148;
        }
        if ((i & 8) == 0) {
            this.f18107 = AbstractC6598.f17980;
        } else {
            this.f18107 = c71482;
        }
    }
}
