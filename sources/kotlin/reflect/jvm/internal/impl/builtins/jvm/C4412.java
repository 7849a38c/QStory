package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.C4460;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import p079.AbstractC6996;
import p079.C6977;
import p079.C7002;
import p101.AbstractC7256;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4412 extends AbstractC7256 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C4690 f12997 = C4690.m9340("clone");

    @Override // p101.AbstractC7256
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final List mo8959() {
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = CallableMemberDescriptor$Kind.DECLARATION;
        C4460 c4460 = InterfaceC4461.f13087;
        AbstractC6996 abstractC6996 = this.f19354;
        C6977 c6977M12267 = C6977.m12267(abstractC6996, f12997, callableMemberDescriptor$Kind, c4460);
        C7002 c7002Mo12281 = abstractC6996.mo12281();
        EmptyList emptyList = EmptyList.INSTANCE;
        c6977M12267.mo12271(null, c7002Mo12281, emptyList, emptyList, emptyList, AbstractC4772.m9509(abstractC6996).m11983(), Modality.OPEN, AbstractC4488.f13114);
        return AbstractC8186.m13659(c6977M12267);
    }
}
