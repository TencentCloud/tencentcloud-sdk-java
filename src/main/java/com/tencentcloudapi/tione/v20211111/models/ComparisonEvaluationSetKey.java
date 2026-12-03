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

public class ComparisonEvaluationSetKey extends AbstractModel {

    /**
    * 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 评测项ID
    */
    @SerializedName("EvaluationSetId")
    @Expose
    private String EvaluationSetId;

    /**
    * 评测项名称，仅用于展示 同一评测项在不同历史基线中保存了不同名称时，取更新时间最新的基线中的名称
    */
    @SerializedName("EvaluationSetName")
    @Expose
    private String EvaluationSetName;

    /**
    * 压测配置名称，用于区分同一评测集下的不同压测配置 性能评测填写；效果评测恒为空。历史数据没有配置名称时为空，按空配置参与比较
    */
    @SerializedName("ConfigName")
    @Expose
    private String ConfigName;

    /**
     * Get 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测 
     * @return Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     * @param Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get 评测项ID 
     * @return EvaluationSetId 评测项ID
     */
    public String getEvaluationSetId() {
        return this.EvaluationSetId;
    }

    /**
     * Set 评测项ID
     * @param EvaluationSetId 评测项ID
     */
    public void setEvaluationSetId(String EvaluationSetId) {
        this.EvaluationSetId = EvaluationSetId;
    }

    /**
     * Get 评测项名称，仅用于展示 同一评测项在不同历史基线中保存了不同名称时，取更新时间最新的基线中的名称 
     * @return EvaluationSetName 评测项名称，仅用于展示 同一评测项在不同历史基线中保存了不同名称时，取更新时间最新的基线中的名称
     */
    public String getEvaluationSetName() {
        return this.EvaluationSetName;
    }

    /**
     * Set 评测项名称，仅用于展示 同一评测项在不同历史基线中保存了不同名称时，取更新时间最新的基线中的名称
     * @param EvaluationSetName 评测项名称，仅用于展示 同一评测项在不同历史基线中保存了不同名称时，取更新时间最新的基线中的名称
     */
    public void setEvaluationSetName(String EvaluationSetName) {
        this.EvaluationSetName = EvaluationSetName;
    }

    /**
     * Get 压测配置名称，用于区分同一评测集下的不同压测配置 性能评测填写；效果评测恒为空。历史数据没有配置名称时为空，按空配置参与比较 
     * @return ConfigName 压测配置名称，用于区分同一评测集下的不同压测配置 性能评测填写；效果评测恒为空。历史数据没有配置名称时为空，按空配置参与比较
     */
    public String getConfigName() {
        return this.ConfigName;
    }

    /**
     * Set 压测配置名称，用于区分同一评测集下的不同压测配置 性能评测填写；效果评测恒为空。历史数据没有配置名称时为空，按空配置参与比较
     * @param ConfigName 压测配置名称，用于区分同一评测集下的不同压测配置 性能评测填写；效果评测恒为空。历史数据没有配置名称时为空，按空配置参与比较
     */
    public void setConfigName(String ConfigName) {
        this.ConfigName = ConfigName;
    }

    public ComparisonEvaluationSetKey() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonEvaluationSetKey(ComparisonEvaluationSetKey source) {
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.EvaluationSetId != null) {
            this.EvaluationSetId = new String(source.EvaluationSetId);
        }
        if (source.EvaluationSetName != null) {
            this.EvaluationSetName = new String(source.EvaluationSetName);
        }
        if (source.ConfigName != null) {
            this.ConfigName = new String(source.ConfigName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamSimple(map, prefix + "EvaluationSetId", this.EvaluationSetId);
        this.setParamSimple(map, prefix + "EvaluationSetName", this.EvaluationSetName);
        this.setParamSimple(map, prefix + "ConfigName", this.ConfigName);

    }
}

