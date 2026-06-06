package androidx.compose.foundation.text;

import android.content.res.Resources;
import androidx.compose.foundation.AbstractC1072;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.layout.AbstractC0619;
import androidx.compose.foundation.layout.AbstractC0628;
import androidx.compose.foundation.layout.AbstractC0633;
import androidx.compose.foundation.layout.AbstractC0643;
import androidx.compose.foundation.layout.AbstractC0658;
import androidx.compose.foundation.layout.C0616;
import androidx.compose.foundation.layout.C0630;
import androidx.compose.foundation.layout.C0638;
import androidx.compose.foundation.layout.C0649;
import androidx.compose.foundation.layout.C0660;
import androidx.compose.foundation.layout.InterfaceC0635;
import androidx.compose.foundation.layout.InterfaceC0659;
import androidx.compose.foundation.layout.InterfaceC0664;
import androidx.compose.foundation.lazy.C0745;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1253;
import androidx.compose.ui.AbstractC2120;
import androidx.compose.ui.C2115;
import androidx.compose.ui.C2116;
import androidx.compose.ui.C2119;
import androidx.compose.ui.C2125;
import androidx.compose.ui.InterfaceC2129;
import androidx.compose.ui.graphics.AbstractC1581;
import androidx.compose.ui.graphics.C1599;
import androidx.compose.ui.node.C1765;
import androidx.compose.ui.node.InterfaceC1784;
import androidx.compose.ui.platform.AbstractC1835;
import androidx.compose.ui.text.font.C1988;
import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.client.plugins.AbstractC3931;
import io.ktor.client.plugins.C3923;
import io.ktor.client.statement.AbstractC3945;
import java.text.SimpleDateFormat;
import kotlin.C5175;
import lin.xposed.BuildConfig;
import lin.xposed.hook.javaplugin.api.QQNTPluginMethod;
import p007.AbstractC6133;
import p052.InterfaceC6539;
import p052.InterfaceC6547;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p088.C7148;
import p177.AbstractC7738;
import p177.C7741;
import p241.C8135;
import p241.InterfaceC8136;
import p325.AbstractC8750;
import p325.AbstractC8754;
import p392.AbstractC9121;
import p400.InterfaceC9153;
import top.suzhelan.qstory.ui.components.AbstractC5957;
import top.yukonga.miuix.kmp.basic.AbstractC6018;
import top.yukonga.miuix.kmp.basic.AbstractC6023;
import top.yukonga.miuix.kmp.extra.AbstractC6033;

/* JADX INFO: renamed from: androidx.compose.foundation.text.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0984 implements InterfaceC6547 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2857;

    public /* synthetic */ C0984(int i) {
        this.f2857 = i;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f2857;
        C2125 c2125 = C2125.f6275;
        C5175 c5175 = C5175.f14739;
        switch (i) {
            case 0:
                InterfaceC6550 interfaceC6550 = (InterfaceC6550) obj;
                InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((C1324) interfaceC1373).m2368(interfaceC6550) ? 4 : 2;
                }
                C1324 c1324 = (C1324) interfaceC1373;
                if (!c1324.m2333(iIntValue & 1, (iIntValue & 19) != 18)) {
                    c1324.m2329();
                } else {
                    interfaceC6550.invoke(c1324, Integer.valueOf(iIntValue & 14));
                }
                break;
            case 1:
                Throwable th = (Throwable) obj3;
                ((C3923) obj).getClass();
                ((C8135) obj2).getClass();
                th.getClass();
                InterfaceC9153 interfaceC9153 = AbstractC3931.f12144;
                Throwable thM1139 = AbstractC0455.m1139(th);
                break;
            case 2:
                AbstractC3945 abstractC3945 = (AbstractC3945) obj3;
                ((C3923) obj).getClass();
                ((InterfaceC8136) obj2).getClass();
                abstractC3945.getClass();
                int i2 = abstractC3945.m8337().f22359;
                break;
            case 3:
                InterfaceC1373 interfaceC13732 = (InterfaceC1373) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540565040445017779L);
                ((InterfaceC0664) obj).getClass();
                AbstractC3056.m6668(-3540798815514939059L);
                C1324 c13242 = (C1324) interfaceC13732;
                if (!c13242.m2333(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    c13242.m2329();
                } else {
                    AbstractC5957.m11281(c13242, 0);
                }
                break;
            case 4:
                InterfaceC1373 interfaceC13733 = (InterfaceC1373) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540800258623950515L);
                ((C0745) obj).getClass();
                AbstractC3056.m6668(-3540800194199441075L);
                C1324 c13243 = (C1324) interfaceC13733;
                if (!c13243.m2333(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    c13243.m2329();
                } else {
                    InterfaceC2129 interfaceC2129M1428 = AbstractC0628.m1428(c2125, 0.0f, 16.0f, 1);
                    C0649 c0649 = new C0649(16.0f, new C0630());
                    C2116 c2116 = C2119.f6257;
                    AbstractC3056.m6668(-3540796135455346355L);
                    C0638 c0638M1439 = AbstractC0633.m1439(c0649, c2116, c13243, 54);
                    AbstractC3056.m6668(-3540792836920463027L);
                    int iHashCode = Long.hashCode(c13243.f3836);
                    C1253 c1253M2371 = c13243.m2371();
                    InterfaceC2129 interfaceC2129M3851 = AbstractC2120.m3851(c13243, interfaceC2129M1428);
                    InterfaceC1784.f5221.getClass();
                    InterfaceC6539 interfaceC6539 = C1765.f5184;
                    AbstractC3056.m6668(-3540793562769936051L);
                    c13243.m2386();
                    if (c13243.f3837) {
                        c13243.m2370(interfaceC6539);
                    } else {
                        c13243.m2380();
                    }
                    AbstractC1367.m2464(c13243, c0638M1439, C1765.f5180);
                    AbstractC1367.m2464(c13243, c1253M2371, C1765.f5181);
                    AbstractC1367.m2464(c13243, Integer.valueOf(iHashCode), C1765.f5187);
                    AbstractC1367.m2472(c13243, C1765.f5186);
                    AbstractC1367.m2464(c13243, interfaceC2129M3851, C1765.f5182);
                    AbstractC3056.m6668(-3540796766815538867L);
                    AbstractC3056.m6668(-3540801194926821043L);
                    AbstractC5957.m11282(c13243, 0);
                    AbstractC5957.m11280(c13243, 0);
                    c13243.m2367(true);
                }
                break;
            case 5:
                InterfaceC1373 interfaceC13734 = (InterfaceC1373) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                AbstractC3056.m6668(-3540801005948260019L);
                ((InterfaceC0635) obj).getClass();
                AbstractC3056.m6668(-3540799326616047283L);
                C1324 c13244 = (C1324) interfaceC13734;
                if (!c13244.m2333(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    c13244.m2329();
                } else {
                    InterfaceC2129 interfaceC2129M1427 = AbstractC0628.m1427(AbstractC0619.m1374(c2125, 1.0f), 20.0f, 24.0f);
                    C2115 c2115 = C2119.f6260;
                    AbstractC3056.m6668(-3540799760407744179L);
                    C0660 c0660M1450 = AbstractC0658.m1450(AbstractC0628.f1765, c2115, c13244, 48);
                    AbstractC3056.m6668(-3540792836920463027L);
                    int iHashCode2 = Long.hashCode(c13244.f3836);
                    C1253 c1253M23712 = c13244.m2371();
                    InterfaceC2129 interfaceC2129M38512 = AbstractC2120.m3851(c13244, interfaceC2129M1427);
                    InterfaceC1784.f5221.getClass();
                    InterfaceC6539 interfaceC65392 = C1765.f5184;
                    AbstractC3056.m6668(-3540793562769936051L);
                    c13244.m2386();
                    if (c13244.f3837) {
                        c13244.m2370(interfaceC65392);
                    } else {
                        c13244.m2380();
                    }
                    InterfaceC6550 interfaceC65502 = C1765.f5180;
                    AbstractC1367.m2464(c13244, c0660M1450, interfaceC65502);
                    InterfaceC6550 interfaceC65503 = C1765.f5181;
                    AbstractC1367.m2464(c13244, c1253M23712, interfaceC65503);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    InterfaceC6550 interfaceC65504 = C1765.f5187;
                    AbstractC1367.m2464(c13244, numValueOf, interfaceC65504);
                    InterfaceC6554 interfaceC6554 = C1765.f5186;
                    AbstractC1367.m2472(c13244, interfaceC6554);
                    InterfaceC6550 interfaceC65505 = C1765.f5182;
                    AbstractC1367.m2464(c13244, interfaceC2129M38512, interfaceC65505);
                    AbstractC3056.m6668(-3540802612266028723L);
                    AbstractC3056.m6668(-3540802483417009843L);
                    AbstractC6018.m11322(AbstractC3055.m6638(c13244, R.mipmap.ic_launcher_round), AbstractC0619.m1369(c2125, 64.0f), C1599.f4696, c13244, 3512);
                    InterfaceC2129 interfaceC2129M1425 = AbstractC0628.m1425(c2125, 20.0f, 0.0f, 0.0f, 14);
                    AbstractC3056.m6668(-3540796135455346355L);
                    C0638 c0638M14392 = AbstractC0633.m1439(AbstractC0628.f1763, C2119.f6258, c13244, 0);
                    AbstractC3056.m6668(-3540792836920463027L);
                    int iHashCode3 = Long.hashCode(c13244.f3836);
                    C1253 c1253M23713 = c13244.m2371();
                    InterfaceC2129 interfaceC2129M38513 = AbstractC2120.m3851(c13244, interfaceC2129M1425);
                    AbstractC3056.m6668(-3540793562769936051L);
                    c13244.m2386();
                    if (c13244.f3837) {
                        c13244.m2370(interfaceC65392);
                    } else {
                        c13244.m2380();
                    }
                    AbstractC1367.m2464(c13244, c0638M14392, interfaceC65502);
                    AbstractC1367.m2464(c13244, c1253M23713, interfaceC65503);
                    AbstractC1367.m2464(c13244, Integer.valueOf(iHashCode3), interfaceC65504);
                    AbstractC1367.m2472(c13244, interfaceC6554);
                    AbstractC1367.m2464(c13244, interfaceC2129M38513, interfaceC65505);
                    AbstractC3056.m6668(-3540796766815538867L);
                    AbstractC3056.m6668(-3540802775474785971L);
                    AbstractC6023.m11330(((Resources) c13244.m2373(AbstractC1835.f5334)).getString(R.string.module_name), null, 0L, AbstractC9121.m14668(30), C1988.f5870, 0L, 0L, 0, false, 0, 0, null, null, c13244, 1597440, 0, 262062);
                    AbstractC0628.m1413(c13244, AbstractC0619.m1373(c2125, 5.0f));
                    AbstractC6023.m11330(AbstractC3056.m6668(-3540803458374586035L), null, 0L, AbstractC9121.m14668(14), null, 0L, 0L, 0, false, 0, 0, null, null, c13244, 24582, 0, 262126);
                    AbstractC0628.m1413(c13244, AbstractC0619.m1373(c2125, 5.0f));
                    AbstractC6023.m11330(AbstractC3056.m6668(-3540803402540011187L) + new SimpleDateFormat(AbstractC3056.m6668(-3540437918002990771L)).format(Long.valueOf(BuildConfig.BUILD_TIME)) + ')', null, 0L, AbstractC9121.m14668(14), null, 0L, 0L, 0, false, 0, 0, null, null, c13244, 24576, 0, 262126);
                    c13244.m2367(true);
                    c13244.m2367(true);
                }
                break;
            case 6:
                InterfaceC1373 interfaceC13735 = (InterfaceC1373) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((InterfaceC0659) obj).getClass();
                C1324 c13245 = (C1324) interfaceC13735;
                if (!c13245.m2333(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    c13245.m2329();
                }
                break;
            case 7:
                InterfaceC0659 interfaceC0659 = (InterfaceC0659) obj;
                InterfaceC1373 interfaceC13736 = (InterfaceC1373) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                interfaceC0659.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((C1324) interfaceC13736).m2350(interfaceC0659) ? 4 : 2;
                }
                C1324 c13246 = (C1324) interfaceC13736;
                if (!c13246.m2333(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    c13246.m2329();
                } else {
                    InterfaceC2129 interfaceC2129Mo1356 = interfaceC0659.mo1356(interfaceC0659.mo1357(AbstractC0628.m1425(c2125, 0.0f, 0.0f, 8.0f, 11)), false);
                    C0660 c0660M14502 = AbstractC0658.m1450(AbstractC0628.f1765, C2119.f6261, c13246, 0);
                    int iHashCode4 = Long.hashCode(c13246.f3836);
                    C1253 c1253M23714 = c13246.m2371();
                    InterfaceC2129 interfaceC2129M38514 = AbstractC2120.m3851(c13246, interfaceC2129Mo1356);
                    InterfaceC1784.f5221.getClass();
                    InterfaceC6539 interfaceC65393 = C1765.f5184;
                    c13246.m2386();
                    if (c13246.f3837) {
                        c13246.m2370(interfaceC65393);
                    } else {
                        c13246.m2380();
                    }
                    AbstractC1367.m2464(c13246, c0660M14502, C1765.f5180);
                    AbstractC1367.m2464(c13246, c1253M23714, C1765.f5181);
                    AbstractC1367.m2483(c13246, Integer.valueOf(iHashCode4), C1765.f5187);
                    AbstractC1367.m2472(c13246, C1765.f5186);
                    AbstractC1367.m2464(c13246, interfaceC2129M38514, C1765.f5182);
                    AbstractC6033.f16513.invoke(C0616.f1718, c13246, 6);
                    c13246.m2367(true);
                    AbstractC6033.m11344(interfaceC0659, c13246, iIntValue6 & 14);
                }
                break;
            case 8:
                C7741 c7741 = (C7741) obj;
                InterfaceC1373 interfaceC13737 = (InterfaceC1373) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((C1324) interfaceC13737).m2350(c7741) ? 4 : 2;
                }
                C1324 c13247 = (C1324) interfaceC13737;
                if (!c13247.m2333(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    c13247.m2329();
                } else {
                    AbstractC0643.m1444(AbstractC1072.m1970(AbstractC0619.m1373(AbstractC0619.m1374(AbstractC0628.m1428(c2125, 0.0f, AbstractC7738.f21011, 1), 1.0f), AbstractC7738.f21004), c7741.f21022, AbstractC1581.f4661), c13247, 0);
                }
                break;
            case 9:
                String str = (String) obj;
                String str2 = (String) obj2;
                C7148 c7148 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str);
                str2.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c7148.getClass();
                AbstractC8750.m14414().putInt(str, str2, AbstractC8754.m14419(c7148, AbstractC3056.m6668(-3540425582856916659L)));
                break;
            case 10:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                C7148 c71482 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str3);
                str4.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71482.getClass();
                AbstractC8750.m14414().putDouble(str3, str4, AbstractC8754.m14421(c71482, AbstractC3056.m6668(-3540425582856916659L)));
                break;
            case 11:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                C7148 c71483 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str5);
                str6.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71483.getClass();
                AbstractC8750.m14414().putString(str5, str6, AbstractC3056.m6713(c71483, AbstractC3056.m6668(-3540425582856916659L)));
                break;
            case 12:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                C7148 c71484 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str7);
                str8.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71484.getClass();
                AbstractC8750.m14414().putLong(str7, str8, AbstractC8754.m14427(c71484, AbstractC3056.m6668(-3540425582856916659L)));
                break;
            case 13:
                String str9 = (String) obj;
                String str10 = (String) obj2;
                C7148 c71485 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str9);
                str10.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71485.getClass();
                AbstractC8750.m14414().putFloat(str9, str10, AbstractC8754.m14420(c71485, AbstractC3056.m6668(-3540425582856916659L)));
                break;
            case 14:
                String str11 = (String) obj;
                String str12 = (String) obj2;
                C7148 c71486 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str11);
                str12.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71486.getClass();
                break;
            case 15:
                String str13 = (String) obj;
                String str14 = (String) obj2;
                C7148 c71487 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str13);
                str14.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71487.getClass();
                QQNTPluginMethod qQNTPluginMethodM14414 = AbstractC8750.m14414();
                Boolean boolM14422 = AbstractC8754.m14422(c71487, AbstractC3056.m6668(-3540535774537862835L));
                break;
            case 16:
                String str15 = (String) obj;
                String str16 = (String) obj2;
                C7148 c71488 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str15);
                str16.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71488.getClass();
                break;
            case 17:
                String str17 = (String) obj;
                String str18 = (String) obj2;
                C7148 c71489 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str17);
                str18.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c71489.getClass();
                break;
            case 18:
                String str19 = (String) obj;
                String str20 = (String) obj2;
                C7148 c714810 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str19);
                str20.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c714810.getClass();
                break;
            case 19:
                String str21 = (String) obj;
                String str22 = (String) obj2;
                C7148 c714811 = (C7148) obj3;
                AbstractC6133.m11546(-3540541499729268403L, -3540535808897601203L, str21);
                str22.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                c714811.getClass();
                QQNTPluginMethod qQNTPluginMethodM144142 = AbstractC8750.m14414();
                Boolean boolM144222 = AbstractC8754.m14422(c714811, AbstractC3056.m6668(-3540425582856916659L));
                qQNTPluginMethodM144142.putBoolean(str21, str22, boolM144222 != null ? boolM144222.booleanValue() : false);
                break;
            case 20:
                String str23 = (String) obj;
                String str24 = (String) obj2;
                String str25 = (String) obj3;
                AbstractC6133.m11546(-3540639884545117875L, -3540550231397781171L, str23);
                str24.getClass();
                AbstractC3056.m6668(-3540540224123981491L);
                str25.getClass();
                AbstractC8750.m14414().sendFile(str23, str24, str25);
                break;
            case 21:
                String str26 = (String) obj;
                String str27 = (String) obj2;
                String str28 = (String) obj3;
                AbstractC6133.m11546(-3540639884545117875L, -3540550231397781171L, str26);
                str27.getClass();
                AbstractC3056.m6668(-3540540224123981491L);
                str28.getClass();
                AbstractC8750.m14414().sendVoice(str26, str27, str28);
                break;
            case 22:
                String str29 = (String) obj;
                String str30 = (String) obj2;
                String str31 = (String) obj3;
                AbstractC6133.m11546(-3540639884545117875L, -3540550231397781171L, str29);
                str30.getClass();
                AbstractC3056.m6668(-3540540224123981491L);
                str31.getClass();
                AbstractC8750.m14414().sendPic(str29, str30, str31);
                break;
            case 23:
                String str32 = (String) obj;
                String str33 = (String) obj2;
                String str34 = (String) obj3;
                AbstractC6133.m11546(-3540639884545117875L, -3540550231397781171L, str32);
                str33.getClass();
                AbstractC3056.m6668(-3540513019801128627L);
                str34.getClass();
                AbstractC8750.m14414().sendMsg(str32, str33, str34);
                break;
            case 24:
                String str35 = (String) obj;
                String str36 = (String) obj2;
                String str37 = (String) obj3;
                AbstractC6133.m11546(-3540639884545117875L, -3540550231397781171L, str35);
                str36.getClass();
                AbstractC3056.m6668(-3540550197038042803L);
                str37.getClass();
                AbstractC8750.m14414().sendCard(str35, str36, str37);
                break;
            default:
                String str38 = (String) obj;
                String str39 = (String) obj2;
                String str40 = (String) obj3;
                AbstractC6133.m11546(-3540639884545117875L, -3540550231397781171L, str38);
                str39.getClass();
                AbstractC3056.m6668(-3540540224123981491L);
                str40.getClass();
                AbstractC8750.m14414().sendVideo(str38, str39, str40);
                break;
        }
        return c5175;
    }
}
