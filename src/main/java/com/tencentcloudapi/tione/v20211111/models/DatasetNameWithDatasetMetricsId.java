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

public class DatasetNameWithDatasetMetricsId extends AbstractModel {

    /**
    * 数据集名称
    */
    @SerializedName("DatasetName")
    @Expose
    private String DatasetName;

    /**
    * 指标配置ID
    */
    @SerializedName("DatasetMetricsId")
    @Expose
    private String DatasetMetricsId;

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
     * Get 指标配置ID 
     * @return DatasetMetricsId 指标配置ID
     */
    public String getDatasetMetricsId() {
        return this.DatasetMetricsId;
    }

    /**
     * Set 指标配置ID
     * @param DatasetMetricsId 指标配置ID
     */
    public void setDatasetMetricsId(String DatasetMetricsId) {
        this.DatasetMetricsId = DatasetMetricsId;
    }

    public DatasetNameWithDatasetMetricsId() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DatasetNameWithDatasetMetricsId(DatasetNameWithDatasetMetricsId source) {
        if (source.DatasetName != null) {
            this.DatasetName = new String(source.DatasetName);
        }
        if (source.DatasetMetricsId != null) {
            this.DatasetMetricsId = new String(source.DatasetMetricsId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasetName", this.DatasetName);
        this.setParamSimple(map, prefix + "DatasetMetricsId", this.DatasetMetricsId);

    }
}

