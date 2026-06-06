package p056;

import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏世兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6703 implements InterfaceC6792 {
    public static final C6704 Companion = new C6704();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f18129 = {null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(6)), null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18130;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f18131;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18132;

    public C6703(int i, String str, List list, C7148 c7148) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6705.f18133.getDescriptor());
            throw null;
        }
        this.f18132 = str;
        this.f18131 = list;
        if ((i & 4) == 0) {
            this.f18130 = AbstractC6598.f17980;
        } else {
            this.f18130 = c7148;
        }
    }
}
