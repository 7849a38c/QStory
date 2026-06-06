package androidx.compose.foundation;

import androidx.compose.foundation.layout.AbstractC0619;
import androidx.compose.foundation.layout.AbstractC0628;
import androidx.compose.foundation.layout.AbstractC0633;
import androidx.compose.foundation.layout.AbstractC0658;
import androidx.compose.foundation.layout.C0634;
import androidx.compose.foundation.layout.C0638;
import androidx.compose.foundation.layout.C0655;
import androidx.compose.foundation.layout.C0660;
import androidx.compose.foundation.layout.InterfaceC0635;
import androidx.compose.foundation.layout.InterfaceC0664;
import androidx.compose.foundation.lazy.AbstractC0759;
import androidx.compose.material3.AbstractC1168;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1353;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1253;
import androidx.compose.ui.AbstractC2120;
import androidx.compose.ui.C2115;
import androidx.compose.ui.C2119;
import androidx.compose.ui.C2125;
import androidx.compose.ui.InterfaceC2129;
import androidx.compose.ui.input.nestedscroll.AbstractC1617;
import androidx.compose.ui.node.C1765;
import androidx.compose.ui.node.InterfaceC1784;
import androidx.compose.ui.platform.InterfaceC1873;
import androidx.recyclerview.widget.AbstractC2501;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.window.area.C2558;
import com.bumptech.glide.AbstractC3056;
import io.ktor.util.C4206;
import kotlin.C5175;
import kotlin.text.AbstractC5143;
import kotlinx.coroutines.sync.C5379;
import kotlinx.coroutines.sync.C5384;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import p052.InterfaceC6539;
import p052.InterfaceC6547;
import p052.InterfaceC6554;
import p273.AbstractC8336;
import p351.AbstractC8867;
import p354.C8883;
import p354.C8884;
import p354.C8886;
import p392.AbstractC9121;
import top.suzhelan.qstory.ui.components.C5959;
import top.yukonga.miuix.kmp.basic.C6017;
import top.yukonga.miuix.kmp.extra.AbstractC6033;
import top.yukonga.miuix.kmp.utils.AbstractC6056;

/* JADX INFO: renamed from: androidx.compose.foundation.飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1093 implements InterfaceC6547 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f3221;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f3222;

    public /* synthetic */ C1093(Object obj, int i) {
        this.f3222 = i;
        this.f3221 = obj;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f3222;
        int i2 = 2;
        C1353 c1353 = C1369.f3973;
        int i3 = 18;
        C2125 c2125 = C2125.f6275;
        char c = 1;
        C5175 c5175 = C5175.f14739;
        Object obj4 = this.f3221;
        switch (i) {
            case 0:
                ((Integer) obj3).getClass();
                C1324 c1324 = (C1324) ((InterfaceC1373) obj2);
                c1324.m2382(-353972293);
                ((InterfaceC1016) obj4).getClass();
                c1324.m2382(1257603829);
                c1324.m2367(false);
                boolean zM2350 = c1324.m2350(C1086.f3212);
                Object objM2335 = c1324.m2335();
                if (zM2350 || objM2335 == c1353) {
                    objM2335 = new C1096();
                    c1324.m2376(objM2335);
                }
                C1096 c1096 = (C1096) objM2335;
                c1324.m2367(false);
                return c1096;
            case 1:
                ((C1067) obj4).invoke((Throwable) obj);
                return c5175;
            case 2:
                C5379 c5379 = (C5379) obj4;
                C5379.f14991.set(c5379, null);
                c5379.m10428(null);
                return c5175;
            case 3:
                ((C5384) obj4).m10434();
                return c5175;
            case 4:
                C6017 c6017 = (C6017) obj4;
                InterfaceC0664 interfaceC0664 = (InterfaceC0664) obj;
                InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540804360317718195L);
                interfaceC0664.getClass();
                AbstractC3056.m6668(-3540807036082343603L);
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((C1324) interfaceC1373).m2350(interfaceC0664) ? 4 : 2;
                }
                C1324 c13242 = (C1324) interfaceC1373;
                if (c13242.m2333(iIntValue & 1, (iIntValue & 19) != 18)) {
                    InterfaceC2129 interfaceC2129M1428 = AbstractC0628.m1428(AbstractC1617.m2980(AbstractC6056.m11359(AbstractC0619.f1723), c6017.f16443, null), 16.0f, 0.0f, 2);
                    AbstractC3056.m6668(-3540805245080981171L);
                    Object objM23352 = c13242.m2335();
                    if (objM23352 == c1353) {
                        objM23352 = new C4206(22);
                        c13242.m2376(objM23352);
                    }
                    AbstractC0759.m1559(((iIntValue << 6) & 896) | 805306368, 506, null, null, null, interfaceC0664, null, c13242, null, interfaceC2129M1428, (InterfaceC6554) objM23352, false);
                } else {
                    c13242.m2329();
                }
                return c5175;
            case 5:
                InterfaceC1873 interfaceC1873 = (InterfaceC1873) obj4;
                InterfaceC1373 interfaceC13732 = (InterfaceC1373) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540801005948260019L);
                ((InterfaceC0635) obj).getClass();
                AbstractC3056.m6668(-3540805717527383731L);
                C1324 c13243 = (C1324) interfaceC13732;
                if (c13243.m2333(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strM6668 = AbstractC3056.m6668(-3540809003177365171L);
                    AbstractC3056.m6668(-3540805245080981171L);
                    boolean zM2368 = c13243.m2368(interfaceC1873);
                    Object objM23353 = c13243.m2335();
                    if (zM2368 || objM23353 == c1353) {
                        objM23353 = new C5959(interfaceC1873, i);
                        c13243.m2376(objM23353);
                    }
                    AbstractC6033.m11345(strM6668, (InterfaceC6539) objM23353, c13243, 6);
                    String strM66682 = AbstractC3056.m6668(-3540548994447199923L);
                    AbstractC3056.m6668(-3540805245080981171L);
                    boolean zM23682 = c13243.m2368(interfaceC1873);
                    Object objM23354 = c13243.m2335();
                    if (zM23682 || objM23354 == c1353) {
                        objM23354 = new C5959(interfaceC1873, z ? 1 : 0);
                        c13243.m2376(objM23354);
                    }
                    AbstractC6033.m11345(strM66682, (InterfaceC6539) objM23354, c13243, 6);
                    String strM66683 = AbstractC3056.m6668(-3540809514278473395L);
                    AbstractC3056.m6668(-3540805245080981171L);
                    boolean zM23683 = c13243.m2368(interfaceC1873);
                    Object objM23355 = c13243.m2335();
                    if (zM23683 || objM23355 == c1353) {
                        objM23355 = new C5959(interfaceC1873, c == true ? 1 : 0);
                        c13243.m2376(objM23355);
                    }
                    AbstractC6033.m11345(strM66683, (InterfaceC6539) objM23355, c13243, 6);
                    String strM66684 = AbstractC3056.m6668(-3540425642986458803L);
                    AbstractC3056.m6668(-3540805245080981171L);
                    Object objM23356 = c13243.m2335();
                    if (objM23356 == c1353) {
                        objM23356 = new C2558(i3);
                        c13243.m2376(objM23356);
                    }
                    AbstractC6033.m11345(strM66684, (InterfaceC6539) objM23356, c13243, 805306374);
                    String strM66685 = AbstractC3056.m6668(-3540425621511622323L);
                    AbstractC3056.m6668(-3540805245080981171L);
                    Object objM23357 = c13243.m2335();
                    if (objM23357 == c1353) {
                        objM23357 = new C2558(19);
                        c13243.m2376(objM23357);
                    }
                    AbstractC6033.m11345(strM66685, (InterfaceC6539) objM23357, c13243, 805306374);
                    String strM66686 = AbstractC3056.m6668(-3540809471328800435L);
                    AbstractC3056.m6668(-3540805245080981171L);
                    boolean zM23684 = c13243.m2368(interfaceC1873);
                    Object objM23358 = c13243.m2335();
                    if (zM23684 || objM23358 == c1353) {
                        objM23358 = new C5959(interfaceC1873, i2);
                        c13243.m2376(objM23358);
                    }
                    AbstractC6033.m11345(strM66686, (InterfaceC6539) objM23358, c13243, 6);
                } else {
                    c13243.m2329();
                }
                return c5175;
            case 6:
                C8884 c8884 = (C8884) obj4;
                InterfaceC1373 interfaceC13733 = (InterfaceC1373) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540744823481061043L);
                ((C0634) obj).getClass();
                AbstractC3056.m6668(-3540744707516944051L);
                C1324 c13244 = (C1324) interfaceC13733;
                if (c13244.m2333(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String groupName = c8884.f25045.getGroupName();
                    AbstractC3056.m6668(-3540423821920325299L);
                    groupName.getClass();
                    AbstractC1168.m2015(groupName, AbstractC0628.m1427(c2125, 20.0f, 14.0f), AbstractC8867.m14514(c13244), AbstractC9121.m14668(14), null, 0L, null, 0L, 0, false, 0, 0, null, c13244, 24624, 262120);
                } else {
                    c13244.m2329();
                }
                return c5175;
            case 7:
                C8886 c8886 = (C8886) obj4;
                InterfaceC1373 interfaceC13734 = (InterfaceC1373) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540744823481061043L);
                ((C0634) obj).getClass();
                AbstractC3056.m6668(-3540747945922285235L);
                C1324 c13245 = (C1324) interfaceC13734;
                if (c13245.m2333(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    InterfaceC2129 interfaceC2129M1427 = AbstractC0628.m1427(AbstractC0619.m1374(c2125, 1.0f), 20.0f, 16.0f);
                    C2115 c2115 = C2119.f6260;
                    AbstractC3056.m6668(-3540799760407744179L);
                    C0660 c0660M1450 = AbstractC0658.m1450(AbstractC0628.f1765, c2115, c13245, 48);
                    AbstractC3056.m6668(-3540792836920463027L);
                    int iHashCode = Long.hashCode(c13245.f3836);
                    C1253 c1253M2371 = c13245.m2371();
                    InterfaceC2129 interfaceC2129M3851 = AbstractC2120.m3851(c13245, interfaceC2129M1427);
                    InterfaceC1784.f5221.getClass();
                    InterfaceC6539 interfaceC6539 = C1765.f5184;
                    AbstractC3056.m6668(-3540793562769936051L);
                    c13245.m2386();
                    if (c13245.f3837) {
                        c13245.m2370(interfaceC6539);
                    } else {
                        c13245.m2380();
                    }
                    AbstractC1367.m2464(c13245, c0660M1450, C1765.f5180);
                    AbstractC1367.m2464(c13245, c1253M2371, C1765.f5181);
                    AbstractC1367.m2464(c13245, Integer.valueOf(iHashCode), C1765.f5187);
                    AbstractC1367.m2472(c13245, C1765.f5186);
                    AbstractC1367.m2464(c13245, interfaceC2129M3851, C1765.f5182);
                    AbstractC3056.m6668(-3540802612266028723L);
                    AbstractC3056.m6668(-3540748435548556979L);
                    String itemName = c8886.f25049.getItemName();
                    AbstractC3056.m6668(-3540420871277792947L);
                    itemName.getClass();
                    AbstractC1168.m2015(itemName, new C0655(1.0f, true), AbstractC8867.m14514(c13245), AbstractC9121.m14668(17), null, 0L, null, 0L, 0, false, 0, 0, null, c13245, 24576, 262120);
                    AbstractC1168.m2015(AbstractC3056.m6668(-3540507998984359603L), null, AbstractC8867.m14514(c13245), AbstractC9121.m14668(18), null, 0L, null, 0L, 0, false, 0, 0, null, c13245, 24582, 262122);
                    c13245.m2367(true);
                } else {
                    c13245.m2329();
                }
                return c5175;
            case 8:
                OtherViewItemInfo otherViewItemInfo = ((C8883) obj4).f25043;
                InterfaceC1373 interfaceC13735 = (InterfaceC1373) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540744823481061043L);
                ((C0634) obj).getClass();
                AbstractC3056.m6668(-3540750351103970995L);
                C1324 c13246 = (C1324) interfaceC13735;
                if (c13246.m2333(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    InterfaceC2129 interfaceC2129M14272 = AbstractC0628.m1427(AbstractC0619.m1374(c2125, 1.0f), 20.0f, 16.0f);
                    AbstractC3056.m6668(-3540796135455346355L);
                    C0638 c0638M1439 = AbstractC0633.m1439(AbstractC0628.f1763, C2119.f6258, c13246, 0);
                    AbstractC3056.m6668(-3540792836920463027L);
                    int iHashCode2 = Long.hashCode(c13246.f3836);
                    C1253 c1253M23712 = c13246.m2371();
                    InterfaceC2129 interfaceC2129M38512 = AbstractC2120.m3851(c13246, interfaceC2129M14272);
                    InterfaceC1784.f5221.getClass();
                    InterfaceC6539 interfaceC65392 = C1765.f5184;
                    AbstractC3056.m6668(-3540793562769936051L);
                    c13246.m2386();
                    if (c13246.f3837) {
                        c13246.m2370(interfaceC65392);
                    } else {
                        c13246.m2380();
                    }
                    AbstractC1367.m2464(c13246, c0638M1439, C1765.f5180);
                    AbstractC1367.m2464(c13246, c1253M23712, C1765.f5181);
                    AbstractC1367.m2464(c13246, Integer.valueOf(iHashCode2), C1765.f5187);
                    AbstractC1367.m2472(c13246, C1765.f5186);
                    AbstractC1367.m2464(c13246, interfaceC2129M38512, C1765.f5182);
                    AbstractC3056.m6668(-3540796766815538867L);
                    AbstractC3056.m6668(-3540748654591889075L);
                    String leftText = otherViewItemInfo.getLeftText();
                    AbstractC3056.m6668(-3540748976714436275L);
                    leftText.getClass();
                    AbstractC1168.m2015(leftText, null, AbstractC8867.m14514(c13246), AbstractC9121.m14668(17), null, 0L, null, 0L, 0, false, 0, 0, null, c13246, 24576, 262122);
                    String tips = otherViewItemInfo.getTips();
                    if (tips == null || AbstractC5143.m10164(tips)) {
                        c13246.m2382(687715121);
                        c13246.m2367(false);
                    } else {
                        c13246.m2382(687490774);
                        AbstractC3056.m6668(-3540748903699992243L);
                        AbstractC1168.m2015(tips, AbstractC0628.m1425(c2125, 0.0f, 2.0f, 0.0f, 13), AbstractC8867.m14513(c13246), AbstractC9121.m14668(13), null, 0L, null, 0L, 0, false, 0, 0, null, c13246, 24624, 262120);
                        c13246.m2367(false);
                    }
                    c13246.m2367(true);
                } else {
                    c13246.m2329();
                }
                return c5175;
            default:
                AbstractC8336 abstractC8336 = (AbstractC8336) obj4;
                GridLayoutManager gridLayoutManager = (GridLayoutManager) obj;
                AbstractC2501 abstractC2501 = (AbstractC2501) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                gridLayoutManager.getClass();
                abstractC2501.getClass();
                int iMo4782 = abstractC8336.mo4782(iIntValue6);
                int iMo4950 = (abstractC8336.f23001.get(iMo4782) == null && abstractC8336.f23000.get(iMo4782) == null) ? abstractC2501.mo4950(iIntValue6) : gridLayoutManager.f7141;
                return Integer.valueOf(iMo4950);
        }
    }

    public /* synthetic */ C1093(Object obj, int i, Object obj2) {
        this.f3222 = i;
        this.f3221 = obj;
    }
}
