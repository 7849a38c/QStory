package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.activity.AbstractC0053;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC4430;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.protobuf.C4724;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C4789;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4801;
import kotlin.text.AbstractC5143;
import net.bytebuddy.pool.TypePool;
import p065.C6864;
import p067.C6881;
import p070.AbstractC6908;
import p071.AbstractC6909;
import p072.C6919;
import p077.C6966;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4648 implements InterfaceC4801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6864 f13580;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6966 f13581;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6864 f13582;

    public C4648(C6966 c6966, ProtoBuf$Package protoBuf$Package, C6881 c6881, boolean z, DeserializedContainerAbiStability deserializedContainerAbiStability) {
        c6966.getClass();
        protoBuf$Package.getClass();
        c6881.getClass();
        deserializedContainerAbiStability.getClass();
        C6864 c6864 = new C6864(C6864.m12061(AbstractC4430.m8987(c6966.f18665)));
        C6919 c6919 = c6966.f18664;
        C6864 c6864M12062 = null;
        String str = c6919.f18477 != KotlinClassHeader$Kind.MULTIFILE_CLASS_PART ? null : c6919.f18472;
        if (str != null && str.length() > 0) {
            c6864M12062 = C6864.m12062(str);
        }
        new C4789(z);
        this.f13582 = c6864;
        this.f13580 = c6864M12062;
        this.f13581 = c6966;
        C4724 c4724 = AbstractC6909.f18439;
        c4724.getClass();
        Integer num = (Integer) AbstractC6908.m12177(protoBuf$Package, c4724);
        if (num != null) {
            c6881.getString(num.intValue());
        }
    }

    public final String toString() {
        return C4648.class.getSimpleName() + ": " + this.f13582;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4687 m9262() {
        C4686 c4686;
        C6864 c6864 = this.f13582;
        String str = c6864.f18314;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            c4686 = C4686.f13690;
            if (c4686 == null) {
                C6864.m12064(9);
                throw null;
            }
        } else {
            c4686 = new C4686(str.substring(0, iLastIndexOf).replace('/', TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH));
        }
        String strM12065 = c6864.m12065();
        strM12065.getClass();
        return new C4687(c4686, C4690.m9340(AbstractC5143.m10142(strM12065, '/')));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC4801
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final String mo9258() {
        return AbstractC0053.m155(new StringBuilder("Class '"), m9262().m9337().f13692.f13689, '\'');
    }
}
