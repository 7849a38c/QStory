package p056;

import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲苏兰世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6675 implements InterfaceC6657 {
    public static final C6676 Companion = new C6676();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18089 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(8)), null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6670 f18090;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6792 f18091;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18092;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6832 f18093;

    public /* synthetic */ C6675(int i, InterfaceC6832 interfaceC6832, String str, InterfaceC6792 interfaceC6792, C6670 c6670) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6673.f18083.getDescriptor());
            throw null;
        }
        this.f18093 = interfaceC6832;
        if ((i & 2) == 0) {
            this.f18092 = "2.0";
        } else {
            this.f18092 = str;
        }
        if ((i & 4) == 0) {
            this.f18091 = null;
        } else {
            this.f18091 = interfaceC6792;
        }
        if ((i & 8) == 0) {
            this.f18090 = null;
        } else {
            this.f18090 = c6670;
        }
    }

    public C6675(InterfaceC6832 interfaceC6832, InterfaceC6792 interfaceC6792, C6670 c6670, int i) {
        interfaceC6792 = (i & 4) != 0 ? null : interfaceC6792;
        c6670 = (i & 8) != 0 ? null : c6670;
        interfaceC6832.getClass();
        this.f18093 = interfaceC6832;
        this.f18092 = "2.0";
        this.f18091 = interfaceC6792;
        this.f18090 = c6670;
    }
}
