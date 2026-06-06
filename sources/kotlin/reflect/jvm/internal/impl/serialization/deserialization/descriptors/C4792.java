package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4472;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4700;
import p015.C6227;
import p046.InterfaceC6477;
import p070.AbstractC6895;
import p070.C6902;
import p070.InterfaceC6904;
import p079.C6988;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4792 extends C6988 implements InterfaceC4784 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final C6227 f13959;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final InterfaceC6904 f13960;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final InterfaceC4801 f13961;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final C6902 f13962;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final ProtoBuf$Property f13963;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4792(InterfaceC4498 interfaceC4498, InterfaceC4472 interfaceC4472, InterfaceC6477 interfaceC6477, Modality modality, C4489 c4489, boolean z, C4690 c4690, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, ProtoBuf$Property protoBuf$Property, InterfaceC6904 interfaceC6904, C6227 c6227, C6902 c6902, InterfaceC4801 interfaceC4801) {
        super(interfaceC4498, interfaceC4472, interfaceC6477, modality, c4489, z, c4690, callableMemberDescriptor$Kind, InterfaceC4461.f13087, z2, z3, z6, z4, z5);
        interfaceC4498.getClass();
        interfaceC6477.getClass();
        modality.getClass();
        c4489.getClass();
        c4690.getClass();
        callableMemberDescriptor$Kind.getClass();
        protoBuf$Property.getClass();
        interfaceC6904.getClass();
        c6227.getClass();
        c6902.getClass();
        this.f13963 = protoBuf$Property;
        this.f13960 = interfaceC6904;
        this.f13959 = c6227;
        this.f13962 = c6902;
        this.f13961 = interfaceC4801;
    }

    @Override // p079.C6988, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4486
    public final boolean isExternal() {
        return AbstractC6895.f18380.mo12154(this.f13963.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4798
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public final C6227 mo9522() {
        return this.f13959;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4798
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲 */
    public final InterfaceC4801 mo9523() {
        return this.f13961;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4798
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    public final InterfaceC6904 mo9524() {
        return this.f13960;
    }

    @Override // p079.C6988
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世 */
    public final C6988 mo9149(InterfaceC4498 interfaceC4498, Modality modality, C4489 c4489, InterfaceC4472 interfaceC4472, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, C4690 c4690) {
        interfaceC4498.getClass();
        modality.getClass();
        c4489.getClass();
        callableMemberDescriptor$Kind.getClass();
        c4690.getClass();
        return new C4792(interfaceC4498, interfaceC4472, getAnnotations(), modality, c4489, this.f18732, c4690, callableMemberDescriptor$Kind, this.f18719, this.f18718, isExternal(), this.f18727, this.f18729, this.f13963, this.f13960, this.f13959, this.f13962, this.f13961);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4798
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final InterfaceC4700 mo9526() {
        return this.f13963;
    }
}
