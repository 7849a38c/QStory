package org.luckypray.dexkit.result;

import java.util.Collection;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import org.luckypray.dexkit.DexKitBridge;
import p052.InterfaceC6554;
import p368.C8953;
import p368.C8954;
import p368.C8955;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\u0003\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ!\u0010\f\u001a\u00020\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\f\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0015J!\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u001aJ!\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0018\u0010\u001b¨\u0006\u001c"}, d2 = {"Lorg/luckypray/dexkit/result/ClassDataList;", "Lorg/luckypray/dexkit/result/BaseDataList;", "Lorg/luckypray/dexkit/result/飘花落叶言子楪苏世兰哲;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "", "initialCapacity", "(I)V", "", "elements", "(Ljava/util/Collection;)V", "L飘花落叶言苏子兰楪哲世/飘花落叶言子楪世哲苏兰;", "findClass", "(L飘花落叶言苏子兰楪哲世/飘花落叶言子楪世哲苏兰;)Lorg/luckypray/dexkit/result/ClassDataList;", "Lkotlin/Function1;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "init", "(L飘花落叶言世子哲楪兰苏/飘花落叶言子楪苏兰哲世;)Lorg/luckypray/dexkit/result/ClassDataList;", "L飘花落叶言苏子兰楪哲世/飘花落叶言子楪世兰苏哲;", "findMethod", "Lorg/luckypray/dexkit/result/MethodDataList;", "(L飘花落叶言苏子兰楪哲世/飘花落叶言子楪世兰苏哲;)Lorg/luckypray/dexkit/result/MethodDataList;", "(L飘花落叶言世子哲楪兰苏/飘花落叶言子楪苏兰哲世;)Lorg/luckypray/dexkit/result/MethodDataList;", "L飘花落叶言苏子兰楪哲世/飘花落叶言子楪世哲兰苏;", "findField", "Lorg/luckypray/dexkit/result/FieldDataList;", "(L飘花落叶言苏子兰楪哲世/飘花落叶言子楪世哲兰苏;)Lorg/luckypray/dexkit/result/FieldDataList;", "(L飘花落叶言世子哲楪兰苏/飘花落叶言子楪苏兰哲世;)Lorg/luckypray/dexkit/result/FieldDataList;", "dexkit-android_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ClassDataList extends BaseDataList<C5723> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassDataList(Collection<C5723> collection) {
        super(collection);
        collection.getClass();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C5723) {
            return contains((C5723) obj);
        }
        return false;
    }

    public final ClassDataList findClass(C8955 findClass) {
        findClass.getClass();
        if (isEmpty()) {
            return new ClassDataList();
        }
        DexKitBridge dexKitBridge = first().f25146;
        findClass.f25185 = this;
        return dexKitBridge.m11039(findClass);
    }

    public final FieldDataList findField(C8954 findField) {
        findField.getClass();
        if (isEmpty()) {
            return new FieldDataList();
        }
        DexKitBridge dexKitBridge = first().f25146;
        findField.f25183 = this;
        return dexKitBridge.m11038(findField);
    }

    public final MethodDataList findMethod(C8953 findMethod) {
        findMethod.getClass();
        if (isEmpty()) {
            return new MethodDataList();
        }
        DexKitBridge dexKitBridge = first().f25146;
        findMethod.f25179 = this;
        return dexKitBridge.m11037(findMethod);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C5723) {
            return indexOf((C5723) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C5723) {
            return lastIndexOf((C5723) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof C5723) {
            return remove((C5723) obj);
        }
        return false;
    }

    @Override // org.luckypray.dexkit.result.BaseDataList
    public /* bridge */ C5723 removeAt(int i) {
        return remove(i);
    }

    public ClassDataList(int i) {
        super(i);
    }

    public ClassDataList() {
    }

    public /* bridge */ boolean contains(C5723 c5723) {
        return super.contains((Object) c5723);
    }

    public /* bridge */ int indexOf(C5723 c5723) {
        return super.indexOf((Object) c5723);
    }

    public /* bridge */ int lastIndexOf(C5723 c5723) {
        return super.lastIndexOf((Object) c5723);
    }

    @Override // org.luckypray.dexkit.result.BaseDataList, java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C5723 remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ boolean remove(C5723 c5723) {
        return super.remove((Object) c5723);
    }

    public final ClassDataList findClass(InterfaceC6554 init) {
        init.getClass();
        C8955 c8955 = new C8955();
        init.invoke(c8955);
        return findClass(c8955);
    }

    public final FieldDataList findField(InterfaceC6554 init) {
        init.getClass();
        C8954 c8954 = new C8954();
        init.invoke(c8954);
        return findField(c8954);
    }

    public final MethodDataList findMethod(InterfaceC6554 init) {
        init.getClass();
        C8953 c8953 = new C8953();
        init.invoke(c8953);
        return findMethod(c8953);
    }
}
