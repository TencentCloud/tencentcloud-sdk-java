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

public class ModelDatasetMetrics extends AbstractModel {

    /**
    * 评测集索引，从1开始
    */
    @SerializedName("DatasetIndex")
    @Expose
    private Long DatasetIndex;

    /**
    * 该模型在该数据集上的分数
    */
    @SerializedName("DatasetScore")
    @Expose
    private Float DatasetScore;

    /**
    * 该分数是否无效
    */
    @SerializedName("IsScoreInvalid")
    @Expose
    private Boolean IsScoreInvalid;

    /**
    * 这个评测集占模型总分的权重，0~1的数字
    */
    @SerializedName("DatasetWeight")
    @Expose
    private Float DatasetWeight;

    /**
    * 该模型在该数据集下的所有指标和权重
    */
    @SerializedName("MetricsAndWeights")
    @Expose
    private JudgedMetricAndWeight [] MetricsAndWeights;

    /**
    * 失败的错误码
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * 失败的错误信息
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * 透传对应模型、对应数据集的（Subject 为 `MODEL_DATASET`） Event 的 Status
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 数据集名称
    */
    @SerializedName("DatasetName")
    @Expose
    private String DatasetName;

    /**
    * 数据集类型
    */
    @SerializedName("DatasetType")
    @Expose
    private String DatasetType;

    /**
     * Get 评测集索引，从1开始 
     * @return DatasetIndex 评测集索引，从1开始
     */
    public Long getDatasetIndex() {
        return this.DatasetIndex;
    }

    /**
     * Set 评测集索引，从1开始
     * @param DatasetIndex 评测集索引，从1开始
     */
    public void setDatasetIndex(Long DatasetIndex) {
        this.DatasetIndex = DatasetIndex;
    }

    /**
     * Get 该模型在该数据集上的分数 
     * @return DatasetScore 该模型在该数据集上的分数
     */
    public Float getDatasetScore() {
        return this.DatasetScore;
    }

    /**
     * Set 该模型在该数据集上的分数
     * @param DatasetScore 该模型在该数据集上的分数
     */
    public void setDatasetScore(Float DatasetScore) {
        this.DatasetScore = DatasetScore;
    }

    /**
     * Get 该分数是否无效 
     * @return IsScoreInvalid 该分数是否无效
     */
    public Boolean getIsScoreInvalid() {
        return this.IsScoreInvalid;
    }

    /**
     * Set 该分数是否无效
     * @param IsScoreInvalid 该分数是否无效
     */
    public void setIsScoreInvalid(Boolean IsScoreInvalid) {
        this.IsScoreInvalid = IsScoreInvalid;
    }

    /**
     * Get 这个评测集占模型总分的权重，0~1的数字 
     * @return DatasetWeight 这个评测集占模型总分的权重，0~1的数字
     */
    public Float getDatasetWeight() {
        return this.DatasetWeight;
    }

    /**
     * Set 这个评测集占模型总分的权重，0~1的数字
     * @param DatasetWeight 这个评测集占模型总分的权重，0~1的数字
     */
    public void setDatasetWeight(Float DatasetWeight) {
        this.DatasetWeight = DatasetWeight;
    }

    /**
     * Get 该模型在该数据集下的所有指标和权重 
     * @return MetricsAndWeights 该模型在该数据集下的所有指标和权重
     */
    public JudgedMetricAndWeight [] getMetricsAndWeights() {
        return this.MetricsAndWeights;
    }

    /**
     * Set 该模型在该数据集下的所有指标和权重
     * @param MetricsAndWeights 该模型在该数据集下的所有指标和权重
     */
    public void setMetricsAndWeights(JudgedMetricAndWeight [] MetricsAndWeights) {
        this.MetricsAndWeights = MetricsAndWeights;
    }

    /**
     * Get 失败的错误码 
     * @return FailureCode 失败的错误码
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set 失败的错误码
     * @param FailureCode 失败的错误码
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get 失败的错误信息 
     * @return FailureReason 失败的错误信息
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set 失败的错误信息
     * @param FailureReason 失败的错误信息
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get 透传对应模型、对应数据集的（Subject 为 `MODEL_DATASET`） Event 的 Status 
     * @return Status 透传对应模型、对应数据集的（Subject 为 `MODEL_DATASET`） Event 的 Status
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 透传对应模型、对应数据集的（Subject 为 `MODEL_DATASET`） Event 的 Status
     * @param Status 透传对应模型、对应数据集的（Subject 为 `MODEL_DATASET`） Event 的 Status
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 数据集名称 
     * @return DatasetName 数据集名称
     */
    public String getDatasetName() {
        return this.DatasetName;
    }

    /**
     * Set 数据集名称
     * @param DatasetName 数据集名称
     */
    public void setDatasetName(String DatasetName) {
        this.DatasetName = DatasetName;
    }

    /**
     * Get 数据集类型 
     * @return DatasetType 数据集类型
     */
    public String getDatasetType() {
        return this.DatasetType;
    }

    /**
     * Set 数据集类型
     * @param DatasetType 数据集类型
     */
    public void setDatasetType(String DatasetType) {
        this.DatasetType = DatasetType;
    }

    public ModelDatasetMetrics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelDatasetMetrics(ModelDatasetMetrics source) {
        if (source.DatasetIndex != null) {
            this.DatasetIndex = new Long(source.DatasetIndex);
        }
        if (source.DatasetScore != null) {
            this.DatasetScore = new Float(source.DatasetScore);
        }
        if (source.IsScoreInvalid != null) {
            this.IsScoreInvalid = new Boolean(source.IsScoreInvalid);
        }
        if (source.DatasetWeight != null) {
            this.DatasetWeight = new Float(source.DatasetWeight);
        }
        if (source.MetricsAndWeights != null) {
            this.MetricsAndWeights = new JudgedMetricAndWeight[source.MetricsAndWeights.length];
            for (int i = 0; i < source.MetricsAndWeights.length; i++) {
                this.MetricsAndWeights[i] = new JudgedMetricAndWeight(source.MetricsAndWeights[i]);
            }
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.DatasetName != null) {
            this.DatasetName = new String(source.DatasetName);
        }
        if (source.DatasetType != null) {
            this.DatasetType = new String(source.DatasetType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasetIndex", this.DatasetIndex);
        this.setParamSimple(map, prefix + "DatasetScore", this.DatasetScore);
        this.setParamSimple(map, prefix + "IsScoreInvalid", this.IsScoreInvalid);
        this.setParamSimple(map, prefix + "DatasetWeight", this.DatasetWeight);
        this.setParamArrayObj(map, prefix + "MetricsAndWeights.", this.MetricsAndWeights);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "DatasetName", this.DatasetName);
        this.setParamSimple(map, prefix + "DatasetType", this.DatasetType);

    }
}

