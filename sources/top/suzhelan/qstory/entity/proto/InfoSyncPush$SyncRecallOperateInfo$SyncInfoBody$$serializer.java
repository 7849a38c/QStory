package top.suzhelan.qstory.entity.proto;

import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.InterfaceC5168;
import kotlin.InterfaceC5183;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p007.AbstractC6133;
import p035.C6335;
import p087.AbstractC7133;
import p087.AbstractC7140;
import p087.C7068;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import top.suzhelan.qstory.entity.proto.InfoSyncPush;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"top/suzhelan/qstory/entity/proto/InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody.$serializer", "L飘花落叶言世苏兰哲子楪/飘花落叶言子世楪哲兰苏;", "Ltop/suzhelan/qstory/entity/proto/InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "L飘花落叶言世苏兰楪哲子/飘花落叶言子楪世哲兰苏;", "encoder", "value", "Lkotlin/飘花落叶言子楪兰苏哲世;", "serialize", "(L飘花落叶言世苏兰楪哲子/飘花落叶言子楪世哲兰苏;Ltop/suzhelan/qstory/entity/proto/InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody;)V", "L飘花落叶言世苏兰楪哲子/飘花落叶言子楪世哲苏兰;", "decoder", "deserialize", "(L飘花落叶言世苏兰楪哲子/飘花落叶言子楪世哲苏兰;)Ltop/suzhelan/qstory/entity/proto/InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody;", "", "L飘花落叶言世苏兰子楪哲/飘花落叶言子楪世苏哲兰;", "childSerializers", "()[L飘花落叶言世苏兰子楪哲/飘花落叶言子楪世苏哲兰;", "L飘花落叶言世苏兰楪子哲/飘花落叶言子楪世兰苏哲;", "descriptor", "L飘花落叶言世苏兰楪子哲/飘花落叶言子楪世兰苏哲;", "getDescriptor", "()L飘花落叶言世苏兰楪子哲/飘花落叶言子楪世兰苏哲;", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
@InterfaceC5168
public final /* synthetic */ class InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer implements InterfaceC7075 {
    public static final int $stable;
    public static final InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer INSTANCE;
    private static final InterfaceC7187 descriptor;

    static {
        InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer infoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer = new InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer();
        INSTANCE = infoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540655763039211187L), infoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer, 4);
        c7125.m12383(AbstractC3056.m6668(-3540642667683925683L), true);
        c7125.m12382(new MsgPush$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1));
        c7125.m12383(AbstractC3056.m6668(-3540645760060378803L), true);
        c7125.m12382(new MsgPush$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(2));
        c7125.m12383(AbstractC3056.m6668(-3540642611849350835L), true);
        c7125.m12382(new MsgPush$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(5));
        c7125.m12383(AbstractC3056.m6668(-3540642551719808691L), true);
        c7125.m12382(new MsgPush$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(8));
        descriptor = c7125;
        $stable = 8;
    }

    private InfoSyncPush$SyncRecallOperateInfo$SyncInfoBody$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC5183[] interfaceC5183Arr = InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody.$childSerializers;
        C7068 c7068 = C7068.f18980;
        return new InterfaceC7180[]{c7068, C7131.f19093, c7068, interfaceC5183Arr[3].getValue()};
    }

    @Override // p089.InterfaceC7180
    public final InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody deserialize(InterfaceC7183 decoder) {
        AbstractC3056.m6668(-3540425539907243699L);
        decoder.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = decoder.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody.$childSerializers;
        interfaceC7185Mo6876.getClass();
        int i = 0;
        long jMo6886 = 0;
        long jMo68862 = 0;
        String strMo6878 = null;
        List list = null;
        boolean z = true;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                jMo68862 = interfaceC7185Mo6876.mo6886(interfaceC7187, 2);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                list = (List) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, (InterfaceC7180) interfaceC5183Arr[3].getValue(), list);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody(i, jMo6886, strMo6878, jMo68862, list, (AbstractC7133) null);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 encoder, InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody value) {
        AbstractC6133.m11535(-3540425617216655027L, encoder, -3540425582856916659L);
        value.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = encoder.mo6800(interfaceC7187);
        InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody.write$Self$app_publishRelease(value, interfaceC7184Mo6800, interfaceC7187);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public /* bridge */ InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
