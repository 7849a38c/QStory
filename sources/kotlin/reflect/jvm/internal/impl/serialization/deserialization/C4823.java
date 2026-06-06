package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4801;
import p015.C6227;
import p070.AbstractC6899;
import p070.C6902;
import p070.InterfaceC6904;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4823 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final AbstractC6899 f14053;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C6902 f14054;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6227 f14055;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC4498 f14056;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6904 f14057;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4832 f14058;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C4809 f14059;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC4801 f14060;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C4822 f14061;

    public C4823(C4832 c4832, InterfaceC6904 interfaceC6904, InterfaceC4498 interfaceC4498, C6227 c6227, C6902 c6902, AbstractC6899 abstractC6899, InterfaceC4801 interfaceC4801, C4809 c4809, List list) {
        interfaceC6904.getClass();
        interfaceC4498.getClass();
        c6902.getClass();
        abstractC6899.getClass();
        list.getClass();
        this.f14058 = c4832;
        this.f14057 = interfaceC6904;
        this.f14056 = interfaceC4498;
        this.f14055 = c6227;
        this.f14054 = c6902;
        this.f14053 = abstractC6899;
        this.f14060 = interfaceC4801;
        this.f14059 = new C4809(this, c4809, list, "Deserializer for \"" + interfaceC4498.getName() + '\"', interfaceC4801 != null ? interfaceC4801.mo9258() : "[container not found]");
        this.f14061 = new C4822(this);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4823 m9574(InterfaceC4498 interfaceC4498, List list, InterfaceC6904 interfaceC6904, C6227 c6227, C6902 c6902, AbstractC6899 abstractC6899) {
        list.getClass();
        interfaceC6904.getClass();
        c6902.getClass();
        abstractC6899.getClass();
        int i = abstractC6899.f18414;
        if ((i != 1 || abstractC6899.f18413 < 4) && i <= 1) {
            c6902 = this.f14054;
        }
        return new C4823(this.f14058, interfaceC6904, interfaceC4498, c6227, c6902, abstractC6899, this.f14060, this.f14059, list);
    }
}
