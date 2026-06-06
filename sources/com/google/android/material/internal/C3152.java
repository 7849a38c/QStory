package com.google.android.material.internal;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p301.AbstractC8612;
import p301.C8609;
import p301.InterfaceC8606;

/* JADX INFO: renamed from: com.google.android.material.internal.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3152 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f10492;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f10493;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public InterfaceC3153 f10494;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final HashMap f10496 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final HashSet f10495 = new HashSet();

    public void setOnCheckedStateChangeListener(InterfaceC3153 interfaceC3153) {
        this.f10494 = interfaceC3153;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean m7185(InterfaceC3165 interfaceC3165, boolean z) {
        int id = interfaceC3165.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.f10495;
        if (!hashSet.contains(numValueOf)) {
            return false;
        }
        if (z && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            interfaceC3165.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (interfaceC3165.isChecked()) {
            interfaceC3165.setChecked(false);
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m7186() {
        InterfaceC3153 interfaceC3153 = this.f10494;
        if (interfaceC3153 != null) {
            new HashSet(this.f10495);
            AbstractC8612 abstractC8612 = ((C8609) interfaceC3153).f24084;
            InterfaceC8606 interfaceC8606 = abstractC8612.f24153;
            if (interfaceC8606 != null) {
                abstractC8612.f24150.m7188(abstractC8612);
                AbstractC8612 abstractC86122 = ((C8609) interfaceC8606).f24084;
                if (abstractC86122.f24150.f10493) {
                    abstractC86122.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m7187() {
        if (!this.f10493) {
            return -1;
        }
        HashSet hashSet = this.f10495;
        if (hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList m7188(AbstractC8612 abstractC8612) {
        HashSet hashSet = new HashSet(this.f10495);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < abstractC8612.getChildCount(); i++) {
            View childAt = abstractC8612.getChildAt(i);
            if ((childAt instanceof InterfaceC3165) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m7189(InterfaceC3165 interfaceC3165) {
        int id = interfaceC3165.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.f10495;
        if (hashSet.contains(numValueOf)) {
            return false;
        }
        InterfaceC3165 interfaceC31652 = (InterfaceC3165) this.f10496.get(Integer.valueOf(m7187()));
        if (interfaceC31652 != null) {
            m7185(interfaceC31652, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!interfaceC3165.isChecked()) {
            interfaceC3165.setChecked(true);
        }
        return zAdd;
    }
}
