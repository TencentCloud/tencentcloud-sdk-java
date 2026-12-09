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

public class AgentMetricChart extends AbstractModel {

    /**
    * <p>图表标识</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>图表标题</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>单位</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * <p>是否多条曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsMultiLine")
    @Expose
    private Boolean IsMultiLine;

    /**
    * <p>时序数据点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Series")
    @Expose
    private AgentMetricPoint [] Series;

    /**
     * Get <p>图表标识</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Key <p>图表标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>图表标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Key <p>图表标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>图表标题</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Title <p>图表标题</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>图表标题</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Title <p>图表标题</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>单位</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Unit <p>单位</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>单位</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Unit <p>单位</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>是否多条曲线</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsMultiLine <p>是否多条曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsMultiLine() {
        return this.IsMultiLine;
    }

    /**
     * Set <p>是否多条曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsMultiLine <p>是否多条曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsMultiLine(Boolean IsMultiLine) {
        this.IsMultiLine = IsMultiLine;
    }

    /**
     * Get <p>时序数据点列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Series <p>时序数据点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public AgentMetricPoint [] getSeries() {
        return this.Series;
    }

    /**
     * Set <p>时序数据点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Series <p>时序数据点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSeries(AgentMetricPoint [] Series) {
        this.Series = Series;
    }

    public AgentMetricChart() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentMetricChart(AgentMetricChart source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.IsMultiLine != null) {
            this.IsMultiLine = new Boolean(source.IsMultiLine);
        }
        if (source.Series != null) {
            this.Series = new AgentMetricPoint[source.Series.length];
            for (int i = 0; i < source.Series.length; i++) {
                this.Series[i] = new AgentMetricPoint(source.Series[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "IsMultiLine", this.IsMultiLine);
        this.setParamArrayObj(map, prefix + "Series.", this.Series);

    }
}

