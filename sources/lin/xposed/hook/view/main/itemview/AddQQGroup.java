package lin.xposed.hook.view.main.itemview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.compose.animation.core.C0325;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.C3251;
import com.google.gson.C3252;
import java.util.ArrayList;
import java.util.Map;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p257.C8194;
import p257.C8201;
import p348.InterfaceC8858;
import p349.C8861;
import p398.C9149;
import retrofit2.C5754;
import retrofit2.InterfaceC5777;
import retrofit2.InterfaceC5794;
import top.suzhelan.qstory.entity.QSResult;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class AddQQGroup extends OtherViewItemInfo {
    public AddQQGroup(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getOnClick$0(final View view) {
        C8194.m13689(AbstractC3056.m6668(-3540396617597472435L));
        C8861 c8861 = C8861.f24973;
        C3251 c3251 = new C3251();
        c3251.m7347();
        C3252 c3252M7348 = c3251.m7348();
        C0325 c0325 = new C0325(19);
        c0325.m971(AbstractC3056.m6668(-3540785410922008243L));
        C8861.f24973.getClass();
        c0325.f1095 = C8861.m14507(false);
        ((ArrayList) c0325.f1094).add(new C9149(c3252M7348));
        Object objM547 = c0325.m970().m547(InterfaceC8858.class);
        AbstractC3056.m6668(-3540785840418737843L);
        objM547.getClass();
        ((InterfaceC8858) objM547).m14498().mo11105(new InterfaceC5794() { // from class: lin.xposed.hook.view.main.itemview.AddQQGroup.1
            @Override // retrofit2.InterfaceC5794
            public void onFailure(InterfaceC5777<QSResult<Map<String, String>>> interfaceC5777, Throwable th) {
                String strM6668 = AbstractC3056.m6668(-3540396166625906355L);
                String str = AbstractC6154.f16778;
                AbstractC6154.m11574(strM6668, th.toString(), th, true);
                C8194.m13692();
                AbstractC6151.m11561(AbstractC3056.m6668(-3540396166625906355L));
            }

            @Override // retrofit2.InterfaceC5794
            public void onResponse(InterfaceC5777<QSResult<Map<String, String>>> interfaceC5777, C5754<QSResult<Map<String, String>>> c5754) {
                C8194.m13692();
                QSResult qSResult = (QSResult) c5754.f15756;
                if (qSResult == null || !qSResult.isSuccess()) {
                    return;
                }
                AddQQGroup.this.showDialog(view.getContext(), qSResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showDialog$1(String[] strArr, Map map, Context context, C8201 c8201, CharSequence charSequence, int i) {
        String str = (String) map.get(strArr[i]);
        String strM6668 = AbstractC3056.m6668(-3540523744334466739L);
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540524276910411443L, sb, str);
        sb.append(AbstractC3056.m6668(-3540524568968187571L));
        context.startActivity(new Intent(strM6668, Uri.parse(sb.toString())));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialog(Context context, QSResult<Map<String, String>> qSResult) {
        Map<String, String> data = qSResult.getData();
        String[] strArr = (String[]) data.keySet().toArray(new String[0]);
        C8201 c8201M13700 = C8201.m13700();
        c8201M13700.f22614 = AbstractC3056.m6668(-3540396639072308915L);
        c8201M13700.m13709();
        c8201M13700.f22626 = qSResult.getMsg();
        c8201M13700.m13709();
        c8201M13700.m13710(strArr);
        c8201M13700.f22608 = new C5564(strArr, data, context, 0);
        c8201M13700.m13713();
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public String getLeftText() {
        return AbstractC3056.m6668(-3540396132266167987L);
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public View.OnClickListener getOnClick() {
        return new ViewOnClickListenerC5565(this, 0);
    }
}
