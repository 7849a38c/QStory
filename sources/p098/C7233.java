package p098;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4499;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4915;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC4860;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p046.C6478;
import p079.AbstractC6985;
import p079.C7012;
import p079.C7014;
import p101.InterfaceC7250;

/* JADX INFO: renamed from: 飘花落叶言世苏子哲兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7233 extends C7012 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C7233(C4690 c4690) {
        C7236 c7236 = C7236.f19295;
        C7230 c7230 = C7236.f19294;
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List list = EmptyList.INSTANCE;
        super(c7230, c4690, modality, classKind, list, C4844.f14119);
        C7014 c7014 = new C7014(this, null, C6478.f17771, true, CallableMemberDescriptor$Kind.DECLARATION, InterfaceC4461.f13087);
        c7014.m12336(list, AbstractC4488.f13112);
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String str = c7014.getName().f13701;
        str.getClass();
        C7228 c7228M12445 = C7236.m12445(errorScopeKind, str, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        c7014.f18789 = new C7235(C7236.m12443(errorTypeKind, new String[0]), c7228M12445, errorTypeKind, list, false, new String[0]);
        m12331(c7228M12445, AbstractC0455.m1140(c7014), c7014);
    }

    @Override // p079.C7012
    public final String toString() {
        String strM9345 = getName().m9345();
        strM9345.getClass();
        return strM9345;
    }

    @Override // p079.AbstractC6996, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4463
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final InterfaceC4499 mo9015(C4918 c4918) {
        c4918.getClass();
        return this;
    }

    @Override // p079.AbstractC6996, p079.AbstractC6985
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final InterfaceC7250 mo12282(AbstractC4915 abstractC4915, AbstractC4860 abstractC4860) {
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String str = getName().f13701;
        str.getClass();
        return C7236.m12445(errorScopeKind, str, abstractC4915.toString());
    }

    @Override // p079.AbstractC6996
    /* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲 */
    public final AbstractC6985 mo9015(C4918 c4918) {
        c4918.getClass();
        return this;
    }
}
