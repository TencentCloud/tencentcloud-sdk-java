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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GroupedTypeValueItem extends AbstractModel {

    /**
    * <p>分组标识，如 1XX~5XX 或 total/ok/exception</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>曲线图例名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Legend")
    @Expose
    private String Legend;

    /**
    * <p>该分组下的指标时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TypeValue")
    @Expose
    private MetricTypeValue [] TypeValue;

    /**
     * Get <p>分组标识，如 1XX~5XX 或 total/ok/exception</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type <p>分组标识，如 1XX~5XX 或 total/ok/exception</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>分组标识，如 1XX~5XX 或 total/ok/exception</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type <p>分组标识，如 1XX~5XX 或 total/ok/exception</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>曲线图例名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Legend <p>曲线图例名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLegend() {
        return this.Legend;
    }

    /**
     * Set <p>曲线图例名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Legend <p>曲线图例名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLegend(String Legend) {
        this.Legend = Legend;
    }

    /**
     * Get <p>该分组下的指标时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TypeValue <p>该分组下的指标时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MetricTypeValue [] getTypeValue() {
        return this.TypeValue;
    }

    /**
     * Set <p>该分组下的指标时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TypeValue <p>该分组下的指标时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTypeValue(MetricTypeValue [] TypeValue) {
        this.TypeValue = TypeValue;
    }

    public GroupedTypeValueItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GroupedTypeValueItem(GroupedTypeValueItem source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Legend != null) {
            this.Legend = new String(source.Legend);
        }
        if (source.TypeValue != null) {
            this.TypeValue = new MetricTypeValue[source.TypeValue.length];
            for (int i = 0; i < source.TypeValue.length; i++) {
                this.TypeValue[i] = new MetricTypeValue(source.TypeValue[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Legend", this.Legend);
        this.setParamArrayObj(map, prefix + "TypeValue.", this.TypeValue);

    }
}

