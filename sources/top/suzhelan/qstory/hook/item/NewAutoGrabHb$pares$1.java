package top.suzhelan.qstory.hook.item;

import android.content.Context;
import android.content.Intent;
import bsh.C2660;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.android.dx.io.Opcodes;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import kotlin.text.Regex;
import kotlinx.coroutines.AbstractC5398;
import kotlinx.coroutines.InterfaceC5400;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p035.AbstractC6336;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import p322.C8721;
import p322.C8722;
import p322.C8723;
import p322.C8724;
import p391.C9111;
import p392.AbstractC9118;
import p392.C9114;
import p392.C9116;
import p392.C9119;
import p392.C9122;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.suzhelan.qstory.hook.item.NewAutoGrabHb$pares$1", f = "NewAutoGrabHb.kt", l = {194, Opcodes.AND_INT_LIT16}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class NewAutoGrabHb$pares$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ String $authkey;
    final /* synthetic */ String $billNo;
    final /* synthetic */ String $notice;
    final /* synthetic */ Ref$ObjectRef<String> $peerUid;
    final /* synthetic */ int $redChannel;
    final /* synthetic */ Ref$ObjectRef<String> $senderName;
    final /* synthetic */ long $senderUin;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ C5944 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAutoGrabHb$pares$1(int i, String str, String str2, Ref$ObjectRef<String> ref$ObjectRef, long j, C5944 c5944, String str3, Ref$ObjectRef<String> ref$ObjectRef2, InterfaceC4356<? super NewAutoGrabHb$pares$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$redChannel = i;
        this.$authkey = str;
        this.$billNo = str2;
        this.$peerUid = ref$ObjectRef;
        this.$senderUin = j;
        this.this$0 = c5944;
        this.$notice = str3;
        this.$senderName = ref$ObjectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new NewAutoGrabHb$pares$1(this.$redChannel, this.$authkey, this.$billNo, this.$peerUid, this.$senderUin, this.this$0, this.$notice, this.$senderName, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((NewAutoGrabHb$pares$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException, TimeoutException {
        long j;
        long j2;
        String string;
        int i;
        String string2;
        Collection collectionM8816;
        Object objM10495;
        String strM6668;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        C5175 c5175 = C5175.f14739;
        if (i2 == 0) {
            AbstractC5184.m10206(obj);
            int i3 = this.$redChannel;
            String str = this.$authkey;
            str.getClass();
            String str2 = this.$billNo;
            str2.getClass();
            C8722 c8722 = new C8722(str, str2, this.$peerUid.element, i3, String.valueOf(this.$senderUin));
            C8721.f24588.getClass();
            Class clsM14398 = C8721.m14398();
            Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC9118.m14655(AbstractC3056.m6668(-3540474193296772787L)));
            C9122 c9122M14677 = C9122.m14677(qRouteApi.getClass());
            c9122M14677.f25501 = String.class;
            c9122M14677.f25499 = AbstractC3056.m6668(-3540474536894156467L);
            String str3 = (String) c9122M14677.m14681(qRouteApi, new Object[0]);
            String pSkey = QQEnvTool.getPSkey(AbstractC3056.m6668(-3540474489649516211L));
            String currentUin = QQEnvTool.getCurrentUin();
            String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
            StringBuilder sb = new StringBuilder();
            AbstractC6133.m11547(-3540478312170409651L, sb, -3540479042314849971L);
            j = -3540478312170409651L;
            AbstractC6133.m11531(sb, c8722.f24592, -3540403249026977459L);
            sb.append(AbstractC3056.m6668(-3540479042314849971L));
            AbstractC6133.m11533(sb, c8722.f24594, -3540403210372271795L);
            sb.append(AbstractC3056.m6668(-3540479042314849971L));
            String str4 = c8722.f24591;
            AbstractC6133.m11531(sb, str4, -3540403154537696947L);
            AbstractC6133.m11547(-3540479042314849971L, sb, -3540463271194939059L);
            AbstractC6133.m11547(-3540403124472925875L, sb, -3540479042314849971L);
            AbstractC6133.m11531(sb, str4, -3540403064343383731L);
            AbstractC6133.m11544(-3540479042314849971L, sb, currentAccountNickName);
            AbstractC6133.m11547(-3540403055753449139L, sb, -3540479042314849971L);
            AbstractC6133.m11547(-3540499731172314803L, sb, -3540402995623906995L);
            sb.append(AbstractC3056.m6668(-3540479042314849971L));
            AbstractC6133.m11531(sb, c8722.f24593, -3540401324881628851L);
            AbstractC6133.m11544(-3540479042314849971L, sb, currentUin);
            AbstractC6133.m11547(-3540401303406792371L, sb, -3540479042314849971L);
            AbstractC6133.m11531(sb, c8722.f24590, -3540401256162152115L);
            AbstractC6133.m11547(-3540479042314849971L, sb, -3540463271194939059L);
            AbstractC6133.m11547(-3540401191737642675L, sb, -3540479042314849971L);
            sb.append(AbstractC3056.m6668(-3540499731172314803L));
            String string3 = sb.toString();
            AbstractC3056.m6668(-3540421163335569075L);
            Object objM14653 = C9116.m14653(new Object[]{AbstractC6336.f17458}, new Class[]{Context.class}, AbstractC9118.m14655(AbstractC3056.m6668(-3540474369390431923L)));
            objM14653.getClass();
            C9122 c9122M146772 = C9122.m14677(objM14653.getClass());
            Class cls = Integer.TYPE;
            c9122M146772.m14682(String.class, String.class, cls, String.class, String.class, String.class);
            c9122M146772.f25501 = AbstractC9118.m14655(AbstractC3056.m6668(-3540401170262806195L));
            c9122M146772.f25499 = AbstractC3056.m6668(-3540474502534418099L);
            String strM66682 = AbstractC3056.m6668(-3540484191980637875L);
            int i4 = c8722.f24589;
            String str5 = (String) C9114.m14648(String.class, AbstractC3056.m6668(-3540477191183945395L), c9122M146772.m14681(objM14653, currentUin, strM66682, Integer.valueOf(i4), string3, pSkey, str3));
            str5.getClass();
            Object objM14652 = C9116.m14652(AbstractC9118.m14655(AbstractC3056.m6668(-3540479652200206003L)), new Object[0]);
            objM14652.getClass();
            j2 = -3540479042314849971L;
            XposedHelpers.callMethod(C9114.m14648(null, AbstractC3056.m6668(-3540479781049224883L), objM14652), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{AbstractC3056.m6668(-3540479729509617331L)});
            XposedHelpers.callMethod(C9114.m14648(null, AbstractC3056.m6668(-3540484084606455475L), objM14652), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{str5});
            XposedHelpers.callMethod(C9114.m14648(null, AbstractC3056.m6668(-3540484600002530995L), objM14652), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{String.valueOf(i4)});
            XposedHelpers.callMethod(C9114.m14648(null, AbstractC3056.m6668(-3540480193366085299L), objM14652), AbstractC3056.m6668(-3540479746689486515L), new Class[]{cls}, new Object[]{0});
            Object objCallMethod = XposedHelpers.callMethod(objM14652, AbstractC3056.m6668(-3540480163301314227L), new Object[0]);
            AbstractC3056.m6668(-3540664614966808243L);
            objCallMethod.getClass();
            byte[] bArrM14399 = C8721.m14399((byte[]) objCallMethod);
            C9114 c9114M14646 = C9114.m14646(AbstractC9118.m14655(AbstractC3056.m6668(-3540468330666413747L)));
            c9114M14646.f25485 = AbstractC3056.m6668(-3540477457471917747L);
            Object objM146532 = C9116.m14653(new Object[]{(Context) c9114M14646.m14649(null), clsM14398}, new Class[]{Context.class, Class.class}, AbstractC9118.m14655(AbstractC3056.m6668(-3540477002205384371L)));
            AbstractC3056.m6668(-3540628640320736947L);
            objM146532.getClass();
            Intent intent = (Intent) objM146532;
            intent.putExtra(AbstractC3056.m6668(-3540477289968193203L), AbstractC3056.m6668(-3540477272788324019L));
            intent.putExtra(AbstractC3056.m6668(-3540469292739088051L), bArrM14399);
            intent.putExtra(AbstractC3056.m6668(-3540500495676493491L), 30000L);
            C9122 c9122M146773 = C9122.m14677(intent.getClass());
            c9122M146773.f25499 = AbstractC3056.m6668(-3540479970027785907L);
            c9122M146773.m14682(AbstractC9118.m14655(AbstractC3056.m6668(-3540478269220736691L)));
            C9119 c9119 = AbstractC9118.f25492;
            Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540478269220736691L));
            AbstractC3056.m6668(-3540551476938297011L);
            clsM14655.getClass();
            Object objNewProxyInstance = Proxy.newProxyInstance(c9119, new Class[]{clsM14655}, new C2660(c8722, 3));
            AbstractC3056.m6668(-3540667101752872627L);
            objNewProxyInstance.getClass();
            c9122M146773.m14681(intent, objNewProxyInstance);
            Object appRuntime = QQEnvTool.getAppRuntime();
            appRuntime.getClass();
            AbstractC5061.m10031(appRuntime, AbstractC3056.m6668(-3540478123191848627L), intent);
            Object obj2 = c8722.f24595.get(10L, TimeUnit.SECONDS);
            AbstractC3056.m6668(-3540660732316372659L);
            obj2.getClass();
            JSONObject jSONObjectM6316 = InterfaceC2915.m6316((String) obj2);
            AbstractC3056.m6668(-3540635654002331315L);
            jSONObjectM6316.getClass();
            string = jSONObjectM6316.getString(AbstractC3056.m6668(-3540484458268610227L));
            if (string == null) {
                C8723.f24597.getClass();
                C9111 c9111 = C8723.f24596;
                String strM66683 = AbstractC3056.m6668(-3540635563808018099L);
                c9111.getClass();
                if (c9111.f25480.getBoolean(strM66683, false)) {
                    C5944 c5944 = this.this$0;
                    String strM66684 = AbstractC3056.m6668(-3540636070614159027L);
                    String str6 = this.$notice;
                    str6.getClass();
                    String str7 = this.$senderName.element;
                    AbstractC3056.m6668(-3540636001894682291L);
                    str7.getClass();
                    String str8 = this.$peerUid.element;
                    c5944.getClass();
                    AbstractC6151.m11561(C5944.m11263(strM66684, str6, str7, str8));
                    C5944 c59442 = this.this$0;
                    String strM66685 = AbstractC3056.m6668(-3540636070614159027L);
                    String str9 = this.$notice;
                    str9.getClass();
                    String str10 = this.$senderName.element;
                    AbstractC3056.m6668(-3540636001894682291L);
                    str10.getClass();
                    String str11 = this.$peerUid.element;
                    c59442.getClass();
                    C5944.m11262(strM66685, str9, str10, str11);
                    return c5175;
                }
            } else {
                JSONObject jSONObject = jSONObjectM6316.getJSONObject(AbstractC3056.m6668(-3540484376664231603L));
                String string4 = jSONObject.getString(AbstractC3056.m6668(-3540400156650524339L));
                String string5 = jSONObject.getString(AbstractC3056.m6668(-3540400096520982195L));
                string5.getClass();
                int i5 = Integer.parseInt(string5);
                string4.getClass();
                i = i5 / Integer.parseInt(string4);
                C5944 c59443 = this.this$0;
                String str12 = this.$notice;
                str12.getClass();
                String str13 = this.$peerUid.element;
                c59443.getClass();
                C8723.f24597.getClass();
                C9111 c91112 = C8723.f24596;
                String strM14639 = c91112.m14639(AbstractC3056.m6668(-3540398850980466355L), AbstractC3056.m6668(-3540498958078201523L));
                if (strM14639.length() <= 0 || !new Regex(AbstractC5138.m10128(strM14639, AbstractC3056.m6668(-3540445567339744947L), AbstractC3056.m6668(-3540498958078201523L))).matches(str13)) {
                    String strM146392 = c91112.m14639(AbstractC3056.m6668(-3540398769376087731L), AbstractC3056.m6668(-3540498958078201523L));
                    if (strM146392.length() > 0) {
                        if (strM146392.endsWith(AbstractC3056.m6668(-3540397725699034803L))) {
                            strM146392 = AbstractC5143.m10170(1, strM146392);
                        }
                        List<String> listSplit = new Regex(AbstractC3056.m6668(-3540397734288969395L)).split(strM146392, 0);
                        if (!listSplit.isEmpty()) {
                            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                            while (listIterator.hasPrevious()) {
                                if (listIterator.previous().length() != 0) {
                                    collectionM8816 = AbstractC4343.m8816(listIterator.nextIndex() + 1, listSplit);
                                    break;
                                }
                            }
                        }
                        collectionM8816 = EmptyList.INSTANCE;
                        boolean z = false;
                        String[] strArr = (String[]) collectionM8816.toArray(new String[0]);
                        int length = strArr.length;
                        int i6 = 0;
                        while (i6 < length) {
                            String str14 = strArr[i6];
                            if (AbstractC5143.m10171(str12, str14, z)) {
                                string2 = AbstractC3056.m6668(-3540636074909126323L).concat(str14);
                                break;
                            }
                            i6++;
                            z = false;
                        }
                    }
                    int i7 = c91112.f25480.getInt(AbstractC3056.m6668(-3540398619052232371L), 0);
                    if (i7 <= 0 || i >= i7) {
                        string2 = null;
                    } else {
                        BigDecimal bigDecimalDivide = new BigDecimal(i7).divide(new BigDecimal(100));
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        String string6 = bigDecimalDivide.setScale(2, roundingMode).toString();
                        AbstractC3056.m6668(-3540421163335569075L);
                        string6.getClass();
                        String string7 = new BigDecimal(i).divide(new BigDecimal(100)).setScale(2, roundingMode).toString();
                        AbstractC3056.m6668(-3540421163335569075L);
                        string7.getClass();
                        StringBuilder sb2 = new StringBuilder();
                        AbstractC6133.m11544(-3540634374102077107L, sb2, string7);
                        sb2.append(AbstractC3056.m6668(-3540634344037306035L));
                        sb2.append(string6);
                        sb2.append((char) 20803);
                        string2 = sb2.toString();
                    }
                } else {
                    string2 = AbstractC3056.m6668(-3540636109268864691L);
                }
                if (string2 == null) {
                    C5944 c59444 = this.this$0;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = string;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.I$0 = i;
                    this.label = 1;
                    c59444.getClass();
                    C8723.f24597.getClass();
                    C9111 c91113 = C8723.f24596;
                    String strM66686 = AbstractC3056.m6668(-3540398309814587059L);
                    c91113.getClass();
                    int i8 = c91113.f25480.getInt(strM66686, 0);
                    if (i8 <= 0 || (objM10495 = AbstractC5398.m10495(i8, this)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objM10495 = c5175;
                    }
                    if (objM10495 != coroutineSingletons) {
                    }
                }
                C8723.f24597.getClass();
                C9111 c91114 = C8723.f24596;
                String strM66687 = AbstractC3056.m6668(-3540635563808018099L);
                c91114.getClass();
                if (c91114.f25480.getBoolean(strM66687, false)) {
                    C5944 c59445 = this.this$0;
                    String strConcat = AbstractC3056.m6668(-3540635967534943923L).concat(string2);
                    String str15 = this.$notice;
                    str15.getClass();
                    String str16 = this.$senderName.element;
                    AbstractC3056.m6668(-3540636001894682291L);
                    str16.getClass();
                    String str17 = this.$peerUid.element;
                    c59445.getClass();
                    AbstractC6151.m11561(C5944.m11263(strConcat, str15, str16, str17));
                    C5944 c59446 = this.this$0;
                    String strConcat2 = AbstractC3056.m6668(-3540635967534943923L).concat(string2);
                    String str18 = this.$notice;
                    str18.getClass();
                    String str19 = this.$senderName.element;
                    AbstractC3056.m6668(-3540636001894682291L);
                    str19.getClass();
                    String str20 = this.$peerUid.element;
                    c59446.getClass();
                    C5944.m11262(strConcat2, str18, str19, str20);
                    return c5175;
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                C5880.m11233(AbstractC3056.m6668(-3540420471845834419L));
                return null;
            }
            AbstractC5184.m10206(obj);
            return c5175;
        }
        i = this.I$0;
        string = (String) this.L$3;
        AbstractC5184.m10206(obj);
        j2 = -3540479042314849971L;
        j = -3540478312170409651L;
        String str21 = string;
        int i9 = this.$redChannel;
        String str22 = this.$authkey;
        str22.getClass();
        String str23 = this.$billNo;
        str23.getClass();
        String str24 = this.$notice;
        str24.getClass();
        C8724 c8724 = new C8724(str22, i9, str23, str24, this.$peerUid.element, String.valueOf(this.$senderUin), str21);
        C8721.f24588.getClass();
        Class clsM143982 = C8721.m14398();
        String currentUin2 = QQEnvTool.getCurrentUin();
        String currentAccountNickName2 = QQEnvTool.getCurrentAccountNickName();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AbstractC3056.m6668(-3540478084537142963L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478024407600819L), c8724.f24602);
        linkedHashMap.put(AbstractC3056.m6668(-3540478539803676339L), AbstractC3056.m6668(-3540499731172314803L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478505443937971L), AbstractC3056.m6668(-3540499731172314803L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478479674134195L), AbstractC3056.m6668(-3540499731172314803L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478441019428531L), c8724.f24599);
        linkedHashMap.put(AbstractC3056.m6668(-3540478406659690163L), String.valueOf(c8724.f24603));
        linkedHashMap.put(AbstractC3056.m6668(-3540484458268610227L), c8724.f24606);
        String strM66688 = AbstractC3056.m6668(-3540478372299951795L);
        String str25 = c8724.f24598;
        linkedHashMap.put(strM66688, str25);
        linkedHashMap.put(AbstractC3056.m6668(j), c8724.f24601);
        linkedHashMap.put(AbstractC3056.m6668(-3540478831861452467L), AbstractC3056.m6668(-3540463271194939059L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478806091648691L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478750257073843L), c8724.f24600);
        linkedHashMap.put(AbstractC3056.m6668(-3540478720192302771L), str25);
        linkedHashMap.put(AbstractC3056.m6668(-3540478681537597107L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478651472826035L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478612818120371L), currentAccountNickName2);
        linkedHashMap.put(AbstractC3056.m6668(-3540525234688118451L), currentUin2);
        linkedHashMap.put(AbstractC3056.m6668(-3540478574163414707L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540479089559490227L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540479055199751859L), null);
        StringBuilder sb3 = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str26 = (String) entry.getValue();
            if (str26 != null) {
                if (sb3.length() > 0) {
                    sb3.append(AbstractC3056.m6668(-3540469374343466675L));
                }
                sb3.append((String) entry.getKey());
                sb3.append(AbstractC3056.m6668(j2));
                sb3.append(str26);
            }
        }
        Class clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540481421726731955L));
        clsM146552.getClass();
        String strM66689 = AbstractC3056.m6668(-3540481778209017523L);
        C9114 c9114M146462 = C9114.m14646(clsM146552);
        c9114M146462.f25485 = strM66689;
        c9114M146462.f25484 = null;
        String str27 = (String) AbstractC5061.m10031(c9114M146462.m14649(null), AbstractC3056.m6668(-3540481670834835123L), c8724.f24609);
        String currentUin3 = QQEnvTool.getCurrentUin();
        Class clsM146553 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476319305584307L));
        String str28 = c8724.f24605;
        Object objM146533 = C9116.m14653(new Object[]{str28, str27, currentUin3}, new Class[]{String.class, String.class, String.class}, clsM146553);
        AbstractC3056.m6668(-3540551653031956147L);
        objM146533.getClass();
        c8724.f24607 = objM146533;
        Class clsM146554 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476319305584307L));
        Class clsM146555 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476147506892467L));
        Class clsM146556 = AbstractC9118.m14655(AbstractC3056.m6668(-3540479016545046195L));
        Object obj3 = c8724.f24610;
        C9122 c9122M14679 = C9122.m14679(obj3);
        c9122M14679.f25499 = AbstractC3056.m6668(-3540481503331110579L);
        Class cls2 = Boolean.TYPE;
        c9122M14679.m14682(String.class, clsM146554, Map.class, cls2, cls2, clsM146555);
        c9122M14679.f25501 = clsM146556;
        Boolean bool = Boolean.TRUE;
        Object objM14681 = c9122M14679.m14681(obj3, c8724.f24609, objM146533, linkedHashMap, bool, bool, null);
        objM14681.getClass();
        c8724.f24608 = objM14681;
        C9122 c9122M146774 = C9122.m14677(objM14681.getClass());
        c9122M146774.f25499 = AbstractC3056.m6668(-3540479153983999667L);
        c9122M146774.f25501 = Map.class;
        Object obj4 = c8724.f24608;
        if (obj4 == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540481503331110579L));
            throw null;
        }
        Object objM146812 = c9122M146774.m14681(obj4, new Object[0]);
        AbstractC3056.m6668(-3540551597197381299L);
        objM146812.getClass();
        Map map = (Map) objM146812;
        Object objM146522 = C9116.m14652(AbstractC9118.m14655(AbstractC3056.m6668(-3540479652200206003L)), new Object[0]);
        objM146522.getClass();
        C9122 c9122M146775 = C9122.m14677(AbstractC9118.m14655(AbstractC3056.m6668(-3540479458926677683L)));
        c9122M146775.f25499 = AbstractC3056.m6668(-3540479836883799731L);
        c9122M146775.m14682(String.class);
        try {
            StringBuilder sb4 = new StringBuilder();
            for (Map.Entry entry2 : map.entrySet()) {
                String str29 = (String) entry2.getValue();
                if (str29 != null) {
                    if (sb4.length() > 0) {
                        sb4.append(AbstractC3056.m6668(-3540469374343466675L));
                    }
                    sb4.append((String) entry2.getKey());
                    sb4.append(AbstractC3056.m6668(j2));
                    sb4.append(URLEncoder.encode(str29, AbstractC3056.m6668(-3540503364714647219L)));
                }
            }
            strM6668 = sb4.toString();
            AbstractC3056.m6668(-3540421163335569075L);
        } catch (UnsupportedEncodingException unused) {
            strM6668 = AbstractC3056.m6668(-3540498958078201523L);
        }
        try {
            Object objInvoke = ((Method) c9122M146775.m14683()).invoke(null, strM6668);
            AbstractC5061.m10031(AbstractC5061.m10024(null, AbstractC3056.m6668(-3540479781049224883L), objM146522), AbstractC3056.m6668(-3540479746689486515L), str28);
            AbstractC5061.m10031(AbstractC5061.m10024(null, AbstractC3056.m6668(-3540479677970009779L), objM146522), AbstractC3056.m6668(-3540479746689486515L), objInvoke);
            byte[] bArr = (byte[]) AbstractC5061.m10031(objM146522, AbstractC3056.m6668(-3540480163301314227L), new Object[0]);
            C8721.f24588.getClass();
            byte[] bArrM143992 = C8721.m14399(bArr);
            C9114 c9114M146463 = C9114.m14646(AbstractC9118.m14655(AbstractC3056.m6668(-3540468330666413747L)));
            c9114M146463.f25485 = AbstractC3056.m6668(-3540477457471917747L);
            Object objM146534 = C9116.m14653(new Object[]{(Context) c9114M146463.m14649(null), clsM143982}, new Class[]{Context.class, Class.class}, AbstractC9118.m14655(AbstractC3056.m6668(-3540477002205384371L)));
            AbstractC3056.m6668(-3540628640320736947L);
            objM146534.getClass();
            Intent intent2 = (Intent) objM146534;
            intent2.putExtra(AbstractC3056.m6668(-3540477289968193203L), AbstractC3056.m6668(-3540477272788324019L));
            intent2.putExtra(AbstractC3056.m6668(-3540469292739088051L), bArrM143992);
            intent2.putExtra(AbstractC3056.m6668(-3540500495676493491L), 30000L);
            C9122 c9122M146776 = C9122.m14677(intent2.getClass());
            c9122M146776.f25499 = AbstractC3056.m6668(-3540479970027785907L);
            c9122M146776.m14682(AbstractC9118.m14655(AbstractC3056.m6668(-3540478269220736691L)));
            C9119 c91192 = AbstractC9118.f25492;
            Class clsM146557 = AbstractC9118.m14655(AbstractC3056.m6668(-3540478269220736691L));
            AbstractC3056.m6668(-3540551476938297011L);
            clsM146557.getClass();
            Object objNewProxyInstance2 = Proxy.newProxyInstance(c91192, new Class[]{clsM146557}, new C2660(c8724, 2));
            AbstractC3056.m6668(-3540667101752872627L);
            objNewProxyInstance2.getClass();
            c9122M146776.m14681(intent2, objNewProxyInstance2);
            Object appRuntime2 = QQEnvTool.getAppRuntime();
            appRuntime2.getClass();
            AbstractC5061.m10031(appRuntime2, AbstractC3056.m6668(-3540478123191848627L), intent2);
            Object obj5 = c8724.f24604.get();
            AbstractC3056.m6668(-3540660732316372659L);
            obj5.getClass();
            C8723.f24597.getClass();
            C9111 c91115 = C8723.f24596;
            String strM146393 = c91115.m14639(AbstractC3056.m6668(-3540398726426414771L), AbstractC3056.m6668(-3540498958078201523L));
            int i10 = c91115.f25480.getInt(AbstractC3056.m6668(-3540635928880238259L), 0);
            C5944 c59447 = this.this$0;
            String str30 = this.$peerUid.element;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.I$0 = i;
            this.I$1 = i10;
            this.label = 2;
            return c59447.m11265((String) obj5, str30, strM146393, i10, this) == coroutineSingletons ? coroutineSingletons : c5175;
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }
}
