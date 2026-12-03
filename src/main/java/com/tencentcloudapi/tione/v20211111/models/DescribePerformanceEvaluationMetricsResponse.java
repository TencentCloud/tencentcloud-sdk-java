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

public class DescribePerformanceEvaluationMetricsResponse extends AbstractModel {

    /**
    * <p>模型压测结果</p>
    */
    @SerializedName("ModelMetrics")
    @Expose
    private PerformanceModelMetrics [] ModelMetrics;

    /**
    * <p>模型压测结论</p>
    */
    @SerializedName("ModelMetricConclusionConfigList")
    @Expose
    private ModelMetricConclusionConfig [] ModelMetricConclusionConfigList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>模型压测结果</p> 
     * @return ModelMetrics <p>模型压测结果</p>
     */
    public PerformanceModelMetrics [] getModelMetrics() {
        return this.ModelMetrics;
    }

    /**
     * Set <p>模型压测结果</p>
     * @param ModelMetrics <p>模型压测结果</p>
     */
    public void setModelMetrics(PerformanceModelMetrics [] ModelMetrics) {
        this.ModelMetrics = ModelMetrics;
    }

    /**
     * Get <p>模型压测结论</p> 
     * @return ModelMetricConclusionConfigList <p>模型压测结论</p>
     */
    public ModelMetricConclusionConfig [] getModelMetricConclusionConfigList() {
        return this.ModelMetricConclusionConfigList;
    }

    /**
     * Set <p>模型压测结论</p>
     * @param ModelMetricConclusionConfigList <p>模型压测结论</p>
     */
    public void setModelMetricConclusionConfigList(ModelMetricConclusionConfig [] ModelMetricConclusionConfigList) {
        this.ModelMetricConclusionConfigList = ModelMetricConclusionConfigList;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribePerformanceEvaluationMetricsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribePerformanceEvaluationMetricsResponse(DescribePerformanceEvaluationMetricsResponse source) {
        if (source.ModelMetrics != null) {
            this.ModelMetrics = new PerformanceModelMetrics[source.ModelMetrics.length];
            for (int i = 0; i < source.ModelMetrics.length; i++) {
                this.ModelMetrics[i] = new PerformanceModelMetrics(source.ModelMetrics[i]);
            }
        }
        if (source.ModelMetricConclusionConfigList != null) {
            this.ModelMetricConclusionConfigList = new ModelMetricConclusionConfig[source.ModelMetricConclusionConfigList.length];
            for (int i = 0; i < source.ModelMetricConclusionConfigList.length; i++) {
                this.ModelMetricConclusionConfigList[i] = new ModelMetricConclusionConfig(source.ModelMetricConclusionConfigList[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ModelMetrics.", this.ModelMetrics);
        this.setParamArrayObj(map, prefix + "ModelMetricConclusionConfigList.", this.ModelMetricConclusionConfigList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

