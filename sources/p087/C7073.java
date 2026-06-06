package p087;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC4338;
import p007.AbstractC6133;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.C7188;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7073 extends AbstractC7101 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7074 f18988;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ int f18989;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7180 f18990;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7180 f18991;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7073(InterfaceC7180 interfaceC7180, InterfaceC7180 interfaceC71802, int i) {
        this(interfaceC7180, interfaceC71802, (byte) 0);
        this.f18989 = i;
        interfaceC7180.getClass();
        interfaceC71802.getClass();
        switch (i) {
            case 1:
                this(interfaceC7180, interfaceC71802, (byte) 0);
                InterfaceC7187 descriptor = interfaceC7180.getDescriptor();
                InterfaceC7187 descriptor2 = interfaceC71802.getDescriptor();
                descriptor.getClass();
                descriptor2.getClass();
                this.f18988 = new C7074("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
                break;
            default:
                InterfaceC7187 descriptor3 = interfaceC7180.getDescriptor();
                InterfaceC7187 descriptor4 = interfaceC71802.getDescriptor();
                descriptor3.getClass();
                descriptor4.getClass();
                this.f18988 = new C7074("kotlin.collections.HashMap", descriptor3, descriptor4);
                break;
        }
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        switch (this.f18989) {
        }
        return this.f18988;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        int iMo12364 = mo12364(obj);
        InterfaceC7187 descriptor = getDescriptor();
        InterfaceC7184 interfaceC7184Mo10712 = interfaceC7182.mo10712(descriptor, iMo12364);
        Iterator itMo12371 = mo12371(obj);
        int i = 0;
        while (itMo12371.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo12371.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            interfaceC7184Mo10712.mo6791(getDescriptor(), i, this.f18991, key);
            i += 2;
            interfaceC7184Mo10712.mo6791(getDescriptor(), i2, this.f18990, value);
        }
        interfaceC7184Mo10712.mo6801(descriptor);
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object objMo6874 = interfaceC7185.mo6874(getDescriptor(), i, this.f18991, null);
        int iMo10672 = interfaceC7185.mo10672(getDescriptor());
        if (iMo10672 != i + 1) {
            C5880.m11232(AbstractC6133.m11559(i, iMo10672, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objMo6874);
        InterfaceC7180 interfaceC7180 = this.f18990;
        map.put(objMo6874, (!zContainsKey || (interfaceC7180.getDescriptor().getKind() instanceof C7188)) ? interfaceC7185.mo6874(getDescriptor(), iMo10672, interfaceC7180, null) : interfaceC7185.mo6874(getDescriptor(), iMo10672, interfaceC7180, AbstractC4338.m8780(objMo6874, map)));
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        switch (this.f18989) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.size();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.size();
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Iterator mo12371(Object obj) {
        switch (this.f18989) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.entrySet().iterator();
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int mo12372(Object obj) {
        int size;
        switch (this.f18989) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object mo12373() {
        switch (this.f18989) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Object mo12374(Object obj) {
        switch (this.f18989) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                return linkedHashMap;
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        Object obj2;
        switch (this.f18989) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                obj2 = map instanceof HashMap ? (HashMap) map : null;
                return obj2 == null ? new HashMap(map) : obj2;
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                obj2 = map2 instanceof LinkedHashMap ? (LinkedHashMap) map2 : null;
                return obj2 == null ? new LinkedHashMap(map2) : obj2;
        }
    }

    public C7073(InterfaceC7180 interfaceC7180, InterfaceC7180 interfaceC71802, byte b) {
        this.f18991 = interfaceC7180;
        this.f18990 = interfaceC71802;
    }
}
