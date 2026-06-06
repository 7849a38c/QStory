package p087;

import androidx.activity.compose.C0004;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlinx.serialization.SerializationException;
import p007.AbstractC6133;
import p056.InterfaceC6578;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7142 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC5183 f19111;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f19112;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f19113;

    public C7142(String str, Object obj) {
        obj.getClass();
        this.f19113 = obj;
        this.f19112 = EmptyList.INSTANCE;
        this.f19111 = AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C0004(str, 17, this));
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 descriptor = getDescriptor();
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(descriptor);
        interfaceC7185Mo6876.getClass();
        int iMo10672 = interfaceC7185Mo6876.mo10672(getDescriptor());
        if (iMo10672 != -1) {
            throw new SerializationException(AbstractC6133.m11556(iMo10672, "Unexpected index "));
        }
        interfaceC7185Mo6876.mo6877(descriptor);
        return this.f19113;
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return (InterfaceC7187) this.f19111.getValue();
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        obj.getClass();
        interfaceC7182.mo6800(getDescriptor()).mo6801(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7142(String str, InterfaceC6578 interfaceC6578, Annotation[] annotationArr) {
        this(str, interfaceC6578);
        interfaceC6578.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.f19112 = listAsList;
    }
}
