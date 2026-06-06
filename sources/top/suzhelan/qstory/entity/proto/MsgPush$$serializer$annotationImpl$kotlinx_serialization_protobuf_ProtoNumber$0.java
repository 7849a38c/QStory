package top.suzhelan.qstory.entity.proto;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.Metadata;
import p030.InterfaceC6303;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
public final /* synthetic */ class MsgPush$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0 implements InterfaceC6303 {
    private final /* synthetic */ int number;

    public MsgPush$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(int i) {
        this.number = i;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        return InterfaceC6303.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return (obj instanceof InterfaceC6303) && number() == ((InterfaceC6303) obj).number();
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return Integer.hashCode(this.number) ^ (AbstractC3056.m6668(-3540640636164394675L).hashCode() * 127);
    }

    @Override // p030.InterfaceC6303
    public final /* synthetic */ int number() {
        return this.number;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540640606099623603L));
        return AbstractC0053.m154(sb, this.number, ')');
    }
}
