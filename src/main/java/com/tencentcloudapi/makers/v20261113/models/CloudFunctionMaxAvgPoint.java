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

public class CloudFunctionMaxAvgPoint extends AbstractModel {

    /**
    * <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>区间峰值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Max")
    @Expose
    private Float Max;

    /**
    * <p>区间均值，无调用时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Avg")
    @Expose
    private Float Avg;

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
     * Get <p>区间峰值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Max <p>区间峰值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getMax() {
        return this.Max;
    }

    /**
     * Set <p>区间峰值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Max <p>区间峰值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMax(Float Max) {
        this.Max = Max;
    }

    /**
     * Get <p>区间均值，无调用时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Avg <p>区间均值，无调用时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getAvg() {
        return this.Avg;
    }

    /**
     * Set <p>区间均值，无调用时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Avg <p>区间均值，无调用时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAvg(Float Avg) {
        this.Avg = Avg;
    }

    public CloudFunctionMaxAvgPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionMaxAvgPoint(CloudFunctionMaxAvgPoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.Max != null) {
            this.Max = new Float(source.Max);
        }
        if (source.Avg != null) {
            this.Avg = new Float(source.Avg);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "Max", this.Max);
        this.setParamSimple(map, prefix + "Avg", this.Avg);

    }
}

