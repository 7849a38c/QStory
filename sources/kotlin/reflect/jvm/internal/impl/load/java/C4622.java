package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.AbstractC4346;
import kotlin.collections.C4345;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4470;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C4564;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import kotlin.sequences.AbstractC5121;
import kotlin.sequences.C5115;
import kotlin.sequences.C5120;
import kotlin.sequences.C5123;
import kotlin.sequences.InterfaceC5126;
import p066.C6873;
import p066.C6878;
import p066.InterfaceC6876;
import p079.AbstractC6985;
import p079.AbstractC6998;
import p079.C7002;
import p082.C7025;
import p082.C7031;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4622 implements InterfaceC6876 {
    @Override // p066.InterfaceC6876
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final ExternalOverridabilityCondition$Result mo9244(InterfaceC4480 interfaceC4480, InterfaceC4480 interfaceC44802, AbstractC6985 abstractC6985) {
        interfaceC4480.getClass();
        interfaceC44802.getClass();
        if (interfaceC44802 instanceof C4564) {
            C4564 c4564 = (C4564) interfaceC44802;
            if (c4564.getTypeParameters().isEmpty()) {
                C6878 c6878M12121 = C6873.m12121(interfaceC4480, interfaceC44802);
                if ((c6878M12121 != null ? c6878M12121.m12132() : null) != null) {
                    return ExternalOverridabilityCondition$Result.UNKNOWN;
                }
                List listMo9045 = c4564.mo9045();
                listMo9045.getClass();
                C5120 c5120M10111 = AbstractC5121.m10111(new C4345(listMo9045, 1), C4607.f13455);
                AbstractC4881 abstractC4881 = c4564.f18789;
                abstractC4881.getClass();
                C5123 c5123M10108 = AbstractC5121.m10108(AbstractC4346.m8841(new InterfaceC5126[]{c5120M10111, new C4345(abstractC4881, 4)}));
                C7002 c7002 = c4564.f18787;
                List listM13657 = AbstractC8186.m13657(c7002 != null ? c7002.getType() : null);
                listM13657.getClass();
                C5115 c5115 = new C5115(AbstractC5121.m10108(AbstractC4346.m8841(new InterfaceC5126[]{c5123M10108, new C4345(listM13657, 1)})));
                while (c5115.hasNext()) {
                    AbstractC4881 abstractC48812 = (AbstractC4881) c5115.next();
                    if (!abstractC48812.mo9736().isEmpty() && !(abstractC48812.mo9778() instanceof C7031)) {
                        return ExternalOverridabilityCondition$Result.UNKNOWN;
                    }
                }
                InterfaceC4480 interfaceC4480Build = (InterfaceC4480) interfaceC4480.mo9015(new C4918(new C7025()));
                if (interfaceC4480Build == null) {
                    return ExternalOverridabilityCondition$Result.UNKNOWN;
                }
                if (interfaceC4480Build instanceof InterfaceC4470) {
                    InterfaceC4483 interfaceC4483 = (InterfaceC4470) interfaceC4480Build;
                    if (!((AbstractC6998) interfaceC4483).getTypeParameters().isEmpty()) {
                        interfaceC4480Build = interfaceC4483.mo9052().mo9095(EmptyList.INSTANCE).build();
                        interfaceC4480Build.getClass();
                    }
                }
                OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultM12132 = C6873.f18324.m12124(interfaceC4480Build, interfaceC44802, false).m12132();
                overridingUtil$OverrideCompatibilityInfo$ResultM12132.getClass();
                return AbstractC4623.f13528[overridingUtil$OverrideCompatibilityInfo$ResultM12132.ordinal()] == 1 ? ExternalOverridabilityCondition$Result.OVERRIDABLE : ExternalOverridabilityCondition$Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition$Result.UNKNOWN;
    }

    @Override // p066.InterfaceC6876
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final ExternalOverridabilityCondition$Contract mo9245() {
        return ExternalOverridabilityCondition$Contract.SUCCESS_ONLY;
    }
}
