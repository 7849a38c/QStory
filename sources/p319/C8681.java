package p319;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.foundation.lazy.layout.C0679;
import androidx.compose.runtime.internal.C1251;
import androidx.recyclerview.widget.AbstractC2536;
import androidx.recyclerview.widget.C2493;
import androidx.recyclerview.widget.C2494;
import androidx.recyclerview.widget.C2505;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.C2543;
import androidx.viewpager2.widget.C2549;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.load.engine.C3004;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import io.ktor.util.C4206;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.text.AbstractC5143;
import kotlin.text.Regex;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.javaplugin.view.ViewOnClickListenerC5543;
import net.bytebuddy.utility.JavaConstant;
import p007.AbstractC6133;
import p116.C7338;
import p192.C7803;
import p193.C7823;
import p216.C7954;
import p217.AbstractC7964;
import p230.C8044;
import p251.C8173;
import p253.AbstractC8186;
import p257.C8223;
import p257.C8236;
import p257.RunnableC8230;
import p323.C8730;
import p323.C8731;
import p323.C8733;
import p324.C8735;
import p324.C8742;
import p324.C8743;
import p341.C8812;
import p343.C8827;
import p352.C8877;
import p385.C9085;
import p385.C9087;
import p392.AbstractC9121;
import top.suzhelan.plugin.sdk.online.presenter.C5804;
import top.suzhelan.plugin.sdk.online.presenter.C5806;
import top.suzhelan.qstory.hook.item.stickerpanel.StickerPanelSettingsConfig$SortMode;
import top.suzhelan.qstory.ui.views.CustomMaterialCheckBox;
import top.suzhelan.qstory.ui.views.CustomMaterialSwitch;
import top.suzhelan.qstory.ui.views.CustomRecycleView;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;
import top.suzhelan.qstory.ui.views.FollowRecycleViewLinearLayout;
import top.suzhelan.sticker.sdk.entity.OnlineStickerInfo;
import top.suzhelan.sticker.sdk.net.StickerUrlResolver;
import top.suzhelan.sticker.sdk.presenter.C5976;
import top.suzhelan.sticker.sdk.widget.CustomChipGroup;
import top.suzhelan.sticker.sdk.widget.FollowLinearLayout;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8681 extends AbstractC3748 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f24486;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24487 = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C8877 c8877) {
        super(R.layout.dialog_troop_select);
        this.f24486 = c8877;
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3748
    public final void onBind(Object obj, View view) throws IOException {
        String str;
        String string;
        int i = this.f24487;
        int i2 = 14;
        int i3 = 3;
        final int i4 = 2;
        final int i5 = 1;
        Object obj2 = this.f24486;
        final int i6 = 0;
        switch (i) {
            case 0:
                C8236 c8236 = (C8236) obj;
                AbstractC3056.m6668(-3540417199080754867L);
                c8236.getClass();
                AbstractC3056.m6668(-3540473652130893491L);
                view.getClass();
                C8700 c8700 = (C8700) obj2;
                FollowRecycleViewLinearLayout followRecycleViewLinearLayout = (FollowRecycleViewLinearLayout) view;
                C8731 c8731 = c8700.f24541;
                View viewFindViewById = followRecycleViewLinearLayout.findViewById(R.id.rv_sticker_image);
                AbstractC3056.m6668(-3540422292911967923L);
                viewFindViewById.getClass();
                DialogXRecycleView dialogXRecycleView = (DialogXRecycleView) viewFindViewById;
                c8700.f24540 = dialogXRecycleView;
                followRecycleViewLinearLayout.setFollowRecycleView(dialogXRecycleView);
                followRecycleViewLinearLayout.getContext();
                dialogXRecycleView.setLayoutManager(new GridLayoutManager());
                dialogXRecycleView.m4721(new C8730(AbstractC2904.m6267(followRecycleViewLinearLayout.getContext(), 8.0f), 0));
                C8733 c8733 = c8700.f24542;
                dialogXRecycleView.setAdapter(c8733);
                c8733.f22042 = new C0679(c8700, 6, c8236);
                c8733.f22041 = new C8173(11);
                View viewFindViewById2 = followRecycleViewLinearLayout.findViewById(R.id.rv_sticker_dir);
                AbstractC3056.m6668(-3540422292911967923L);
                viewFindViewById2.getClass();
                CustomRecycleView customRecycleView = (CustomRecycleView) viewFindViewById2;
                c8700.f24539 = customRecycleView;
                customRecycleView.setOnTouchTouchCallback(new C8044(followRecycleViewLinearLayout, i2));
                followRecycleViewLinearLayout.getContext();
                customRecycleView.setLayoutManager(new LinearLayoutManager(0));
                AbstractC2536 itemAnimator = customRecycleView.getItemAnimator();
                C2505 c2505 = itemAnimator instanceof C2505 ? (C2505) itemAnimator : null;
                if (c2505 != null) {
                    c2505.f7505 = false;
                }
                C8735.f24637.getClass();
                c8731.m14400(C8735.m14409());
                c8731.f22041 = new C8685(c8700);
                c8731.f22042 = new C8685(c8700);
                customRecycleView.setAdapter(c8731);
                DialogXRecycleView dialogXRecycleView2 = c8700.f24540;
                if (dialogXRecycleView2 != null) {
                    dialogXRecycleView2.post(new RunnableC8686(c8700, i4));
                }
                CustomRecycleView customRecycleView2 = c8700.f24539;
                if (customRecycleView2 != null) {
                    customRecycleView2.post(new RunnableC8686(c8700, i3));
                    return;
                }
                return;
            case 1:
                final C8236 c82362 = (C8236) obj;
                AbstractC3056.m6668(-3540417199080754867L);
                c82362.getClass();
                AbstractC3056.m6668(-3540473652130893491L);
                view.getClass();
                View viewFindViewById3 = view.findViewById(R.id.tv_confirm);
                AbstractC3056.m6668(-3540422292911967923L);
                viewFindViewById3.getClass();
                C8743.f24648.getClass();
                C8735 c8735 = C8735.f24637;
                String strM6668 = AbstractC3056.m6668(-3540561308118437555L);
                StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode = StickerPanelSettingsConfig$SortMode.NAME_ASC;
                String key = stickerPanelSettingsConfig$SortMode.getKey();
                c8735.getClass();
                String strM14406 = C8735.m14406(strM6668, key);
                StickerPanelSettingsConfig$SortMode.Companion.getClass();
                final StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortModeM14410 = C8742.m14410(strM14406);
                final StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortModeM14412 = C8743.m14412();
                C8687 c8687 = new C8687((LinearLayout) AbstractC6133.m11537(view, R.id.cb_dir_name_asc, -3540422292911967923L), (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_dir_name_asc_box, -3540422292911967923L), stickerPanelSettingsConfig$SortMode);
                LinearLayout linearLayout = (LinearLayout) AbstractC6133.m11537(view, R.id.cb_dir_name_desc, -3540422292911967923L);
                CustomMaterialCheckBox customMaterialCheckBox = (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_dir_name_desc_box, -3540422292911967923L);
                StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode2 = StickerPanelSettingsConfig$SortMode.NAME_DESC;
                C8687 c86872 = new C8687(linearLayout, customMaterialCheckBox, stickerPanelSettingsConfig$SortMode2);
                LinearLayout linearLayout2 = (LinearLayout) AbstractC6133.m11537(view, R.id.cb_dir_time_asc, -3540422292911967923L);
                CustomMaterialCheckBox customMaterialCheckBox2 = (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_dir_time_asc_box, -3540422292911967923L);
                StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode3 = StickerPanelSettingsConfig$SortMode.TIME_ASC;
                C8687 c86873 = new C8687(linearLayout2, customMaterialCheckBox2, stickerPanelSettingsConfig$SortMode3);
                LinearLayout linearLayout3 = (LinearLayout) AbstractC6133.m11537(view, R.id.cb_dir_time_desc, -3540422292911967923L);
                CustomMaterialCheckBox customMaterialCheckBox3 = (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_dir_time_desc_box, -3540422292911967923L);
                StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode4 = StickerPanelSettingsConfig$SortMode.TIME_DESC;
                final List listM13658 = AbstractC8186.m13658(c8687, c86872, c86873, new C8687(linearLayout3, customMaterialCheckBox3, stickerPanelSettingsConfig$SortMode4));
                final List listM136582 = AbstractC8186.m13658(new C8687((LinearLayout) AbstractC6133.m11537(view, R.id.cb_file_recent_usage, -3540422292911967923L), (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_file_recent_usage_box, -3540422292911967923L), StickerPanelSettingsConfig$SortMode.RECENT_USAGE), new C8687((LinearLayout) AbstractC6133.m11537(view, R.id.cb_file_name_asc, -3540422292911967923L), (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_file_name_asc_box, -3540422292911967923L), stickerPanelSettingsConfig$SortMode), new C8687((LinearLayout) AbstractC6133.m11537(view, R.id.cb_file_name_desc, -3540422292911967923L), (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_file_name_desc_box, -3540422292911967923L), stickerPanelSettingsConfig$SortMode2), new C8687((LinearLayout) AbstractC6133.m11537(view, R.id.cb_file_time_asc, -3540422292911967923L), (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_file_time_asc_box, -3540422292911967923L), stickerPanelSettingsConfig$SortMode3), new C8687((LinearLayout) AbstractC6133.m11537(view, R.id.cb_file_time_desc, -3540422292911967923L), (CustomMaterialCheckBox) AbstractC6133.m11537(view, R.id.cb_file_time_desc_box, -3540422292911967923L), stickerPanelSettingsConfig$SortMode4));
                C8689.m14377(listM13658, stickerPanelSettingsConfig$SortModeM14410);
                C8689.m14377(listM136582, stickerPanelSettingsConfig$SortModeM14412);
                final CustomMaterialSwitch customMaterialSwitch = (CustomMaterialSwitch) AbstractC6133.m11537(view, R.id.switch_keep_open, -3540422292911967923L);
                LinearLayout linearLayout4 = (LinearLayout) AbstractC6133.m11537(view, R.id.ll_keep_open, -3540422292911967923L);
                customMaterialSwitch.setCheckedImmediate(C8743.m14411());
                linearLayout4.setOnClickListener(new ViewOnClickListenerC8691(customMaterialSwitch, 0));
                View viewFindViewById4 = view.findViewById(R.id.btn_organize_stickers);
                AbstractC3056.m6668(-3540422292911967923L);
                viewFindViewById4.getClass();
                ((Button) viewFindViewById4).setOnClickListener(new ViewOnClickListenerC3182(c82362, 19));
                final C8684 c8684 = (C8684) obj2;
                ((TextView) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪兰苏哲世
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Object obj3;
                        Object next;
                        StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode5;
                        StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode6;
                        boolean z;
                        Iterator it = listM13658.iterator();
                        while (true) {
                            obj3 = null;
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (((C8687) next).f24497.isChecked) {
                                    break;
                                }
                            }
                        }
                        C8687 c86874 = (C8687) next;
                        StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode7 = stickerPanelSettingsConfig$SortModeM14410;
                        if (c86874 == null || (stickerPanelSettingsConfig$SortMode5 = c86874.f24496) == null) {
                            stickerPanelSettingsConfig$SortMode5 = stickerPanelSettingsConfig$SortMode7;
                        }
                        Iterator it2 = listM136582.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (((C8687) next2).f24497.isChecked) {
                                obj3 = next2;
                                break;
                            }
                        }
                        C8687 c86875 = (C8687) obj3;
                        StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode8 = stickerPanelSettingsConfig$SortModeM14412;
                        if (c86875 == null || (stickerPanelSettingsConfig$SortMode6 = c86875.f24496) == null) {
                            stickerPanelSettingsConfig$SortMode6 = stickerPanelSettingsConfig$SortMode8;
                        }
                        boolean z2 = customMaterialSwitch.isChecked;
                        boolean z3 = true;
                        if (stickerPanelSettingsConfig$SortMode5 != stickerPanelSettingsConfig$SortMode7) {
                            C8743.f24648.getClass();
                            AbstractC3056.m6668(-3540559607311388339L);
                            stickerPanelSettingsConfig$SortMode5.getClass();
                            C8735 c87352 = C8735.f24637;
                            String strM66682 = AbstractC3056.m6668(-3540561308118437555L);
                            String key2 = stickerPanelSettingsConfig$SortMode5.getKey();
                            c87352.getClass();
                            C8735.m14408(strM66682, key2);
                            z = true;
                        } else {
                            z = false;
                        }
                        if (stickerPanelSettingsConfig$SortMode6 != stickerPanelSettingsConfig$SortMode8) {
                            C8743.f24648.getClass();
                            AbstractC3056.m6668(-3540559607311388339L);
                            stickerPanelSettingsConfig$SortMode6.getClass();
                            C8735 c87353 = C8735.f24637;
                            String strM66683 = AbstractC3056.m6668(-3540559603016421043L);
                            String key3 = stickerPanelSettingsConfig$SortMode6.getKey();
                            c87353.getClass();
                            C8735.m14408(strM66683, key3);
                            z = true;
                        }
                        C8743.f24648.getClass();
                        if (z2 != C8743.m14411()) {
                            C8735 c87354 = C8735.f24637;
                            String strM66684 = AbstractC3056.m6668(-3540559547181846195L);
                            String strValueOf = String.valueOf(z2);
                            c87354.getClass();
                            C8735.m14408(strM66684, strValueOf);
                        } else {
                            z3 = z;
                        }
                        c82362.m13745();
                        if (z3) {
                            c8684.invoke();
                        }
                    }
                });
                return;
            case 2:
                ((C8236) obj).getClass();
                view.getClass();
                C3004 c3004 = (C3004) obj2;
                FollowLinearLayout followLinearLayout = (FollowLinearLayout) view;
                c3004.f9532 = followLinearLayout;
                View viewFindViewById5 = followLinearLayout.findViewById(R.id.cg_tags);
                viewFindViewById5.getClass();
                c3004.f9531 = (CustomChipGroup) viewFindViewById5;
                FollowLinearLayout followLinearLayout2 = (FollowLinearLayout) c3004.f9532;
                if (followLinearLayout2 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                View viewFindViewById6 = followLinearLayout2.findViewById(R.id.pb_loading);
                viewFindViewById6.getClass();
                c3004.f9534 = (ProgressBar) viewFindViewById6;
                FollowLinearLayout followLinearLayout3 = (FollowLinearLayout) c3004.f9532;
                if (followLinearLayout3 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                FrameLayout frameLayout = (FrameLayout) followLinearLayout3.findViewById(R.id.box);
                C2549 c2549 = new C2549((Activity) c3004.f9537);
                c3004.f9533 = c2549;
                frameLayout.addView(c2549, new ViewGroup.LayoutParams(-1, -1));
                C2549 c25492 = (C2549) c3004.f9533;
                if (c25492 == null) {
                    AbstractC4394.m8918("viewPager");
                    throw null;
                }
                ((ArrayList) c25492.f7689.f7664).add(new C2543(c3004, i5));
                ((C5976) c3004.f9536).m11302();
                ProgressBar progressBar = (ProgressBar) c3004.f9534;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                    return;
                } else {
                    AbstractC4394.m8918("isLoading");
                    throw null;
                }
            case 3:
                C8236 c82363 = (C8236) obj;
                c82363.getClass();
                view.getClass();
                C7823 c7823 = (C7823) obj2;
                C7803 c7803 = new C7803((Context) c7823.f21369, R.style.AppTheme);
                ImageView imageView = (ImageView) view.findViewById(R.id.iv_detail_cover);
                ProgressBar progressBar2 = (ProgressBar) view.findViewById(R.id.pb_detail_cover_loading);
                OnlineStickerInfo onlineStickerInfo = (OnlineStickerInfo) c7823.f21367;
                String strResolveAssetUrl = StickerUrlResolver.resolveAssetUrl(onlineStickerInfo.getCoverUrl());
                imageView.getClass();
                progressBar2.getClass();
                C7823.m13149(imageView, progressBar2, strResolveAssetUrl);
                ((TextView) view.findViewById(R.id.tv_detail_title)).setText(onlineStickerInfo.getTitle());
                TextView textView = (TextView) view.findViewById(R.id.tv_detail_author);
                ListBuilder listBuilderM13684 = AbstractC8186.m13684();
                String author = onlineStickerInfo.getAuthor();
                if (author != null && (string = AbstractC5143.m10150(author).toString()) != null) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        listBuilderM13684.add("作者: ".concat(string));
                    }
                }
                String nickname = onlineStickerInfo.getNickname();
                String uin = onlineStickerInfo.getUin();
                String string2 = nickname != null ? AbstractC5143.m10150(nickname).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = uin != null ? AbstractC5143.m10150(uin).toString() : null;
                String str2 = string3 != null ? string3 : "";
                if (string2.length() > 0 && str2.length() > 0) {
                    string2 = string2 + "(" + str2 + ")";
                } else if (string2.length() <= 0) {
                    string2 = str2.length() > 0 ? str2 : null;
                }
                if (string2 != null) {
                    listBuilderM13684.add("上传者: ".concat(string2));
                }
                String strM8813 = AbstractC4343.m8813(listBuilderM13684.build(), "\n", null, null, null, 62);
                int i7 = 8;
                if (strM8813.length() == 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(strM8813);
                    textView.setVisibility(0);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.tv_detail_description);
                String description = onlineStickerInfo.getDescription();
                if (description != null && !AbstractC5143.m10164(description)) {
                    textView2.setText(onlineStickerInfo.getDescription());
                    textView2.setVisibility(0);
                }
                CustomChipGroup customChipGroup = (CustomChipGroup) view.findViewById(R.id.cg_detail_tags);
                customChipGroup.removeAllViews();
                for (String str3 : onlineStickerInfo.getTags()) {
                    Chip chip = new Chip(c7803, null);
                    chip.setText(str3);
                    chip.setClickable(false);
                    chip.setTextAppearance(R.style.TextAppearance_Material3_LabelSmall);
                    customChipGroup.addView(chip);
                }
                ((TextView) view.findViewById(R.id.tv_detail_sticker_count)).setText(onlineStickerInfo.getStickerCount() + "张表情");
                ((TextView) view.findViewById(R.id.tv_detail_size)).setText(AbstractC4921.m9892(onlineStickerInfo.getArchiveFileSize()));
                ((TextView) view.findViewById(R.id.tv_detail_downloads)).setText("下载" + onlineStickerInfo.getDownloadCount() + "次");
                TextView textView3 = (TextView) view.findViewById(R.id.tv_detail_date);
                String createdAt = onlineStickerInfo.getCreatedAt();
                createdAt.getClass();
                Instant instant = Instant.parse(createdAt);
                long jBetween = ChronoUnit.SECONDS.between(instant, Instant.now());
                if (jBetween < 60) {
                    str = jBetween + "秒前";
                } else if (jBetween < 3600) {
                    str = (jBetween / 60) + "分钟前";
                } else if (jBetween < 86400) {
                    str = (jBetween / 3600) + "小时前";
                } else {
                    LocalDate localDateNow = LocalDate.now();
                    LocalDate localDate = instant.atZone(ZoneId.systemDefault()).toLocalDate();
                    long jBetween2 = ChronoUnit.DAYS.between(localDate, localDateNow);
                    if (jBetween2 == 1) {
                        str = "昨天";
                    } else if (jBetween2 == 2) {
                        str = "前天";
                    } else {
                        str = localDate.getYear() + "-" + localDate.getMonthValue() + "-" + localDate.getDayOfMonth();
                    }
                }
                textView3.setText(str);
                LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.ll_thumbnails);
                linearLayout5.removeAllViews();
                Iterator<T> it = onlineStickerInfo.getThumbnails().iterator();
                while (it.hasNext()) {
                    String strResolveAssetUrl2 = StickerUrlResolver.resolveAssetUrl((String) it.next());
                    FrameLayout frameLayout2 = new FrameLayout(linearLayout5.getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) frameLayout2.getResources().getDimension(R.dimen.sticker_thumbnail_size), (int) frameLayout2.getResources().getDimension(R.dimen.sticker_thumbnail_size));
                    layoutParams.setMarginEnd((int) frameLayout2.getResources().getDimension(R.dimen.sticker_thumbnail_spacing));
                    frameLayout2.setLayoutParams(layoutParams);
                    ImageView imageView2 = new ImageView(linearLayout5.getContext());
                    imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    ProgressBar progressBar3 = new ProgressBar(linearLayout5.getContext());
                    progressBar3.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                    progressBar3.setIndeterminate(true);
                    frameLayout2.addView(imageView2);
                    frameLayout2.addView(progressBar3);
                    C7823.m13149(imageView2, progressBar3, strResolveAssetUrl2);
                    linearLayout5.addView(frameLayout2);
                }
                ((TextView) view.findViewById(R.id.btn_download)).setOnClickListener(new ViewOnClickListenerC5543(c7823, new Regex("[\\\\/:*?\"<>|]").replace(onlineStickerInfo.getTitle(), JavaConstant.Dynamic.DEFAULT_NAME), c82363, i7));
                return;
            case 4:
                AbstractC3056.m6668(-3540473652130893491L);
                view.getClass();
                final C8877 c8877 = (C8877) obj2;
                view.getContext();
                RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_troop_list);
                Button button = (Button) view.findViewById(R.id.btn_select_all);
                Button button2 = (Button) view.findViewById(R.id.btn_select_all_none);
                Button button3 = (Button) view.findViewById(R.id.btn_select_all_invert);
                button.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪苏世兰哲
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i8 = i6;
                        C8877 c88772 = c8877;
                        switch (i8) {
                            case 0:
                                c88772.f25028.m14470(true);
                                break;
                            case 1:
                                c88772.f25028.m14470(false);
                                break;
                            default:
                                C8827 c8827 = c88772.f25028;
                                for (GroupInfo groupInfo : c8827.f22043) {
                                    ((LinkedHashMap) c8827.f24836).put(groupInfo.GroupUin, Boolean.valueOf(!AbstractC4394.m8917(r2.get(r1), Boolean.TRUE)));
                                }
                                c8827.m4781();
                                break;
                        }
                    }
                });
                button2.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪苏世兰哲
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i8 = i5;
                        C8877 c88772 = c8877;
                        switch (i8) {
                            case 0:
                                c88772.f25028.m14470(true);
                                break;
                            case 1:
                                c88772.f25028.m14470(false);
                                break;
                            default:
                                C8827 c8827 = c88772.f25028;
                                for (GroupInfo groupInfo : c8827.f22043) {
                                    ((LinkedHashMap) c8827.f24836).put(groupInfo.GroupUin, Boolean.valueOf(!AbstractC4394.m8917(r2.get(r1), Boolean.TRUE)));
                                }
                                c8827.m4781();
                                break;
                        }
                    }
                });
                button3.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪苏世兰哲
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i8 = i4;
                        C8877 c88772 = c8877;
                        switch (i8) {
                            case 0:
                                c88772.f25028.m14470(true);
                                break;
                            case 1:
                                c88772.f25028.m14470(false);
                                break;
                            default:
                                C8827 c8827 = c88772.f25028;
                                for (GroupInfo groupInfo : c8827.f22043) {
                                    ((LinkedHashMap) c8827.f24836).put(groupInfo.GroupUin, Boolean.valueOf(!AbstractC4394.m8917(r2.get(r1), Boolean.TRUE)));
                                }
                                c8827.m4781();
                                break;
                        }
                    }
                });
                ArrayList arrayListM14669 = AbstractC9121.m14669();
                C8827 c8827 = c8877.f25028;
                AbstractC7964.m13418(c8827, arrayListM14669);
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
                recyclerView.setAdapter(c8827);
                return;
            case 5:
                ((C8236) obj).getClass();
                view.getClass();
                C1251 c1251 = (C1251) obj2;
                c1251.f3626 = (top.suzhelan.plugin.sdk.online.widget.FollowLinearLayout) view;
                C8236 c82364 = (C8236) c1251.f3627;
                AbstractC3748 abstractC3748 = c82364.f22763;
                View viewFindViewById7 = (abstractC3748 == null ? null : abstractC3748.getCustomView()).findViewById(R.id.rv_comment_list);
                viewFindViewById7.getClass();
                c1251.f3633 = (top.suzhelan.plugin.sdk.online.widget.CustomRecycleView) viewFindViewById7;
                AbstractC3748 abstractC37482 = c82364.f22763;
                View viewFindViewById8 = (abstractC37482 == null ? null : abstractC37482.getCustomView()).findViewById(R.id.pb_loading);
                viewFindViewById8.getClass();
                c1251.f3632 = (ProgressBar) viewFindViewById8;
                top.suzhelan.plugin.sdk.online.widget.FollowLinearLayout followLinearLayout4 = (top.suzhelan.plugin.sdk.online.widget.FollowLinearLayout) c1251.f3626;
                if (followLinearLayout4 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                top.suzhelan.plugin.sdk.online.widget.CustomRecycleView customRecycleView3 = (top.suzhelan.plugin.sdk.online.widget.CustomRecycleView) c1251.f3633;
                if (customRecycleView3 == null) {
                    AbstractC4394.m8918("rvCommentList");
                    throw null;
                }
                followLinearLayout4.setFollowRecycleView(customRecycleView3);
                AbstractC3748 abstractC37483 = c82364.f22763;
                View viewFindViewById9 = (abstractC37483 == null ? null : abstractC37483.getCustomView()).findViewById(R.id.et_comment_content);
                viewFindViewById9.getClass();
                c1251.f3635 = (EditText) viewFindViewById9;
                AbstractC3748 abstractC37484 = c82364.f22763;
                View viewFindViewById10 = (abstractC37484 == null ? null : abstractC37484.getCustomView()).findViewById(R.id.btn_send_comment);
                viewFindViewById10.getClass();
                c1251.f3636 = (Button) viewFindViewById10;
                AbstractC3748 abstractC37485 = c82364.f22763;
                View viewFindViewById11 = (abstractC37485 != null ? abstractC37485.getCustomView() : null).findViewById(R.id.tv_comment_title);
                viewFindViewById11.getClass();
                c1251.f3634 = (TextView) viewFindViewById11;
                ((C5806) c1251.f3628).m11164((String) c1251.f3629, new C4206(i2));
                return;
            case 6:
                ((C8223) obj).getClass();
                view.getClass();
                final C9085 c9085 = (C9085) obj2;
                c9085.f25377 = view;
                View viewFindViewById12 = view.findViewById(R.id.rv_message_list);
                viewFindViewById12.getClass();
                c9085.f25376 = (top.suzhelan.plugin.sdk.online.widget.CustomRecycleView) viewFindViewById12;
                View view2 = c9085.f25377;
                if (view2 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                View viewFindViewById13 = view2.findViewById(R.id.pb_loading);
                viewFindViewById13.getClass();
                c9085.f25375 = (ProgressBar) viewFindViewById13;
                View view3 = c9085.f25377;
                if (view3 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                View viewFindViewById14 = view3.findViewById(R.id.tv_message_title);
                viewFindViewById14.getClass();
                c9085.f25385 = (TextView) viewFindViewById14;
                View view4 = c9085.f25377;
                if (view4 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                View viewFindViewById15 = view4.findViewById(R.id.btn_mark_all_read);
                viewFindViewById15.getClass();
                c9085.f25384 = (TextView) viewFindViewById15;
                View view5 = c9085.f25377;
                if (view5 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                View viewFindViewById16 = view5.findViewById(R.id.btn_back);
                viewFindViewById16.getClass();
                ((TextView) viewFindViewById16).setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪世哲苏兰
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view6) {
                        int i8 = i6;
                        C9085 c90852 = c9085;
                        switch (i8) {
                            case 0:
                                C8223 c8223 = c90852.f25379;
                                c8223.getClass();
                                AbstractC3737.m8043(new RunnableC8230(c8223, 1));
                                break;
                            default:
                                c90852.f25378.m11162(new C7338(c90852, 8));
                                break;
                        }
                    }
                });
                TextView textView4 = c9085.f25384;
                if (textView4 == null) {
                    AbstractC4394.m8918("btnMarkAllRead");
                    throw null;
                }
                textView4.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪世哲苏兰
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view6) {
                        int i8 = i5;
                        C9085 c90852 = c9085;
                        switch (i8) {
                            case 0:
                                C8223 c8223 = c90852.f25379;
                                c8223.getClass();
                                AbstractC3737.m8043(new RunnableC8230(c8223, 1));
                                break;
                            default:
                                c90852.f25378.m11162(new C7338(c90852, 8));
                                break;
                        }
                    }
                });
                C8812 c8812 = new C8812(new C9087(c9085, i4), new C9087(c9085, i3));
                c9085.f25388 = c8812;
                C2494 c2494 = C2494.f7465;
                c2494.getClass();
                C8044 c8044 = new C8044(c9085, 16);
                C7954 c7954 = new C7954();
                c7954.f22029 = c8044;
                c9085.f25389 = new C4870(c8812, c7954, c2494);
                top.suzhelan.plugin.sdk.online.widget.CustomRecycleView customRecycleView4 = c9085.f25376;
                if (customRecycleView4 == null) {
                    AbstractC4394.m8918("rvMessageList");
                    throw null;
                }
                customRecycleView4.setLayoutManager(new LinearLayoutManager(1));
                top.suzhelan.plugin.sdk.online.widget.CustomRecycleView customRecycleView5 = c9085.f25376;
                if (customRecycleView5 == null) {
                    AbstractC4394.m8918("rvMessageList");
                    throw null;
                }
                C4870 c4870 = c9085.f25389;
                if (c4870 == null) {
                    AbstractC4394.m8918("helper");
                    throw null;
                }
                customRecycleView5.setAdapter((C2493) c4870.f14161);
                ProgressBar progressBar4 = c9085.f25375;
                if (progressBar4 == null) {
                    AbstractC4394.m8918("isLoading");
                    throw null;
                }
                progressBar4.setVisibility(0);
                c9085.f25386 = 1;
                c9085.f25378.m11163(1, c9085.f25382, new C9087(c9085, i6), new C9087(c9085, i5));
                return;
            default:
                ((C8223) obj).getClass();
                view.getClass();
                C3004 c30042 = (C3004) obj2;
                c30042.f9532 = view;
                View viewFindViewById17 = view.findViewById(R.id.cg_tags);
                viewFindViewById17.getClass();
                c30042.f9531 = (top.suzhelan.plugin.sdk.online.widget.CustomChipGroup) viewFindViewById17;
                View view6 = (View) c30042.f9532;
                if (view6 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                View viewFindViewById18 = view6.findViewById(R.id.pb_loading);
                viewFindViewById18.getClass();
                c30042.f9534 = (ProgressBar) viewFindViewById18;
                View view7 = (View) c30042.f9532;
                if (view7 == null) {
                    AbstractC4394.m8918("rootView");
                    throw null;
                }
                FrameLayout frameLayout3 = (FrameLayout) view7.findViewById(R.id.box);
                C2549 c25493 = new C2549((Activity) c30042.f9537);
                c30042.f9533 = c25493;
                frameLayout3.addView(c25493, new ViewGroup.LayoutParams(-1, -1));
                C2549 c25494 = (C2549) c30042.f9533;
                if (c25494 == null) {
                    AbstractC4394.m8918("viewPager");
                    throw null;
                }
                ((ArrayList) c25494.f7689.f7664).add(new C2543(c30042, i4));
                ((C5804) c30042.f9536).m11158();
                ProgressBar progressBar5 = (ProgressBar) c30042.f9534;
                if (progressBar5 != null) {
                    progressBar5.setVisibility(0);
                    return;
                } else {
                    AbstractC4394.m8918("isLoading");
                    throw null;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C7823 c7823) {
        super(R.layout.dialog_sticker_detail);
        this.f24486 = c7823;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(View view, C8684 c8684) {
        super(view);
        this.f24486 = c8684;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C3004 c3004, byte b) {
        super(R.layout.dialog_plugin_pager);
        this.f24486 = c3004;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C1251 c1251) {
        super(R.layout.dialog_comments);
        this.f24486 = c1251;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C3004 c3004) {
        super(R.layout.dialog_online_sticker);
        this.f24486 = c3004;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C9085 c9085) {
        super(R.layout.dialog_messages);
        this.f24486 = c9085;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681(C8700 c8700) {
        super(R.layout.layout_sticker_panel_dialog);
        this.f24486 = c8700;
    }
}
