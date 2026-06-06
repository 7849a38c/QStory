package lin.xposed.hook.javaplugin;

import android.os.Environment;
import android.text.TextUtils;
import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.util.ArrayList;
import lin.xposed.hook.javaplugin.bean.MessageData;
import lin.xposed.hook.javaplugin.util.PluginMessageTool;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEmotionUtils;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQMessageUtils;
import p010.AbstractC6154;
import p026.AbstractC6294;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p053.AbstractC6557;
import p338.C8806;
import top.suzhelan.qstory.hook.api.C5816;
import top.suzhelan.qstory.hook.api.InterfaceC5814;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginMessageCallbackAPI extends AbstractC6294 {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadHook$0(Object obj) {
        MessageData message;
        PluginCallback.onCallbackOnRawMsg(obj);
        if (isGrayMessage(obj) || (message = parseMessage(obj)) == null) {
            return;
        }
        PluginCallback.onMessage(message);
    }

    private void parseMessageContent(MessageData messageData, Object obj) {
        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
        String strM6668 = AbstractC3056.m6668(-3540482937850187443L);
        Class cls = Long.TYPE;
        long jLongValue = ((Long) AbstractC6313.m11826(cls, strM6668, obj)).longValue();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        for (Object obj2 : arrayList) {
            String strM66682 = AbstractC3056.m6668(-3540515197349547699L);
            Class cls2 = Integer.TYPE;
            Integer num = (Integer) AbstractC6313.m11826(cls2, strM66682, obj2);
            messageData.MessageType = num.intValue();
            if (num.intValue() == 1) {
                Object objM11811 = AbstractC6310.m11811(obj2, AbstractC3056.m6668(-3540515145809940147L));
                messageData.MessageContent = AbstractC0053.m146(new StringBuilder(), messageData.MessageContent, (String) AbstractC6310.m11811(objM11811, AbstractC3056.m6668(-3540513432117989043L)));
                if (((Integer) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540513118585376435L), objM11811)).intValue() == 2) {
                    arrayList2.add(QQEnvTool.getUinFromUid((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492116195298995L), objM11811)));
                }
                messageData.MessageType = 1;
                z = true;
            } else if (num.intValue() == 2) {
                Object objM118112 = AbstractC6310.m11811(obj2, AbstractC3056.m6668(-3540516606098820787L));
                String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492081835560627L), objM118112);
                String str2 = Environment.getExternalStorageDirectory() + AbstractC3056.m6668(-3540494774780055219L) + str;
                if (!new File(str2).exists()) {
                    str2 = Environment.getExternalStorageDirectory() + AbstractC3056.m6668(-3540494538556853939L) + str;
                }
                String upperCase = ((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), objM118112)).toUpperCase();
                String picElementUrl = QQMessageUtils.getPicElementUrl(messageData.IsGroup ? 2 : 1, objM118112);
                messageData.PicUrlList.add(picElementUrl);
                messageData.MessageContent += AbstractC3056.m6668(-3540494813434760883L) + picElementUrl + AbstractC3056.m6668(-3540495307355999923L);
                messageData.LocalPath = str2;
                messageData.FileName = str;
                arrayList3.add(upperCase);
                messageData.MessageType = 1;
                z2 = true;
            } else if (num.intValue() == 3) {
                Object objCallMethod = XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540495315945934515L), new Object[0]);
                String str3 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492081835560627L), objCallMethod);
                long jLongValue2 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540495234341555891L), objCallMethod)).longValue();
                messageData.LocalPath = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540495212866719411L), objCallMethod);
                messageData.FileName = str3;
                messageData.FileSize = jLongValue2;
                messageData.MessageType = 7;
            } else if (num.intValue() == 6) {
                messageData.MessageContent += QQEmotionUtils.smallFaceElementToStrCode(XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540495174212013747L), new Object[0]));
                messageData.MessageType = 1;
            } else if (num.intValue() == 5) {
                Object objCallMethod2 = XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540495109787504307L), new Object[0]);
                String videoUrl = PluginMessageTool.getVideoUrl(String.valueOf(jLongValue), objCallMethod2);
                long jLongValue3 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540495234341555891L), objCallMethod2)).longValue();
                String str4 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492081835560627L), objCallMethod2);
                messageData.MessageContent = videoUrl;
                messageData.FileUrl = videoUrl;
                messageData.FileName = str4;
                messageData.FileSize = jLongValue3;
                messageData.MessageType = 5;
            } else if (num.intValue() == 10) {
                messageData.MessageContent = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540515837299674803L), XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540515914609086131L), new Object[0]));
                messageData.MessageType = 2;
            } else if (num.intValue() == 4) {
                Object objCallMethod3 = XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540495590823841459L), new Object[0]);
                String str5 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492081835560627L), objCallMethod3);
                long jLongValue4 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540495234341555891L), objCallMethod3)).longValue();
                String audioUrl = PluginMessageTool.getAudioUrl(String.valueOf(jLongValue), objCallMethod3);
                messageData.LocalPath = Environment.getExternalStorageDirectory() + AbstractC3056.m6668(-3540495513514430131L) + Hook_cookie.getMyuin() + AbstractC3056.m6668(-3540493636613721779L) + str5;
                messageData.MessageContent = audioUrl;
                messageData.FileName = str5;
                messageData.FileUrl = audioUrl;
                messageData.FileSize = jLongValue4;
                messageData.MessageType = 4;
            }
        }
        if (z && z2) {
            messageData.MessageType = 3;
        }
        messageData.PicList = (String[]) arrayList3.toArray(new String[0]);
        messageData.mAtList = arrayList2;
        messageData.AtList = (String[]) arrayList2.toArray(new String[0]);
    }

    private void parseReplyMessage(MessageData messageData, Object obj) {
        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540492150555037363L), obj);
        if (arrayList == null || arrayList.isEmpty()) {
            messageData.ReplyTo = AbstractC3056.m6668(-3540498958078201523L);
            return;
        }
        Object obj2 = arrayList.get(0);
        messageData.ReplyTo = String.valueOf(((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540482937850187443L), obj2)).longValue());
        messageData.RecordMsg = parseMessage(obj2);
        messageData.MessageType = 6;
    }

    public boolean isGrayMessage(Object obj) {
        try {
            for (Object obj2 : (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj)) {
                if (((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540515197349547699L), obj2)).intValue() == 8) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p026.AbstractC6292
    public void loadHook(ClassLoader classLoader) {
        if (AbstractC6557.m12012()) {
            C5816.addAPIMessageListener(new InterfaceC5814() { // from class: lin.xposed.hook.javaplugin.飘花落叶言子楪世兰苏哲
                @Override // top.suzhelan.qstory.hook.api.InterfaceC5814
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
                public final void mo10806(Object obj) {
                    this.f15313.lambda$loadHook$0(obj);
                }
            });
        }
    }

    public MessageData parseMessage(Object obj) {
        try {
            MessageData messageData = new MessageData();
            messageData.PicUrlList = new ArrayList<>();
            String strM6668 = AbstractC3056.m6668(-3540482937850187443L);
            Class cls = Long.TYPE;
            long jLongValue = ((Long) AbstractC6313.m11826(cls, strM6668, obj)).longValue();
            long jLongValue2 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540491828432490163L), obj)).longValue();
            String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540469155300134579L), obj);
            int iIntValue = ((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540513157240082099L), obj)).intValue();
            messageData.UserUin = String.valueOf(jLongValue);
            messageData.MessageTime = jLongValue2 * 1000;
            messageData.msg = obj;
            messageData.IsSend = String.valueOf(jLongValue).equals(QQEnvTool.getCurrentUin());
            messageData.MessageContent = AbstractC3056.m6668(-3540498958078201523L);
            if (iIntValue == 1 || iIntValue == 100) {
                messageData.GroupUin = AbstractC3056.m6668(-3540498958078201523L);
                messageData.PeerUin = String.valueOf(((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540491794072751795L), obj)).longValue());
                messageData.IsGroup = false;
                messageData.SenderNickName = C8806.m14452(String.valueOf(str));
            } else {
                messageData.PeerUin = String.valueOf(((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540491794072751795L), obj)).longValue());
                messageData.GroupUin = str;
                messageData.IsGroup = true;
                messageData.GroupName = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492309468827315L), obj);
                String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492270814121651L), obj);
                if (TextUtils.isEmpty(str2)) {
                    str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492206389612211L), obj);
                }
                messageData.SenderNickName = str2;
            }
            parseMessageContent(messageData, obj);
            parseReplyMessage(messageData, obj);
            return messageData;
        } catch (Exception e) {
            AbstractC6154.m11575(e);
            return null;
        }
    }
}
