package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import androidx.compose.animation.core.C0325;
import androidx.core.view.C2242;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C4434;
import kotlin.reflect.jvm.internal.impl.storage.C4838;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import p000.AbstractC6084;
import p033.AbstractC6321;
import p046.C6478;
import p046.InterfaceC6477;
import p070.C6894;
import p079.AbstractC6982;
import p083.C7037;
import p101.InterfaceC7250;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4591 extends AbstractC6982 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5087[] f13389 = {new PropertyReference1Impl(C4591.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0), new PropertyReference1Impl(C4591.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0)};

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final InterfaceC6477 f13390;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final C4838 f13391;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final C4579 f13392;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final C4846 f13393;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final C0325 f13394;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C6894 f13395;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C4434 f13396;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4591(C0325 c0325, C4434 c4434) {
        c0325.getClass();
        C7037 c7037 = (C7037) c0325.f1095;
        super(c7037.f18909, c4434.f13061);
        this.f13396 = c4434;
        C0325 c0325M11416 = AbstractC6084.m11416(c0325, this, null, 6);
        this.f13394 = c0325M11416;
        c7037.f18895.m9266().f14086.getClass();
        this.f13395 = C6894.f18360;
        C7037 c70372 = (C7037) c0325M11416.f1095;
        C4844 c4844 = c70372.f18898;
        C4593 c4593 = new C4593(this, 0);
        c4844.getClass();
        this.f13393 = new C4846(c4844, c4593);
        this.f13392 = new C4579(c0325M11416, c4434, this);
        C4593 c45932 = new C4593(this, 1);
        EmptyList emptyList = EmptyList.INSTANCE;
        c4844.getClass();
        if (emptyList == null) {
            C4844.m9587(27);
            throw null;
        }
        this.f13391 = new C4838(c4844, c45932, emptyList);
        this.f13390 = c70372.f18904.f22245 ? C6478.f17771 : AbstractC6321.m11847(c0325M11416, c4434);
        c4844.m9590(new C4593(this, 2));
    }

    @Override // androidx.compose.runtime.AbstractC1332, p046.InterfaceC6475
    public final InterfaceC6477 getAnnotations() {
        return this.f13390;
    }

    @Override // p079.AbstractC6982, p079.AbstractC7005
    public final String toString() {
        return "Lazy Java package fragment: " + this.f18691 + " of module " + ((C7037) this.f13394.f1095).f18909;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    public final InterfaceC7250 mo8960() {
        return this.f13392;
    }

    @Override // p079.AbstractC6982, p079.AbstractC7004, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC4461 mo9036() {
        return new C2242(this, 20);
    }
}
