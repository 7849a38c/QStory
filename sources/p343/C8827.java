package p343;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import java.io.File;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p217.AbstractC7964;
import p315.C8668;
import p385.ViewOnClickListenerC9088;
import p386.ViewOnLongClickListenerC9092;
import p387.AbstractC9095;
import p388.C9102;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏哲世楪子兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8827 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final /* synthetic */ int f24834 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* synthetic */ int f24835;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Object f24836;

    public C8827() {
        this.f24835 = 1;
        this.f24836 = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public void m14470(boolean z) {
        Iterator it = this.f22043.iterator();
        while (it.hasNext()) {
            ((LinkedHashMap) this.f24836).put(((GroupInfo) it.next()).GroupUin, Boolean.valueOf(z));
        }
        m4781();
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        switch (this.f24835) {
            case 0:
                View viewInflate = AbstractC6557.m12029(context).inflate(R.layout.item_download_dir, viewGroup, false);
                viewInflate.getClass();
                return new C8668(viewInflate);
            case 1:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                C8668 c8668 = new C8668(R.layout.item_select_troop, viewGroup);
                c8668.itemView.setOnClickListener(new ViewOnClickListenerC5561(c8668, 18, this));
                return c8668;
            default:
                View viewInflate2 = AbstractC6557.m12029(context).inflate(R.layout.item_comment, viewGroup, false);
                viewInflate2.getClass();
                return new C8668(viewInflate2);
        }
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        int i2;
        switch (this.f24835) {
            case 0:
                C8668 c8668 = (C8668) abstractC2484;
                File file = (File) obj;
                if (file != null) {
                    c8668.m14339(R.id.tv_dir_name, file.getName());
                    File[] fileArrListFiles = file.listFiles();
                    int i3 = 0;
                    if (fileArrListFiles != null) {
                        i2 = 0;
                        for (File file2 : fileArrListFiles) {
                            if (file2.isFile() && !AbstractC4394.m8917(file2.getName(), "config.json")) {
                                String name = file2.getName();
                                name.getClass();
                                if (!name.endsWith(".bak")) {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    File[] fileArrListFiles2 = file.listFiles();
                    if (fileArrListFiles2 != null) {
                        ArrayList arrayList = new ArrayList();
                        int length = fileArrListFiles2.length;
                        while (i3 < length) {
                            File file3 = fileArrListFiles2[i3];
                            if (file3.isFile()) {
                                arrayList.add(file3);
                            }
                            i3++;
                        }
                        Iterator it = arrayList.iterator();
                        long length2 = 0;
                        while (it.hasNext()) {
                            length2 += ((File) it.next()).length();
                        }
                        i3 = (int) length2;
                    }
                    c8668.m14339(R.id.tv_dir_info, i2 + " 个文件 · " + AbstractC4921.m9892(i3));
                    ((TextView) c8668.m14340(R.id.tv_select)).setOnClickListener(new ViewOnClickListenerC5561(this, 16, file));
                } else {
                    C5880.m11233("Check failed.");
                }
                break;
            case 1:
                C8668 c86682 = (C8668) abstractC2484;
                GroupInfo groupInfo = (GroupInfo) obj;
                AbstractC3056.m6668(-3540420957177138867L);
                if (groupInfo != null) {
                    String str = groupInfo.GroupUin;
                    c86682.m14339(R.id.tv_troop_name, groupInfo.GroupName);
                    c86682.m14339(R.id.tv_troop_uin, groupInfo.GroupUin);
                    String str2 = AbstractC3056.m6668(-3540798789745135283L) + str + '/' + str + AbstractC3056.m6668(-3540798708140756659L);
                    ImageView imageView = (ImageView) c86682.m14340(R.id.iv_troop_avatar);
                    ComponentCallbacks2C3057.m6720(imageView.getContext()).m6751(str2).m6744(imageView);
                    ((CheckBox) c86682.m14340(R.id.cb_troop_select)).setChecked(AbstractC4394.m8917(((LinkedHashMap) this.f24836).get(groupInfo.GroupUin), Boolean.TRUE));
                    break;
                }
                break;
            default:
                C8668 c86683 = (C8668) abstractC2484;
                C9102 c9102 = (C9102) obj;
                if (c9102 != null) {
                    TextView textView = (TextView) c86683.m14340(R.id.nickname_text);
                    TextView textView2 = (TextView) c86683.m14340(R.id.date_text);
                    TextView textView3 = (TextView) c86683.m14340(R.id.content_text);
                    ImageView imageView2 = (ImageView) c86683.m14340(R.id.avatar_image);
                    ComponentCallbacks2C3057.m6719(imageView2).m6751("https://q.qlogo.cn/g?b=qq&nk=" + c9102.getUin() + "&s=100").m6744(imageView2);
                    textView.setText(c9102.getNickname());
                    int i4 = AbstractC9095.f25412;
                    String createdAt = c9102.getCreatedAt();
                    createdAt.getClass();
                    String str3 = Instant.parse(createdAt).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    str3.getClass();
                    textView2.setText(str3);
                    textView3.setText(c9102.getContent());
                    if (c9102.getContent().length() > 32) {
                        textView3.setOnClickListener(new ViewOnClickListenerC9088(this, textView3));
                    }
                    c86683.itemView.setOnClickListener(new ViewOnClickListenerC5561(this, 21, c9102));
                    c86683.itemView.setOnLongClickListener(new ViewOnLongClickListenerC9092(this, c86683, c9102, 3));
                } else {
                    C5880.m11233("Check failed.");
                }
                break;
        }
    }

    public /* synthetic */ C8827(InterfaceC6554 interfaceC6554, int i) {
        this.f24835 = i;
        this.f24836 = interfaceC6554;
    }
}
