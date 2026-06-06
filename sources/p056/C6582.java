package p056;

import p087.AbstractC7140;
import p087.C7084;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6582 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6582 f17963;

    static {
        C6582 c6582 = new C6582();
        f17963 = c6582;
        C7084 c7084 = new C7084("io.modelcontextprotocol.kotlin.sdk.StopReason.Other", c6582);
        c7084.m12383("value", false);
        descriptor = c7084;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7131.f19093};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        String strMo6867 = interfaceC7183.mo6880(descriptor).mo6867();
        strMo6867.getClass();
        return new C6580(strMo6867);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        String str = ((C6580) obj).f17962;
        InterfaceC7182 interfaceC7182Mo6808 = interfaceC7182.mo6808(descriptor);
        if (interfaceC7182Mo6808 == null) {
            return;
        }
        interfaceC7182Mo6808.mo6813(str);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
