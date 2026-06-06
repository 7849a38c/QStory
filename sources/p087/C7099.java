package p087;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p089.InterfaceC7180;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7099 extends AbstractC7110 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC7072 f19033;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f19034;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7099(InterfaceC7180 interfaceC7180, int i) {
        super(interfaceC7180);
        this.f19034 = i;
        interfaceC7180.getClass();
        switch (i) {
            case 1:
                super(interfaceC7180);
                InterfaceC7187 descriptor = interfaceC7180.getDescriptor();
                descriptor.getClass();
                this.f19033 = new C7100(descriptor, 2);
                break;
            case 2:
                super(interfaceC7180);
                InterfaceC7187 descriptor2 = interfaceC7180.getDescriptor();
                descriptor2.getClass();
                this.f19033 = new C7100(descriptor2, 3);
                break;
            default:
                InterfaceC7187 descriptor3 = interfaceC7180.getDescriptor();
                descriptor3.getClass();
                this.f19033 = new C7100(descriptor3, 1);
                break;
        }
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        switch (this.f19034) {
        }
        return (C7100) this.f19033;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Iterator mo12371(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final int mo12372(Object obj) {
        switch (this.f19034) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12373() {
        switch (this.f19034) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final Object mo12374(Object obj) {
        switch (this.f19034) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        Object obj2;
        switch (this.f19034) {
            case 0:
                List list = (List) obj;
                list.getClass();
                obj2 = list instanceof ArrayList ? (ArrayList) list : null;
                return obj2 == null ? new ArrayList(list) : obj2;
            case 1:
                Set set = (Set) obj;
                set.getClass();
                obj2 = set instanceof HashSet ? (HashSet) set : null;
                return obj2 == null ? new HashSet(set) : obj2;
            default:
                Set set2 = (Set) obj;
                set2.getClass();
                obj2 = set2 instanceof LinkedHashSet ? (LinkedHashSet) set2 : null;
                return obj2 == null ? new LinkedHashSet(set2) : obj2;
        }
    }

    @Override // p087.AbstractC7110
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void mo12375(Object obj, int i, Object obj2) {
        switch (this.f19034) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
