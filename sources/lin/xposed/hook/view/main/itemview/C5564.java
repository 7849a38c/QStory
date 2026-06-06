package lin.xposed.hook.view.main.itemview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3742;
import com.kongzue.dialogx.interfaces.InterfaceC3751;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC4387;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.coroutines.AbstractC5398;
import lin.xposed.hook.util.qq.QQMessageUtils;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p037.C6357;
import p038.CallableC6406;
import p038.CallableC6417;
import p053.AbstractC6557;
import p095.C7203;
import p095.ExecutorC7204;
import p175.AbstractC7734;
import p230.C8048;
import p257.C8201;
import p257.C8204;
import p353.C8878;
import top.suzhelan.qstory.entity.PayItem;
import top.suzhelan.qstory.hook.item.C5919;
import top.suzhelan.qstory.hook.item.C5946;
import top.suzhelan.qstory.hook.item.CallableC5902;
import top.suzhelan.qstory.hook.item.chat.C5849;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: lin.xposed.hook.view.main.itemview.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5564 implements InterfaceC3742, InterfaceC6290, InterfaceC3751 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f15338;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f15339;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f15340;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15341;

    public /* synthetic */ C5564(JumpDataCard jumpDataCard, Context context, String str) {
        this.f15341 = 1;
        this.f15340 = jumpDataCard;
        this.f15339 = context;
        this.f15338 = str;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3751
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public void mo8081(AbstractC3737 abstractC3737) {
        Activity activity = (Activity) this.f15340;
        ArrayList arrayList = (ArrayList) this.f15338;
        List list = (List) this.f15339;
        C8204 c8204 = (C8204) abstractC3737;
        int i = C8878.f25030;
        activity.getClass();
        final C8048 c8048 = new C8048(list, activity);
        AbstractC3056.m6668(-3540495801277238963L);
        AbstractC3056.m6668(-3540421790400794291L);
        AbstractC3056.m6668(-3540715832451813043L);
        View viewInflate = AbstractC6557.m12029(activity).inflate(R.layout.layout_listview, (ViewGroup) null);
        AbstractC3056.m6668(-3540716296308281011L);
        viewInflate.getClass();
        ListView listView = (ListView) viewInflate;
        final C8878 c8878 = new C8878(arrayList);
        listView.setAdapter((ListAdapter) c8878);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: 飘花落叶言苏哲楪兰世子.飘花落叶言子楪世苏兰哲
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                view.getClass();
                AbstractC3056.m6668(-3540562957385879219L);
                AbstractC3056.m6668(-3540421184810405555L);
                Intent intent = new Intent(AbstractC3056.m6668(-3540523744334466739L));
                C8048 c80482 = c8048;
                String payUrl = ((PayItem) ((List) c80482.f22225).get(i2)).getPayUrl();
                AbstractC3056.m6668(-3540768029189361331L);
                payUrl.getClass();
                intent.setData(Uri.parse(payUrl));
                ((Activity) c80482.f22224).startActivity(intent);
            }
        });
        c8204.mo13706().f22642.addView(listView);
        ViewGroup viewGroup = c8204.mo13706().f22642;
        AbstractC3056.m6668(-3540767054231785139L);
        viewGroup.getClass();
        viewGroup.setVisibility(0);
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3742
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo4475(CharSequence charSequence, Object obj, int i) {
        int i2 = this.f15341;
        Object obj2 = this.f15338;
        Object obj3 = this.f15339;
        Object obj4 = this.f15340;
        switch (i2) {
            case 0:
                return AddQQGroup.lambda$showDialog$1((String[]) obj4, (Map) obj2, (Context) obj3, (C8201) obj, charSequence, i);
            default:
                return JumpDataCard.showTypeMenu$lambda$0((JumpDataCard) obj4, (Context) obj3, (String) obj2, (C8201) obj, charSequence, i);
        }
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo1469(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException, InvocationTargetException {
        Object objM162;
        Object objectField;
        List list;
        int i = this.f15341;
        Object obj = this.f15339;
        Object obj2 = this.f15338;
        Object obj3 = this.f15340;
        int i2 = 0;
        switch (i) {
            case 2:
                Object objInvoke = ((Method) obj2).invoke(methodHookParam.thisObject, null);
                C6312 c6312M11821 = C6312.m11821((Class) obj);
                c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                ((List) methodHookParam.getResult()).add(0, C6357.m11914(objInvoke, AbstractC3056.m6668(-3540400040686407347L), R.mipmap.ic_launcher_round, new CallableC5902((C5919) obj3, i2, c6312M11821.m11823(objInvoke, new Object[0]))));
                break;
            case 3:
                C5946 c5946 = (C5946) obj;
                Object obj4 = C5946.f16131;
                Object objInvoke2 = ((Method) obj3).invoke(methodHookParam.thisObject, null);
                C6312 c6312M118212 = C6312.m11821((Class) obj2);
                c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Object objM11823 = c6312M118212.m11823(objInvoke2, new Object[0]);
                objM11823.getClass();
                try {
                    Object objectField2 = XposedHelpers.getObjectField(objM11823, AbstractC3056.m6668(-3540515236004253363L));
                    list = objectField2 instanceof List ? (List) objectField2 : null;
                } catch (Throwable th) {
                    objM162 = AbstractC0053.m162(th);
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        objectField = XposedHelpers.getObjectField(it.next(), AbstractC3056.m6668(-3540637127176113843L));
                        if (objectField != null) {
                            Object objM11914 = C6357.m11914(objInvoke2, AbstractC3056.m6668(-3540568210130882227L), android.R.drawable.ic_menu_share, new CallableC5902(objectField, methodHookParam, c5946));
                            Object result = methodHookParam.getResult();
                            AbstractC3056.m6668(-3540568188656045747L);
                            result.getClass();
                            List listM8901 = AbstractC4387.m8901(result);
                            objM11914.getClass();
                            listM8901.add(0, objM11914);
                            break;
                        }
                    }
                }
                objM162 = Result.m8755constructorimpl(null);
                objectField = Result.m8761isFailureimpl(objM162) ? null : objM162;
                Object objM119142 = C6357.m11914(objInvoke2, AbstractC3056.m6668(-3540568210130882227L), android.R.drawable.ic_menu_share, new CallableC5902(objectField, methodHookParam, c5946));
                Object result2 = methodHookParam.getResult();
                AbstractC3056.m6668(-3540568188656045747L);
                result2.getClass();
                List listM89012 = AbstractC4387.m8901(result2);
                objM119142.getClass();
                listM89012.add(0, objM119142);
                break;
            case 4:
                final C5849 c5849 = (C5849) obj;
                methodHookParam.getClass();
                Object objInvoke3 = ((Method) obj3).invoke(methodHookParam.thisObject, null);
                C6312 c6312M118213 = C6312.m11821((Class) obj2);
                c6312M118213.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Object objM118232 = c6312M118213.m11823(objInvoke3, new Object[0]);
                Integer num = (Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540513157240082099L), objM118232);
                Object objM11826 = AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), objM118232);
                AbstractC3056.m6668(-3540665310751510195L);
                objM11826.getClass();
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ((ArrayList) objM11826).iterator();
                AbstractC3056.m6668(-3540419780356099763L);
                it2.getClass();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    AbstractC3056.m6668(-3540420287162240691L);
                    next.getClass();
                    C6312 c6312M118214 = C6312.m11821(next.getClass());
                    c6312M118214.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
                    c6312M118214.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
                    Object objM118233 = c6312M118214.m11823(next, new Object[0]);
                    if (objM118233 != null) {
                        String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), objM118233);
                        if (str != null) {
                            Locale locale = Locale.getDefault();
                            AbstractC3056.m6668(-3540422168357916339L);
                            locale.getClass();
                            String upperCase = str.toUpperCase(locale);
                            AbstractC3056.m6668(-3540422099638439603L);
                            upperCase.getClass();
                            arrayList2.add(upperCase);
                        }
                        num.getClass();
                        arrayList.add(QQMessageUtils.getPicElementUrl(num.intValue(), objM118233));
                    }
                }
                Object objM119143 = C6357.m11914(objInvoke3, AbstractC3056.m6668(-3540471070855548595L), R.mipmap.ic_launcher_round, new Callable(c5849, arrayList, arrayList2) { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪哲兰世苏

                    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
                    public final /* synthetic */ ArrayList f16014;

                    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
                    public final /* synthetic */ ArrayList f16015;

                    {
                        this.f16015 = arrayList;
                        this.f16014 = arrayList2;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Activity activityM13018 = AbstractC7734.m13018();
                        C7203 c7203 = AbstractC5394.f15030;
                        AbstractC5398.m10473(AbstractC5398.m10485(ExecutorC7204.f19229), null, null, new DownloadEmotion$downloadEmotion$1(this.f16015, this.f16014, activityM13018, null), 3);
                        return null;
                    }
                });
                Object result3 = methodHookParam.getResult();
                AbstractC3056.m6668(-3540568188656045747L);
                result3.getClass();
                List listM89013 = AbstractC4387.m8901(result3);
                objM119143.getClass();
                listM89013.add(0, objM119143);
                break;
            case 5:
                Object objInvoke4 = ((Method) obj2).invoke(methodHookParam.thisObject, null);
                C6312 c6312M118215 = C6312.m11821((Class) obj);
                c6312M118215.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                ((List) methodHookParam.getResult()).add(0, C6357.m11914(objInvoke4, AbstractC3056.m6668(-3540518916791226035L), R.mipmap.ic_launcher_round, new CallableC6406((C5851) obj3, QQMessageUtils.getMsgRecordPicUrlList(c6312M118215.m11823(objInvoke4, new Object[0])), i2)));
                break;
            default:
                Object objInvoke5 = ((Method) obj2).invoke(methodHookParam.thisObject, null);
                C6312 c6312M118216 = C6312.m11821((Class) obj);
                c6312M118216.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                ((List) methodHookParam.getResult()).add(0, C6357.m11914(objInvoke5, AbstractC3056.m6668(-3540530813850635955L), R.mipmap.ic_launcher_round, new CallableC6417((C5851) obj3, QQMessageUtils.getMsgRecordPicUrlList(c6312M118216.m11823(objInvoke5, new Object[0])), i2)));
                break;
        }
    }

    public /* synthetic */ C5564(Object obj, Object obj2, Object obj3, int i) {
        this.f15341 = i;
        this.f15340 = obj;
        this.f15338 = obj2;
        this.f15339 = obj3;
    }
}
