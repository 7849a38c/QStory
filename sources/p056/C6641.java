package p056;

import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子兰哲苏世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6641 implements InterfaceC6792 {
    public static final C6642 Companion = new C6642();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f18042 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(13)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18043;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18044;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18045;

    public C6641(int i, String str, List list, C7148 c7148) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6638.f18040.getDescriptor());
            throw null;
        }
        this.f18045 = list;
        this.f18044 = str;
        if ((i & 4) == 0) {
            this.f18043 = AbstractC6598.f17980;
        } else {
            this.f18043 = c7148;
        }
    }

    public C6641(ArrayList arrayList) {
        C7148 c7148 = AbstractC6598.f17980;
        c7148.getClass();
        this.f18045 = arrayList;
        this.f18044 = null;
        this.f18043 = c7148;
    }
}
