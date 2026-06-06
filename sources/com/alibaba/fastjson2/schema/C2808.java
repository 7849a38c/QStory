package com.alibaba.fastjson2.schema;

import androidx.collection.C0276;
import androidx.compose.foundation.lazy.C0748;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;

/* JADX INFO: renamed from: com.alibaba.fastjson2.schema.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2808 extends JSONSchema {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final JSONSchema[] f8717;

    public C2808(JSONObject jSONObject, JSONSchema jSONSchema) {
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("oneOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            C0276.m849("oneOf not found");
            throw null;
        }
        this.f8717 = new JSONSchema[jSONArray.size()];
        for (int i = 0; i < this.f8717.length; i++) {
            Object obj = jSONArray.get(i);
            boolean z = obj instanceof Boolean;
            JSONSchema[] jSONSchemaArr = this.f8717;
            if (z) {
                jSONSchemaArr[i] = ((Boolean) obj).booleanValue() ? C2805.f8714 : C2805.f8713;
            } else {
                jSONSchemaArr[i] = JSONSchema.m5595((JSONObject) obj, jSONSchema);
            }
        }
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final C0748 mo5603(Object obj) {
        JSONSchema[] jSONSchemaArr = this.f8717;
        int length = jSONSchemaArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < length) {
                if (jSONSchemaArr[i].mo5603(obj).f2155 && (i2 = i2 + 1) > 1) {
                    break;
                }
                i++;
            } else if (i2 == 1) {
                return JSONSchema.f8681;
            }
        }
        return JSONSchema.f8691;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final JSONSchema.Type mo5612() {
        return JSONSchema.Type.OneOf;
    }

    public C2808(JSONSchema[] jSONSchemaArr) {
        this.f8717 = jSONSchemaArr;
    }
}
