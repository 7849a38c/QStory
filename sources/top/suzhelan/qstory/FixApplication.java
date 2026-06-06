package top.suzhelan.qstory;

import android.app.Application;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.DialogX$THEME;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p033.AbstractC6321;
import p261.AbstractC8244;
import p342.C8817;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/FixApplication;", "Landroid/app/Application;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class FixApplication extends Application {
    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        String str = C8817.f24808;
        String str2 = getDataDir().getAbsolutePath() + AbstractC3056.m6668(-3540650205351530163L);
        AbstractC3056.m6668(-3540540224123981491L);
        C8817.f24808 = str2;
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        AbstractC3737.m8047(this);
        AbstractC8244.f22821 = DialogX$THEME.AUTO;
    }
}
