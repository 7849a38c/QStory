package kotlin.text;

import java.io.IOException;
import kotlin.C5175;
import kotlin.reflect.jvm.internal.AbstractC5061;
import net.bytebuddy.pool.TypePool;
import okhttp3.internal.http2.ErrorCode;
import p022.C6273;
import p052.InterfaceC6539;
import p087.C7104;
import p091.C7194;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlin.text.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5148 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f14700;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f14701;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f14702;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f14703 = 2;

    public /* synthetic */ C5148(int i, String str, C7104 c7104) {
        this.f14701 = i;
        this.f14702 = str;
        this.f14700 = c7104;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f14703;
        Object obj = this.f14700;
        Object obj2 = this.f14702;
        int i2 = this.f14701;
        switch (i) {
            case 0:
                return ((Regex) obj2).find((CharSequence) obj, i2);
            case 1:
                C6273 c6273 = (C6273) obj2;
                ErrorCode errorCode = (ErrorCode) obj;
                try {
                    errorCode.getClass();
                    c6273.f17304.m11765(i2, errorCode);
                    break;
                } catch (IOException e) {
                    ErrorCode errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    c6273.m11780(errorCode2, errorCode2, e);
                }
                return C5175.f14739;
            default:
                String str = (String) obj2;
                C7104 c7104 = (C7104) obj;
                InterfaceC7187[] interfaceC7187Arr = new InterfaceC7187[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    interfaceC7187Arr[i3] = AbstractC5061.m10032(str + TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH + c7104.f19071[i3], C7194.f19213, new InterfaceC7187[0]);
                }
                return interfaceC7187Arr;
        }
    }

    public /* synthetic */ C5148(Regex regex, CharSequence charSequence, int i) {
        this.f14702 = regex;
        this.f14700 = charSequence;
        this.f14701 = i;
    }

    public /* synthetic */ C5148(C6273 c6273, int i, ErrorCode errorCode) {
        this.f14702 = c6273;
        this.f14701 = i;
        this.f14700 = errorCode;
    }
}
