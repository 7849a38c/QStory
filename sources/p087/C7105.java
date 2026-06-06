package p087;

import androidx.activity.compose.C0004;
import java.util.Arrays;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.collections.AbstractC4346;
import kotlinx.serialization.SerializationException;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7105 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC5183 f19041;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Enum[] f19042;

    public C7105(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.f19042 = enumArr;
        this.f19041 = AbstractC5186.m10210(new C0004(this, 16, str));
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        int iMo6873 = interfaceC7183.mo6873(getDescriptor());
        Enum[] enumArr = this.f19042;
        if (iMo6873 >= 0 && iMo6873 < enumArr.length) {
            return enumArr[iMo6873];
        }
        throw new SerializationException(iMo6873 + " is not among valid " + getDescriptor().mo12356() + " enum values, values size is " + enumArr.length);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return (InterfaceC7187) this.f19041.getValue();
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        Enum r5 = (Enum) obj;
        r5.getClass();
        Enum[] enumArr = this.f19042;
        int iM8844 = AbstractC4346.m8844(r5, enumArr);
        if (iM8844 != -1) {
            interfaceC7182.mo6794(getDescriptor(), iM8844);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        String strMo12356 = getDescriptor().mo12356();
        String string = Arrays.toString(enumArr);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strMo12356);
        sb.append(", must be one of ");
        sb.append(string);
        throw new SerializationException(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo12356() + '>';
    }
}
