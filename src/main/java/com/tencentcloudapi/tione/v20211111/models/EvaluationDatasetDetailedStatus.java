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

public class EvaluationDatasetDetailedStatus extends AbstractModel {

    /**
    * 数据集名称
    */
    @SerializedName("DatasetName")
    @Expose
    private String DatasetName;

    /**
    * 数据集索引，从1开始
    */
    @SerializedName("DatasetIndex")
    @Expose
    private Long DatasetIndex;

    /**
    * 评测状态，和ObjevalEvent保持一致
    */
    @SerializedName("Status")
    @Expose
    private String Status;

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
     * Get 数据集索引，从1开始 
     * @return DatasetIndex 数据集索引，从1开始
     */
    public Long getDatasetIndex() {
        return this.DatasetIndex;
    }

    /**
     * Set 数据集索引，从1开始
     * @param DatasetIndex 数据集索引，从1开始
     */
    public void setDatasetIndex(Long DatasetIndex) {
        this.DatasetIndex = DatasetIndex;
    }

    /**
     * Get 评测状态，和ObjevalEvent保持一致 
     * @return Status 评测状态，和ObjevalEvent保持一致
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 评测状态，和ObjevalEvent保持一致
     * @param Status 评测状态，和ObjevalEvent保持一致
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    public EvaluationDatasetDetailedStatus() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationDatasetDetailedStatus(EvaluationDatasetDetailedStatus source) {
        if (source.DatasetName != null) {
            this.DatasetName = new String(source.DatasetName);
        }
        if (source.DatasetIndex != null) {
            this.DatasetIndex = new Long(source.DatasetIndex);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasetName", this.DatasetName);
        this.setParamSimple(map, prefix + "DatasetIndex", this.DatasetIndex);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

