package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p049.AbstractC6523;
import p079.AbstractC6985;
import p098.C7236;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4745 extends AbstractC4762 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f13889 = 0;

    public C4745(byte b) {
        super(Byte.valueOf(b));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC4767
    public final String toString() {
        int i = this.f13889;
        Object obj = this.f13901;
        switch (i) {
            case 0:
                return ((Number) obj).intValue() + ".toUByte()";
            case 1:
                return ((Number) obj).intValue() + ".toUInt()";
            case 2:
                return ((Number) obj).longValue() + ".toULong()";
            default:
                return ((Number) obj).intValue() + ".toUShort()";
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC4767
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC4881 mo9501(InterfaceC4485 interfaceC4485) {
        AbstractC4877 abstractC4877Mo9035;
        AbstractC4877 abstractC4877Mo90352;
        AbstractC4877 abstractC4877Mo90353;
        AbstractC4877 abstractC4877Mo90354;
        int i = this.f13889;
        interfaceC4485.getClass();
        switch (i) {
            case 0:
                AbstractC6985 abstractC6985M9087 = AbstractC4490.m9087(interfaceC4485, AbstractC6523.f17864);
                return (abstractC6985M9087 == null || (abstractC4877Mo9035 = abstractC6985M9087.mo9035()) == null) ? C7236.m12444(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UByte") : abstractC4877Mo9035;
            case 1:
                AbstractC6985 abstractC6985M90872 = AbstractC4490.m9087(interfaceC4485, AbstractC6523.f17859);
                return (abstractC6985M90872 == null || (abstractC4877Mo90352 = abstractC6985M90872.mo9035()) == null) ? C7236.m12444(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UInt") : abstractC4877Mo90352;
            case 2:
                AbstractC6985 abstractC6985M90873 = AbstractC4490.m9087(interfaceC4485, AbstractC6523.f17860);
                return (abstractC6985M90873 == null || (abstractC4877Mo90353 = abstractC6985M90873.mo9035()) == null) ? C7236.m12444(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "ULong") : abstractC4877Mo90353;
            default:
                AbstractC6985 abstractC6985M90874 = AbstractC4490.m9087(interfaceC4485, AbstractC6523.f17863);
                return (abstractC6985M90874 == null || (abstractC4877Mo90354 = abstractC6985M90874.mo9035()) == null) ? C7236.m12444(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UShort") : abstractC4877Mo90354;
        }
    }

    public C4745(short s) {
        super(Short.valueOf(s));
    }

    public C4745(int i) {
        super(Integer.valueOf(i));
    }

    public C4745(long j) {
        super(Long.valueOf(j));
    }
}
