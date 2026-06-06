package lin.xposed.hook.javaplugin.bean;

import com.alibaba.fastjson2.InterfaceC2916;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
public class FriendInfo {
    public String name;
    public String remark;
    public String uin;
    public boolean isVip = false;
    public int vipLevel = 0;

    public String toString() {
        return InterfaceC2916.m6375(this);
    }
}
