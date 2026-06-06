package p087;

import androidx.core.view.C2268;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.InterfaceC5092;
import p053.AbstractC6557;
import p089.InterfaceC7180;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7136 extends AbstractC7110 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7100 f19097;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC5092 f19098;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7136(InterfaceC5092 interfaceC5092, InterfaceC7180 interfaceC7180) {
        super(interfaceC7180);
        interfaceC7180.getClass();
        this.f19098 = interfaceC5092;
        InterfaceC7187 descriptor = interfaceC7180.getDescriptor();
        descriptor.getClass();
        this.f19097 = new C7100(descriptor, 0);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return this.f19097;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return objArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Iterator mo12371(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return new C2268(objArr);
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final int mo12372(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12373() {
        return new ArrayList();
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final Object mo12374(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) AbstractC6557.m12030(this.f19098), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return new ArrayList(listAsList);
    }

    @Override // p087.AbstractC7110
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final void mo12375(Object obj, int i, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
