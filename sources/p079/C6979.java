package p079;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.C5027;
import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4494;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4495;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4499;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.AbstractC4691;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.storage.C4842;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import p046.InterfaceC6477;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6979 extends AbstractC6998 implements InterfaceC4494 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public static final C6981 f18684;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public C7014 f18685;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final AbstractC6992 f18686;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final C4844 f18687;

    static {
        new PropertyReference1Impl(C6979.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0);
        f18684 = new C6981();
    }

    public C6979(C4844 c4844, AbstractC6992 abstractC6992, C7014 c7014, C6979 c6979, InterfaceC6477 interfaceC6477, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC4461 interfaceC4461) {
        super(callableMemberDescriptor$Kind, abstractC6992, c6979, interfaceC4461, AbstractC4691.f13703, interfaceC6477);
        this.f18687 = c4844;
        this.f18686 = abstractC6992;
        C5027 c5027 = new C5027(this, 20, c7014);
        c4844.getClass();
        new C4842(c4844, c5027);
        this.f18685 = c7014;
    }

    @Override // p079.AbstractC6998, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480
    public final AbstractC4881 getReturnType() {
        AbstractC4881 abstractC4881 = this.f18789;
        abstractC4881.getClass();
        return abstractC4881;
    }

    @Override // p079.AbstractC7004
    /* JADX INFO: renamed from: 飘花落叶言子哲世兰楪苏 */
    public final InterfaceC4499 mo9012() {
        InterfaceC4483 interfaceC4483Mo9012 = super.mo9012();
        interfaceC4483Mo9012.getClass();
        return (C6979) interfaceC4483Mo9012;
    }

    @Override // p079.AbstractC6998, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4463
    /* JADX INFO: renamed from: 飘花落叶言子哲兰苏楪世, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C6979 mo9015(C4918 c4918) {
        c4918.getClass();
        InterfaceC4483 interfaceC4483Mo9015 = super.mo9015(c4918);
        interfaceC4483Mo9015.getClass();
        C6979 c6979 = (C6979) interfaceC4483Mo9015;
        AbstractC4881 abstractC4881 = c6979.f18789;
        abstractC4881.getClass();
        C7014 c7014Mo9015 = this.f18685.mo12263().mo9015(C4918.m9862(abstractC4881));
        if (c7014Mo9015 == null) {
            return null;
        }
        c6979.f18685 = c7014Mo9015;
        return c6979;
    }

    @Override // p079.AbstractC6998
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世 */
    public final AbstractC6998 mo9154(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC4498 interfaceC4498, InterfaceC4483 interfaceC4483, InterfaceC4461 interfaceC4461, C4690 c4690, InterfaceC6477 interfaceC6477) {
        interfaceC4498.getClass();
        callableMemberDescriptor$Kind.getClass();
        interfaceC6477.getClass();
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind2 = CallableMemberDescriptor$Kind.DECLARATION;
        if (callableMemberDescriptor$Kind != callableMemberDescriptor$Kind2) {
            CallableMemberDescriptor$Kind callableMemberDescriptor$Kind3 = CallableMemberDescriptor$Kind.SYNTHESIZED;
        }
        return new C6979(this.f18687, this.f18686, this.f18685, this, interfaceC6477, callableMemberDescriptor$Kind2, interfaceC4461);
    }

    @Override // p079.AbstractC7004, p079.AbstractC7005, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC4480 mo9012() {
        InterfaceC4483 interfaceC4483Mo9012 = super.mo9012();
        interfaceC4483Mo9012.getClass();
        return (C6979) interfaceC4483Mo9012;
    }

    @Override // p079.AbstractC7004, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC4495 mo9038() {
        return this.f18686;
    }

    @Override // p079.AbstractC6998, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public final InterfaceC4479 mo9039(AbstractC6985 abstractC6985, Modality modality, C4489 c4489, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) throws Exception {
        abstractC6985.getClass();
        c4489.getClass();
        callableMemberDescriptor$Kind.getClass();
        C6999 c6999M12310 = m12310(C4918.f14244);
        c6999M12310.f18811 = abstractC6985;
        c6999M12310.f18812 = modality;
        c6999M12310.f18806 = c4489;
        c6999M12310.f18809 = callableMemberDescriptor$Kind;
        c6999M12310.f18795 = false;
        AbstractC6998 abstractC6998Mo11948 = c6999M12310.f18792.mo11948(c6999M12310);
        abstractC6998Mo11948.getClass();
        return (C6979) abstractC6998Mo11948;
    }

    @Override // p079.AbstractC7004, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC4498 mo9038() {
        return this.f18686;
    }

    @Override // p079.AbstractC7004, p079.AbstractC7005, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC4479 mo9012() {
        InterfaceC4483 interfaceC4483Mo9012 = super.mo9012();
        interfaceC4483Mo9012.getClass();
        return (C6979) interfaceC4483Mo9012;
    }

    @Override // p079.AbstractC7004, p079.AbstractC7005, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC4498 mo9012() {
        InterfaceC4483 interfaceC4483Mo9012 = super.mo9012();
        interfaceC4483Mo9012.getClass();
        return (C6979) interfaceC4483Mo9012;
    }

    @Override // p079.AbstractC6998, p079.AbstractC7004, p079.AbstractC7005, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC4483 mo9012() {
        InterfaceC4483 interfaceC4483Mo9012 = super.mo9012();
        interfaceC4483Mo9012.getClass();
        return (C6979) interfaceC4483Mo9012;
    }
}
