package top.suzhelan.qstory.hook.item;

import androidx.activity.AbstractC0053;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import lin.xposed.hook.util.qq.CreateElement;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQNTTroopTool;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p010.AbstractC6154;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p036.AbstractC6350;
import p041.AbstractC6433;
import p043.C6441;
import p043.C6445;
import p328.C8781;
import p336.AbstractC8801;
import p392.C9114;
import top.suzhelan.qstory.hook.api.InterfaceC5814;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5904 implements InterfaceC5814 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC8801 f16089;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16090;

    public /* synthetic */ C5904(AbstractC8801 abstractC8801, int i) {
        this.f16090 = i;
        this.f16089 = abstractC8801;
    }

    @Override // top.suzhelan.qstory.hook.api.InterfaceC5814
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo10806(Object obj) {
        int iIntValue;
        int iIntValue2;
        int i = this.f16090;
        long j = -3540518178056851123L;
        Class cls = Long.TYPE;
        Class cls2 = Integer.TYPE;
        AbstractC8801 abstractC8801 = this.f16089;
        switch (i) {
            case 0:
                C5919 c5919 = (C5919) abstractC8801;
                try {
                    for (Object obj2 : (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj)) {
                        if (((Integer) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540515197349547699L), obj2)).intValue() == 9 && (iIntValue = ((Integer) XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0])).intValue()) != 1 && iIntValue != 100) {
                            c5919.m11256(obj, XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540400036391440051L), new Object[0]));
                        }
                    }
                } catch (Exception e) {
                    c5919.getExceptionCollectionToolInstance().m11799(e);
                    return;
                }
                break;
            case 1:
                C5944 c5944 = (C5944) abstractC8801;
                AbstractC3056.m6668(-3540629615278313139L);
                obj.getClass();
                try {
                    Object objM14648 = C9114.m14648(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM14648.getClass();
                    Iterator it = ((ArrayList) objM14648).iterator();
                    AbstractC3056.m6668(-3540419780356099763L);
                    it.getClass();
                    while (it.hasNext()) {
                        Object next = it.next();
                        AbstractC3056.m6668(-3540420287162240691L);
                        next.getClass();
                        Object objM146482 = C9114.m14648(cls2, AbstractC3056.m6668(-3540515197349547699L), next);
                        AbstractC3056.m6668(-3540665310751510195L);
                        objM146482.getClass();
                        if (((Number) objM146482).intValue() == 9) {
                            Object objCallMethod = XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0]);
                            AbstractC3056.m6668(-3540621987416395443L);
                            objCallMethod.getClass();
                            int iIntValue3 = ((Integer) objCallMethod).intValue();
                            if (iIntValue3 != 1 && iIntValue3 != 100) {
                                Object objCallMethod2 = XposedHelpers.callMethod(next, AbstractC3056.m6668(-3540400036391440051L), new Object[0]);
                                objCallMethod2.getClass();
                                c5944.m11264(obj, objCallMethod2);
                            }
                        }
                    }
                } catch (Exception e2) {
                    c5944.getExceptionCollectionToolInstance().m11799(e2);
                    return;
                }
                break;
            case 2:
                final C6445 c6445 = (C6445) abstractC8801;
                ExecutorService executorService = c6445.f17683;
                try {
                    String uinFromUid = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540469155300134579L), obj);
                    final long jLongValue = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540482937850187443L), obj)).longValue();
                    final long jLongValue2 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540511538037411507L), obj)).longValue();
                    final int iIntValue4 = ((Integer) XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0])).intValue();
                    if (iIntValue4 == 100 || iIntValue4 == 1) {
                        uinFromUid = QQEnvTool.getUinFromUid(uinFromUid);
                    }
                    if (c6445.f17682.contains(uinFromUid)) {
                        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
                        final ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : arrayList) {
                            C6312 c6312M11821 = C6312.m11821(obj3.getClass());
                            long j2 = j;
                            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
                            c6312M11821.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(j2));
                            Object objM11823 = c6312M11821.m11823(obj3, new Object[0]);
                            if (objM11823 != null) {
                                arrayList2.add(AbstractC3056.m6668(-3540485081038868147L) + ((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), objM11823)).toUpperCase() + AbstractC3056.m6668(-3540484917830110899L));
                            }
                            j = j2;
                        }
                        if (arrayList2.size() != 0) {
                            final int i2 = 0;
                            final String str = uinFromUid;
                            executorService.execute(new Runnable() { // from class: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪世苏哲兰
                                @Override // java.lang.Runnable
                                public final void run() throws Throwable {
                                    String strM11901;
                                    String strM119012;
                                    int i3 = i2;
                                    long j3 = jLongValue2;
                                    int i4 = iIntValue4;
                                    long j4 = jLongValue;
                                    String str2 = str;
                                    ArrayList arrayList3 = arrayList2;
                                    C6445 c64452 = c6445;
                                    switch (i3) {
                                        case 0:
                                            String str3 = (String) arrayList3.get(0);
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put(AbstractC3056.m6668(-3540486133305855667L), str3);
                                            JSONArray jSONArray = new JSONArray();
                                            jSONArray.add(AbstractC3056.m6668(-3540486734601277107L));
                                            jSONArray.add(AbstractC3056.m6668(-3540486738896244403L));
                                            jSONArray.add(AbstractC3056.m6668(-3540486721716375219L));
                                            jSONObject.put(AbstractC3056.m6668(-3540486068881346227L), jSONArray);
                                            try {
                                                strM11901 = AbstractC6350.m11901(AbstractC3056.m6668(-3540486013046771379L), jSONObject.toString());
                                            } catch (IOException e3) {
                                                String strM6668 = AbstractC3056.m6668(-3540486734601277107L);
                                                String str4 = AbstractC6154.f16778;
                                                AbstractC6154.m11574(strM6668, e3.toString(), e3, true);
                                                strM11901 = null;
                                            }
                                            if (JSONObject.parseObject(strM11901).getBoolean(AbstractC3056.m6668(-3540486378118991539L)).booleanValue()) {
                                                StringBuilder sbM149 = AbstractC0053.m149(str2);
                                                sbM149.append(AbstractC3056.m6668(-3540486348054220467L));
                                                sbM149.append(j4);
                                                String string = sbM149.toString();
                                                Integer num = (Integer) c64452.f17684.get(string);
                                                if (num == null) {
                                                    num = 0;
                                                }
                                                int iIntValue5 = num.intValue() + 1;
                                                c64452.f17684.put(string, Integer.valueOf(iIntValue5));
                                                c64452.m11941();
                                                if (iIntValue5 < 3) {
                                                    Object contact = QQSessionUtils.QQNT.getContact(i4, str2);
                                                    ArrayList arrayList4 = new ArrayList();
                                                    Object objCreateReplyElement = CreateElement.createReplyElement(j3);
                                                    Object objCreateTextElement = CreateElement.createTextElement(AbstractC3056.m6668(-3540486627227094707L) + iIntValue5 + AbstractC3056.m6668(-3540484733146517171L));
                                                    arrayList4.add(objCreateReplyElement);
                                                    arrayList4.add(objCreateTextElement);
                                                    QQNTSendMsgUtils.sendMsg(contact, arrayList4);
                                                    QQNTTroopTool.shutUp(str2, String.valueOf(j4), 3600L);
                                                } else {
                                                    Object contact2 = QQSessionUtils.QQNT.getContact(i4, str2);
                                                    ArrayList arrayList5 = new ArrayList();
                                                    Object objCreateReplyElement2 = CreateElement.createReplyElement(j3);
                                                    Object objCreateTextElement2 = CreateElement.createTextElement(AbstractC3056.m6668(-3540486708831473331L));
                                                    arrayList5.add(objCreateReplyElement2);
                                                    arrayList5.add(objCreateTextElement2);
                                                    QQNTSendMsgUtils.sendMsg(contact2, arrayList5);
                                                    try {
                                                        Thread.sleep(1000L);
                                                        break;
                                                    } catch (InterruptedException unused) {
                                                    }
                                                    QQNTTroopTool.kickMember(str2, String.valueOf(j4), false);
                                                }
                                            }
                                            break;
                                        default:
                                            String str5 = (String) arrayList3.get(0);
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put(AbstractC3056.m6668(-3540486133305855667L), str5);
                                            JSONArray jSONArray2 = new JSONArray();
                                            jSONArray2.add(AbstractC3056.m6668(-3540486116125986483L));
                                            jSONArray2.add(AbstractC3056.m6668(-3540486094651150003L));
                                            jSONArray2.add(AbstractC3056.m6668(-3540486081766248115L));
                                            jSONArray2.add(AbstractC3056.m6668(-3540486086061215411L));
                                            jSONObject2.put(AbstractC3056.m6668(-3540486068881346227L), jSONArray2);
                                            try {
                                                strM119012 = AbstractC6350.m11901(AbstractC3056.m6668(-3540486013046771379L), jSONObject2.toString());
                                            } catch (IOException unused2) {
                                                strM119012 = null;
                                            }
                                            if (JSONObject.parseObject(strM119012).getBoolean(AbstractC3056.m6668(-3540486378118991539L)).booleanValue()) {
                                                StringBuilder sbM1492 = AbstractC0053.m149(str2);
                                                sbM1492.append(AbstractC3056.m6668(-3540486348054220467L));
                                                sbM1492.append(j4);
                                                String string2 = sbM1492.toString();
                                                Integer num2 = (Integer) c64452.f17684.get(string2);
                                                if (num2 == null) {
                                                    num2 = num;
                                                }
                                                c64452.f17684.put(string2, num2);
                                                if (num2.intValue() > 0) {
                                                    Integer num3 = (Integer) c64452.f17684.get(string2);
                                                    if (num3 == null) {
                                                        num3 = num;
                                                    }
                                                    c64452.f17684.put(string2, Integer.valueOf(num3.intValue() - 1));
                                                    c64452.m11941();
                                                    Object contact3 = QQSessionUtils.QQNT.getContact(i4, str2);
                                                    ArrayList arrayList6 = new ArrayList();
                                                    Object objCreateReplyElement3 = CreateElement.createReplyElement(j3);
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(AbstractC3056.m6668(-3540486322284416691L));
                                                    Integer num4 = (Integer) c64452.f17684.get(string2);
                                                    num = num4 != null ? num4 : 0;
                                                    c64452.f17684.put(string2, num);
                                                    sb.append(num.intValue());
                                                    Object objCreateTextElement3 = CreateElement.createTextElement(sb.toString());
                                                    arrayList6.add(objCreateReplyElement3);
                                                    arrayList6.add(objCreateTextElement3);
                                                    QQNTSendMsgUtils.sendMsg(contact3, arrayList6);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            final int i3 = 1;
                            executorService.execute(new Runnable() { // from class: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪世苏哲兰
                                @Override // java.lang.Runnable
                                public final void run() throws Throwable {
                                    String strM11901;
                                    String strM119012;
                                    int i32 = i3;
                                    long j3 = jLongValue2;
                                    int i4 = iIntValue4;
                                    long j4 = jLongValue;
                                    String str2 = str;
                                    ArrayList arrayList3 = arrayList2;
                                    C6445 c64452 = c6445;
                                    switch (i32) {
                                        case 0:
                                            String str3 = (String) arrayList3.get(0);
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put(AbstractC3056.m6668(-3540486133305855667L), str3);
                                            JSONArray jSONArray = new JSONArray();
                                            jSONArray.add(AbstractC3056.m6668(-3540486734601277107L));
                                            jSONArray.add(AbstractC3056.m6668(-3540486738896244403L));
                                            jSONArray.add(AbstractC3056.m6668(-3540486721716375219L));
                                            jSONObject.put(AbstractC3056.m6668(-3540486068881346227L), jSONArray);
                                            try {
                                                strM11901 = AbstractC6350.m11901(AbstractC3056.m6668(-3540486013046771379L), jSONObject.toString());
                                            } catch (IOException e3) {
                                                String strM6668 = AbstractC3056.m6668(-3540486734601277107L);
                                                String str4 = AbstractC6154.f16778;
                                                AbstractC6154.m11574(strM6668, e3.toString(), e3, true);
                                                strM11901 = null;
                                            }
                                            if (JSONObject.parseObject(strM11901).getBoolean(AbstractC3056.m6668(-3540486378118991539L)).booleanValue()) {
                                                StringBuilder sbM149 = AbstractC0053.m149(str2);
                                                sbM149.append(AbstractC3056.m6668(-3540486348054220467L));
                                                sbM149.append(j4);
                                                String string = sbM149.toString();
                                                Integer num = (Integer) c64452.f17684.get(string);
                                                if (num == null) {
                                                    num = 0;
                                                }
                                                int iIntValue5 = num.intValue() + 1;
                                                c64452.f17684.put(string, Integer.valueOf(iIntValue5));
                                                c64452.m11941();
                                                if (iIntValue5 < 3) {
                                                    Object contact = QQSessionUtils.QQNT.getContact(i4, str2);
                                                    ArrayList arrayList4 = new ArrayList();
                                                    Object objCreateReplyElement = CreateElement.createReplyElement(j3);
                                                    Object objCreateTextElement = CreateElement.createTextElement(AbstractC3056.m6668(-3540486627227094707L) + iIntValue5 + AbstractC3056.m6668(-3540484733146517171L));
                                                    arrayList4.add(objCreateReplyElement);
                                                    arrayList4.add(objCreateTextElement);
                                                    QQNTSendMsgUtils.sendMsg(contact, arrayList4);
                                                    QQNTTroopTool.shutUp(str2, String.valueOf(j4), 3600L);
                                                } else {
                                                    Object contact2 = QQSessionUtils.QQNT.getContact(i4, str2);
                                                    ArrayList arrayList5 = new ArrayList();
                                                    Object objCreateReplyElement2 = CreateElement.createReplyElement(j3);
                                                    Object objCreateTextElement2 = CreateElement.createTextElement(AbstractC3056.m6668(-3540486708831473331L));
                                                    arrayList5.add(objCreateReplyElement2);
                                                    arrayList5.add(objCreateTextElement2);
                                                    QQNTSendMsgUtils.sendMsg(contact2, arrayList5);
                                                    try {
                                                        Thread.sleep(1000L);
                                                        break;
                                                    } catch (InterruptedException unused) {
                                                    }
                                                    QQNTTroopTool.kickMember(str2, String.valueOf(j4), false);
                                                }
                                            }
                                            break;
                                        default:
                                            String str5 = (String) arrayList3.get(0);
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put(AbstractC3056.m6668(-3540486133305855667L), str5);
                                            JSONArray jSONArray2 = new JSONArray();
                                            jSONArray2.add(AbstractC3056.m6668(-3540486116125986483L));
                                            jSONArray2.add(AbstractC3056.m6668(-3540486094651150003L));
                                            jSONArray2.add(AbstractC3056.m6668(-3540486081766248115L));
                                            jSONArray2.add(AbstractC3056.m6668(-3540486086061215411L));
                                            jSONObject2.put(AbstractC3056.m6668(-3540486068881346227L), jSONArray2);
                                            try {
                                                strM119012 = AbstractC6350.m11901(AbstractC3056.m6668(-3540486013046771379L), jSONObject2.toString());
                                            } catch (IOException unused2) {
                                                strM119012 = null;
                                            }
                                            if (JSONObject.parseObject(strM119012).getBoolean(AbstractC3056.m6668(-3540486378118991539L)).booleanValue()) {
                                                StringBuilder sbM1492 = AbstractC0053.m149(str2);
                                                sbM1492.append(AbstractC3056.m6668(-3540486348054220467L));
                                                sbM1492.append(j4);
                                                String string2 = sbM1492.toString();
                                                Integer num2 = (Integer) c64452.f17684.get(string2);
                                                if (num2 == null) {
                                                    num2 = num;
                                                }
                                                c64452.f17684.put(string2, num2);
                                                if (num2.intValue() > 0) {
                                                    Integer num3 = (Integer) c64452.f17684.get(string2);
                                                    if (num3 == null) {
                                                        num3 = num;
                                                    }
                                                    c64452.f17684.put(string2, Integer.valueOf(num3.intValue() - 1));
                                                    c64452.m11941();
                                                    Object contact3 = QQSessionUtils.QQNT.getContact(i4, str2);
                                                    ArrayList arrayList6 = new ArrayList();
                                                    Object objCreateReplyElement3 = CreateElement.createReplyElement(j3);
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(AbstractC3056.m6668(-3540486322284416691L));
                                                    Integer num4 = (Integer) c64452.f17684.get(string2);
                                                    num = num4 != null ? num4 : 0;
                                                    c64452.f17684.put(string2, num);
                                                    sb.append(num.intValue());
                                                    Object objCreateTextElement3 = CreateElement.createTextElement(sb.toString());
                                                    arrayList6.add(objCreateReplyElement3);
                                                    arrayList6.add(objCreateTextElement3);
                                                    QQNTSendMsgUtils.sendMsg(contact3, arrayList6);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                    }
                } catch (Exception e3) {
                    String strM6668 = AbstractC3056.m6668(-3540484904945209011L);
                    String str2 = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM6668, e3.toString(), e3, true);
                    return;
                }
                break;
            case 3:
                final C6441 c6441 = (C6441) abstractC8801;
                try {
                    String uinFromUid2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540469155300134579L), obj);
                    final long jLongValue3 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540482937850187443L), obj)).longValue();
                    final long jLongValue4 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540511538037411507L), obj)).longValue();
                    final int iIntValue5 = ((Integer) XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0])).intValue();
                    if (iIntValue5 == 100 || iIntValue5 == 1) {
                        uinFromUid2 = QQEnvTool.getUinFromUid(uinFromUid2);
                    }
                    if (c6441.f17670.contains(uinFromUid2)) {
                        ArrayList arrayList3 = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
                        final ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : arrayList3) {
                            C6312 c6312M118212 = C6312.m11821(obj4.getClass());
                            c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
                            c6312M118212.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
                            Object objM118232 = c6312M118212.m11823(obj4, new Object[0]);
                            if (objM118232 != null) {
                                arrayList4.add(AbstractC3056.m6668(-3540485081038868147L) + ((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), objM118232)).toUpperCase() + AbstractC3056.m6668(-3540484917830110899L));
                            }
                        }
                        if (arrayList4.size() != 0) {
                            final String str3 = uinFromUid2;
                            c6441.f17671.execute(new Runnable(c6441, arrayList4, str3, jLongValue3, iIntValue5, jLongValue4) { // from class: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪世兰苏哲

                                /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
                                public final /* synthetic */ long f17673;

                                /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
                                public final /* synthetic */ int f17674;

                                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                                public final /* synthetic */ String f17675;

                                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                                public final /* synthetic */ long f17676;

                                /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
                                public final /* synthetic */ ArrayList f17677;

                                {
                                    this.f17677 = arrayList4;
                                    this.f17675 = str3;
                                    this.f17676 = jLongValue3;
                                    this.f17674 = iIntValue5;
                                    this.f17673 = jLongValue4;
                                }

                                @Override // java.lang.Runnable
                                public final void run() throws Throwable {
                                    String strM11901;
                                    String str4 = (String) this.f17677.get(0);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(AbstractC3056.m6668(-3540486133305855667L), str4);
                                    JSONArray jSONArray = new JSONArray();
                                    jSONArray.add(AbstractC3056.m6668(-3540486734601277107L));
                                    jSONArray.add(AbstractC3056.m6668(-3540486738896244403L));
                                    jSONArray.add(AbstractC3056.m6668(-3540486721716375219L));
                                    jSONObject.put(AbstractC3056.m6668(-3540486068881346227L), jSONArray);
                                    try {
                                        strM11901 = AbstractC6350.m11901(AbstractC3056.m6668(-3540486013046771379L), jSONObject.toString());
                                    } catch (IOException e4) {
                                        String strM66682 = AbstractC3056.m6668(-3540486734601277107L);
                                        String str5 = AbstractC6154.f16778;
                                        AbstractC6154.m11574(strM66682, e4.toString(), e4, true);
                                        strM11901 = null;
                                    }
                                    if (JSONObject.parseObject(strM11901).getBoolean(AbstractC3056.m6668(-3540486378118991539L)).booleanValue()) {
                                        int i4 = this.f17674;
                                        String str6 = this.f17675;
                                        Object contact = QQSessionUtils.QQNT.getContact(i4, str6);
                                        ArrayList arrayList5 = new ArrayList();
                                        Object objCreateReplyElement = CreateElement.createReplyElement(this.f17673);
                                        Object objCreateTextElement = CreateElement.createTextElement(AbstractC3056.m6668(-3540489341646425779L));
                                        arrayList5.add(objCreateReplyElement);
                                        arrayList5.add(objCreateTextElement);
                                        QQNTSendMsgUtils.sendMsg(contact, arrayList5);
                                        Object contact2 = QQSessionUtils.QQNT.getContact(1, QQEnvTool.getCurrentUin());
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(AbstractC3056.m6668(-3540489607934398131L));
                                        long j3 = this.f17676;
                                        sb.append(j3);
                                        QQNTSendMsgUtils.sendText(contact2, sb.toString());
                                        try {
                                            Thread.sleep(2000L);
                                        } catch (InterruptedException unused) {
                                        }
                                        QQNTTroopTool.kickMember(str6, String.valueOf(j3), true);
                                    }
                                }
                            });
                        }
                    }
                } catch (Exception e4) {
                    String strM66682 = AbstractC3056.m6668(-3540484904945209011L);
                    String str4 = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM66682, e4.toString(), e4, true);
                    return;
                }
                break;
            default:
                C8781 c8781 = (C8781) abstractC8801;
                try {
                    AbstractC6433.m11937(obj);
                    for (Object obj5 : (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj)) {
                        if (((Integer) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540515197349547699L), obj5)).intValue() == 9 && (iIntValue2 = ((Integer) XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0])).intValue()) != 1 && iIntValue2 != 100) {
                            c8781.m14441(obj, XposedHelpers.callMethod(obj5, AbstractC3056.m6668(-3540400036391440051L), new Object[0]));
                        }
                        break;
                    }
                    break;
                } catch (Exception unused) {
                }
                break;
        }
    }
}
