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

public class DescribeEvaluationBuiltInDatasetsResponse extends AbstractModel {

    /**
    * <p>内置的客观评测集</p>
    */
    @SerializedName("ObjevalEntries")
    @Expose
    private EvaluationDatasetCategoryEntry [] ObjevalEntries;

    /**
    * <p>内置性能评测集配置</p>
    */
    @SerializedName("BuiltInEvaluationDatasetList")
    @Expose
    private BuiltInEvaluationDataset [] BuiltInEvaluationDatasetList;

    /**
    * <p>性能评测配置</p>
    */
    @SerializedName("PerformanceEvaluationConfigList")
    @Expose
    private PerformanceEvaluationConfig [] PerformanceEvaluationConfigList;

    /**
    * <p>性能评测指标组</p>
    */
    @SerializedName("PerformanceEvaluationMetricGroupList")
    @Expose
    private PerformanceEvaluationMetricGroup [] PerformanceEvaluationMetricGroupList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>内置的客观评测集</p> 
     * @return ObjevalEntries <p>内置的客观评测集</p>
     */
    public EvaluationDatasetCategoryEntry [] getObjevalEntries() {
        return this.ObjevalEntries;
    }

    /**
     * Set <p>内置的客观评测集</p>
     * @param ObjevalEntries <p>内置的客观评测集</p>
     */
    public void setObjevalEntries(EvaluationDatasetCategoryEntry [] ObjevalEntries) {
        this.ObjevalEntries = ObjevalEntries;
    }

    /**
     * Get <p>内置性能评测集配置</p> 
     * @return BuiltInEvaluationDatasetList <p>内置性能评测集配置</p>
     */
    public BuiltInEvaluationDataset [] getBuiltInEvaluationDatasetList() {
        return this.BuiltInEvaluationDatasetList;
    }

    /**
     * Set <p>内置性能评测集配置</p>
     * @param BuiltInEvaluationDatasetList <p>内置性能评测集配置</p>
     */
    public void setBuiltInEvaluationDatasetList(BuiltInEvaluationDataset [] BuiltInEvaluationDatasetList) {
        this.BuiltInEvaluationDatasetList = BuiltInEvaluationDatasetList;
    }

    /**
     * Get <p>性能评测配置</p> 
     * @return PerformanceEvaluationConfigList <p>性能评测配置</p>
     */
    public PerformanceEvaluationConfig [] getPerformanceEvaluationConfigList() {
        return this.PerformanceEvaluationConfigList;
    }

    /**
     * Set <p>性能评测配置</p>
     * @param PerformanceEvaluationConfigList <p>性能评测配置</p>
     */
    public void setPerformanceEvaluationConfigList(PerformanceEvaluationConfig [] PerformanceEvaluationConfigList) {
        this.PerformanceEvaluationConfigList = PerformanceEvaluationConfigList;
    }

    /**
     * Get <p>性能评测指标组</p> 
     * @return PerformanceEvaluationMetricGroupList <p>性能评测指标组</p>
     */
    public PerformanceEvaluationMetricGroup [] getPerformanceEvaluationMetricGroupList() {
        return this.PerformanceEvaluationMetricGroupList;
    }

    /**
     * Set <p>性能评测指标组</p>
     * @param PerformanceEvaluationMetricGroupList <p>性能评测指标组</p>
     */
    public void setPerformanceEvaluationMetricGroupList(PerformanceEvaluationMetricGroup [] PerformanceEvaluationMetricGroupList) {
        this.PerformanceEvaluationMetricGroupList = PerformanceEvaluationMetricGroupList;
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

    public DescribeEvaluationBuiltInDatasetsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationBuiltInDatasetsResponse(DescribeEvaluationBuiltInDatasetsResponse source) {
        if (source.ObjevalEntries != null) {
            this.ObjevalEntries = new EvaluationDatasetCategoryEntry[source.ObjevalEntries.length];
            for (int i = 0; i < source.ObjevalEntries.length; i++) {
                this.ObjevalEntries[i] = new EvaluationDatasetCategoryEntry(source.ObjevalEntries[i]);
            }
        }
        if (source.BuiltInEvaluationDatasetList != null) {
            this.BuiltInEvaluationDatasetList = new BuiltInEvaluationDataset[source.BuiltInEvaluationDatasetList.length];
            for (int i = 0; i < source.BuiltInEvaluationDatasetList.length; i++) {
                this.BuiltInEvaluationDatasetList[i] = new BuiltInEvaluationDataset(source.BuiltInEvaluationDatasetList[i]);
            }
        }
        if (source.PerformanceEvaluationConfigList != null) {
            this.PerformanceEvaluationConfigList = new PerformanceEvaluationConfig[source.PerformanceEvaluationConfigList.length];
            for (int i = 0; i < source.PerformanceEvaluationConfigList.length; i++) {
                this.PerformanceEvaluationConfigList[i] = new PerformanceEvaluationConfig(source.PerformanceEvaluationConfigList[i]);
            }
        }
        if (source.PerformanceEvaluationMetricGroupList != null) {
            this.PerformanceEvaluationMetricGroupList = new PerformanceEvaluationMetricGroup[source.PerformanceEvaluationMetricGroupList.length];
            for (int i = 0; i < source.PerformanceEvaluationMetricGroupList.length; i++) {
                this.PerformanceEvaluationMetricGroupList[i] = new PerformanceEvaluationMetricGroup(source.PerformanceEvaluationMetricGroupList[i]);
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
        this.setParamArrayObj(map, prefix + "ObjevalEntries.", this.ObjevalEntries);
        this.setParamArrayObj(map, prefix + "BuiltInEvaluationDatasetList.", this.BuiltInEvaluationDatasetList);
        this.setParamArrayObj(map, prefix + "PerformanceEvaluationConfigList.", this.PerformanceEvaluationConfigList);
        this.setParamArrayObj(map, prefix + "PerformanceEvaluationMetricGroupList.", this.PerformanceEvaluationMetricGroupList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

