package p047;

import androidx.activity.AbstractC0053;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6492 implements InterfaceC6485 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Class f17804;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f17805;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Method f17806;

    public AbstractC6492(Method method, List list) {
        this.f17806 = method;
        this.f17805 = list;
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        this.f17804 = returnType;
    }

    @Override // p047.InterfaceC6485
    public final List getParameterTypes() {
        return this.f17805;
    }

    @Override // p047.InterfaceC6485
    public final Type getReturnType() {
        return this.f17804;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11957(Object[] objArr) {
        objArr.getClass();
        List list = this.f17805;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        C5880.m11230(AbstractC0053.m147(sb, " were provided.", objArr.length));
    }

    @Override // p047.InterfaceC6485
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final /* bridge */ boolean mo11953() {
        return false;
    }

    @Override // p047.InterfaceC6485
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final /* bridge */ /* synthetic */ Member mo11954() {
        return null;
    }
}
