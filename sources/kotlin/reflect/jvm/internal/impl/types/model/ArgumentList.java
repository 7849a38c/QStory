package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;
import p097.InterfaceC7222;
import p097.InterfaceC7226;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ArgumentList extends ArrayList<InterfaceC7226> implements InterfaceC7222 {
    public ArgumentList(int i) {
        super(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC7226) {
            return contains((InterfaceC7226) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC7226) {
            return indexOf((InterfaceC7226) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC7226) {
            return lastIndexOf((InterfaceC7226) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC7226) {
            return remove((InterfaceC7226) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(InterfaceC7226 interfaceC7226) {
        return super.contains((Object) interfaceC7226);
    }

    public /* bridge */ int indexOf(InterfaceC7226 interfaceC7226) {
        return super.indexOf((Object) interfaceC7226);
    }

    public /* bridge */ int lastIndexOf(InterfaceC7226 interfaceC7226) {
        return super.lastIndexOf((Object) interfaceC7226);
    }

    public /* bridge */ boolean remove(InterfaceC7226 interfaceC7226) {
        return super.remove((Object) interfaceC7226);
    }
}
