package p087;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.jvm.internal.C4396;
import kotlin.reflect.InterfaceC5092;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlinx.serialization.SerializationException;
import p007.AbstractC6133;
import p088.AbstractC7172;
import p088.InterfaceC7174;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.C7186;
import p091.C7189;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7069 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object f18981;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f18982;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f18983 = 1;

    public AbstractC7069(InterfaceC5092 interfaceC5092) {
        interfaceC5092.getClass();
        this.f18982 = interfaceC5092;
        this.f18981 = AbstractC5061.m10032("JsonContentPolymorphicSerializer<" + interfaceC5092.getSimpleName() + '>', C7189.f19197, new InterfaceC7187[0]);
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        switch (this.f18983) {
            case 0:
                InterfaceC7187 descriptor = getDescriptor();
                InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(descriptor);
                interfaceC7185Mo6876.getClass();
                Object obj = AbstractC7140.f19106;
                Object objMo6874 = obj;
                Object objMo68742 = objMo6874;
                while (true) {
                    int iMo10672 = interfaceC7185Mo6876.mo10672(getDescriptor());
                    if (iMo10672 == -1) {
                        if (objMo6874 == obj) {
                            throw new SerializationException("Element 'key' is missing");
                        }
                        if (objMo68742 == obj) {
                            throw new SerializationException("Element 'value' is missing");
                        }
                        Object objMo12360 = mo12360(objMo6874, objMo68742);
                        interfaceC7185Mo6876.mo6877(descriptor);
                        return objMo12360;
                    }
                    if (iMo10672 == 0) {
                        objMo6874 = interfaceC7185Mo6876.mo6874(getDescriptor(), 0, (InterfaceC7180) this.f18982, null);
                    } else {
                        if (iMo10672 != 1) {
                            throw new SerializationException(AbstractC6133.m11556(iMo10672, "Invalid index: "));
                        }
                        objMo68742 = interfaceC7185Mo6876.mo6874(getDescriptor(), 1, (InterfaceC7180) this.f18981, null);
                    }
                }
                break;
            default:
                InterfaceC7174 interfaceC7174M14659 = AbstractC9121.m14659(interfaceC7183);
                AbstractC7172 abstractC7172Mo10655 = interfaceC7174M14659.mo10655();
                InterfaceC7180 interfaceC7180Mo12047 = mo12047(abstractC7172Mo10655);
                interfaceC7180Mo12047.getClass();
                return interfaceC7174M14659.mo10643().m12401(interfaceC7180Mo12047, abstractC7172Mo10655);
        }
    }

    @Override // p089.InterfaceC7180
    public InterfaceC7187 getDescriptor() {
        return (C7186) this.f18981;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        int i = this.f18983;
        Object obj2 = this.f18982;
        switch (i) {
            case 0:
                InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(getDescriptor());
                interfaceC7184Mo6800.mo6791(getDescriptor(), 0, (InterfaceC7180) obj2, mo12362(obj));
                interfaceC7184Mo6800.mo6791(getDescriptor(), 1, (InterfaceC7180) this.f18981, mo12361(obj));
                interfaceC7184Mo6800.mo6801(getDescriptor());
                return;
            default:
                obj.getClass();
                InterfaceC5092 interfaceC5092 = (InterfaceC5092) obj2;
                InterfaceC7180 interfaceC7180M2147 = interfaceC7182.mo10641().m2147(interfaceC5092, obj);
                if (interfaceC7180M2147 == null) {
                    Class<?> cls = obj.getClass();
                    C4396 c4396 = AbstractC4395.f12971;
                    InterfaceC7180 interfaceC7180M6704 = AbstractC3056.m6704(c4396.mo8927(cls));
                    if (interfaceC7180M6704 == null) {
                        InterfaceC5092 interfaceC5092Mo8927 = c4396.mo8927(obj.getClass());
                        String simpleName = interfaceC5092Mo8927.getSimpleName();
                        if (simpleName == null) {
                            simpleName = String.valueOf(interfaceC5092Mo8927);
                        }
                        throw new SerializationException("Class '" + simpleName + "' is not registered for polymorphic serialization " + ("in the scope of '" + interfaceC5092.getSimpleName() + '\'') + ".\nMark the base class as 'sealed' or register the serializer explicitly.");
                    }
                    interfaceC7180M2147 = interfaceC7180M6704;
                }
                interfaceC7180M2147.serialize(interfaceC7182, obj);
                return;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public abstract Object mo12360(Object obj, Object obj2);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public abstract InterfaceC7180 mo12047(AbstractC7172 abstractC7172);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public abstract Object mo12361(Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public abstract Object mo12362(Object obj);

    public AbstractC7069(InterfaceC7180 interfaceC7180, InterfaceC7180 interfaceC71802) {
        this.f18982 = interfaceC7180;
        this.f18981 = interfaceC71802;
    }
}
