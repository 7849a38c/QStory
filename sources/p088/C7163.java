package p088;

import androidx.compose.runtime.C1334;
import androidx.compose.runtime.C1358;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.C3252;
import io.ktor.util.C4205;
import io.ktor.utils.io.C4248;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.random.AbstractC4400;
import kotlin.sequences.AbstractC5121;
import kotlin.text.AbstractC5143;
import kotlin.text.C5136;
import lin.xposed.hook.javaplugin.PluginMessageCallbackAPI;
import lin.xposed.hook.javaplugin.api.QQNTPluginMethod;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import lin.xposed.hook.javaplugin.controller.PluginLoader;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import p024.AbstractC6287;
import p052.InterfaceC6539;
import p075.C6954;
import p075.C6957;
import p089.C7176;
import p114.AbstractC7330;
import p114.C7331;
import p116.AbstractC7344;
import p116.C7335;
import p140.AbstractC7531;
import p236.AbstractC8091;
import p236.AbstractC8117;
import p256.C8193;
import p325.AbstractC8750;
import p325.AbstractC8754;
import top.suzhelan.qstory.entity.proto.InfoSyncPush;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7163 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f19140;

    public /* synthetic */ C7163(int i) {
        this.f19140 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = 2;
        switch (this.f19140) {
            case 0:
                return C7160.f19136;
            case 1:
                return C7161.f19138;
            case 2:
                return C7146.f19115;
            case 3:
                return C7151.f19123;
            case 4:
                try {
                    Class.forName("java.nio.file.Files");
                    return new C6957(i);
                } catch (ClassNotFoundException unused) {
                    return new C6954(i);
                }
            case 5:
                C1334 c1334 = AbstractC7330.f19550;
                return C7331.f19551;
            case 6:
                return new C7335(new LinkedHashMap());
            case 7:
                C1334 c13342 = AbstractC7344.f19578;
                return null;
            case 8:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 9:
                C1358 c1358 = AbstractC7531.f20420;
                return null;
            case 10:
                return Integer.valueOf(AbstractC4400.Default.nextInt(2147418112) + 65536);
            case 11:
                C4205 c4205 = new C4205();
                c4205.putAll(AbstractC8117.m13546(AbstractC4343.m8790((List) AbstractC8091.f22339.getValue())));
                return c4205;
            case 12:
                return AbstractC8117.m13546(AbstractC5121.m10111(AbstractC4343.m8790((List) AbstractC8091.f22339.getValue()), new C7176(8)));
            case 13:
                return new ArrayList();
            case 14:
                return new ArrayList();
            case 15:
                return AbstractC5121.m10106(AbstractC5121.m10107(new C5136(), new C7176(9)));
            case 16:
                return new C4248(false);
            case 17:
                return new LinkedHashMap();
            case 18:
                C8193 c8193 = C8193.f22567;
                String property = System.getProperty(ClassFileVersion.VersionLocator.JAVA_VERSION);
                property.getClass();
                try {
                    List listM10147 = AbstractC5143.m10147(property, new char[]{SignatureVisitor.SUPER, '_'});
                    return listM10147.size() == 2 ? new C8193((String) listM10147.get(0), Integer.parseInt((String) listM10147.get(1))) : new C8193(property, -1);
                } catch (Throwable unused2) {
                    return C8193.f22567;
                }
            case 19:
                return AbstractC8750.m14414().getFriendRKey();
            case 20:
                return AbstractC8750.m14414().getSkey();
            case 21:
                return AbstractC8750.m14414().getCurrentFriendUin();
            case 22:
                return AbstractC8750.m14414().getRealSkey();
            case 23:
                return AbstractC8750.m14414().getGroupRKey();
            case 24:
                return AbstractC8754.m14431(new C7176(16));
            case 25:
                return AbstractC8750.m14414().getCurrentGroupUin();
            case 26:
                PluginInfo pluginInfo = new PluginInfo();
                pluginInfo.setPluginID(AbstractC3056.m6668(-3540541426714824371L));
                pluginInfo.setPluginName(AbstractC3056.m6668(-3540541332225543859L));
                pluginInfo.setPluginLocalPath(AbstractC3056.m6668(-3540498958078201523L));
                return new QQNTPluginMethod(new PluginLoader(pluginInfo));
            case 27:
                return new C3252();
            case 28:
                Object obj = AbstractC6287.f17373.get(PluginMessageCallbackAPI.class);
                AbstractC3056.m6668(-3540552456190840499L);
                obj.getClass();
                return (PluginMessageCallbackAPI) obj;
            default:
                return InfoSyncPush.SyncContent._childSerializers$_anonymous_();
        }
    }
}
