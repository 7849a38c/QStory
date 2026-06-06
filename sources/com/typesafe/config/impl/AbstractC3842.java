package com.typesafe.config.impl;

import com.alibaba.fastjson2.C2941;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p250.C8163;
import p250.InterfaceC8156;
import p250.InterfaceC8158;
import p250.InterfaceC8162;

/* JADX INFO: renamed from: com.typesafe.config.impl.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3842 implements InterfaceC8162, InterfaceC3856 {
    private final C3837 origin;

    public AbstractC3842(InterfaceC8156 interfaceC8156) {
        this.origin = (C3837) interfaceC8156;
    }

    public static boolean hasDescendantInList(List<AbstractC3842> list, AbstractC3842 abstractC3842) {
        Iterator<AbstractC3842> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == abstractC3842) {
                return true;
            }
        }
        for (InterfaceC8158 interfaceC8158 : list) {
            if ((interfaceC8158 instanceof InterfaceC3860) && ((InterfaceC3860) interfaceC8158).hasDescendant(abstractC3842)) {
                return true;
            }
        }
        return false;
    }

    public static void indent(StringBuilder sb, int i, C8163 c8163) {
        if (c8163.f22501) {
            while (i > 0) {
                sb.append("    ");
                i--;
            }
        }
    }

    public static List<AbstractC3842> replaceChildInList(List<AbstractC3842> list, AbstractC3842 abstractC3842, AbstractC3842 abstractC38422) {
        int i = 0;
        while (i < list.size() && list.get(i) != abstractC3842) {
            i++;
        }
        if (i == list.size()) {
            C2941.m6341("tried to replace ", abstractC3842, " which is not in ", list);
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        if (abstractC38422 != null) {
            arrayList.set(i, abstractC38422);
        } else {
            arrayList.remove(i);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public void appendHiddenEnvVariableValue(StringBuilder sb) {
        sb.append("\"<env variable>\"");
    }

    /* JADX INFO: renamed from: atKey, reason: merged with bridge method [inline-methods] */
    public SimpleConfig m8230atKey(String str) {
        return atKey(C3837.m8219("atKey(" + str + ")"), str);
    }

    public SimpleConfig atPath(InterfaceC8156 interfaceC8156, C3857 c3857) {
        while (true) {
            C3857 c38572 = c3857.f12080;
            if (c38572 == null) {
                break;
            }
            c3857 = c38572;
        }
        SimpleConfig simpleConfigAtKey = atKey(interfaceC8156, c3857.f12081);
        for (C3857 c3857M8250 = c3857.m8250(); c3857M8250 != null; c3857M8250 = c3857M8250.m8250()) {
            C3857 c38573 = c3857M8250;
            while (true) {
                C3857 c38574 = c38573.f12080;
                if (c38574 != null) {
                    c38573 = c38574;
                }
            }
            simpleConfigAtKey = simpleConfigAtKey.atKey(interfaceC8156, c38573.f12081);
        }
        return simpleConfigAtKey;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof InterfaceC8162;
    }

    public AbstractC3842 constructDelayedMerge(InterfaceC8156 interfaceC8156, List<AbstractC3842> list) {
        return new C3840(interfaceC8156, list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC8162) || !canEqual(obj)) {
            return false;
        }
        InterfaceC8162 interfaceC8162 = (InterfaceC8162) obj;
        return valueType() == interfaceC8162.valueType() && AbstractC3863.m8262(unwrapped(), interfaceC8162.unwrapped());
    }

    public int hashCode() {
        Object objUnwrapped = unwrapped();
        if (objUnwrapped == null) {
            return 0;
        }
        return objUnwrapped.hashCode();
    }

    public boolean hideEnvVariableValue(C8163 c8163) {
        c8163.getClass();
        return false;
    }

    public boolean ignoresFallbacks() {
        return resolveStatus() == ResolveStatus.RESOLVED;
    }

    public final AbstractC3842 mergedWithNonObject(Collection<AbstractC3842> collection, AbstractC3842 abstractC3842) {
        requireNotIgnoringFallbacks();
        if (resolveStatus() == ResolveStatus.RESOLVED) {
            return withFallbacksIgnored();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collection);
        arrayList.add(abstractC3842);
        return constructDelayedMerge(AbstractC3845.mergeOrigins(arrayList), arrayList);
    }

    public final AbstractC3842 mergedWithObject(Collection<AbstractC3842> collection, AbstractC3845 abstractC3845) {
        requireNotIgnoringFallbacks();
        if (!(this instanceof AbstractC3845)) {
            return mergedWithNonObject(collection, abstractC3845);
        }
        C2941.m6350("Objects must reimplement mergedWithObject");
        return null;
    }

    public final AbstractC3842 mergedWithTheUnmergeable(Collection<AbstractC3842> collection, InterfaceC3820 interfaceC3820) {
        requireNotIgnoringFallbacks();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collection);
        arrayList.addAll(interfaceC3820.mo8208());
        return constructDelayedMerge(AbstractC3845.mergeOrigins(arrayList), arrayList);
    }

    public abstract AbstractC3842 newCopy(InterfaceC8156 interfaceC8156);

    public void render(StringBuilder sb, int i, boolean z, String str, C8163 c8163) {
        if (str != null) {
            c8163.getClass();
            sb.append(AbstractC3863.m8259(str));
            if (c8163.f22501) {
                sb.append(" : ");
            } else {
                sb.append(":");
            }
        }
        render(sb, i, z, c8163);
    }

    public final void requireNotIgnoringFallbacks() {
        if (ignoresFallbacks()) {
            C2941.m6350("method should not have been called with ignoresFallbacks=true ".concat(getClass().getSimpleName()));
        }
    }

    public ResolveStatus resolveStatus() {
        return ResolveStatus.RESOLVED;
    }

    public C3851 resolveSubstitutions(C3846 c3846, C3848 c3848) {
        return new C3851(c3846, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        render(sb, 0, true, null, new C8163(false, false, false));
        return getClass().getSimpleName() + "(" + sb.toString() + ")";
    }

    public String transformToString() {
        return null;
    }

    @Override // 
    /* JADX INFO: renamed from: withFallback, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbstractC3842 mo8233withFallback(InterfaceC8158 interfaceC8158) {
        if (ignoresFallbacks()) {
            return this;
        }
        InterfaceC8162 fallbackValue = ((InterfaceC3856) interfaceC8158).toFallbackValue();
        return fallbackValue instanceof InterfaceC3820 ? mergedWithTheUnmergeable((InterfaceC3820) fallbackValue) : fallbackValue instanceof AbstractC3845 ? mergedWithObject((AbstractC3845) fallbackValue) : mergedWithNonObject((AbstractC3842) fallbackValue);
    }

    public AbstractC3842 withFallbacksIgnored() {
        if (ignoresFallbacks()) {
            return this;
        }
        C2941.m6337(this, "value class doesn't implement forced fallback-ignoring ");
        return null;
    }

    @Override // 
    /* JADX INFO: renamed from: withOrigin, reason: merged with bridge method [inline-methods] */
    public AbstractC3842 mo8234withOrigin(InterfaceC8156 interfaceC8156) {
        return this.origin == interfaceC8156 ? this : newCopy(interfaceC8156);
    }

    @Override // p250.InterfaceC8162
    public C3837 origin() {
        return this.origin;
    }

    @Override // com.typesafe.config.impl.InterfaceC3856
    public AbstractC3842 toFallbackValue() {
        return this;
    }

    public AbstractC3842 mergedWithObject(AbstractC3845 abstractC3845) {
        requireNotIgnoringFallbacks();
        return mergedWithObject(Collections.singletonList(this), abstractC3845);
    }

    public AbstractC3842 relativized(C3857 c3857) {
        return this;
    }

    public AbstractC3842 mergedWithTheUnmergeable(InterfaceC3820 interfaceC3820) {
        requireNotIgnoringFallbacks();
        return mergedWithTheUnmergeable(Collections.singletonList(this), interfaceC3820);
    }

    public SimpleConfig atKey(InterfaceC8156 interfaceC8156, String str) {
        return new SimpleConfigObject(interfaceC8156, Collections.singletonMap(str, this)).toConfig();
    }

    public final String render() {
        return render(new C8163(true, true, true));
    }

    public void render(StringBuilder sb, int i, boolean z, C8163 c8163) {
        if (hideEnvVariableValue(c8163)) {
            sb.append("<env variable>");
        } else {
            sb.append(unwrapped().toString());
        }
    }

    public AbstractC3842 mergedWithNonObject(AbstractC3842 abstractC3842) {
        requireNotIgnoringFallbacks();
        return mergedWithNonObject(Collections.singletonList(this), abstractC3842);
    }

    public final String render(C8163 c8163) {
        StringBuilder sb = new StringBuilder();
        render(sb, 0, true, null, c8163);
        return sb.toString();
    }

    /* JADX INFO: renamed from: atPath, reason: merged with bridge method [inline-methods] */
    public SimpleConfig m8231atPath(String str) {
        return atPath(C3837.m8219("atPath(" + str + ")"), C3857.m8247(str));
    }
}
