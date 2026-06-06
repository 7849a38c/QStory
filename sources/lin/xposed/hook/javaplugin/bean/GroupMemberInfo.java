package lin.xposed.hook.javaplugin.bean;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p007.AbstractC6133;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class GroupMemberInfo {
    public boolean IsAdmin;
    public boolean IsOwner;
    public long Join_Time;
    public long Last_AvtivityTime;
    public String NickName;
    public int UserLevel;
    public String UserName;
    public String UserUin;
    public Object sourceInfo;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540494164894699187L));
        sb.append(this.UserUin);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540494036045680307L));
        sb.append(this.UserName);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540493980211105459L));
        sb.append(this.NickName);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540494491312213683L));
        AbstractC6133.m11533(sb, this.UserLevel, -3540494435477638835L);
        AbstractC6133.m11532(sb, this.Join_Time, -3540494362463194803L);
        AbstractC6133.m11532(sb, this.Last_AvtivityTime, -3540494272268881587L);
        sb.append(this.IsOwner);
        sb.append(AbstractC3056.m6668(-3540496973803310771L));
        return AbstractC0053.m150(sb, this.IsAdmin, '}');
    }
}
