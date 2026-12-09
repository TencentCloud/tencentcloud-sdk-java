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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloudFunctionMetricsSeries extends AbstractModel {

    /**
    * <p>调用次数时序</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RequestCount")
    @Expose
    private CloudFunctionRequestCountPoint [] RequestCount;

    /**
    * <p>执行时长（ms）时序</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Duration")
    @Expose
    private CloudFunctionMaxAvgPoint [] Duration;

    /**
    * <p>内存占用时序</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MemUsage")
    @Expose
    private CloudFunctionMaxAvgPoint [] MemUsage;

    /**
    * <p>资源使用量时序</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MemDuration")
    @Expose
    private CloudFunctionMemDurationPoint [] MemDuration;

    /**
    * <p>状态码分布时序</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StatusCode")
    @Expose
    private CloudFunctionStatusCodePoint [] StatusCode;

    /**
    * <p>请求路径 Top 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PathTop")
    @Expose
    private CloudFunctionPathTopItem [] PathTop;

    /**
    * <p>错误率时序</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorRate")
    @Expose
    private CloudFunctionErrorRatePoint [] ErrorRate;

    /**
     * Get <p>调用次数时序</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RequestCount <p>调用次数时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionRequestCountPoint [] getRequestCount() {
        return this.RequestCount;
    }

    /**
     * Set <p>调用次数时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RequestCount <p>调用次数时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRequestCount(CloudFunctionRequestCountPoint [] RequestCount) {
        this.RequestCount = RequestCount;
    }

    /**
     * Get <p>执行时长（ms）时序</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Duration <p>执行时长（ms）时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionMaxAvgPoint [] getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>执行时长（ms）时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Duration <p>执行时长（ms）时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDuration(CloudFunctionMaxAvgPoint [] Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>内存占用时序</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MemUsage <p>内存占用时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionMaxAvgPoint [] getMemUsage() {
        return this.MemUsage;
    }

    /**
     * Set <p>内存占用时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MemUsage <p>内存占用时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMemUsage(CloudFunctionMaxAvgPoint [] MemUsage) {
        this.MemUsage = MemUsage;
    }

    /**
     * Get <p>资源使用量时序</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MemDuration <p>资源使用量时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionMemDurationPoint [] getMemDuration() {
        return this.MemDuration;
    }

    /**
     * Set <p>资源使用量时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MemDuration <p>资源使用量时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMemDuration(CloudFunctionMemDurationPoint [] MemDuration) {
        this.MemDuration = MemDuration;
    }

    /**
     * Get <p>状态码分布时序</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StatusCode <p>状态码分布时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionStatusCodePoint [] getStatusCode() {
        return this.StatusCode;
    }

    /**
     * Set <p>状态码分布时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StatusCode <p>状态码分布时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatusCode(CloudFunctionStatusCodePoint [] StatusCode) {
        this.StatusCode = StatusCode;
    }

    /**
     * Get <p>请求路径 Top 列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PathTop <p>请求路径 Top 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionPathTopItem [] getPathTop() {
        return this.PathTop;
    }

    /**
     * Set <p>请求路径 Top 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PathTop <p>请求路径 Top 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPathTop(CloudFunctionPathTopItem [] PathTop) {
        this.PathTop = PathTop;
    }

    /**
     * Get <p>错误率时序</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorRate <p>错误率时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionErrorRatePoint [] getErrorRate() {
        return this.ErrorRate;
    }

    /**
     * Set <p>错误率时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorRate <p>错误率时序</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorRate(CloudFunctionErrorRatePoint [] ErrorRate) {
        this.ErrorRate = ErrorRate;
    }

    public CloudFunctionMetricsSeries() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionMetricsSeries(CloudFunctionMetricsSeries source) {
        if (source.RequestCount != null) {
            this.RequestCount = new CloudFunctionRequestCountPoint[source.RequestCount.length];
            for (int i = 0; i < source.RequestCount.length; i++) {
                this.RequestCount[i] = new CloudFunctionRequestCountPoint(source.RequestCount[i]);
            }
        }
        if (source.Duration != null) {
            this.Duration = new CloudFunctionMaxAvgPoint[source.Duration.length];
            for (int i = 0; i < source.Duration.length; i++) {
                this.Duration[i] = new CloudFunctionMaxAvgPoint(source.Duration[i]);
            }
        }
        if (source.MemUsage != null) {
            this.MemUsage = new CloudFunctionMaxAvgPoint[source.MemUsage.length];
            for (int i = 0; i < source.MemUsage.length; i++) {
                this.MemUsage[i] = new CloudFunctionMaxAvgPoint(source.MemUsage[i]);
            }
        }
        if (source.MemDuration != null) {
            this.MemDuration = new CloudFunctionMemDurationPoint[source.MemDuration.length];
            for (int i = 0; i < source.MemDuration.length; i++) {
                this.MemDuration[i] = new CloudFunctionMemDurationPoint(source.MemDuration[i]);
            }
        }
        if (source.StatusCode != null) {
            this.StatusCode = new CloudFunctionStatusCodePoint[source.StatusCode.length];
            for (int i = 0; i < source.StatusCode.length; i++) {
                this.StatusCode[i] = new CloudFunctionStatusCodePoint(source.StatusCode[i]);
            }
        }
        if (source.PathTop != null) {
            this.PathTop = new CloudFunctionPathTopItem[source.PathTop.length];
            for (int i = 0; i < source.PathTop.length; i++) {
                this.PathTop[i] = new CloudFunctionPathTopItem(source.PathTop[i]);
            }
        }
        if (source.ErrorRate != null) {
            this.ErrorRate = new CloudFunctionErrorRatePoint[source.ErrorRate.length];
            for (int i = 0; i < source.ErrorRate.length; i++) {
                this.ErrorRate[i] = new CloudFunctionErrorRatePoint(source.ErrorRate[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "RequestCount.", this.RequestCount);
        this.setParamArrayObj(map, prefix + "Duration.", this.Duration);
        this.setParamArrayObj(map, prefix + "MemUsage.", this.MemUsage);
        this.setParamArrayObj(map, prefix + "MemDuration.", this.MemDuration);
        this.setParamArrayObj(map, prefix + "StatusCode.", this.StatusCode);
        this.setParamArrayObj(map, prefix + "PathTop.", this.PathTop);
        this.setParamArrayObj(map, prefix + "ErrorRate.", this.ErrorRate);

    }
}

