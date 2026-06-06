package p035;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import lin.xposed.hook.view.main.itemview.Update;
import top.suzhelan.qstory.ui.activity.SettingActivity;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6345 implements InvocationHandler {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Context f17473;

    public C6345(Context context) {
        this.f17473 = context;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (!method.getName().equals(AbstractC3056.m6668(-3540508505790500531L))) {
            return null;
        }
        boolean zHasUpdate = Update.hasUpdate();
        Context context = this.f17473;
        if (zHasUpdate) {
            Update.showUpdateDialog((Activity) context, new ViewOnClickListenerC6344(this));
            return null;
        }
        context.startActivity(new Intent(context, (Class<?>) SettingActivity.class));
        return null;
    }
}
