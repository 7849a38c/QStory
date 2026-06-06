package lin.xposed.hook.item.test;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class HookLoad2$XMap extends LinkedHashMap {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public int size() {
        int size = super.size();
        if (size == 9) {
            return 8;
        }
        return size;
    }
}
