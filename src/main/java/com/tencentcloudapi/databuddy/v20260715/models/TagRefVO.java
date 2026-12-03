/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TagRefVO extends AbstractModel {

    /**
    * 标签ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LabelId")
    @Expose
    private String LabelId;

    /**
    * 标签值ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LabelValueId")
    @Expose
    private String LabelValueId;

    /**
    * 标签名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LabelName")
    @Expose
    private String LabelName;

    /**
    * 标签值
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LabelValue")
    @Expose
    private String LabelValue;

    /**
    * 是否已失效
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Stale")
    @Expose
    private Boolean Stale;

    /**
     * Get 标签ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LabelId 标签ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabelId() {
        return this.LabelId;
    }

    /**
     * Set 标签ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param LabelId 标签ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabelId(String LabelId) {
        this.LabelId = LabelId;
    }

    /**
     * Get 标签值ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LabelValueId 标签值ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabelValueId() {
        return this.LabelValueId;
    }

    /**
     * Set 标签值ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param LabelValueId 标签值ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabelValueId(String LabelValueId) {
        this.LabelValueId = LabelValueId;
    }

    /**
     * Get 标签名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LabelName 标签名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabelName() {
        return this.LabelName;
    }

    /**
     * Set 标签名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param LabelName 标签名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabelName(String LabelName) {
        this.LabelName = LabelName;
    }

    /**
     * Get 标签值
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LabelValue 标签值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabelValue() {
        return this.LabelValue;
    }

    /**
     * Set 标签值
注意：此字段可能返回 null，表示取不到有效值。
     * @param LabelValue 标签值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabelValue(String LabelValue) {
        this.LabelValue = LabelValue;
    }

    /**
     * Get 是否已失效
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Stale 是否已失效
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getStale() {
        return this.Stale;
    }

    /**
     * Set 是否已失效
注意：此字段可能返回 null，表示取不到有效值。
     * @param Stale 是否已失效
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStale(Boolean Stale) {
        this.Stale = Stale;
    }

    public TagRefVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagRefVO(TagRefVO source) {
        if (source.LabelId != null) {
            this.LabelId = new String(source.LabelId);
        }
        if (source.LabelValueId != null) {
            this.LabelValueId = new String(source.LabelValueId);
        }
        if (source.LabelName != null) {
            this.LabelName = new String(source.LabelName);
        }
        if (source.LabelValue != null) {
            this.LabelValue = new String(source.LabelValue);
        }
        if (source.Stale != null) {
            this.Stale = new Boolean(source.Stale);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LabelId", this.LabelId);
        this.setParamSimple(map, prefix + "LabelValueId", this.LabelValueId);
        this.setParamSimple(map, prefix + "LabelName", this.LabelName);
        this.setParamSimple(map, prefix + "LabelValue", this.LabelValue);
        this.setParamSimple(map, prefix + "Stale", this.Stale);

    }
}

