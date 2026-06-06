package lin.xposed.hook.util.qq;

import androidx.activity.AbstractC0053;
import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONReader$Feature;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import lin.xposed.hook.javaplugin.bean.FriendInfo;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p036.AbstractC6350;
import top.suzhelan.qstory.entity.QZoneFriend;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQFriendTool {

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class FriendListResult {
        public ArrayList<NewFriendInfo> friends = new ArrayList<>();
        public Map<Integer, String> categories = new HashMap();
    }

    public static void deleteFriend(String str) {
        try {
            Object objCallMethod = XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540493804117446323L), new Class[]{String.class}, new Object[]{(String) AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540493542124441267L)), String.class, AbstractC3056.m6668(-3540456227448573619L))});
            C6312 c6312M11821 = C6312.m11821(objCallMethod.getClass());
            c6312M11821.f17407.f3618 = new Class[]{String.class, String.class, Byte.TYPE, Integer.TYPE};
            String strM6668 = AbstractC3056.m6668(-3540456145844194995L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3616 = Void.TYPE;
            c6312M11821.m11823(objCallMethod, AbstractC3056.m6668(-3540456085714652851L), str, (byte) 2, 0);
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540456532391251635L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }

    public static ArrayList<FriendInfo> getAllFriend() {
        ArrayList<FriendInfo> arrayList = new ArrayList<>();
        long gtk = QQEnvTool.getGTK(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
        StringBuilder sbM149 = AbstractC0053.m149(AbstractC3056.m6668(-3540457455809220275L) + QQEnvTool.getCurrentUin());
        sbM149.append(AbstractC3056.m6668(-3540457447219285683L));
        sbM149.append(QQEnvTool.getCurrentUin());
        StringBuilder sbM1492 = AbstractC0053.m149(sbM149.toString());
        sbM1492.append(AbstractC3056.m6668(-3540457949730459315L));
        sbM1492.append(Hook_cookie.getSkey());
        StringBuilder sbM1493 = AbstractC0053.m149(sbM1492.toString());
        sbM1493.append(AbstractC3056.m6668(-3540457915370720947L));
        sbM1493.append(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
        for (QZoneFriend.Friend friend : ((QZoneFriend) InterfaceC2915.m6316(AbstractC6350.m11902(AbstractC3056.m6668(-3540457855241178803L) + gtk + AbstractC3056.m6668(-3540458065694576307L) + QQEnvTool.getCurrentUin() + AbstractC3056.m6668(-3540458005565034163L) + QQEnvTool.getCurrentUin(), sbM1493.toString())).getObject(AbstractC3056.m6668(-3540469292739088051L), QZoneFriend.class, new JSONReader$Feature[0])).getList()) {
            FriendInfo friendInfo = new FriendInfo();
            friendInfo.uin = friend.getUin().toString();
            friendInfo.name = friend.getNick();
            friendInfo.remark = friend.getRemark();
            boolean z = true;
            if (friend.getIsvip().intValue() != 1) {
                z = false;
            }
            friendInfo.isVip = z;
            friendInfo.vipLevel = friend.getViplevel().intValue();
            arrayList.add(friendInfo);
        }
        return arrayList;
    }

    public static FriendListResult getAllFriendWithCategories() {
        FriendListResult friendListResult = new FriendListResult();
        try {
            long gtk = QQEnvTool.getGTK(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
            QZoneFriend qZoneFriend = (QZoneFriend) InterfaceC2915.m6316(AbstractC6350.m11902(AbstractC3056.m6668(-3540457855241178803L) + gtk + AbstractC3056.m6668(-3540458065694576307L) + QQEnvTool.getCurrentUin() + AbstractC3056.m6668(-3540458005565034163L) + QQEnvTool.getCurrentUin(), (((AbstractC3056.m6668(-3540457455809220275L) + QQEnvTool.getCurrentUin()) + AbstractC3056.m6668(-3540457447219285683L) + QQEnvTool.getCurrentUin()) + AbstractC3056.m6668(-3540457949730459315L) + Hook_cookie.getSkey()) + AbstractC3056.m6668(-3540457915370720947L) + Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)))).getObject(AbstractC3056.m6668(-3540469292739088051L), QZoneFriend.class, new JSONReader$Feature[0]);
            if (qZoneFriend.getGpnames() != null) {
                for (QZoneFriend.GpnamesDTO gpnamesDTO : qZoneFriend.getGpnames()) {
                    friendListResult.categories.put(gpnamesDTO.getGpid(), gpnamesDTO.getGpname());
                }
            }
            for (QZoneFriend.Friend friend : qZoneFriend.getList()) {
                NewFriendInfo newFriendInfo = new NewFriendInfo();
                newFriendInfo.uin = friend.getUin().toString();
                newFriendInfo.nickname = friend.getNick();
                newFriendInfo.remark = friend.getRemark();
                newFriendInfo.categoryId = friend.getGroupid() != null ? friend.getGroupid().intValue() : 0;
                friendListResult.friends.add(newFriendInfo);
            }
            return friendListResult;
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540456476556676787L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return friendListResult;
        }
    }

    private static Object getQQNTFriendInfoService() {
        return AbstractC6133.m11554(-3540457236765888179L);
    }

    public static boolean isFriend(String str) {
        Object qQNTFriendInfoService = getQQNTFriendInfoService();
        C6312 c6312M11821 = C6312.m11821(qQNTFriendInfoService.getClass());
        String strM6668 = AbstractC3056.m6668(-3540497356055400115L);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3617 = strM6668;
        c1245.f3616 = Boolean.TYPE;
        c1245.f3618 = new Class[]{String.class, String.class};
        return ((Boolean) c6312M11821.m11823(qQNTFriendInfoService, QQEnvTool.getCurrentUin(), str)).booleanValue();
    }

    public static void sendLike(String str, int i) {
        try {
            byte[] bArr = {12, 24, 0, 1, 6, 1, 49, 22, 1, 49};
            Object objCallMethod = XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540493804117446323L), new Class[]{String.class}, new Object[]{AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540493542124441267L)), String.class, AbstractC3056.m6668(-3540454724210020019L))});
            C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540454685555314355L));
            Class cls = Void.TYPE;
            C1245 c1245 = c6312M11820.f17407;
            c1245.f3616 = cls;
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            c1245.f3618 = new Class[]{cls2, cls2, byte[].class, cls3, cls3, cls3};
            c6312M11820.m11823(objCallMethod, Long.valueOf(Long.parseLong(Hook_cookie.getMyuin())), Long.valueOf(Long.parseLong(str)), bArr, Integer.valueOf(isFriend(str) ? 1 : 10), Integer.valueOf(i), 0);
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540457275420593843L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }
}
