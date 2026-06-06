package p104;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4455;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.renderer.C4743;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4913;
import p049.AbstractC6523;
import p049.AbstractC6526;
import p052.InterfaceC6554;
import p066.AbstractC6866;
import p066.AbstractC6875;
import p079.AbstractC6973;
import p079.AbstractC6985;
import p079.AbstractC6992;
import p079.AbstractC7005;
import p079.C6975;
import p079.C7002;
import p100.C7241;
import p100.InterfaceC7240;
import p175.AbstractC7734;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7292 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f19438;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C7292 f19436 = new C7292(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C7292 f19437 = new C7292(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C7292 f19431 = new C7292(2);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final C7292 f19430 = new C7292(3);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final C7292 f19434 = new C7292(4);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static final C7292 f19435 = new C7292(5);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final C7292 f19432 = new C7292(6);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static final C7292 f19433 = new C7292(7);

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final C7292 f19429 = new C7292(8);

    public /* synthetic */ C7292(int i) {
        this.f19438 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        AbstractC4877 abstractC4877Mo9035;
        AbstractC4913 abstractC4913M13020;
        AbstractC4881 returnType;
        C4687 c4687M9508;
        AbstractC4881 returnType2;
        boolean zM13015 = false;
        switch (this.f19438) {
            case 0:
                ((InterfaceC4483) obj).getClass();
                return null;
            case 1:
                ((InterfaceC4483) obj).getClass();
                return null;
            case 2:
                ((InterfaceC4483) obj).getClass();
                return null;
            case 3:
                InterfaceC4483 interfaceC4483 = (InterfaceC4483) obj;
                List list = AbstractC7290.f19423;
                interfaceC4483.getClass();
                List listMo9045 = interfaceC4483.mo9045();
                listMo9045.getClass();
                InterfaceC4455 interfaceC4455 = (InterfaceC4455) AbstractC4343.m8810(listMo9045);
                if (interfaceC4455 == null || AbstractC4772.m9513(interfaceC4455) || ((C6975) interfaceC4455).f18675 != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case 4:
                InterfaceC4483 interfaceC44832 = (InterfaceC4483) obj;
                List list2 = AbstractC7290.f19423;
                interfaceC44832.getClass();
                InterfaceC4498 interfaceC4498Mo9038 = interfaceC44832.mo9038();
                interfaceC4498Mo9038.getClass();
                if (interfaceC4498Mo9038 instanceof AbstractC6985) {
                    C4690 c4690 = AbstractC6526.f17923;
                    if (AbstractC6526.m11977((AbstractC6985) interfaceC4498Mo9038, AbstractC6523.f17888)) {
                        return null;
                    }
                }
                Collection collectionMo9040 = interfaceC44832.mo9040();
                collectionMo9040.getClass();
                Collection collection = collectionMo9040;
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        InterfaceC4498 interfaceC4498Mo90382 = ((InterfaceC4483) it.next()).mo9038();
                        interfaceC4498Mo90382.getClass();
                        if (interfaceC4498Mo90382 instanceof AbstractC6985) {
                            C4690 c46902 = AbstractC6526.f17923;
                            if (AbstractC6526.m11977((AbstractC6985) interfaceC4498Mo90382, AbstractC6523.f17888)) {
                                return null;
                            }
                        }
                    }
                }
                InterfaceC4498 interfaceC4498Mo90383 = interfaceC44832.mo9038();
                AbstractC6985 abstractC6985 = interfaceC4498Mo90383 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4498Mo90383 : null;
                if (abstractC6985 != null) {
                    if (!AbstractC6875.m12128(abstractC6985)) {
                        abstractC6985 = null;
                    }
                    if (abstractC6985 != null && (abstractC4877Mo9035 = abstractC6985.mo9035()) != null && (abstractC4913M13020 = AbstractC7734.m13020(abstractC4877Mo9035)) != null && (returnType = interfaceC44832.getReturnType()) != null && AbstractC4394.m8917(((AbstractC7005) interfaceC44832).getName(), AbstractC7287.f19402)) {
                        C4690 c46903 = AbstractC6526.f17923;
                        if ((AbstractC6526.m11968(returnType, AbstractC6523.f17901) || AbstractC6526.m11976(returnType)) && interfaceC44832.mo9045().size() == 1) {
                            AbstractC4881 type = ((AbstractC6973) ((InterfaceC4455) interfaceC44832.mo9045().get(0))).getType();
                            type.getClass();
                            if (AbstractC4394.m8917(AbstractC7734.m13020(type), abstractC4913M13020) && interfaceC44832.mo9047().isEmpty() && interfaceC44832.mo9042() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("must override ''equals()'' in Any");
                InterfaceC4498 interfaceC4498Mo90384 = interfaceC44832.mo9038();
                interfaceC4498Mo90384.getClass();
                if (AbstractC6875.m12128(interfaceC4498Mo90384)) {
                    C4743 c4743 = C4743.f13885;
                    InterfaceC4498 interfaceC4498Mo90385 = interfaceC44832.mo9038();
                    interfaceC4498Mo90385.getClass();
                    AbstractC4877 abstractC4877Mo90352 = ((AbstractC6985) interfaceC4498Mo90385).mo9035();
                    abstractC4877Mo90352.getClass();
                    sb.append(" or define ''equals(other: " + c4743.m9496(AbstractC7734.m13020(abstractC4877Mo90352)) + "): Boolean''");
                }
                return sb.toString();
            case 5:
                InterfaceC4483 interfaceC44833 = (InterfaceC4483) obj;
                List list3 = AbstractC7290.f19423;
                interfaceC44833.getClass();
                C7002 c7002Mo9044 = interfaceC44833.mo9044();
                if (c7002Mo9044 == null) {
                    c7002Mo9044 = interfaceC44833.mo9042();
                }
                if (c7002Mo9044 != null) {
                    AbstractC4881 returnType3 = interfaceC44833.getReturnType();
                    if (returnType3 != null ? AbstractC7734.m13015(returnType3, c7002Mo9044.getType()) : false) {
                        return null;
                    }
                    InterfaceC7240 interfaceC7240M12318 = c7002Mo9044.m12318();
                    interfaceC7240M12318.getClass();
                    if (interfaceC7240M12318 instanceof C7241) {
                        AbstractC6985 abstractC69852 = ((C7241) interfaceC7240M12318).f19308;
                        if (abstractC69852.mo9018() && (c4687M9508 = AbstractC4772.m9508(abstractC69852)) != null) {
                            InterfaceC4485 interfaceC4485M12077 = AbstractC6866.m12077(abstractC69852);
                            interfaceC4485M12077.getClass();
                            InterfaceC4476 interfaceC4476M9086 = AbstractC4490.m9086(interfaceC4485M12077, c4687M9508);
                            AbstractC6992 abstractC6992 = interfaceC4476M9086 instanceof AbstractC6992 ? (AbstractC6992) interfaceC4476M9086 : null;
                            if (abstractC6992 != null && (returnType2 = interfaceC44833.getReturnType()) != null) {
                                zM13015 = AbstractC7734.m13015(returnType2, abstractC6992.mo9531());
                            }
                        }
                    }
                    if (zM13015) {
                        return null;
                    }
                }
                return "receiver must be a supertype of the return type";
            case 6:
                AbstractC6526 abstractC6526 = (AbstractC6526) obj;
                C7288 c7288 = C7288.f19420;
                abstractC6526.getClass();
                return abstractC6526.m11985(PrimitiveType.BOOLEAN);
            case 7:
                AbstractC6526 abstractC65262 = (AbstractC6526) obj;
                C7281 c7281 = C7281.f19389;
                abstractC65262.getClass();
                return abstractC65262.m11985(PrimitiveType.INT);
            default:
                AbstractC6526 abstractC65263 = (AbstractC6526) obj;
                C7280 c7280 = C7280.f19388;
                abstractC65263.getClass();
                return abstractC65263.m11986();
        }
    }
}
