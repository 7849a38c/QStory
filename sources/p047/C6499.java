package p047;

import androidx.compose.ui.graphics.vector.C1562;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.collections.AbstractC4346;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6499 extends AbstractC6500 implements InterfaceC6486 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Object f17810;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f17811;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6499(Method method, boolean z, Object obj) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC4346.m8862(genericParameterTypes, 1, genericParameterTypes.length)));
        this.f17811 = z;
        this.f17810 = obj;
    }

    @Override // p047.AbstractC6500, p047.InterfaceC6485
    public final Object call(Object[] objArr) {
        objArr.getClass();
        mo11956(objArr);
        C1562 c1562 = new C1562(2);
        c1562.m2831(this.f17810);
        c1562.m2829(objArr);
        ArrayList arrayList = c1562.f4599;
        return m11958(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
