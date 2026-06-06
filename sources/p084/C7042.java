package p084;

import androidx.compose.animation.core.C0325;
import java.util.Map;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.C5027;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC4428;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C4429;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC4569;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import p077.C6964;
import p083.C7037;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世楪苏哲子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C7042 implements InterfaceC4569 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5087[] f18925 = {new PropertyReference1Impl(C7042.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AbstractC4428 f18926;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C4846 f18927;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC4461 f18928;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4686 f18929;

    public C7042(C0325 c0325, C4429 c4429, C4686 c4686) {
        InterfaceC4461 interfaceC4461M12258;
        c0325.getClass();
        C7037 c7037 = (C7037) c0325.f1095;
        c4686.getClass();
        this.f18929 = c4686;
        if (c4429 != null) {
            c7037.f18916.getClass();
            interfaceC4461M12258 = C6964.m12258(c4429);
        } else {
            interfaceC4461M12258 = InterfaceC4461.f13087;
        }
        this.f18928 = interfaceC4461M12258;
        C4844 c4844 = c7037.f18898;
        C5027 c5027 = new C5027(c0325, 24, this);
        c4844.getClass();
        this.f18927 = new C4846(c4844, c5027);
        this.f18926 = c4429 != null ? (AbstractC4428) AbstractC4343.m8826(c4429.m8983()) : null;
    }

    @Override // p046.InterfaceC6474
    public final AbstractC4881 getType() {
        Object objM14670 = AbstractC9121.m14670(this.f18927, f18925[0]);
        objM14670.getClass();
        return (AbstractC4877) objM14670;
    }

    @Override // p046.InterfaceC6474
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public Map mo9186() {
        return AbstractC4338.m8781();
    }

    @Override // p046.InterfaceC6474
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC4461 mo9187() {
        return this.f18928;
    }

    @Override // p046.InterfaceC6474
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C4686 mo9188() {
        return this.f18929;
    }
}
