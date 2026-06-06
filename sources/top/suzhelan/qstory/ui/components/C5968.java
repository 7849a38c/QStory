package top.suzhelan.qstory.ui.components;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.activity.compose.C0004;
import androidx.appcompat.app.C0108;
import androidx.compose.foundation.AbstractC1072;
import androidx.compose.foundation.layout.AbstractC0628;
import androidx.compose.foundation.layout.C0587;
import androidx.compose.foundation.layout.InterfaceC0635;
import androidx.compose.material3.AbstractC1168;
import androidx.compose.runtime.AbstractC1347;
import androidx.compose.runtime.AbstractC1390;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.ui.C2125;
import androidx.compose.ui.InterfaceC2129;
import androidx.compose.ui.draw.AbstractC1445;
import androidx.compose.ui.graphics.AbstractC1581;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.C2047;
import androidx.compose.ui.text.font.AbstractC1993;
import androidx.compose.ui.text.font.C1969;
import androidx.compose.ui.text.font.C1987;
import androidx.compose.ui.text.font.C1988;
import androidx.compose.ui.text.font.C1990;
import androidx.compose.ui.text.font.C1994;
import com.android.dx.io.Opcodes;
import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.C5175;
import kotlin.InterfaceC5167;
import p052.InterfaceC6539;
import p052.InterfaceC6547;
import p052.InterfaceC6554;
import p177.C7739;
import p177.C7741;
import p181.AbstractC7750;
import p193.C7816;
import p193.C7817;
import p196.C7834;
import p345.AbstractC8840;
import p345.C8843;
import p351.AbstractC8867;
import p351.C8866;
import p392.AbstractC9121;
import top.yukonga.miuix.kmp.basic.AbstractC6023;
import top.yukonga.miuix.kmp.basic.C6006;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.components.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5968 implements InterfaceC6547 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f16208;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f16209;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16210;

    public /* synthetic */ C5968(String str, C6006 c6006, C6006 c60062) {
        this.f16210 = 1;
        this.f16208 = str;
        this.f16209 = c6006;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        int i = this.f16210;
        Object obj4 = C1369.f3973;
        C5175 c5175 = C5175.f14739;
        Object obj5 = this.f16209;
        Object obj6 = this.f16208;
        switch (i) {
            case 0:
                List<String> list = (List) obj6;
                Object obj7 = (InterfaceC6554) obj5;
                InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540753812847611571L);
                ((C0587) obj).getClass();
                AbstractC3056.m6668(-3540753769897938611L);
                C1324 c1324 = (C1324) interfaceC1373;
                if (c1324.m2333(iIntValue & 1, (iIntValue & 17) != 16)) {
                    for (String str : list) {
                        C8866 c8866 = AbstractC8867.f25003;
                        AbstractC3056.m6668(-3540778414420283059L);
                        AbstractC1390 abstractC1390 = AbstractC8867.f25001;
                        AbstractC3056.m6668(-3540804888598695603L);
                        long j = ((C8866) c1324.m2373(abstractC1390)).f24989;
                        int i2 = 10;
                        long jM14668 = AbstractC9121.m14668(10);
                        InterfaceC2129 interfaceC2129M1970 = AbstractC1072.m1970(AbstractC1445.m2577(C2125.f6275, AbstractC7750.m13071(12.0f)), AbstractC8867.m14516(c1324), AbstractC1581.f4661);
                        AbstractC3056.m6668(-3540751888702262963L);
                        boolean zM2350 = c1324.m2350(obj7) | c1324.m2350(str);
                        Object objM2335 = c1324.m2335();
                        if (zM2350 || objM2335 == obj4) {
                            objM2335 = new C0004(obj7, i2, str);
                            c1324.m2376(objM2335);
                        }
                        AbstractC1168.m2015(str, AbstractC0628.m1427(AbstractC1072.m1978(interfaceC2129M1970, false, null, null, (InterfaceC6539) objM2335, 15), 16.0f, 8.0f), j, jM14668, null, 0L, null, 0L, 0, false, 0, 0, null, c1324, 24576, 262120);
                    }
                } else {
                    c1324.m2329();
                }
                break;
            case 1:
                String str2 = (String) obj6;
                C6006 c6006 = (C6006) obj5;
                InterfaceC1373 interfaceC13732 = (InterfaceC1373) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((InterfaceC0635) obj).getClass();
                C1324 c13242 = (C1324) interfaceC13732;
                if (c13242.m2333(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    c13242.m2382(-1158033922);
                    AbstractC6023.m11330(str2, null, c6006.f16427, ((C2031) ((AbstractC1347) ((C8843) c13242.m2373(AbstractC8840.f24930)).f24943).getValue()).f5983.f6056, C1988.f5871, 0L, 0L, 0, false, 0, 0, null, null, c13242, 1572864, 0, 262058);
                    c13242.m2367(false);
                    c13242.m2382(-1157594249);
                    c13242.m2367(false);
                } else {
                    c13242.m2329();
                }
                break;
            case 2:
                InterfaceC6554 interfaceC6554 = (InterfaceC6554) obj5;
                C7741 c7741 = (C7741) obj6;
                InterfaceC1373 interfaceC13733 = (InterfaceC1373) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                C1324 c13243 = (C1324) interfaceC13733;
                if (c13243.m2333(1 & iIntValue3, (iIntValue3 & 17) != 16)) {
                    Object objM23352 = c13243.m2335();
                    if (objM23352 == obj4) {
                        objM23352 = new C7739();
                        c13243.m2376(objM23352);
                    }
                    C7739 c7739 = (C7739) objM23352;
                    c7739.f21015.clear();
                    interfaceC6554.invoke(c7739);
                    c7739.m13063(c7741, c13243, 0);
                } else {
                    c13243.m2329();
                }
                break;
            default:
                Spannable spannable = (Spannable) obj6;
                C7817 c7817 = (C7817) obj5;
                C2047 c2047 = (C2047) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int iIntValue5 = ((Integer) obj3).intValue();
                AbstractC1993 abstractC1993 = c2047.f6052;
                C1988 c1988 = c2047.f6055;
                if (c1988 == null) {
                    c1988 = C1988.f5875;
                }
                C1990 c1990 = c2047.f6054;
                int i3 = c1990 != null ? c1990.f5879 : 0;
                C1987 c1987 = c2047.f6053;
                int i4 = c1987 != null ? c1987.f5869 : Opcodes.MAX_VALUE;
                C7816 c7816 = c7817.f21361;
                C1969 c1969M3693 = ((C1994) c7816.f21352).m3693(abstractC1993, c1988, i3, i4);
                if (c1969M3693 instanceof C1969) {
                    Object obj8 = c1969M3693.f5851;
                    obj8.getClass();
                    typeface = (Typeface) obj8;
                } else {
                    C0108 c0108 = new C0108(c1969M3693, c7816.f21351);
                    c7816.f21351 = c0108;
                    Object obj9 = c0108.f318;
                    obj9.getClass();
                    typeface = (Typeface) obj9;
                }
                spannable.setSpan(new C7834(typeface, 1), iIntValue4, iIntValue5, 33);
                break;
        }
        return c5175;
    }

    public /* synthetic */ C5968(Object obj, InterfaceC5167 interfaceC5167, int i) {
        this.f16210 = i;
        this.f16208 = obj;
        this.f16209 = interfaceC5167;
    }

    public /* synthetic */ C5968(InterfaceC6554 interfaceC6554, C7741 c7741) {
        this.f16210 = 2;
        this.f16209 = interfaceC6554;
        this.f16208 = c7741;
    }
}
