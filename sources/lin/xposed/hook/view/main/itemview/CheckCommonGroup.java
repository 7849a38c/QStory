package lin.xposed.hook.view.main.itemview;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.bumptech.glide.AbstractC3056;
import kotlin.Metadata;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import net.bytebuddy.description.method.MethodDescription;
import p010.AbstractC6151;
import p257.C8224;
import p392.AbstractC9118;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Llin/xposed/hook/view/main/itemview/CheckCommonGroup;", "Llin/xposed/hook/view/main/itemview/base/OtherViewItemInfo;", "Landroid/content/Context;", "context", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Landroid/content/Context;)V", "", "uin", "Lkotlin/飘花落叶言子楪兰苏哲世;", "openCommonGroupPage", "(Landroid/content/Context;J)V", "", "getLeftText", "()Ljava/lang/String;", "Landroid/view/View$OnClickListener;", "getOnClick", "()Landroid/view/View$OnClickListener;", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class CheckCommonGroup extends OtherViewItemInfo {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckCommonGroup(Context context) {
        super(context);
        AbstractC3056.m6668(-3540495801277238963L);
        context.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOnClick$lambda$0(CheckCommonGroup checkCommonGroup, View view) {
        C8224 c8224 = new C8224();
        c8224.f22614 = AbstractC3056.m6668(-3540423894934769331L);
        c8224.mo13703();
        c8224.f22626 = AbstractC3056.m6668(-3540427408218017459L);
        c8224.mo13703();
        c8224.f22629 = AbstractC3056.m6668(-3540436273030516403L);
        c8224.mo13703();
        c8224.f22625 = AbstractC3056.m6668(-3540427386743180979L);
        c8224.mo13703();
        c8224.f22623 = new C5563(checkCommonGroup, view, 0);
        c8224.m13713();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getOnClick$lambda$0$0(CheckCommonGroup checkCommonGroup, View view, C8224 c8224, View view2, String str) {
        str.getClass();
        String string = AbstractC5143.m10150(str).toString();
        if (string.length() == 0) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540426931476647603L));
            return false;
        }
        Long lM10135 = AbstractC5138.m10135(string);
        if (lM10135 == null || lM10135.longValue() < 10000) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540426918591745715L));
            return false;
        }
        Context context = view.getContext();
        AbstractC3056.m6668(-3540424766813130419L);
        context.getClass();
        checkCommonGroup.openCommonGroupPage(context, lM10135.longValue());
        return true;
    }

    private final void openCommonGroupPage(Context context, long uin) {
        try {
            Intent intent = new Intent(context, (Class<?>) AbstractC9118.f25492.loadClass(AbstractC3056.m6668(-3540426600764165811L)));
            intent.putExtra(AbstractC3056.m6668(-3540426368835931827L), 2);
            intent.putExtra(AbstractC3056.m6668(-3540426828397432499L), context.hashCode());
            intent.putExtra(AbstractC3056.m6668(-3540426781152792243L), true);
            intent.putExtra(AbstractC3056.m6668(-3540426716728282803L), true);
            intent.putExtra(AbstractC3056.m6668(-3540486133305855667L), AbstractC3056.m6668(-3540427141930045107L) + uin);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540426961541418675L) + e.getMessage());
        }
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public String getLeftText() {
        return AbstractC3056.m6668(-3540423894934769331L);
    }

    @Override // lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo
    public View.OnClickListener getOnClick() {
        return new ViewOnClickListenerC5565(this, 1);
    }
}
