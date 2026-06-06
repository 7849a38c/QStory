package p319;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C2451;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.load.engine.C3004;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import io.ktor.util.C4210;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.util.qq.QQEnvTool;
import org.json.JSONException;
import p053.AbstractC6557;
import p075.C6954;
import p175.AbstractC7734;
import p217.AbstractC7964;
import p217.InterfaceC7958;
import p217.InterfaceC7959;
import p257.C8208;
import p257.C8236;
import p323.AbstractC8725;
import p323.C8726;
import p323.C8727;
import p323.C8731;
import p324.C8734;
import p324.C8735;
import top.suzhelan.qstory.hook.item.stickerpanel.adapter.StickerDirAdapter$SpecialAction;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;
import top.suzhelan.sticker.sdk.net.StickerSdkConfig;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8685 implements InterfaceC7958, InterfaceC7959 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C8700 f24493;

    public /* synthetic */ C8685(C8700 c8700) {
        this.f24493 = c8700;
    }

    @Override // p217.InterfaceC7959
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public void mo1468(AbstractC7964 abstractC7964, View view, int i) {
        Activity activity;
        Map map;
        AbstractC3056.m6668(-3540420927112367795L);
        AbstractC3056.m6668(-3540420927112367795L);
        C8700 c8700 = this.f24493;
        C8731 c8731 = c8700.f24541;
        List list = c8731.f22043;
        C2451 c2451 = c8731.f7297;
        Object objM8831 = AbstractC4343.m8831(i, list);
        C8727 c8727 = objM8831 instanceof C8727 ? (C8727) objM8831 : null;
        StickerDirAdapter$SpecialAction stickerDirAdapter$SpecialAction = c8727 != null ? c8727.f24612 : null;
        int i2 = -1;
        int i3 = stickerDirAdapter$SpecialAction == null ? -1 : AbstractC8683.f24490[stickerDirAdapter$SpecialAction.ordinal()];
        int i4 = 0;
        int i5 = 1;
        if (i3 == -1) {
            Object objM88312 = AbstractC4343.m8831(i, c8731.f22043);
            C8726 c8726 = objM88312 instanceof C8726 ? (C8726) objM88312 : null;
            String str = c8726 != null ? c8726.f24611 : null;
            if (str == null) {
                return;
            }
            C8735.f24637.getClass();
            if (C8735.m14405().equals(str)) {
                return;
            }
            AbstractC3056.m6668(-3540559100505247411L);
            C8735.m14407().m14638(str, AbstractC3056.m6668(-3540558623763877555L));
            AbstractC3056.m6668(-3540559100505247411L);
            if (!AbstractC4394.m8917(c8731.f24626, str)) {
                String str2 = c8731.f24626;
                c8731.f24626 = str;
                Iterator it = c8731.f22043.iterator();
                int i6 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i6 = -1;
                        break;
                    }
                    AbstractC8725 abstractC8725 = (AbstractC8725) it.next();
                    if ((abstractC8725 instanceof C8726) && AbstractC4394.m8917(((C8726) abstractC8725).f24611, str2)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                Iterator it2 = c8731.f22043.iterator();
                int i7 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    AbstractC8725 abstractC87252 = (AbstractC8725) it2.next();
                    if ((abstractC87252 instanceof C8726) && AbstractC4394.m8917(((C8726) abstractC87252).f24611, str)) {
                        i2 = i7;
                        break;
                    }
                    i7++;
                }
                if (i6 >= 0) {
                    c2451.m4801(AbstractC3056.m6668(-3540560341750795955L), i6, 1);
                }
                if (i2 >= 0) {
                    c2451.m4801(AbstractC3056.m6668(-3540560341750795955L), i2, 1);
                }
                if (i6 < 0 && i2 < 0) {
                    c8731.m4781();
                }
            }
            C8700.m14382();
            c8700.m14383(str);
            DialogXRecycleView dialogXRecycleView = c8700.f24540;
            if (dialogXRecycleView != null) {
                dialogXRecycleView.post(new RunnableC8686(c8700, i4));
                return;
            }
            return;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                C4210.m8621();
                return;
            }
            C8735.f24637.getClass();
            StickerSdkConfig.setSTICKER_DIR(C8735.m14403());
            String currentUin = QQEnvTool.getCurrentUin();
            AbstractC3056.m6668(-3540420712364002995L);
            currentUin.getClass();
            StickerSdkConfig.setUSER_UIN(currentUin);
            String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
            AbstractC3056.m6668(-3540420647939493555L);
            currentAccountNickName.getClass();
            StickerSdkConfig.setUSER_NICKNAME(currentAccountNickName);
            Activity activityM13018 = AbstractC7734.m13018();
            if (activityM13018 == null) {
                return;
            }
            C3004 c3004 = new C3004(activityM13018, 3);
            C8236 c8236 = (C8236) c3004.f9535;
            c8236.f11585 = (int) (((double) AbstractC3737.m8045().getResources().getDisplayMetrics().heightPixels) * 0.8d);
            c8236.m13744();
            c8236.f22763 = new C8681(c3004);
            c8236.m13744();
            c8236.f22771 = false;
            C8682 c8682 = new C8682(c3004, i5);
            c8236.f22766 = c8682;
            if (c8236.f11579) {
                c8682.mo8079(c8236.f22765);
            }
            c8236.m13742();
            return;
        }
        C8684 c8684 = new C8684(c8700, 0);
        AbstractC3056.m6668(-3540562502119345843L);
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(objInvoke);
        } catch (Exception unused) {
        }
        if (map == null) {
            activity = null;
        } else {
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    activity = (Activity) declaredField3.get(obj);
                    break;
                }
                activity = null;
            }
            activity = null;
        }
        View viewInflate = AbstractC6557.m12029(activity).inflate(R.layout.dialog_sticker_setting, (ViewGroup) null);
        C8236 c8236M13741 = C8236.m13741();
        c8236M13741.f22760 = AbstractC3056.m6668(-3540562407630065331L);
        c8236M13741.m13744();
        c8236M13741.f22763 = new C8681(viewInflate, c8684);
        c8236M13741.m13744();
        c8236M13741.m13742();
    }

    @Override // p217.InterfaceC7958
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo13411(AbstractC7964 abstractC7964, View view, int i) throws JSONException, IOException {
        AbstractC3056.m6668(-3540562957385879219L);
        AbstractC3056.m6668(-3540420927112367795L);
        C8700 c8700 = this.f24493;
        Object objM8831 = AbstractC4343.m8831(i, c8700.f24541.f22043);
        C8726 c8726 = objM8831 instanceof C8726 ? (C8726) objM8831 : null;
        String str = c8726 != null ? c8726.f24611 : null;
        if (str == null) {
            return false;
        }
        C8684 c8684 = new C8684(c8700, 1);
        AbstractC3056.m6668(-3540559100505247411L);
        AbstractC3056.m6668(-3540563395472543411L);
        C8735.f24637.getClass();
        File file = new File(C8735.m14403(), str);
        if (file.exists()) {
            C8734.f24629.getClass();
            C8734 c8734M12233 = C6954.m12233(file);
            if (!new File(file, AbstractC3056.m6668(-3540558941591457459L)).exists()) {
                C6954.m12235(file, c8734M12233);
            }
            List listM12234 = C6954.m12234(file);
            View viewInflate = AbstractC6557.m12029(AbstractC7734.m13018()).inflate(R.layout.dialog_change_sticker_dir, (ViewGroup) null);
            C8236 c8236M13741 = C8236.m13741();
            c8236M13741.f22760 = AbstractC3056.m6668(-3540563322458099379L);
            c8236M13741.m13744();
            c8236M13741.f22763 = new C8694(viewInflate, file, str, c8734M12233, listM12234, c8684);
            c8236M13741.m13744();
            c8236M13741.f22771 = false;
            c8236M13741.m13742();
        } else {
            C8208.m13719(AbstractC3056.m6668(-3540563365407772339L)).m13723();
        }
        return true;
    }
}
