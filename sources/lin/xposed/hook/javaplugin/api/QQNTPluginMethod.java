package lin.xposed.hook.javaplugin.api;

import android.app.Activity;
import android.text.TextUtils;
import androidx.appcompat.app.C0108;
import androidx.collection.C0276;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.InterfaceC5183;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.PluginMessageCallbackAPI;
import lin.xposed.hook.javaplugin.PluginOutput;
import lin.xposed.hook.javaplugin.bean.FriendInfo;
import lin.xposed.hook.javaplugin.bean.GroupBanInfo;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.javaplugin.bean.GroupMemberInfo;
import lin.xposed.hook.javaplugin.bean.MessageData;
import lin.xposed.hook.javaplugin.bean.OcrText;
import lin.xposed.hook.javaplugin.controller.PluginLoader;
import lin.xposed.hook.javaplugin.dialog.PluginMenuDialog;
import lin.xposed.hook.javaplugin.util.PluginSendMsgTool;
import lin.xposed.hook.util.qq.CreateElement;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQFriendTool;
import lin.xposed.hook.util.qq.QQMsgService;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQNTTroopTool;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p004.AbstractC6095;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p010.C6155;
import p013.C6174;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6213;
import p015.C6217;
import p015.C6221;
import p024.AbstractC6287;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p036.AbstractC6350;
import p037.C6365;
import p138.AbstractC7526;
import p138.C7527;
import p175.AbstractC7734;
import p253.AbstractC8186;
import p338.C8806;
import p342.C8820;
import p346.AbstractC8844;
import p346.AbstractC8846;
import p346.C8845;
import p350.AbstractC8862;
import p350.C8863;
import p350.C8864;
import p392.AbstractC9118;
import p392.AbstractC9121;
import p392.C9114;
import p392.C9116;
import p392.C9122;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQNTPluginMethod {
    private final PluginOutput errorOutput;
    private final PluginLoader pluginLoader;

    public QQNTPluginMethod(PluginLoader pluginLoader) {
        this.pluginLoader = pluginLoader;
        this.errorOutput = new PluginOutput(pluginLoader.getJavaPluginInfo());
    }

    private String resolvePath(String str) {
        return new File(str).isAbsolute() ? str : new File(this.pluginLoader.getJavaPluginInfo().getPluginLocalPath(), str).getAbsolutePath();
    }

    public String addItem(String str, String str2) {
        this.pluginLoader.dialogItemMap.put(str, str2);
        PluginMenuDialog currentInstance = PluginMenuDialog.getCurrentInstance();
        if (currentInstance != null) {
            currentInstance.noticeViewUpdate();
        }
        return str2;
    }

    public String addMenuItem(String str, String str2) {
        this.pluginLoader.msgMenuItemMap.put(str, str2);
        return str2;
    }

    public void addTemporaryItem(String str, String str2) {
        this.pluginLoader.temporaryItemMap.put(str, str2);
        PluginMenuDialog currentInstance = PluginMenuDialog.getCurrentInstance();
        if (currentInstance != null) {
            currentInstance.noticeViewUpdate();
        }
    }

    public void deleteMsg(Object obj) {
        MessageData message = obj instanceof MessageData ? (MessageData) obj : ((PluginMessageCallbackAPI) AbstractC6287.f17373.get(PluginMessageCallbackAPI.class)).parseMessage(obj);
        Object groupContact = message.IsGroup ? QQSessionUtils.QQNT.getGroupContact(message.GroupUin) : QQSessionUtils.QQNT.getFriendContact(message.UserUin);
        try {
            if (obj instanceof MessageData) {
                obj = message.msg;
            }
            Long l = (Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540511538037411507L), obj);
            l.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.add(l);
            QQMsgService.deleteMsg(groupContact, arrayList);
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public void error(Throwable th) {
        this.errorOutput.e(th);
    }

    public void eval(String str) {
        try {
            this.pluginLoader.eval(str);
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public void forbidden(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str2)) {
            QQNTTroopTool.shutUp(str, str2, i);
            return;
        }
        if (i <= 1) {
            QQNTTroopTool.shutUpAll(str, i == 1);
        } else {
            QQNTTroopTool.shutUpAll(str, i);
        }
    }

    public void forwardMsg(String str, String str2, Object obj) {
        Object objCreateContact = PluginSendMsgTool.createContact(str, str2);
        MessageData message = obj instanceof MessageData ? (MessageData) obj : ((PluginMessageCallbackAPI) AbstractC6287.f17373.get(PluginMessageCallbackAPI.class)).parseMessage(obj);
        Object objCreateContact2 = PluginSendMsgTool.createContact(message.GroupUin, message.UserUin);
        Long l = (Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540511538037411507L), message.msg);
        l.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(l);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(objCreateContact);
        QQNTSendMsgUtils.forwardMsg(arrayList, objCreateContact2, arrayList2);
    }

    public Activity getActivity() {
        return AbstractC7734.m13018();
    }

    public long getBKN(String str) {
        return Hook_cookie.getBkn(str);
    }

    public boolean getBoolean(String str, String str2, boolean z) {
        Object objM392 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m392(str2);
        if (objM392 instanceof Boolean) {
            return ((Boolean) objM392).booleanValue();
        }
        if (objM392 instanceof String) {
            try {
                return Boolean.parseBoolean((String) objM392);
            } catch (Exception unused) {
            }
        }
        return z;
    }

    public int getChatType() {
        return PluginSendMsgTool.getChatType();
    }

    public String getCurrentFriendUin() {
        return PluginSendMsgTool.getCurrentFriendUin();
    }

    public String getCurrentGroupUin() {
        return PluginSendMsgTool.getCurrentGroupUin();
    }

    public double getDouble(String str, String str2, double d) {
        Object objM392 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m392(str2);
        if (objM392 instanceof Number) {
            return ((Number) objM392).doubleValue();
        }
        if (objM392 instanceof String) {
            try {
                return Double.parseDouble((String) objM392);
            } catch (Exception unused) {
            }
        }
        return d;
    }

    public float getFloat(String str, String str2, float f) {
        Object objM392 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m392(str2);
        if (objM392 instanceof Number) {
            return ((Number) objM392).floatValue();
        }
        if (objM392 instanceof String) {
            try {
                return Float.parseFloat((String) objM392);
            } catch (Exception unused) {
            }
        }
        return f;
    }

    public ArrayList<GroupBanInfo> getForbiddenList(String str) {
        return (ArrayList) QQNTTroopTool.getProhibitList(str);
    }

    public ArrayList<FriendInfo> getFriendList() {
        return QQFriendTool.getAllFriend();
    }

    public String getFriendRKey() {
        return C6365.f17501;
    }

    public String getGTK(String str) {
        return Hook_cookie.getG_TK(str);
    }

    public GroupInfo getGroupInfo(String str) {
        Object objM14667 = AbstractC9121.m14667(str);
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.GroupUin = (String) XposedHelpers.getObjectField(objM14667, AbstractC3056.m6668(-3540417598512713395L));
        groupInfo.GroupName = (String) XposedHelpers.getObjectField(objM14667, AbstractC3056.m6668(-3540418229872905907L));
        groupInfo.GroupOwner = (String) XposedHelpers.getObjectField(objM14667, AbstractC3056.m6668(-3540418599240093363L));
        groupInfo.IsOwnerOrAdmin = AbstractC8846.m14483(objM14667);
        String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540418126793690803L), objM14667);
        ArrayList<String> arrayList = new ArrayList<>();
        if (str2 != null) {
            for (String str3 : str2.split(AbstractC3056.m6668(-3540397734288969395L))) {
                if (!TextUtils.isEmpty(str3)) {
                    arrayList.add(str3);
                }
            }
        } else {
            arrayList.addAll(AbstractC8846.m14484(str));
        }
        arrayList.add(groupInfo.GroupOwner);
        groupInfo.AdminList = arrayList;
        groupInfo.sourceInfo = objM14667;
        return groupInfo;
    }

    public ArrayList<GroupInfo> getGroupList() {
        return AbstractC9121.m14669();
    }

    public ArrayList<GroupMemberInfo> getGroupMemberList(String str) {
        return C8845.m14476(str);
    }

    public String getGroupRKey() {
        return C6365.f17502;
    }

    public int getInt(String str, String str2, int i) {
        Object objM392 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m392(str2);
        if (objM392 instanceof Number) {
            return ((Number) objM392).intValue();
        }
        if (objM392 instanceof String) {
            try {
                return Integer.parseInt((String) objM392);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public long getLong(String str, String str2, long j) {
        Object objM392 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m392(str2);
        if (objM392 instanceof Number) {
            return ((Number) objM392).longValue();
        }
        if (objM392 instanceof String) {
            try {
                return Long.parseLong((String) objM392);
            } catch (Exception unused) {
            }
        }
        return j;
    }

    public GroupMemberInfo getMemberInfo(String str, String str2) {
        C8845 c8845 = C8845.f24952;
        AbstractC6133.m11546(-3540551717456465587L, -3540525234688118451L, str);
        str2.getClass();
        try {
            c8845.getClass();
            Object objM14477 = C8845.m14477(str, str2);
            if (objM14477 == null) {
                return null;
            }
            GroupMemberInfo groupMemberInfo = new GroupMemberInfo();
            groupMemberInfo.sourceInfo = objM14477;
            Object objectField = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540782696502677171L));
            AbstractC3056.m6668(-3540632557330910899L);
            objectField.getClass();
            groupMemberInfo.Join_Time = ((Long) objectField).longValue();
            Object objectField2 = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540782636373135027L));
            AbstractC3056.m6668(-3540632557330910899L);
            objectField2.getClass();
            groupMemberInfo.Last_AvtivityTime = ((Long) objectField2).longValue();
            Object objectField3 = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540783130294374067L));
            AbstractC3056.m6668(-3540664284254326451L);
            objectField3.getClass();
            groupMemberInfo.UserUin = (String) objectField3;
            try {
                Object objectField4 = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540783070164831923L));
                AbstractC3056.m6668(-3540621987416395443L);
                objectField4.getClass();
                groupMemberInfo.UserLevel = ((Integer) objectField4).intValue();
            } catch (Throwable unused) {
                Object objectField5 = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540783014330257075L));
                AbstractC3056.m6668(-3540621987416395443L);
                objectField5.getClass();
                groupMemberInfo.UserLevel = ((Integer) objectField5).intValue();
            }
            groupMemberInfo.NickName = C8845.m14474(objM14477);
            Object objectField6 = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540782988560453299L));
            AbstractC3056.m6668(-3540664284254326451L);
            objectField6.getClass();
            groupMemberInfo.UserName = (String) objectField6;
            Object objectField7 = XposedHelpers.getObjectField(objM14477, AbstractC3056.m6668(-3540598004319014579L));
            if (objectField7 == null) {
                objectField7 = AbstractC3056.m6668(-3540597948484439731L);
            }
            groupMemberInfo.IsOwner = AbstractC3056.m6668(-3540598000024047283L).equals(objectField7.toString());
            groupMemberInfo.IsAdmin = AbstractC3056.m6668(-3540597957074374323L).equals(objectField7.toString());
            return groupMemberInfo;
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540782769517121203L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return null;
        }
    }

    public String getMemberName(String str, String str2) {
        return C8845.m14473(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<MessageData> getMessageList(String str, String str2, int i) {
        C8864 c8864;
        Object objCreateContact = PluginSendMsgTool.createContact(str, str2);
        AbstractC3056.m6668(-3540591140961275571L);
        objCreateContact.getClass();
        int i2 = 1;
        try {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Object objM14508 = AbstractC8862.m14508();
            if (objM14508 == null) {
                c8864 = new C8864(-1, AbstractC3056.m6668(-3540567741979446963L), new ArrayList());
            } else {
                Object objM14509 = AbstractC8862.m14509(i, objCreateContact);
                Object objM14510 = AbstractC8862.m14510(new C8863(ref$ObjectRef, countDownLatch, i2));
                C6312 c6312M11821 = C6312.m11821(objM14508.getClass());
                c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540567651785133747L);
                c6312M11821.f17407.f3618 = new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540568171476176563L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540567965317746355L))};
                c6312M11821.m11823(objM14508, objM14509, objM14510);
                countDownLatch.await();
                c8864 = (C8864) ref$ObjectRef.element;
                if (c8864 == null) {
                    c8864 = new C8864(-1, AbstractC3056.m6668(-3540566041172397747L), new ArrayList());
                }
            }
        } catch (Exception e) {
            String str3 = AbstractC3056.m6668(-3540566526503702195L) + e.getMessage();
            String str4 = AbstractC6154.f16778;
            AbstractC6154.m11574(str3, e.toString(), e, true);
            c8864 = new C8864(-1, AbstractC3056.m6668(-3540566393359716019L) + e.getMessage(), new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        PluginMessageCallbackAPI pluginMessageCallbackAPI = (PluginMessageCallbackAPI) AbstractC6287.f17373.get(PluginMessageCallbackAPI.class);
        for (Object obj : c8864.f24977) {
            if (!pluginMessageCallbackAPI.isGrayMessage(obj)) {
                arrayList.add(pluginMessageCallbackAPI.parseMessage(obj));
            }
        }
        return arrayList;
    }

    public NewFriendInfo getNewFriendInfo(String str) {
        C8806 c8806 = C8806.f24793;
        String uidFromUin = QQEnvTool.getUidFromUin(str);
        c8806.getClass();
        AbstractC3056.m6668(-3540442814265708211L);
        uidFromUin.getClass();
        try {
            Object objM14451 = C8806.m14451();
            if (objM14451 != null) {
                C6312 c6312M11821 = C6312.m11821(objM14451.getClass());
                String strM6668 = AbstractC3056.m6668(-3540668712365608627L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{String.class, String.class};
                Object objM11823 = c6312M11821.m11823(objM14451, uidFromUin, AbstractC3056.m6668(-3540665667233795763L));
                if (objM11823 != null) {
                    NewFriendInfo newFriendInfo = new NewFriendInfo();
                    Object objM11826 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540525234688118451L), objM11823);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM11826.getClass();
                    Object objM118262 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540665233442098867L), objM11823);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118262.getClass();
                    Object objM118263 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540665211967262387L), objM11823);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118263.getClass();
                    String strM66682 = AbstractC3056.m6668(-3540665731658305203L);
                    Class cls = Integer.TYPE;
                    Object objM118264 = AbstractC6313.m11826(cls, strM66682, objM11823);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118264.getClass();
                    int iIntValue = ((Number) objM118264).intValue();
                    Object objM118265 = AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540665714478436019L), objM11823);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118265.getClass();
                    int iIntValue2 = ((Number) objM118265).intValue();
                    newFriendInfo.uin = (String) objM11826;
                    newFriendInfo.nickname = (String) objM118262;
                    newFriendInfo.remark = (String) objM118263;
                    newFriendInfo.age = iIntValue;
                    newFriendInfo.sex = iIntValue2;
                    return newFriendInfo;
                }
            }
            return null;
        } catch (Exception e) {
            String strM66683 = AbstractC3056.m6668(-3540497300220825267L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66683, e.toString(), e, true);
            return null;
        }
    }

    public List<NewFriendInfo> getNewFriendList() {
        C8806.f24793.getClass();
        return C8806.m14450();
    }

    public String getPT4Token(String str) {
        return Hook_cookie.getPt4Token(str);
    }

    public String getPskey(String str) {
        return Hook_cookie.getPskey(str);
    }

    public String getRealSkey() {
        return QQEnvTool.getRealSkey();
    }

    public String getSkey() {
        return Hook_cookie.getSkey();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public String getString(String str, String str2, String str3) {
        try {
            Object obj = ((JSONObject) new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).f318).get(str2);
            if (obj != null) {
                str3 = obj;
            }
        } catch (Exception unused) {
        }
        return (String) str3;
    }

    public String getSuperkey() {
        return AbstractC3056.m6668(-3540498958078201523L);
    }

    public void httpDownload(String str, String str2, Map<String, String> map) {
        String strResolvePath = resolvePath(str2);
        int i = AbstractC6350.f17479;
        File file = new File(strResolvePath);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        C6197 c6197 = new C6197(new C6213());
        C1245 c1245 = new C1245(6);
        c1245.m2141(str);
        c1245.f3617 = C6221.m11677(map).m11678();
        try {
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(c6201M11615.f17008.m11647());
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = bufferedInputStream.read(bArr);
                            if (i2 == -1) {
                                bufferedInputStream.close();
                                bufferedOutputStream.close();
                                c6201M11615.close();
                                return;
                            }
                            bufferedOutputStream.write(bArr, 0, i2);
                            bufferedOutputStream.flush();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            AbstractC6133.m11544(-3540500104834469555L, sb, str);
            C0276.m847(AbstractC6133.m11557(-3540500074769698483L, sb, strResolvePath), e);
        }
    }

    public String httpGet(String str, Map<String, String> map) {
        int i = AbstractC6350.f17479;
        try {
            C6197 c6197 = new C6197(new C6213());
            C1245 c1245 = new C1245(6);
            c1245.m2141(str);
            c1245.f3617 = C6221.m11677(map).m11678();
            c1245.m2148("GET", null);
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            String strM11648 = c6201M11615.f17008.m11648();
            c6201M11615.close();
            return strM11648;
        } catch (IOException e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    public String httpPost(String str, Map<String, String> map) {
        int i = AbstractC6350.f17479;
        try {
            C6197 c6197 = new C6197(new C6213());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                key.getClass();
                value.getClass();
                arrayList.add(AbstractC6095.m11454(key, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
                arrayList2.add(AbstractC6095.m11454(value, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
            }
            C1245 c1245 = new C1245(6);
            c1245.m2141(str);
            c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540501685382434483L));
            c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
            c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
            c1245.m2148("POST", new C6217(arrayList, arrayList2));
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            String strM11648 = c6201M11615.f17008.m11648();
            c6201M11615.close();
            return strM11648;
        } catch (IOException e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    public String httpPostJson(String str, String str2) {
        return AbstractC6350.m11906(str, str2, null);
    }

    public boolean isFriend(String str) {
        return QQFriendTool.isFriend(str);
    }

    public void kick(String str, String str2, boolean z) {
        QQNTTroopTool.kickMember(str, str2, z);
    }

    public void load(String str) {
        try {
            this.pluginLoader.loadPluginByPath(resolvePath(str));
        } catch (Throwable th) {
            this.errorOutput.e(th);
        }
    }

    public ClassLoader loadAar(String str) {
        ClassLoader classLoader;
        String strResolvePath = resolvePath(str);
        ClassLoader classLoader2 = AbstractC6314.f17410;
        ConcurrentHashMap concurrentHashMap = AbstractC7526.f20411;
        String strM13036 = AbstractC7734.m13036(strResolvePath);
        if (strM13036 == null) {
            classLoader = null;
        } else {
            classLoader = (ClassLoader) AbstractC7526.f20410.computeIfAbsent(AbstractC7526.m12727(classLoader2, "aar", strM13036), new C7527(strResolvePath, 2, classLoader2));
        }
        this.pluginLoader.addClassLoader(classLoader);
        return classLoader;
    }

    public ClassLoader loadDex(String str) {
        ClassLoader classLoader;
        String strResolvePath = resolvePath(str);
        ClassLoader classLoader2 = AbstractC6314.f17410;
        ConcurrentHashMap concurrentHashMap = AbstractC7526.f20411;
        String strM13036 = AbstractC7734.m13036(strResolvePath);
        if (strM13036 == null) {
            classLoader = null;
        } else {
            classLoader = (ClassLoader) AbstractC7526.f20410.computeIfAbsent(AbstractC7526.m12727(classLoader2, "dex", strM13036), new C7527(strResolvePath, 1, classLoader2));
        }
        this.pluginLoader.addClassLoader(classLoader);
        return classLoader;
    }

    public ClassLoader loadJar(String str) {
        ClassLoader classLoader;
        String strResolvePath = resolvePath(str);
        ClassLoader classLoader2 = AbstractC6314.f17410;
        ConcurrentHashMap concurrentHashMap = AbstractC7526.f20411;
        String strM13036 = AbstractC7734.m13036(strResolvePath);
        if (strM13036 == null) {
            classLoader = null;
        } else {
            classLoader = (ClassLoader) AbstractC7526.f20410.computeIfAbsent(AbstractC7526.m12727(classLoader2, "jar", strM13036), new C7527(strResolvePath, 0, classLoader2));
        }
        this.pluginLoader.addClassLoader(classLoader);
        return classLoader;
    }

    public void log(Object obj) {
        this.errorOutput.log(obj);
    }

    public void putBoolean(String str, String str2, boolean z) {
        C0108 c0108 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str);
        c0108.m371(Boolean.valueOf(z), str2);
        c0108.m358();
    }

    public void putDouble(String str, String str2, double d) {
        new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m371(Double.valueOf(d), str2);
    }

    public void putFloat(String str, String str2, float f) {
        new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m371(Float.valueOf(f), str2);
    }

    public void putInt(String str, String str2, int i) {
        C0108 c0108 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str);
        c0108.m371(Integer.valueOf(i), str2);
        c0108.m358();
    }

    public void putLong(String str, String str2, long j) {
        C0108 c0108 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str);
        c0108.m371(Long.valueOf(j), str2);
        c0108.m358();
    }

    public void putString(String str, String str2, String str3) {
        C0108 c0108 = new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str);
        c0108.m371(str3, str2);
        c0108.m358();
    }

    public byte[] readFileBytes(String str) {
        return AbstractC0455.m1144(new File(resolvePath(str)));
    }

    public String readFileText(String str) {
        return AbstractC0455.m1142(resolvePath(str));
    }

    public void removeItem(String str, String str2) {
        this.pluginLoader.dialogItemMap.remove(str2);
    }

    public void removeItemByName(String str) {
        this.pluginLoader.dialogItemMap.remove(str);
    }

    public void replyEmoji(Object obj, int i, String str) {
        MessageData message = obj instanceof MessageData ? (MessageData) obj : ((PluginMessageCallbackAPI) AbstractC6287.f17373.get(PluginMessageCallbackAPI.class)).parseMessage(obj);
        if (!message.IsGroup) {
            C5880.m11230(AbstractC3056.m6668(-3540493705333198515L));
            return;
        }
        String str2 = message.GroupUin;
        try {
            if (obj instanceof MessageData) {
                obj = message.msg;
            }
            AbstractC8186.m13665(str2, ((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540494194959470259L), obj)).longValue(), str, i);
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public void revokeMsg(Object obj) {
        MessageData message = obj instanceof MessageData ? (MessageData) obj : ((PluginMessageCallbackAPI) AbstractC6287.f17373.get(PluginMessageCallbackAPI.class)).parseMessage(obj);
        Object groupContact = message.IsGroup ? QQSessionUtils.QQNT.getGroupContact(message.GroupUin) : QQSessionUtils.QQNT.getFriendContact(message.UserUin);
        try {
            if (obj instanceof MessageData) {
                obj = message.msg;
            }
            QQMsgService.recallMsg(groupContact, ((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540511538037411507L), obj)).longValue());
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public String scanImageText(String str) {
        try {
            return C8820.m14465(resolvePath(str));
        } catch (Exception e) {
            this.errorOutput.e(e);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    public List<OcrText> scanImageTextDetail(String str) {
        try {
            return C8820.m14464(resolvePath(str));
        } catch (Exception e) {
            this.errorOutput.e(e);
            return new ArrayList();
        }
    }

    public void sendCard(String str, String str2, String str3) {
        QQNTSendMsgUtils.sendCard(PluginSendMsgTool.createContact(str, str2), str3);
    }

    public void sendFile(String str, String str2, String str3) {
        QQNTSendMsgUtils.sendFile(PluginSendMsgTool.createContact(str, str2), resolvePath(str3));
    }

    public void sendLike(String str) {
        QQFriendTool.sendLike(str, 20);
    }

    public void sendMsg(String str, String str2, String str3) {
        QQNTSendMsgUtils.sendMsg(PluginSendMsgTool.createContact(str, str2), PluginSendMsgTool.parseCompoundMessages(str, str3));
    }

    public void sendPai(String str, String str2) {
        int i;
        try {
            if (TextUtils.isEmpty(str)) {
                i = 1;
                str = str2;
            } else {
                i = 2;
            }
            Object objCallMethod = XposedHelpers.callMethod(QQEnvTool.getAppRuntime(), AbstractC3056.m6668(-3540493804117446323L), new Class[]{String.class}, new Object[]{(String) AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540493542124441267L)), String.class, AbstractC3056.m6668(-3540493885721824947L))});
            int i2 = AbstractC6336.f17459;
            Class cls = Void.TYPE;
            Class cls2 = Integer.TYPE;
            if (i2 >= 13350) {
                C9122 c9122M14677 = C9122.m14677(objCallMethod.getClass());
                c9122M14677.m14682(String.class, String.class, cls2);
                c9122M14677.f25501 = cls;
                c9122M14677.m14681(objCallMethod, str2, str, Integer.valueOf(i));
                return;
            }
            if (i2 >= 12290) {
                C9122 c9122M146772 = C9122.m14677(objCallMethod.getClass());
                c9122M146772.m14682(cls2, String.class, String.class);
                c9122M146772.f25501 = cls;
                c9122M146772.m14681(objCallMethod, Integer.valueOf(i), str2, str);
                return;
            }
            C9122 c9122M146773 = C9122.m14677(objCallMethod.getClass());
            c9122M146773.m14682(String.class, String.class, cls2);
            c9122M146773.f25501 = cls;
            c9122M146773.m14681(objCallMethod, str2, str, Integer.valueOf(i));
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public void sendPic(String str, String str2, String str3) {
        QQNTSendMsgUtils.sendPic(PluginSendMsgTool.createContact(str, str2), resolvePath(str3));
    }

    public void sendProto(String str, String str2) {
        try {
            JSONObject jSONObjectM6316 = InterfaceC2915.m6316(str2);
            C6155 c6155 = new C6155();
            c6155.m11581(jSONObjectM6316);
            AbstractC0455.m1141(str, c6155.m11579());
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public void sendReply(String str, Object obj, String str2) {
        Object groupContact = QQSessionUtils.QQNT.getGroupContact(str);
        if (obj instanceof MessageData) {
            obj = ((MessageData) obj).msg;
        }
        try {
            Object objCreateReplyElement = CreateElement.createReplyElement(((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540511538037411507L), obj)).longValue());
            ArrayList<Object> compoundMessages = PluginSendMsgTool.parseCompoundMessages(str, str2);
            compoundMessages.add(0, objCreateReplyElement);
            QQNTSendMsgUtils.sendMsg(groupContact, compoundMessages);
        } catch (Exception e) {
            this.errorOutput.e(e);
        }
    }

    public void sendSticker(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str4)) {
            str4 = AbstractC3056.m6668(-3540471311373717171L);
        }
        Object objCreateContact = PluginSendMsgTool.createContact(str, str2);
        Object objCreateEmojiElement = CreateElement.createEmojiElement(resolvePath(str3));
        Object objM14648 = C9114.m14648(AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L)), AbstractC3056.m6668(-3540532965629251251L), objCreateEmojiElement);
        C9114.m14647(objM14648, AbstractC3056.m6668(-3540516661933395635L), str4);
        C9114.m14647(objM14648, AbstractC3056.m6668(-3540516563149147827L), 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(objCreateEmojiElement);
        QQNTSendMsgUtils.sendMsg(objCreateContact, arrayList);
    }

    public void sendVideo(String str, String str2, String str3) {
        QQNTSendMsgUtils.sendVideo(PluginSendMsgTool.createContact(str, str2), resolvePath(str3));
    }

    public void sendVoice(String str, String str2, String str3) {
        QQNTSendMsgUtils.sendVoice(PluginSendMsgTool.createContact(str, str2), resolvePath(str3));
    }

    public void setCard(String str, String str2, String str3) {
        InterfaceC5183 interfaceC5183 = AbstractC8844.f24949;
        AbstractC6133.m11546(-3540653297727983283L, -3540782254121045683L, str);
        str2.getClass();
        AbstractC3056.m6668(-3540665233442098867L);
        str3.getClass();
        Object appRuntime = QQEnvTool.getAppRuntime();
        appRuntime.getClass();
        Object objM10031 = AbstractC5061.m10031(appRuntime, AbstractC3056.m6668(-3540493804117446323L), (String) AbstractC8844.f24949.getValue());
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540782206876405427L));
        clsM14655.getClass();
        Object objM14652 = C9116.m14652(clsM14655, new Object[0]);
        objM14652.getClass();
        AbstractC5061.m10018(objM14652, AbstractC3056.m6668(-3540478612818120371L), str3);
        AbstractC5061.m10018(objM14652, AbstractC3056.m6668(-3540783130294374067L), str2);
        AbstractC5061.m10018(objM14652, AbstractC3056.m6668(-3540417598512713395L), str);
        ArrayList arrayListM13669 = AbstractC8186.m13669(objM14652);
        ArrayList arrayListM136692 = AbstractC8186.m13669(1);
        C9122 c9122M14679 = C9122.m14679(objM10031);
        c9122M14679.m14682(String.class, ArrayList.class, ArrayList.class);
        c9122M14679.m14681(objM10031, str, arrayListM13669, arrayListM136692);
    }

    public void setTitle(String str, String str2, String str3) {
        C8845 c8845 = C8845.f24952;
        AbstractC6133.m11546(-3540653297727983283L, -3540525234688118451L, str);
        str2.getClass();
        AbstractC3056.m6668(-3540653826008960691L);
        str3.getClass();
        try {
            if (AbstractC6336.f17459 < 12290) {
                QQNTTroopTool.setGroupMemberTitle(str, str2, str3);
                return;
            }
            Object runtimeService = QQEnvTool.getRuntimeService(AbstractC9118.m14655(AbstractC3056.m6668(-3540783546906201779L)), AbstractC3056.m6668(-3540498958078201523L));
            C9122 c9122M14679 = C9122.m14679(runtimeService);
            c9122M14679.f25499 = AbstractC3056.m6668(-3540781665710526131L);
            c9122M14679.f25501 = String.class;
            c9122M14679.m14682(String.class, String.class);
            Object objM14681 = c9122M14679.m14681(runtimeService, str, str2);
            AbstractC3056.m6668(-3540664284254326451L);
            objM14681.getClass();
            C6155 c6155 = new C6155();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC3056.m6668(-3540463271194939059L), 2300);
            jSONObject.put(AbstractC3056.m6668(-3540463245425135283L), 2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AbstractC3056.m6668(-3540463271194939059L), Long.valueOf(Long.parseLong(str)));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(AbstractC3056.m6668(-3540463271194939059L), Long.valueOf(Long.parseLong(str2)));
            jSONObject3.put(AbstractC3056.m6668(-3540463236835200691L), str3);
            jSONObject3.put(AbstractC3056.m6668(-3540781536861507251L), 4294967295L);
            jSONObject3.put(AbstractC3056.m6668(-3540564207221362355L), (String) objM14681);
            jSONObject2.put(AbstractC3056.m6668(-3540463254015069875L), jSONObject3);
            jSONObject.put(AbstractC3056.m6668(-3540463228245266099L), jSONObject2);
            c6155.m11581(jSONObject);
            String strM6668 = AbstractC3056.m6668(-3540781545451441843L);
            byte[] bArrM11579 = c6155.m11579();
            AbstractC3056.m6668(-3540782026487778995L);
            bArrM11579.getClass();
            AbstractC0455.m1141(strM6668, bArrM11579);
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540782769517121203L);
            String str4 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }

    public void toast(Object obj) {
        AbstractC6151.m11561(obj);
    }

    public void writeBytesToFile(String str, byte[] bArr) {
        AbstractC0455.m1146(resolvePath(str), bArr);
    }

    public void writeTextAppendToFile(String str, String str2) {
        AbstractC0455.m1145(resolvePath(str), str2, true);
    }

    public void writeTextToFile(String str, String str2) {
        AbstractC0455.m1145(resolvePath(str), str2, false);
    }

    public String httpPostJson(String str, Map<String, String> map, String str2) {
        return AbstractC6350.m11906(str, str2, map);
    }

    public void sendLike(String str, int i) {
        QQFriendTool.sendLike(str, i);
    }

    public void removeItem(String str) {
        this.pluginLoader.dialogItemMap.remove(str);
    }

    public String addItem(String str, String str2, String str3) {
        addItem(str, str2);
        return str2;
    }

    public String getString(String str, String str2) {
        return (String) new C0108(this.pluginLoader.getJavaPluginInfo().getPluginID(), str).m392(str2);
    }

    @Deprecated(since = "弃用了")
    public void sendShake(String str) {
    }

    @Deprecated(since = "弃用了")
    public void sendTip(Object obj, String str) {
    }

    public void replyEmoji(Object obj, String str) {
        replyEmoji(obj, 1, str);
    }

    public String httpGet(String str) {
        return AbstractC6350.m11903(str);
    }

    @Deprecated(since = "发送表情 参数三为表情id")
    public void sendAntEmo(String str, String str2, int i) {
    }

    @Deprecated(since = "弃用了")
    public void sendShow(String str, String str2, int i) {
    }

    public void httpDownload(String str, String str2) {
        AbstractC6350.m11905(str, resolvePath(str2));
    }

    public String httpPost(String str, Map<String, String> map, Map<String, String> map2) {
        int i = AbstractC6350.f17479;
        try {
            C6197 c6197 = new C6197(new C6213());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                key.getClass();
                value.getClass();
                arrayList.add(AbstractC6095.m11454(key, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
                arrayList2.add(AbstractC6095.m11454(value, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
            }
            C1245 c1245 = new C1245(6);
            c1245.m2141(str);
            c1245.f3617 = C6221.m11677(map).m11678();
            c1245.m2148("POST", new C6217(arrayList, arrayList2));
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            String strM11648 = c6201M11615.f17008.m11648();
            c6201M11615.close();
            return strM11648;
        } catch (IOException e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }
}
