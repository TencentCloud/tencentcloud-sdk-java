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

public class CreateEvaluationDatasetMetricsRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * ID指标和数据集
    */
    @SerializedName("DatasetMetricsId")
    @Expose
    private String DatasetMetricsId;

    /**
    * 该数据集包含的指标配置
    */
    @SerializedName("UserMetrics")
    @Expose
    private EvaluationMetricConfig [] UserMetrics;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get ID指标和数据集 
     * @return DatasetMetricsId ID指标和数据集
     */
    public String getDatasetMetricsId() {
        return this.DatasetMetricsId;
    }

    /**
     * Set ID指标和数据集
     * @param DatasetMetricsId ID指标和数据集
     */
    public void setDatasetMetricsId(String DatasetMetricsId) {
        this.DatasetMetricsId = DatasetMetricsId;
    }

    /**
     * Get 该数据集包含的指标配置 
     * @return UserMetrics 该数据集包含的指标配置
     */
    public EvaluationMetricConfig [] getUserMetrics() {
        return this.UserMetrics;
    }

    /**
     * Set 该数据集包含的指标配置
     * @param UserMetrics 该数据集包含的指标配置
     */
    public void setUserMetrics(EvaluationMetricConfig [] UserMetrics) {
        this.UserMetrics = UserMetrics;
    }

    public CreateEvaluationDatasetMetricsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateEvaluationDatasetMetricsRequest(CreateEvaluationDatasetMetricsRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.DatasetMetricsId != null) {
            this.DatasetMetricsId = new String(source.DatasetMetricsId);
        }
        if (source.UserMetrics != null) {
            this.UserMetrics = new EvaluationMetricConfig[source.UserMetrics.length];
            for (int i = 0; i < source.UserMetrics.length; i++) {
                this.UserMetrics[i] = new EvaluationMetricConfig(source.UserMetrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "DatasetMetricsId", this.DatasetMetricsId);
        this.setParamArrayObj(map, prefix + "UserMetrics.", this.UserMetrics);

    }
}

