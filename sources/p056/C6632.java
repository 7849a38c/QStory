package p056;

import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子兰世哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6632 implements InterfaceC6792 {
    public static final C6631 Companion = new C6631();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f18028 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(11)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18029;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18030;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18031;

    public C6632(int i, String str, List list, C7148 c7148) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6635.f18033.getDescriptor());
            throw null;
        }
        this.f18031 = list;
        if ((i & 2) == 0) {
            this.f18030 = null;
        } else {
            this.f18030 = str;
        }
        if ((i & 4) == 0) {
            this.f18029 = AbstractC6598.f17980;
        } else {
            this.f18029 = c7148;
        }
    }

    public C6632(ArrayList arrayList) {
        C7148 c7148 = AbstractC6598.f17980;
        c7148.getClass();
        this.f18031 = arrayList;
        this.f18030 = null;
        this.f18029 = c7148;
    }
}
