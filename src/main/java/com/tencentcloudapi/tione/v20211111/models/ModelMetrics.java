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

public class ModelMetrics extends AbstractModel {

    /**
    * 模型索引，从1开始
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
    * 该模型在所有数据集下的所有指标
    */
    @SerializedName("DatasetScores")
    @Expose
    private ModelDatasetMetrics [] DatasetScores;

    /**
    * 模型的分数
    */
    @SerializedName("ModelScore")
    @Expose
    private Float ModelScore;

    /**
    * 该分数是否**无效**
    */
    @SerializedName("IsScoreInvalid")
    @Expose
    private Boolean IsScoreInvalid;

    /**
    * 模型名称
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 模型完成第一个评测集的时间
    */
    @SerializedName("FirstCompletionTime")
    @Expose
    private String FirstCompletionTime;

    /**
     * Get 模型索引，从1开始 
     * @return ModelIndex 模型索引，从1开始
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set 模型索引，从1开始
     * @param ModelIndex 模型索引，从1开始
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    /**
     * Get 该模型在所有数据集下的所有指标 
     * @return DatasetScores 该模型在所有数据集下的所有指标
     */
    public ModelDatasetMetrics [] getDatasetScores() {
        return this.DatasetScores;
    }

    /**
     * Set 该模型在所有数据集下的所有指标
     * @param DatasetScores 该模型在所有数据集下的所有指标
     */
    public void setDatasetScores(ModelDatasetMetrics [] DatasetScores) {
        this.DatasetScores = DatasetScores;
    }

    /**
     * Get 模型的分数 
     * @return ModelScore 模型的分数
     */
    public Float getModelScore() {
        return this.ModelScore;
    }

    /**
     * Set 模型的分数
     * @param ModelScore 模型的分数
     */
    public void setModelScore(Float ModelScore) {
        this.ModelScore = ModelScore;
    }

    /**
     * Get 该分数是否**无效** 
     * @return IsScoreInvalid 该分数是否**无效**
     */
    public Boolean getIsScoreInvalid() {
        return this.IsScoreInvalid;
    }

    /**
     * Set 该分数是否**无效**
     * @param IsScoreInvalid 该分数是否**无效**
     */
    public void setIsScoreInvalid(Boolean IsScoreInvalid) {
        this.IsScoreInvalid = IsScoreInvalid;
    }

    /**
     * Get 模型名称 
     * @return ModelName 模型名称
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 模型名称
     * @param ModelName 模型名称
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 模型完成第一个评测集的时间 
     * @return FirstCompletionTime 模型完成第一个评测集的时间
     */
    public String getFirstCompletionTime() {
        return this.FirstCompletionTime;
    }

    /**
     * Set 模型完成第一个评测集的时间
     * @param FirstCompletionTime 模型完成第一个评测集的时间
     */
    public void setFirstCompletionTime(String FirstCompletionTime) {
        this.FirstCompletionTime = FirstCompletionTime;
    }

    public ModelMetrics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelMetrics(ModelMetrics source) {
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
        if (source.DatasetScores != null) {
            this.DatasetScores = new ModelDatasetMetrics[source.DatasetScores.length];
            for (int i = 0; i < source.DatasetScores.length; i++) {
                this.DatasetScores[i] = new ModelDatasetMetrics(source.DatasetScores[i]);
            }
        }
        if (source.ModelScore != null) {
            this.ModelScore = new Float(source.ModelScore);
        }
        if (source.IsScoreInvalid != null) {
            this.IsScoreInvalid = new Boolean(source.IsScoreInvalid);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.FirstCompletionTime != null) {
            this.FirstCompletionTime = new String(source.FirstCompletionTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);
        this.setParamArrayObj(map, prefix + "DatasetScores.", this.DatasetScores);
        this.setParamSimple(map, prefix + "ModelScore", this.ModelScore);
        this.setParamSimple(map, prefix + "IsScoreInvalid", this.IsScoreInvalid);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "FirstCompletionTime", this.FirstCompletionTime);

    }
}

