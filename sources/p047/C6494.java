package p047;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.EmptyList;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6494 extends AbstractC6492 implements InterfaceC6486 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Object f17808;

    public C6494(Method method, Object obj) {
        super(method, EmptyList.INSTANCE);
        this.f17808 = obj;
    }

    @Override // p047.InterfaceC6485
    public final Object call(Object[] objArr) {
        objArr.getClass();
        m11957(objArr);
        return this.f17806.invoke(this.f17808, Arrays.copyOf(objArr, objArr.length));
    }
}
