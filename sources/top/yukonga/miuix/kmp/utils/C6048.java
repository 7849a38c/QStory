package top.yukonga.miuix.kmp.utils;

import android.util.Log;
import android.view.VelocityTracker;
import android.widget.EditText;
import androidx.compose.runtime.internal.C1251;
import androidx.compose.ui.graphics.C1573;
import androidx.compose.ui.graphics.InterfaceC1580;
import androidx.profileinstaller.AbstractC2442;
import androidx.recyclerview.widget.AbstractC2464;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.C2473;
import com.bumptech.glide.AbstractC3056;
import io.modelcontextprotocol.kotlin.sdk.server.C4292;
import java.util.ArrayList;
import java.util.List;
import kotlin.C5175;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.bean.FriendInfo;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.javaplugin.bean.MessageData;
import p052.InterfaceC6554;
import p087.C7127;
import p087.C7131;
import p087.C7142;
import p088.C7148;
import p088.C7153;
import p089.C7178;
import p091.C7191;
import p091.C7193;
import p091.InterfaceC7187;
import p116.C7335;
import p116.InterfaceC7341;
import p236.AbstractC8106;
import p249.C8154;
import p325.AbstractC8754;
import p325.C8755;
import p325.C8763;
import p329.C8784;
import p342.RunnableC8815;
import p388.C9102;
import p392.AbstractC9121;
import top.suzhelan.plugin.sdk.online.presenter.C5806;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6048 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f16543;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16544;

    public /* synthetic */ C6048(Object obj, int i) {
        this.f16544 = i;
        this.f16543 = obj;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f16544;
        C5175 c5175 = C5175.f14739;
        Object obj2 = this.f16543;
        switch (i) {
            case 0:
                C6047 c6047 = (C6047) obj2;
                InterfaceC1580 interfaceC1580 = (InterfaceC1580) obj;
                interfaceC1580.getClass();
                C1573 c1573 = (C1573) interfaceC1580;
                c1573.m2853(((Number) c6047.f16537.m1032()).floatValue());
                c1573.m2857(((Number) c6047.f16535.m1032()).floatValue());
                c1573.m2843(c1573.f4642.mo1246() * 12.0f);
                c1573.m2851(c6047.f16540);
                return c5175;
            case 1:
                C7191 c7191 = (C7191) obj;
                c7191.getClass();
                List list = ((C7142) obj2).f19112;
                list.getClass();
                c7191.f19206 = list;
                return c5175;
            case 2:
                InterfaceC7187 interfaceC7187 = (InterfaceC7187) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return interfaceC7187.mo12353(iIntValue) + ": " + interfaceC7187.mo12357(iIntValue).mo12356();
            case 3:
                C7127 c7127 = (C7127) obj2;
                C7191 c71912 = (C7191) obj;
                c71912.getClass();
                C7191.m12411(c71912, "first", c7127.f19086.getDescriptor());
                C7191.m12411(c71912, "second", c7127.f19085.getDescriptor());
                C7191.m12411(c71912, "third", c7127.f19084.getDescriptor());
                return c5175;
            case 4:
                C7178 c7178 = (C7178) obj2;
                C7191 c71913 = (C7191) obj;
                c71913.getClass();
                C7191.m12411(c71913, "type", C7131.f19092);
                C7191.m12411(c71913, "value", AbstractC5061.m10032("kotlinx.serialization.Polymorphic<" + c7178.f19173.getSimpleName() + '>', C7193.f19210, new InterfaceC7187[0]));
                EmptyList emptyList = c7178.f19172;
                emptyList.getClass();
                c71913.f19206 = emptyList;
                return c5175;
            case 5:
                InterfaceC7341 interfaceC7341 = ((C7335) obj2).f19557;
                return Boolean.valueOf(interfaceC7341 != null ? interfaceC7341.mo1475(obj) : true);
            case 6:
                StringBuilder sb = (StringBuilder) obj2;
                Byte b = (Byte) obj;
                byte bByteValue = b.byteValue();
                if (bByteValue == 32) {
                    sb.append("%20");
                } else if (AbstractC8106.f22408.contains(b) || AbstractC8106.f22406.contains(b)) {
                    sb.append((char) bByteValue);
                } else {
                    sb.append(AbstractC8106.m13540(bByteValue));
                }
                return c5175;
            case 7:
                C8154 c8154 = (C8154) obj;
                c8154.getClass();
                c8154.f22499 = AbstractC9121.m14657((C4292) obj2);
                return c5175;
            case 8:
                C8755 c8755 = (C8755) obj;
                AbstractC3056.m6668(-3540602977891143347L);
                c8755.getClass();
                for (C7148 c7148 : (List) obj2) {
                    String strM14426 = AbstractC8754.m14426(c7148, AbstractC3056.m6668(-3540478612818120371L));
                    if (strM14426 == null) {
                        strM14426 = AbstractC3056.m6668(-3540498958078201523L);
                    }
                    c8755.m14432(c7148, strM14426);
                }
                return c5175;
            case 9:
                FriendInfo friendInfo = (FriendInfo) obj2;
                C8755 c87552 = (C8755) obj;
                c87552.m14432(friendInfo.uin, AbstractC2442.m4573(-3540602977891143347L, c87552, -3540546185538588339L));
                c87552.m14432(friendInfo.remark, AbstractC3056.m6668(-3540546142588915379L));
                c87552.m14432(friendInfo.name, AbstractC3056.m6668(-3540545876300943027L));
                c87552.m14432(Boolean.valueOf(friendInfo.isVip), AbstractC3056.m6668(-3540546146883882675L));
                c87552.m14432(Integer.valueOf(friendInfo.vipLevel), AbstractC3056.m6668(-3540546133998980787L));
                return c5175;
            case 10:
                GroupInfo groupInfo = (GroupInfo) obj2;
                C8755 c87553 = (C8755) obj;
                c87553.m14432(groupInfo.GroupUin, AbstractC2442.m4573(-3540602977891143347L, c87553, -3540544128249253555L));
                c87553.m14432(groupInfo.GroupName, AbstractC3056.m6668(-3540544115364351667L));
                c87553.m14432(groupInfo.GroupOwner, AbstractC3056.m6668(-3540544119659318963L));
                String strM6668 = AbstractC3056.m6668(-3540544106774417075L);
                AbstractC3056.m6668(-3540547847690931891L);
                C8763 c8763 = new C8763();
                AbstractC3056.m6668(-3540533734428397235L);
                ArrayList<String> arrayList = groupInfo.AdminList;
                AbstractC3056.m6668(-3540544188378795699L);
                arrayList.getClass();
                c8763.m14433(arrayList);
                c87553.m14432(new C7153(c8763.f24691), strM6668);
                return c5175;
            case 11:
                NewFriendInfo newFriendInfo = (NewFriendInfo) obj2;
                C8755 c87554 = (C8755) obj;
                c87554.m14432(newFriendInfo.uin, AbstractC2442.m4573(-3540602977891143347L, c87554, -3540546185538588339L));
                c87554.m14432(newFriendInfo.remark, AbstractC3056.m6668(-3540546142588915379L));
                c87554.m14432(newFriendInfo.nickname, AbstractC3056.m6668(-3540545876300943027L));
                c87554.m14432(Integer.valueOf(newFriendInfo.sex), AbstractC3056.m6668(-3540549471188569779L));
                c87554.m14432(Integer.valueOf(newFriendInfo.age), AbstractC3056.m6668(-3540549458303667891L));
                return c5175;
            case 12:
                MessageData messageData = (MessageData) obj2;
                C8755 c87555 = (C8755) obj;
                c87555.m14432(messageData.UserUin, AbstractC2442.m4573(-3540602977891143347L, c87555, -3540550746793856691L));
                c87555.m14432(messageData.SenderNickName, AbstractC3056.m6668(-3540550716729085619L));
                c87555.m14432(Long.valueOf(messageData.MessageTime), AbstractC3056.m6668(-3540552524910317235L));
                c87555.m14432(messageData.MessageContent, AbstractC3056.m6668(-3540513019801128627L));
                c87555.m14432(Integer.valueOf(messageData.MessageType), AbstractC3056.m6668(-3540550819808300723L));
                return c5175;
            case 13:
                C2473 c2473 = (C2473) obj2;
                AbstractC2484 abstractC2484 = (AbstractC2484) obj;
                AbstractC3056.m6668(-3540420957177138867L);
                abstractC2484.getClass();
                C8784 c8784 = c2473.f7404;
                DialogXRecycleView dialogXRecycleView = c2473.f7406;
                c8784.getClass();
                if ((AbstractC2464.m4856(196611, dialogXRecycleView.getLayoutDirection()) & 16711680) == 0) {
                    Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
                } else if (abstractC2484.itemView.getParent() != c2473.f7406) {
                    Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
                } else {
                    VelocityTracker velocityTracker = c2473.f7397;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                    }
                    c2473.f7397 = VelocityTracker.obtain();
                    c2473.f7413 = 0.0f;
                    c2473.f7409 = 0.0f;
                    c2473.m4874(abstractC2484, 2);
                }
                return c5175;
            default:
                C1251 c1251 = (C1251) obj2;
                C9102 c9102 = (C9102) obj;
                c9102.getClass();
                ((C5806) c1251.f3628).f15924 = c9102;
                EditText editText = (EditText) c1251.f3635;
                if (editText == null) {
                    AbstractC4394.m8918("inputEdit");
                    throw null;
                }
                editText.setHint("回复：@" + c9102.getNickname() + ":\n" + c9102.getContent());
                EditText editText2 = (EditText) c1251.f3635;
                if (editText2 != null) {
                    editText2.postDelayed(new RunnableC8815(c1251, 3), 200L);
                    return c5175;
                }
                AbstractC4394.m8918("inputEdit");
                throw null;
        }
    }
}
