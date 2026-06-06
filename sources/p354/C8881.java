package p354;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import p007.AbstractC6133;
import top.suzhelan.qstory.ui.viewmodel.SettingPageTransitionDirection;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪兰子世.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8881 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final SettingPageTransitionDirection f25034;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f25035;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f25036;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f25037;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final DirectoryUiInfo f25038;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25039;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final List f25040;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final String f25041;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final List f25042;

    public C8881(String str, DirectoryUiInfo directoryUiInfo, int i, int i2, boolean z, SettingPageTransitionDirection settingPageTransitionDirection, String str2, List list, List list2) {
        AbstractC3056.m6668(-3540757497929551539L);
        AbstractC3056.m6668(-3540714234723978931L);
        settingPageTransitionDirection.getClass();
        AbstractC3056.m6668(-3540714148824633011L);
        AbstractC3056.m6668(-3540716820294291123L);
        list.getClass();
        AbstractC3056.m6668(-3540716777344618163L);
        list2.getClass();
        this.f25039 = str;
        this.f25038 = directoryUiInfo;
        this.f25037 = i;
        this.f25036 = i2;
        this.f25035 = z;
        this.f25034 = settingPageTransitionDirection;
        this.f25041 = str2;
        this.f25040 = list;
        this.f25042 = list2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C8881 m14520(C8881 c8881, DirectoryUiInfo directoryUiInfo, int i, int i2, boolean z, SettingPageTransitionDirection settingPageTransitionDirection, String str, List list, List list2, int i3) {
        DirectoryUiInfo directoryUiInfo2 = directoryUiInfo;
        String str2 = c8881.f25039;
        if ((i3 & 2) != 0) {
            directoryUiInfo2 = c8881.f25038;
        }
        if ((i3 & 4) != 0) {
            i = c8881.f25037;
        }
        if ((i3 & 8) != 0) {
            i2 = c8881.f25036;
        }
        if ((i3 & 16) != 0) {
            z = c8881.f25035;
        }
        if ((i3 & 32) != 0) {
            settingPageTransitionDirection = c8881.f25034;
        }
        if ((i3 & 64) != 0) {
            str = c8881.f25041;
        }
        if ((i3 & 128) != 0) {
            list = c8881.f25040;
        }
        if ((i3 & 256) != 0) {
            list2 = c8881.f25042;
        }
        List list3 = list2;
        c8881.getClass();
        AbstractC3056.m6668(-3540757497929551539L);
        str2.getClass();
        AbstractC3056.m6668(-3540714234723978931L);
        settingPageTransitionDirection.getClass();
        AbstractC3056.m6668(-3540714148824633011L);
        str.getClass();
        AbstractC3056.m6668(-3540716820294291123L);
        list.getClass();
        AbstractC3056.m6668(-3540716777344618163L);
        list3.getClass();
        List list4 = list;
        String str3 = str;
        SettingPageTransitionDirection settingPageTransitionDirection2 = settingPageTransitionDirection;
        boolean z2 = z;
        int i4 = i2;
        return new C8881(str2, directoryUiInfo2, i, i4, z2, settingPageTransitionDirection2, str3, list4, list3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8881)) {
            return false;
        }
        C8881 c8881 = (C8881) obj;
        return AbstractC4394.m8917(this.f25039, c8881.f25039) && AbstractC4394.m8917(this.f25038, c8881.f25038) && this.f25037 == c8881.f25037 && this.f25036 == c8881.f25036 && this.f25035 == c8881.f25035 && this.f25034 == c8881.f25034 && AbstractC4394.m8917(this.f25041, c8881.f25041) && AbstractC4394.m8917(this.f25040, c8881.f25040) && AbstractC4394.m8917(this.f25042, c8881.f25042);
    }

    public final int hashCode() {
        int iHashCode = this.f25039.hashCode() * 31;
        DirectoryUiInfo directoryUiInfo = this.f25038;
        return this.f25042.hashCode() + AbstractC0053.m159(this.f25040, AbstractC6133.m11539((this.f25034.hashCode() + AbstractC0053.m140(AbstractC0053.m143(this.f25036, AbstractC0053.m143(this.f25037, (iHashCode + (directoryUiInfo == null ? 0 : directoryUiInfo.hashCode())) * 31, 31), 31), 31, this.f25035)) * 31, 31, this.f25041), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540716622725795507L));
        AbstractC6133.m11531(sb, this.f25039, -3540717052222525107L);
        sb.append(this.f25038);
        sb.append(AbstractC3056.m6668(-3540716966323179187L));
        AbstractC6133.m11533(sb, this.f25037, -3540717391524941491L);
        AbstractC6133.m11533(sb, this.f25036, -3540717331395399347L);
        sb.append(this.f25035);
        sb.append(AbstractC3056.m6668(-3540717245496053427L));
        sb.append(this.f25034);
        sb.append(AbstractC3056.m6668(-3540717679287750323L));
        AbstractC6133.m11531(sb, this.f25041, -3540717623453175475L);
        sb.append(this.f25040);
        sb.append(AbstractC3056.m6668(-3540717550438731443L));
        sb.append(this.f25042);
        sb.append(')');
        return sb.toString();
    }
}
