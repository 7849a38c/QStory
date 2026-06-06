package p067;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes;
import kotlin.reflect.jvm.internal.impl.protobuf.C4724;
import kotlin.reflect.jvm.internal.impl.protobuf.C4725;
import net.bytebuddy.description.method.MethodDescription;
import p015.C6227;
import p070.AbstractC6905;
import p070.AbstractC6908;
import p070.C6898;
import p070.InterfaceC6904;
import p071.AbstractC6909;
import p075.AbstractC6951;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世楪兰子苏哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6889 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4725 f18351;

    static {
        C4725 c4725 = new C4725();
        c4725.m9424(AbstractC6909.f18436);
        c4725.m9424(AbstractC6909.f18435);
        c4725.m9424(AbstractC6909.f18434);
        c4725.m9424(AbstractC6909.f18433);
        c4725.m9424(AbstractC6909.f18432);
        c4725.m9424(AbstractC6909.f18431);
        c4725.m9424(AbstractC6909.f18438);
        c4725.m9424(AbstractC6909.f18437);
        c4725.m9424(AbstractC6909.f18441);
        c4725.m9424(AbstractC6909.f18442);
        c4725.m9424(AbstractC6909.f18439);
        c4725.m9424(AbstractC6909.f18440);
        c4725.m9424(AbstractC6951.f18594);
        f18351 = c4725;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final Pair m12139(String[] strArr, String[] strArr2) {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC6886.m12136(strArr));
        return new Pair(m12145(byteArrayInputStream, strArr2), ProtoBuf$Class.parseFrom(byteArrayInputStream, f18351));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m12140(ProtoBuf$Type protoBuf$Type, InterfaceC6904 interfaceC6904) {
        if (protoBuf$Type.hasClassName()) {
            return AbstractC6885.m12134(interfaceC6904.mo12138(protoBuf$Type.getClassName()));
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final boolean m12141(ProtoBuf$Property protoBuf$Property) {
        protoBuf$Property.getClass();
        C6898 c6898 = AbstractC6884.f18343;
        C6898 c68982 = AbstractC6884.f18343;
        Object extension = protoBuf$Property.getExtension(AbstractC6909.f18432);
        extension.getClass();
        return c68982.mo12154(((Number) extension).intValue()).booleanValue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C6882 m12142(ProtoBuf$Function protoBuf$Function, InterfaceC6904 interfaceC6904, C6227 c6227) {
        String strConcat;
        protoBuf$Function.getClass();
        interfaceC6904.getClass();
        c6227.getClass();
        C4724 c4724 = AbstractC6909.f18435;
        c4724.getClass();
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = (JvmProtoBuf$JvmMethodSignature) AbstractC6908.m12177(protoBuf$Function, c4724);
        int name = (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasName()) ? protoBuf$Function.getName() : jvmProtoBuf$JvmMethodSignature.getName();
        if (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasDesc()) {
            List listM13657 = AbstractC8186.m13657(AbstractC6905.m12174(protoBuf$Function, c6227));
            List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Function.getValueParameterList();
            valueParameterList.getClass();
            ArrayList arrayList = new ArrayList(AbstractC4344.m8832(valueParameterList, 10));
            for (ProtoBuf$ValueParameter protoBuf$ValueParameter : valueParameterList) {
                protoBuf$ValueParameter.getClass();
                arrayList.add(AbstractC6905.m12168(protoBuf$ValueParameter, c6227));
            }
            ArrayList arrayListM8825 = AbstractC4343.m8825(arrayList, listM13657);
            ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(arrayListM8825, 10));
            Iterator it = arrayListM8825.iterator();
            while (it.hasNext()) {
                String strM12140 = m12140((ProtoBuf$Type) it.next(), interfaceC6904);
                if (strM12140 == null) {
                    return null;
                }
                arrayList2.add(strM12140);
            }
            String strM121402 = m12140(AbstractC6905.m12172(protoBuf$Function, c6227), interfaceC6904);
            if (strM121402 == null) {
                return null;
            }
            strConcat = AbstractC4343.m8813(arrayList2, "", "(", ")", null, 56).concat(strM121402);
        } else {
            strConcat = interfaceC6904.getString(jvmProtoBuf$JvmMethodSignature.getDesc());
        }
        return new C6882(interfaceC6904.getString(name), strConcat);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v2 java.lang.String, still in use, count: 2, list:
          (r3v2 java.lang.String) from 0x0053: IF  (r3v2 java.lang.String) == (null java.lang.String)  -> B:23:0x0055 A[HIDDEN] (LINE:84)
          (r3v2 java.lang.String) from 0x0056: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:22:0x0053, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static p067.C6883 m12143(kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property r3, p070.InterfaceC6904 r4, p015.C6227 r5, boolean r6) {
        /*
            r3.getClass()
            r4.getClass()
            r5.getClass()
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪哲苏兰世 r0 = p071.AbstractC6909.f18433
            r0.getClass()
            java.lang.Object r0 = p070.AbstractC6908.m12177(r3, r0)
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r0 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature) r0
            r1 = 0
            if (r0 != 0) goto L18
            goto L55
        L18:
            boolean r2 = r0.hasField()
            if (r2 == 0) goto L23
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature r0 = r0.getField()
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 != 0) goto L29
            if (r6 == 0) goto L29
            goto L55
        L29:
            if (r0 == 0) goto L36
            boolean r6 = r0.hasName()
            if (r6 == 0) goto L36
            int r6 = r0.getName()
            goto L3a
        L36:
            int r6 = r3.getName()
        L3a:
            if (r0 == 0) goto L4b
            boolean r2 = r0.hasDesc()
            if (r2 == 0) goto L4b
            int r3 = r0.getDesc()
            java.lang.String r3 = r4.getString(r3)
            goto L56
        L4b:
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type r3 = p070.AbstractC6905.m12173(r3, r5)
            java.lang.String r3 = m12140(r3, r4)
            if (r3 != 0) goto L56
        L55:
            return r1
        L56:
            飘花落叶言世楪兰子苏哲.飘花落叶言子楪世哲兰苏 r5 = new 飘花落叶言世楪兰子苏哲.飘花落叶言子楪世哲兰苏
            java.lang.String r4 = r4.getString(r6)
            r5.<init>(r4, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p067.C6889.m12143(kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property, 飘花落叶言世楪哲兰子苏.飘花落叶言子楪苏世哲兰, 飘花落叶言世兰楪子苏哲.飘花落叶言子楪苏哲兰世, boolean):飘花落叶言世楪兰子苏哲.飘花落叶言子楪世哲兰苏");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C6882 m12144(ProtoBuf$Constructor protoBuf$Constructor, InterfaceC6904 interfaceC6904, C6227 c6227) throws IOException {
        String strM8813;
        protoBuf$Constructor.getClass();
        interfaceC6904.getClass();
        c6227.getClass();
        C4724 c4724 = AbstractC6909.f18436;
        c4724.getClass();
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = (JvmProtoBuf$JvmMethodSignature) AbstractC6908.m12177(protoBuf$Constructor, c4724);
        String string = (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasName()) ? MethodDescription.CONSTRUCTOR_INTERNAL_NAME : interfaceC6904.getString(jvmProtoBuf$JvmMethodSignature.getName());
        if (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasDesc()) {
            List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Constructor.getValueParameterList();
            valueParameterList.getClass();
            ArrayList arrayList = new ArrayList(AbstractC4344.m8832(valueParameterList, 10));
            for (ProtoBuf$ValueParameter protoBuf$ValueParameter : valueParameterList) {
                protoBuf$ValueParameter.getClass();
                String strM12140 = m12140(AbstractC6905.m12168(protoBuf$ValueParameter, c6227), interfaceC6904);
                if (strM12140 == null) {
                    return null;
                }
                arrayList.add(strM12140);
            }
            strM8813 = AbstractC4343.m8813(arrayList, "", "(", ")V", null, 56);
        } else {
            strM8813 = interfaceC6904.getString(jvmProtoBuf$JvmMethodSignature.getDesc());
        }
        return new C6882(string, strM8813);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C6881 m12145(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        JvmProtoBuf$StringTableTypes delimitedFrom = JvmProtoBuf$StringTableTypes.parseDelimitedFrom(byteArrayInputStream, f18351);
        delimitedFrom.getClass();
        strArr.getClass();
        List<Integer> localNameList = delimitedFrom.getLocalNameList();
        Set setM8800 = localNameList.isEmpty() ? EmptySet.INSTANCE : AbstractC4343.m8800(localNameList);
        List<JvmProtoBuf$StringTableTypes.Record> recordList = delimitedFrom.getRecordList();
        recordList.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(recordList.size());
        for (JvmProtoBuf$StringTableTypes.Record record : recordList) {
            int range = record.getRange();
            for (int i = 0; i < range; i++) {
                arrayList.add(record);
            }
        }
        arrayList.trimToSize();
        return new C6881(strArr, setM8800, arrayList);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final Pair m12146(String[] strArr, String[] strArr2) {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC6886.m12136(strArr));
        return new Pair(m12145(byteArrayInputStream, strArr2), ProtoBuf$Function.parseFrom(byteArrayInputStream, f18351));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final Pair m12147(String[] strArr, String[] strArr2) {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC6886.m12136(strArr));
        return new Pair(m12145(byteArrayInputStream, strArr2), ProtoBuf$Package.parseFrom(byteArrayInputStream, f18351));
    }
}
