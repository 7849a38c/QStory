package p101;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479;
import p066.AbstractC6872;
import p066.C6873;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7257 extends AbstractC6872 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7256 f19355;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f19356;

    public C7257(ArrayList arrayList, AbstractC7256 abstractC7256) {
        this.f19356 = arrayList;
        this.f19355 = abstractC7256;
    }

    @Override // p066.AbstractC6872
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo9547(InterfaceC4479 interfaceC4479, InterfaceC4479 interfaceC44792) {
        interfaceC44792.getClass();
        throw new IllegalStateException(("Conflict in scope of " + this.f19355.f19354 + ": " + interfaceC4479 + " vs " + interfaceC44792).toString());
    }

    @Override // p066.AbstractC6872
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo9548(InterfaceC4479 interfaceC4479) {
        interfaceC4479.getClass();
        C6873.m12116(interfaceC4479, null);
        this.f19356.add(interfaceC4479);
    }
}
