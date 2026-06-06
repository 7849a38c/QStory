package com.bumptech.glide;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p394.C9124;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.bumptech.glide.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C3069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final HashMap f9821;

    public C3069(int i) {
        switch (i) {
            case 1:
                this.f9821 = new HashMap();
                new HashMap();
                break;
            case 2:
                this.f9821 = new HashMap();
                break;
            case 3:
                this.f9821 = new HashMap();
                break;
            default:
                this.f9821 = new HashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static JSONObject m6898(Method method) {
        try {
            method.setAccessible(true);
            JSONObject jSONObject = new JSONObject();
            String name = method.getName();
            String name2 = method.getDeclaringClass().getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            JSONArray jSONArray = new JSONArray();
            for (Class<?> cls : parameterTypes) {
                jSONArray.add(cls.getName());
            }
            jSONObject.put(AbstractC3056.m6668(-3540439309572394675L), name2);
            jSONObject.put(AbstractC3056.m6668(-3540439356817034931L), name);
            jSONObject.put(AbstractC3056.m6668(-3540441955272249011L), jSONArray);
            jSONObject.put(AbstractC3056.m6668(-3540442002516889267L), method.getReturnType().getName());
            return jSONObject;
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Method[] m6899(String str) {
        C9124 c9124 = new C9124();
        c9124.m14685(str);
        return (Method[]) c9124.m14692().toArray(new Method[0]);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public void m6900(Method method, String str) {
        this.f9821.put(str, method);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public void m6901(JSONObject jSONObject) {
        for (String str : jSONObject.keySet()) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String string = jSONObject2.getString(AbstractC3056.m6668(-3540439356817034931L));
            String string2 = jSONObject2.getString(AbstractC3056.m6668(-3540439309572394675L));
            String string3 = jSONObject2.getString(AbstractC3056.m6668(-3540442002516889267L));
            JSONArray jSONArray = jSONObject2.getJSONArray(AbstractC3056.m6668(-3540441955272249011L));
            int size = jSONArray.size();
            Class[] clsArr = new Class[size];
            for (int i = 0; i < size; i++) {
                clsArr[i] = AbstractC6314.m11833(jSONArray.getString(i));
            }
            this.f9821.put(str, AbstractC6310.m11817(string2, string, AbstractC6314.m11833(string3), clsArr));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public Method m6902(String str) {
        return (Method) this.f9821.get(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public JSONObject m6903() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : this.f9821.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), m6898((Method) entry.getValue()));
            } catch (Exception e) {
                C5880.m11235(e);
                return null;
            }
        }
        return jSONObject;
    }
}
