package p098;

import androidx.activity.AbstractC0053;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p046.C6478;
import p052.InterfaceC6554;
import p101.C7244;
import p101.InterfaceC7250;

/* JADX INFO: renamed from: 飘花落叶言世苏子哲兰楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C7228 implements InterfaceC7250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f19273;

    public C7228(ErrorScopeKind errorScopeKind, String... strArr) {
        errorScopeKind.getClass();
        String debugMessage = errorScopeKind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.f19273 = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public String toString() {
        return AbstractC0053.m155(new StringBuilder("ErrorScope{"), this.f19273, '}');
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public Set mo9176() {
        return EmptySet.INSTANCE;
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC4476 mo9165(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return new C7233(C4690.m9343(String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{c4690}, 1))));
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public Set mo9178() {
        return EmptySet.INSTANCE;
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        return EmptyList.INSTANCE;
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Set mo9175(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        C7233 c7233 = C7236.f19293;
        c7233.getClass();
        C7232 c7232 = new C7232(c7233, null, C6478.f17771, C4690.m9343(ErrorEntity.ERROR_FUNCTION.getDebugText()), CallableMemberDescriptor$Kind.DECLARATION, InterfaceC4461.f13087);
        EmptyList emptyList = EmptyList.INSTANCE;
        c7232.mo12271(null, null, emptyList, emptyList, emptyList, C7236.m12444(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, new String[0]), Modality.OPEN, AbstractC4488.f13112);
        return AbstractC0455.m1140(c7232);
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public Set mo9182() {
        return EmptySet.INSTANCE;
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Set mo9177(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        C7236 c7236 = C7236.f19295;
        return C7236.f19290;
    }
}
