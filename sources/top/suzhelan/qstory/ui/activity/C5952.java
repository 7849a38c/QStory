package top.suzhelan.qstory.ui.activity;

import android.content.Context;
import androidx.compose.animation.AbstractC0401;
import androidx.compose.animation.C0399;
import androidx.compose.foundation.AbstractC1072;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.layout.AbstractC0619;
import androidx.compose.foundation.layout.AbstractC0628;
import androidx.compose.foundation.layout.AbstractC0633;
import androidx.compose.foundation.layout.AbstractC0643;
import androidx.compose.foundation.layout.C0596;
import androidx.compose.foundation.layout.C0638;
import androidx.compose.foundation.layout.C0655;
import androidx.compose.foundation.lazy.C0763;
import androidx.compose.foundation.text.contextmenu.provider.C0828;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1353;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.runtime.internal.AbstractC1254;
import androidx.compose.runtime.internal.C1253;
import androidx.compose.ui.AbstractC2120;
import androidx.compose.ui.C2119;
import androidx.compose.ui.InterfaceC2129;
import androidx.compose.ui.layout.C1704;
import androidx.compose.ui.layout.InterfaceC1658;
import androidx.compose.ui.node.C1765;
import androidx.compose.ui.node.InterfaceC1784;
import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.C5175;
import kotlin.reflect.InterfaceC5109;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import lin.xposed.hook.view.main.itemview.info.BaseItemUiInfo;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoGroupWrapper;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoManager;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p052.InterfaceC6539;
import p052.InterfaceC6548;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p253.AbstractC8186;
import p316.C8672;
import p354.C8881;
import p354.C8883;
import p354.C8884;
import p354.C8887;
import top.suzhelan.qstory.ui.components.AbstractC5960;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.activity.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5952 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ SettingActivity f16149;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C8887 f16150;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16151 = 1;

    public /* synthetic */ C5952(SettingActivity settingActivity, C8887 c8887, int i) {
        this.f16149 = settingActivity;
        this.f16150 = c8887;
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        ?? r10;
        Object obj3;
        String strM6668;
        InterfaceC1395 interfaceC1395;
        Object obj4;
        C1324 c1324;
        int i = this.f16151;
        C5175 c5175 = C5175.f14739;
        final C8887 c8887 = this.f16150;
        final SettingActivity settingActivity = this.f16149;
        InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                AbstractC3056.m6668(-3540794073871044275L);
                C1324 c13242 = (C1324) interfaceC1373;
                if (!c13242.m2333(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c13242.m2329();
                    return c5175;
                }
                final InterfaceC1395 interfaceC1395M2484 = AbstractC1367.m2484(c8887.f25051, c13242);
                AbstractC3056.m6668(-3540793691618954931L);
                boolean zM2350 = c13242.m2350(settingActivity);
                Object objM2335 = c13242.m2335();
                C1353 c1353 = C1369.f3973;
                Object obj5 = objM2335;
                if (zM2350 || objM2335 == c1353) {
                    AbstractC3056.m6668(-3540495801277238963L);
                    settingActivity.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : ItemUiInfoManager.rootContainer) {
                        if (obj6 instanceof ItemUiInfoGroupWrapper) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(AbstractC3056.m6668(-3540713405795290803L));
                            sb.append(arrayList.size());
                            sb.append(SignatureVisitor.SUPER);
                            ItemUiInfoGroupWrapper itemUiInfoGroupWrapper = (ItemUiInfoGroupWrapper) obj6;
                            sb.append(itemUiInfoGroupWrapper.getGroupName());
                            arrayList.add(new C8884(sb.toString(), itemUiInfoGroupWrapper));
                            List<BaseItemUiInfo> directoryUIInfoList = itemUiInfoGroupWrapper.getDirectoryUIInfoList();
                            AbstractC3056.m6668(-3540713354255683251L);
                            directoryUIInfoList.getClass();
                            for (BaseItemUiInfo baseItemUiInfo : directoryUIInfoList) {
                                baseItemUiInfo.getClass();
                                C8672.m14350(arrayList, baseItemUiInfo, AbstractC3056.m6668(-3540713783752412851L));
                            }
                        } else if (obj6 instanceof BaseItemUiInfo) {
                            C8672.m14350(arrayList, (BaseItemUiInfo) obj6, AbstractC3056.m6668(-3540713783752412851L));
                        }
                    }
                    List<Class<? extends OtherViewItemInfo>> list = OtherViewItemInfo.OTHER_VIEW_ITEM_INFO_LIST;
                    AbstractC3056.m6668(-3540713762277576371L);
                    list.getClass();
                    int i2 = 0;
                    for (Object obj7 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC8186.m13661();
                            throw null;
                        }
                        Class cls = (Class) obj7;
                        try {
                            OtherViewItemInfo otherViewItemInfo = (OtherViewItemInfo) cls.getConstructor(Context.class).newInstance(settingActivity);
                            String str = AbstractC3056.m6668(-3540713667788295859L) + i2 + SignatureVisitor.SUPER + cls.getSimpleName();
                            otherViewItemInfo.getClass();
                            arrayList.add(new C8883(str, otherViewItemInfo));
                        } catch (Exception e) {
                            AbstractC6154.m11575(e);
                        }
                        i2 = i3;
                    }
                    c13242.m2376(arrayList);
                    obj5 = arrayList;
                }
                final List list2 = (List) obj5;
                DirectoryUiInfo directoryUiInfo = ((C8881) interfaceC1395M2484.getValue()).f25038;
                AbstractC3056.m6668(-3540793691618954931L);
                Object objM23352 = c13242.m2335();
                Object obj8 = objM23352;
                if (objM23352 == c1353) {
                    InterfaceC1395 interfaceC1395M2465 = AbstractC1367.m2465(Boolean.FALSE);
                    c13242.m2376(interfaceC1395M2465);
                    obj8 = interfaceC1395M2465;
                }
                InterfaceC1395 interfaceC13952 = (InterfaceC1395) obj8;
                AbstractC3056.m6668(-3540793691618954931L);
                Object objM23353 = c13242.m2335();
                Object obj9 = objM23353;
                if (objM23353 == c1353) {
                    HashMap map = new HashMap();
                    c13242.m2376(map);
                    obj9 = map;
                }
                final HashMap map2 = (HashMap) obj9;
                boolean z = directoryUiInfo != null;
                AbstractC3056.m6668(-3540793691618954931L);
                boolean zM2368 = c13242.m2368(c8887);
                Object objM23354 = c13242.m2335();
                if (zM2368 || objM23354 == c1353) {
                    r10 = 0;
                    final boolean z2 = false ? 1 : 0;
                    InterfaceC6539 interfaceC6539 = new InterfaceC6539() { // from class: top.suzhelan.qstory.ui.activity.飘花落叶言子楪世哲兰苏
                        @Override // p052.InterfaceC6539
                        public final Object invoke() {
                            int i4 = z2;
                            C5175 c51752 = C5175.f14739;
                            C8887 c88872 = c8887;
                            switch (i4) {
                                case 0:
                                    c88872.m14522();
                                    break;
                                default:
                                    c88872.m14521(AbstractC3056.m6668(-3540498958078201523L));
                                    break;
                            }
                            return c51752;
                        }
                    };
                    c13242.m2376(interfaceC6539);
                    obj3 = interfaceC6539;
                } else {
                    r10 = 0;
                    obj3 = objM23354;
                }
                AbstractC0455.m1153(z, (InterfaceC6539) obj3, c13242, r10);
                C0596 c0596 = AbstractC0619.f1722;
                AbstractC3056.m6668(-3540792669416738483L);
                InterfaceC1658 interfaceC1658M1441 = AbstractC0643.m1441(C2119.f6271, r10);
                AbstractC3056.m6668(-3540792836920463027L);
                int iHashCode = Long.hashCode(c13242.f3836);
                C1253 c1253M2371 = c13242.m2371();
                InterfaceC2129 interfaceC2129M3851 = AbstractC2120.m3851(c13242, c0596);
                InterfaceC1784.f5221.getClass();
                InterfaceC6539 interfaceC65392 = C1765.f5184;
                AbstractC3056.m6668(-3540793562769936051L);
                c13242.m2386();
                if (c13242.f3837) {
                    c13242.m2370(interfaceC65392);
                } else {
                    c13242.m2380();
                }
                InterfaceC6550 interfaceC6550 = C1765.f5180;
                AbstractC1367.m2464(c13242, interfaceC1658M1441, interfaceC6550);
                InterfaceC6550 interfaceC65502 = C1765.f5181;
                AbstractC1367.m2464(c13242, c1253M2371, interfaceC65502);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC6550 interfaceC65503 = C1765.f5187;
                AbstractC1367.m2464(c13242, numValueOf, interfaceC65503);
                InterfaceC6554 interfaceC6554 = C1765.f5186;
                AbstractC1367.m2472(c13242, interfaceC6554);
                InterfaceC6550 interfaceC65504 = C1765.f5182;
                AbstractC1367.m2464(c13242, interfaceC2129M3851, interfaceC65504);
                AbstractC3056.m6668(-3540795976541556403L);
                AbstractC3056.m6668(-3540795851987504819L);
                AbstractC1072.m1973(AbstractC3055.m6638(c13242, R.drawable.bg_setting), c0596, null, C1704.f4975, 0.0f, null, c13242, 25016, 104);
                AbstractC3056.m6668(-3540796135455346355L);
                C0638 c0638M1439 = AbstractC0633.m1439(AbstractC0628.f1763, C2119.f6258, c13242, 0);
                AbstractC3056.m6668(-3540792836920463027L);
                int iHashCode2 = Long.hashCode(c13242.f3836);
                C1253 c1253M23712 = c13242.m2371();
                InterfaceC2129 interfaceC2129M38512 = AbstractC2120.m3851(c13242, c0596);
                AbstractC3056.m6668(-3540793562769936051L);
                c13242.m2386();
                if (c13242.f3837) {
                    c13242.m2370(interfaceC65392);
                } else {
                    c13242.m2380();
                }
                AbstractC1367.m2464(c13242, c0638M1439, interfaceC6550);
                AbstractC1367.m2464(c13242, c1253M23712, interfaceC65502);
                AbstractC1367.m2464(c13242, Integer.valueOf(iHashCode2), interfaceC65503);
                AbstractC1367.m2472(c13242, interfaceC6554);
                AbstractC1367.m2464(c13242, interfaceC2129M38512, interfaceC65504);
                AbstractC3056.m6668(-3540796766815538867L);
                AbstractC3056.m6668(-3540796646556454579L);
                DirectoryUiInfo directoryUiInfo2 = ((C8881) interfaceC1395M2484.getValue()).f25038;
                if (directoryUiInfo2 == null || (strM6668 = directoryUiInfo2.getItemName()) == null) {
                    strM6668 = AbstractC3056.m6668(-3540518878136520371L);
                }
                String str2 = strM6668;
                String str3 = ((C8881) interfaceC1395M2484.getValue()).f25039;
                AbstractC3056.m6668(-3540793691618954931L);
                boolean zM23682 = c13242.m2368(c8887) | c13242.m2368(settingActivity);
                Object objM23355 = c13242.m2335();
                Object obj10 = objM23355;
                if (zM23682 || objM23355 == c1353) {
                    InterfaceC6539 interfaceC65393 = new InterfaceC6539() { // from class: top.suzhelan.qstory.ui.activity.飘花落叶言子楪世兰苏哲
                        @Override // p052.InterfaceC6539
                        public final Object invoke() {
                            if (!c8887.m14522()) {
                                settingActivity.finish();
                            }
                            return C5175.f14739;
                        }
                    };
                    c13242.m2376(interfaceC65393);
                    obj10 = interfaceC65393;
                }
                InterfaceC6539 interfaceC65394 = (InterfaceC6539) obj10;
                AbstractC3056.m6668(-3540793691618954931L);
                boolean zM23683 = c13242.m2368(c8887);
                Object objM23356 = c13242.m2335();
                Object obj11 = objM23356;
                if (zM23683 || objM23356 == c1353) {
                    SettingActivityKt$SettingRoute$1$2$1$2$1 settingActivityKt$SettingRoute$1$2$1$2$1 = new SettingActivityKt$SettingRoute$1$2$1$2$1(c8887);
                    c13242.m2376(settingActivityKt$SettingRoute$1$2$1$2$1);
                    obj11 = settingActivityKt$SettingRoute$1$2$1$2$1;
                }
                InterfaceC6539 interfaceC65395 = (InterfaceC6539) ((InterfaceC5109) obj11);
                AbstractC3056.m6668(-3540793691618954931L);
                Object objM23357 = c13242.m2335();
                if (objM23357 == c1353) {
                    interfaceC1395 = interfaceC13952;
                    C0763 c0763 = new C0763(interfaceC1395, 2);
                    c13242.m2376(c0763);
                    obj4 = c0763;
                } else {
                    interfaceC1395 = interfaceC13952;
                    obj4 = objM23357;
                }
                AbstractC5960.m11295(str2, str3, interfaceC65394, interfaceC65395, (InterfaceC6539) obj4, c13242, 24576);
                int i4 = 1;
                C0655 c0655 = new C0655(1.0f, true);
                AbstractC3056.m6668(-3540793691618954931L);
                boolean zM23502 = c13242.m2350(interfaceC1395M2484);
                Object objM23358 = c13242.m2335();
                Object obj12 = objM23358;
                if (zM23502 || objM23358 == c1353) {
                    C0828 c0828 = new C0828(interfaceC1395M2484, i4);
                    c13242.m2376(c0828);
                    obj12 = c0828;
                }
                AbstractC0401.m1112(directoryUiInfo, c0655, (InterfaceC6554) obj12, null, AbstractC3056.m6668(-3540795023058816691L), null, AbstractC1254.m2179(1740757747, new InterfaceC6548() { // from class: top.suzhelan.qstory.ui.activity.飘花落叶言子楪世兰哲苏
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.runtime.飘花落叶言子世苏楪哲兰, androidx.compose.runtime.飘花落叶言子楪苏哲世兰] */
                    /* JADX WARN: Type inference failed for: r7v11 */
                    /* JADX WARN: Type inference failed for: r7v3 */
                    /* JADX WARN: Type inference failed for: r7v9 */
                    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
                    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
                    @Override // p052.InterfaceC6548
                    public final Object invoke(Object obj13, Object obj14, Object obj15, Object obj16) {
                        String strM66682;
                        DirectoryUiInfo directoryUiInfo3 = (DirectoryUiInfo) obj14;
                        AbstractC3056.m6668(-3540790513343155891L);
                        ((C0399) obj13).getClass();
                        AbstractC3056.m6668(-3540790401674006195L);
                        InterfaceC1395 interfaceC13953 = interfaceC1395M2484;
                        int i5 = ((C8881) interfaceC13953.getValue()).f25036;
                        AbstractC3056.m6668(-3540793691618954931L);
                        ?? r3 = (C1324) ((InterfaceC1373) obj15);
                        boolean zM23503 = r3.m2350(directoryUiInfo3);
                        ?? arrayList2 = list2;
                        boolean zM2352 = r3.m2352(i5) | zM23503 | r3.m2350(arrayList2);
                        Object objM23359 = r3.m2335();
                        C1353 c13532 = C1369.f3973;
                        ?? r7 = objM23359;
                        if (zM2352 || objM23359 == c13532) {
                            if (directoryUiInfo3 != null) {
                                AbstractC3056.m6668(-3540713616248688307L);
                                arrayList2 = new ArrayList();
                                String itemName = directoryUiInfo3.getItemName();
                                List<ItemUiInfoGroupWrapper> list3 = directoryUiInfo3.groupWrapperList;
                                AbstractC3056.m6668(-3540714097285025459L);
                                list3.getClass();
                                for (ItemUiInfoGroupWrapper itemUiInfoGroupWrapper2 : list3) {
                                    arrayList2.add(new C8884(AbstractC3056.m6668(-3540714007090712243L) + arrayList2.size() + SignatureVisitor.SUPER + itemName + SignatureVisitor.SUPER + itemUiInfoGroupWrapper2.getGroupName(), itemUiInfoGroupWrapper2));
                                    List<BaseItemUiInfo> directoryUIInfoList2 = itemUiInfoGroupWrapper2.getDirectoryUIInfoList();
                                    AbstractC3056.m6668(-3540713354255683251L);
                                    directoryUIInfoList2.getClass();
                                    for (BaseItemUiInfo baseItemUiInfo2 : directoryUIInfoList2) {
                                        baseItemUiInfo2.getClass();
                                        C8672.m14350(arrayList2, baseItemUiInfo2, AbstractC6133.m11557(-3540713934076268211L, new StringBuilder(), itemName));
                                    }
                                }
                                List<BaseItemUiInfo> list4 = directoryUiInfo3.uiInfoList;
                                AbstractC3056.m6668(-3540713886831627955L);
                                list4.getClass();
                                for (BaseItemUiInfo baseItemUiInfo3 : list4) {
                                    baseItemUiInfo3.getClass();
                                    C8672.m14350(arrayList2, baseItemUiInfo3, AbstractC6133.m11557(-3540713934076268211L, new StringBuilder(), itemName));
                                }
                            }
                            r3.m2376(arrayList2);
                            r7 = arrayList2;
                        }
                        List list5 = (List) r7;
                        AbstractC3056.m6668(-3540793691618954931L);
                        boolean zM23504 = r3.m2350(directoryUiInfo3);
                        Object objM233510 = r3.m2335();
                        if (zM23504 || objM233510 == c13532) {
                            if (directoryUiInfo3 == null || (strM66682 = directoryUiInfo3.getItemName()) == null) {
                                strM66682 = AbstractC3056.m6668(-3540518878136520371L);
                            }
                            objM233510 = strM66682;
                            r3.m2376(objM233510);
                        }
                        String str4 = (String) objM233510;
                        int i6 = ((C8881) interfaceC13953.getValue()).f25037;
                        AbstractC3056.m6668(-3540793691618954931L);
                        C8887 c88872 = c8887;
                        boolean zM23684 = r3.m2368(c88872);
                        Object objM233511 = r3.m2335();
                        if (zM23684 || objM233511 == c13532) {
                            objM233511 = new SettingActivityKt$SettingRoute$1$2$1$5$1$1(c88872);
                            r3.m2376(objM233511);
                        }
                        InterfaceC6539 interfaceC65396 = (InterfaceC6539) ((InterfaceC5109) objM233511);
                        AbstractC3056.m6668(-3540793691618954931L);
                        boolean zM23685 = r3.m2368(c88872);
                        Object objM233512 = r3.m2335();
                        if (zM23685 || objM233512 == c13532) {
                            objM233512 = new SettingActivityKt$SettingRoute$1$2$1$5$2$1(c88872);
                            r3.m2376(objM233512);
                        }
                        InterfaceC6554 interfaceC65542 = (InterfaceC6554) ((InterfaceC5109) objM233512);
                        AbstractC3056.m6668(-3540793691618954931L);
                        boolean zM23686 = r3.m2368(c88872);
                        Object objM233513 = r3.m2335();
                        if (zM23686 || objM233513 == c13532) {
                            objM233513 = new SettingActivityKt$SettingRoute$1$2$1$5$3$1(c88872);
                            r3.m2376(objM233513);
                        }
                        InterfaceC6550 interfaceC65505 = (InterfaceC6550) ((InterfaceC5109) objM233513);
                        AbstractC3056.m6668(-3540793691618954931L);
                        boolean zM23687 = r3.m2368(c88872);
                        Object objM233514 = r3.m2335();
                        if (zM23687 || objM233514 == c13532) {
                            objM233514 = new SettingActivityKt$SettingRoute$1$2$1$5$4$1(c88872);
                            r3.m2376(objM233514);
                        }
                        InterfaceC6550 interfaceC65506 = (InterfaceC6550) ((InterfaceC5109) objM233514);
                        AbstractC3056.m6668(-3540793691618954931L);
                        boolean zM23688 = r3.m2368(c88872);
                        Object objM233515 = r3.m2335();
                        if (zM23688 || objM233515 == c13532) {
                            objM233515 = new SettingActivityKt$SettingRoute$1$2$1$5$5$1(c88872);
                            r3.m2376(objM233515);
                        }
                        AbstractC5960.m11291(str4, map2, list5, i6, interfaceC65396, interfaceC65542, interfaceC65505, interfaceC65506, (InterfaceC6550) ((InterfaceC5109) objM233515), r3, 0);
                        return C5175.f14739;
                    }
                }, c13242), c13242, 1597440, 40);
                C1324 c13243 = c13242;
                c13243.m2367(true);
                if (((C8881) interfaceC1395M2484.getValue()).f25035) {
                    c13243.m2382(-1598898790);
                    AbstractC3056.m6668(-3540795469735415475L);
                    String str4 = ((C8881) interfaceC1395M2484.getValue()).f25041;
                    List list3 = ((C8881) interfaceC1395M2484.getValue()).f25040;
                    List list4 = ((C8881) interfaceC1395M2484.getValue()).f25042;
                    AbstractC3056.m6668(-3540793691618954931L);
                    boolean zM23684 = c13243.m2368(c8887);
                    Object objM23359 = c13243.m2335();
                    Object obj13 = objM23359;
                    if (zM23684 || objM23359 == c1353) {
                        SettingActivityKt$SettingRoute$1$2$2$1 settingActivityKt$SettingRoute$1$2$2$1 = new SettingActivityKt$SettingRoute$1$2$2$1(c8887);
                        c13243.m2376(settingActivityKt$SettingRoute$1$2$2$1);
                        obj13 = settingActivityKt$SettingRoute$1$2$2$1;
                    }
                    InterfaceC6539 interfaceC65396 = (InterfaceC6539) ((InterfaceC5109) obj13);
                    AbstractC3056.m6668(-3540793691618954931L);
                    boolean zM23685 = c13243.m2368(c8887);
                    Object objM233510 = c13243.m2335();
                    Object obj14 = objM233510;
                    if (zM23685 || objM233510 == c1353) {
                        SettingActivityKt$SettingRoute$1$2$3$1 settingActivityKt$SettingRoute$1$2$3$1 = new SettingActivityKt$SettingRoute$1$2$3$1(c8887);
                        c13243.m2376(settingActivityKt$SettingRoute$1$2$3$1);
                        obj14 = settingActivityKt$SettingRoute$1$2$3$1;
                    }
                    InterfaceC6554 interfaceC65542 = (InterfaceC6554) ((InterfaceC5109) obj14);
                    AbstractC3056.m6668(-3540793691618954931L);
                    boolean zM23686 = c13243.m2368(c8887);
                    Object objM233511 = c13243.m2335();
                    Object obj15 = objM233511;
                    if (zM23686 || objM233511 == c1353) {
                        final int i5 = 1;
                        InterfaceC6539 interfaceC65397 = new InterfaceC6539() { // from class: top.suzhelan.qstory.ui.activity.飘花落叶言子楪世哲兰苏
                            @Override // p052.InterfaceC6539
                            public final Object invoke() {
                                int i42 = i5;
                                C5175 c51752 = C5175.f14739;
                                C8887 c88872 = c8887;
                                switch (i42) {
                                    case 0:
                                        c88872.m14522();
                                        break;
                                    default:
                                        c88872.m14521(AbstractC3056.m6668(-3540498958078201523L));
                                        break;
                                }
                                return c51752;
                            }
                        };
                        c13243.m2376(interfaceC65397);
                        obj15 = interfaceC65397;
                    }
                    InterfaceC6539 interfaceC65398 = (InterfaceC6539) obj15;
                    AbstractC3056.m6668(-3540793691618954931L);
                    boolean zM23687 = c13243.m2368(c8887);
                    Object objM233512 = c13243.m2335();
                    Object obj16 = objM233512;
                    if (zM23687 || objM233512 == c1353) {
                        SettingActivityKt$SettingRoute$1$2$5$1 settingActivityKt$SettingRoute$1$2$5$1 = new SettingActivityKt$SettingRoute$1$2$5$1(c8887);
                        c13243.m2376(settingActivityKt$SettingRoute$1$2$5$1);
                        obj16 = settingActivityKt$SettingRoute$1$2$5$1;
                    }
                    InterfaceC6554 interfaceC65543 = (InterfaceC6554) ((InterfaceC5109) obj16);
                    AbstractC3056.m6668(-3540793691618954931L);
                    boolean zM23688 = c13243.m2368(c8887);
                    Object objM233513 = c13243.m2335();
                    Object obj17 = objM233513;
                    if (zM23688 || objM233513 == c1353) {
                        SettingActivityKt$SettingRoute$1$2$6$1 settingActivityKt$SettingRoute$1$2$6$1 = new SettingActivityKt$SettingRoute$1$2$6$1(c8887);
                        c13243.m2376(settingActivityKt$SettingRoute$1$2$6$1);
                        obj17 = settingActivityKt$SettingRoute$1$2$6$1;
                    }
                    InterfaceC6539 interfaceC65399 = (InterfaceC6539) ((InterfaceC5109) obj17);
                    AbstractC3056.m6668(-3540793691618954931L);
                    boolean zM23689 = c13243.m2368(c8887);
                    Object objM233514 = c13243.m2335();
                    Object obj18 = objM233514;
                    if (zM23689 || objM233514 == c1353) {
                        SettingActivityKt$SettingRoute$1$2$7$1 settingActivityKt$SettingRoute$1$2$7$1 = new SettingActivityKt$SettingRoute$1$2$7$1(c8887);
                        c13243.m2376(settingActivityKt$SettingRoute$1$2$7$1);
                        obj18 = settingActivityKt$SettingRoute$1$2$7$1;
                    }
                    AbstractC5960.m11294(str4, list3, list4, interfaceC65396, interfaceC65542, interfaceC65398, interfaceC65543, interfaceC65399, (InterfaceC6554) ((InterfaceC5109) obj18), c13243, 0);
                    C1324 c13244 = c13243;
                    c13244.m2367(false);
                    c1324 = c13244;
                } else {
                    c13243.m2382(-1598294321);
                    c13243.m2367(false);
                    c1324 = c13243;
                }
                if (((Boolean) interfaceC1395.getValue()).booleanValue()) {
                    c1324.m2382(-1598261120);
                    AbstractC3056.m6668(-3540795671598878387L);
                    AbstractC3056.m6668(-3540793691618954931L);
                    Object objM233515 = c1324.m2335();
                    Object obj19 = objM233515;
                    if (objM233515 == c1353) {
                        C0763 c07632 = new C0763(interfaceC1395, 3);
                        c1324.m2376(c07632);
                        obj19 = c07632;
                    }
                    AbstractC5960.m11293((InterfaceC6539) obj19, c1324, 6);
                    c1324.m2367(false);
                } else {
                    c1324.m2382(-1598154449);
                    c1324.m2367(false);
                }
                c1324.m2367(true);
                return c5175;
            default:
                ((Integer) obj2).getClass();
                AbstractC5954.m11277(settingActivity, c8887, interfaceC1373, AbstractC1367.m2460(1));
                return c5175;
        }
    }

    public /* synthetic */ C5952(C8887 c8887, SettingActivity settingActivity) {
        this.f16150 = c8887;
        this.f16149 = settingActivity;
    }
}
