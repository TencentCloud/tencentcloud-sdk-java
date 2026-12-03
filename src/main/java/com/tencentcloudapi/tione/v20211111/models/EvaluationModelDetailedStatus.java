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

public class EvaluationModelDetailedStatus extends AbstractModel {

    /**
    * 模型名
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 模型索引，从1开始
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
    * 该模型的评测状态，和ObjevalEvent保持一致
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 模型下数据集的评测状态
    */
    @SerializedName("DatasetStatuses")
    @Expose
    private EvaluationDatasetDetailedStatus [] DatasetStatuses;

    /**
     * Get 模型名 
     * @return ModelName 模型名
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 模型名
     * @param ModelName 模型名
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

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
     * Get 该模型的评测状态，和ObjevalEvent保持一致 
     * @return Status 该模型的评测状态，和ObjevalEvent保持一致
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 该模型的评测状态，和ObjevalEvent保持一致
     * @param Status 该模型的评测状态，和ObjevalEvent保持一致
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 模型下数据集的评测状态 
     * @return DatasetStatuses 模型下数据集的评测状态
     */
    public EvaluationDatasetDetailedStatus [] getDatasetStatuses() {
        return this.DatasetStatuses;
    }

    /**
     * Set 模型下数据集的评测状态
     * @param DatasetStatuses 模型下数据集的评测状态
     */
    public void setDatasetStatuses(EvaluationDatasetDetailedStatus [] DatasetStatuses) {
        this.DatasetStatuses = DatasetStatuses;
    }

    public EvaluationModelDetailedStatus() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationModelDetailedStatus(EvaluationModelDetailedStatus source) {
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.DatasetStatuses != null) {
            this.DatasetStatuses = new EvaluationDatasetDetailedStatus[source.DatasetStatuses.length];
            for (int i = 0; i < source.DatasetStatuses.length; i++) {
                this.DatasetStatuses[i] = new EvaluationDatasetDetailedStatus(source.DatasetStatuses[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "DatasetStatuses.", this.DatasetStatuses);

    }
}

