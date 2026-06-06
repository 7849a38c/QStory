package lin.xposed.hook.view.main.itemview;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import p024.AbstractC6286;
import p035.AbstractC6336;
import p089.C7176;
import p175.AbstractC7734;
import p251.C8179;
import p391.C9111;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DeleteMethodInfo extends OtherViewItemInfo {
    public DeleteMethodInfo(Context context) {
        super(context);
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public String getLeftText() {
        return AbstractC3056.m6668(-3540394637617548979L);
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public View.OnClickListener getOnClick() {
        return new View.OnClickListener() { // from class: lin.xposed.hook.view.main.itemview.DeleteMethodInfo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC6286.f17369.f25480.clear();
                AbstractC0455.m1152(new C7176(25));
                if (C9111.f25479.length() == 0) {
                    C2632.m5294("storePath is empty(请使用KvHelper.initialize(String path)初始化");
                } else {
                    new C8179(C9111.f25479, "DexKitCache").m13648().clear();
                    AbstractC7734.m13025(AbstractC6336.f17458);
                }
            }
        };
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public String getTips() {
        return AbstractC3056.m6668(-3540394607552777907L);
    }
}
