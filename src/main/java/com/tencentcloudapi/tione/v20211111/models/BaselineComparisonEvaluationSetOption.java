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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BaselineComparisonEvaluationSetOption extends AbstractModel {

    /**
    * 效果基线的键为 Category + EvaluationSetId，性能基线额外包含 ConfigName
    */
    @SerializedName("Key")
    @Expose
    private ComparisonEvaluationSetKey Key;

    /**
    * 是否为共同评测集；交集按评测类型分别计算 QUALITY 评测集在全部已选 QUALITY 基线中都存在即为共同，EFFICIENCY 同理 不做跨类型交集：已选基线可以同时含效果和性能基线，跨类型求交必然为空
    */
    @SerializedName("IsCommon")
    @Expose
    private Boolean IsCommon;

    /**
    * 每个评测类型默认选中该类型下第一个共同评测集 该类型没有共同评测集时不设默认项，由前端手工选择非共同项查看已有数据
    */
    @SerializedName("DefaultSelected")
    @Expose
    private Boolean DefaultSelected;

    /**
    * 该评测项下的可选指标，按指标名升序
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetricOptions")
    @Expose
    private BaselineComparisonMetricOption [] MetricOptions;

    /**
     * Get 效果基线的键为 Category + EvaluationSetId，性能基线额外包含 ConfigName 
     * @return Key 效果基线的键为 Category + EvaluationSetId，性能基线额外包含 ConfigName
     */
    public ComparisonEvaluationSetKey getKey() {
        return this.Key;
    }

    /**
     * Set 效果基线的键为 Category + EvaluationSetId，性能基线额外包含 ConfigName
     * @param Key 效果基线的键为 Category + EvaluationSetId，性能基线额外包含 ConfigName
     */
    public void setKey(ComparisonEvaluationSetKey Key) {
        this.Key = Key;
    }

    /**
     * Get 是否为共同评测集；交集按评测类型分别计算 QUALITY 评测集在全部已选 QUALITY 基线中都存在即为共同，EFFICIENCY 同理 不做跨类型交集：已选基线可以同时含效果和性能基线，跨类型求交必然为空 
     * @return IsCommon 是否为共同评测集；交集按评测类型分别计算 QUALITY 评测集在全部已选 QUALITY 基线中都存在即为共同，EFFICIENCY 同理 不做跨类型交集：已选基线可以同时含效果和性能基线，跨类型求交必然为空
     */
    public Boolean getIsCommon() {
        return this.IsCommon;
    }

    /**
     * Set 是否为共同评测集；交集按评测类型分别计算 QUALITY 评测集在全部已选 QUALITY 基线中都存在即为共同，EFFICIENCY 同理 不做跨类型交集：已选基线可以同时含效果和性能基线，跨类型求交必然为空
     * @param IsCommon 是否为共同评测集；交集按评测类型分别计算 QUALITY 评测集在全部已选 QUALITY 基线中都存在即为共同，EFFICIENCY 同理 不做跨类型交集：已选基线可以同时含效果和性能基线，跨类型求交必然为空
     */
    public void setIsCommon(Boolean IsCommon) {
        this.IsCommon = IsCommon;
    }

    /**
     * Get 每个评测类型默认选中该类型下第一个共同评测集 该类型没有共同评测集时不设默认项，由前端手工选择非共同项查看已有数据 
     * @return DefaultSelected 每个评测类型默认选中该类型下第一个共同评测集 该类型没有共同评测集时不设默认项，由前端手工选择非共同项查看已有数据
     */
    public Boolean getDefaultSelected() {
        return this.DefaultSelected;
    }

    /**
     * Set 每个评测类型默认选中该类型下第一个共同评测集 该类型没有共同评测集时不设默认项，由前端手工选择非共同项查看已有数据
     * @param DefaultSelected 每个评测类型默认选中该类型下第一个共同评测集 该类型没有共同评测集时不设默认项，由前端手工选择非共同项查看已有数据
     */
    public void setDefaultSelected(Boolean DefaultSelected) {
        this.DefaultSelected = DefaultSelected;
    }

    /**
     * Get 该评测项下的可选指标，按指标名升序
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetricOptions 该评测项下的可选指标，按指标名升序
注意：此字段可能返回 null，表示取不到有效值。
     */
    public BaselineComparisonMetricOption [] getMetricOptions() {
        return this.MetricOptions;
    }

    /**
     * Set 该评测项下的可选指标，按指标名升序
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetricOptions 该评测项下的可选指标，按指标名升序
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetricOptions(BaselineComparisonMetricOption [] MetricOptions) {
        this.MetricOptions = MetricOptions;
    }

    public BaselineComparisonEvaluationSetOption() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BaselineComparisonEvaluationSetOption(BaselineComparisonEvaluationSetOption source) {
        if (source.Key != null) {
            this.Key = new ComparisonEvaluationSetKey(source.Key);
        }
        if (source.IsCommon != null) {
            this.IsCommon = new Boolean(source.IsCommon);
        }
        if (source.DefaultSelected != null) {
            this.DefaultSelected = new Boolean(source.DefaultSelected);
        }
        if (source.MetricOptions != null) {
            this.MetricOptions = new BaselineComparisonMetricOption[source.MetricOptions.length];
            for (int i = 0; i < source.MetricOptions.length; i++) {
                this.MetricOptions[i] = new BaselineComparisonMetricOption(source.MetricOptions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Key.", this.Key);
        this.setParamSimple(map, prefix + "IsCommon", this.IsCommon);
        this.setParamSimple(map, prefix + "DefaultSelected", this.DefaultSelected);
        this.setParamArrayObj(map, prefix + "MetricOptions.", this.MetricOptions);

    }
}

