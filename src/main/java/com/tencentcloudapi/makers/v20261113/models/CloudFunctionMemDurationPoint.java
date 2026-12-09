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

public class CloudFunctionMemDurationPoint extends AbstractModel {

    /**
    * <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>资源使用量（MB·ms）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Sum")
    @Expose
    private Float Sum;

    /**
    * <p>计费口径 GB·s</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GbSeconds")
    @Expose
    private Float GbSeconds;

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
     * Get <p>资源使用量（MB·ms）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Sum <p>资源使用量（MB·ms）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getSum() {
        return this.Sum;
    }

    /**
     * Set <p>资源使用量（MB·ms）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Sum <p>资源使用量（MB·ms）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSum(Float Sum) {
        this.Sum = Sum;
    }

    /**
     * Get <p>计费口径 GB·s</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GbSeconds <p>计费口径 GB·s</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getGbSeconds() {
        return this.GbSeconds;
    }

    /**
     * Set <p>计费口径 GB·s</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GbSeconds <p>计费口径 GB·s</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGbSeconds(Float GbSeconds) {
        this.GbSeconds = GbSeconds;
    }

    public CloudFunctionMemDurationPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionMemDurationPoint(CloudFunctionMemDurationPoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.Sum != null) {
            this.Sum = new Float(source.Sum);
        }
        if (source.GbSeconds != null) {
            this.GbSeconds = new Float(source.GbSeconds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "Sum", this.Sum);
        this.setParamSimple(map, prefix + "GbSeconds", this.GbSeconds);

    }
}

