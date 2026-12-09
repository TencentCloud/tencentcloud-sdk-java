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

public class CloudFunctionErrorRatePoint extends AbstractModel {

    /**
    * <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>错误请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorCount")
    @Expose
    private Long ErrorCount;

    /**
    * <p>总请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>错误率（0~1）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorRate")
    @Expose
    private Float ErrorRate;

    /**
     * Get <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Ts <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTs() {
        return this.Ts;
    }

    /**
     * Set <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Ts <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTs(Long Ts) {
        this.Ts = Ts;
    }

    /**
     * Get <p>错误请求数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorCount <p>错误请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getErrorCount() {
        return this.ErrorCount;
    }

    /**
     * Set <p>错误请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorCount <p>错误请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorCount(Long ErrorCount) {
        this.ErrorCount = ErrorCount;
    }

    /**
     * Get <p>总请求数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TotalCount <p>总请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>总请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TotalCount <p>总请求数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>错误率（0~1）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorRate <p>错误率（0~1）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getErrorRate() {
        return this.ErrorRate;
    }

    /**
     * Set <p>错误率（0~1）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorRate <p>错误率（0~1）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorRate(Float ErrorRate) {
        this.ErrorRate = ErrorRate;
    }

    public CloudFunctionErrorRatePoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionErrorRatePoint(CloudFunctionErrorRatePoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.ErrorCount != null) {
            this.ErrorCount = new Long(source.ErrorCount);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ErrorRate != null) {
            this.ErrorRate = new Float(source.ErrorRate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "ErrorCount", this.ErrorCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "ErrorRate", this.ErrorRate);

    }
}

