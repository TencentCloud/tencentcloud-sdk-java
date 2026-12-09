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

public class MetricTypeValue extends AbstractModel {

    /**
    * <p>指标名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

    /**
    * <p>区间累计值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Sum")
    @Expose
    private Float Sum;

    /**
    * <p>区间最大值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Max")
    @Expose
    private Float Max;

    /**
    * <p>区间均值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Avg")
    @Expose
    private Float Avg;

    /**
    * <p>时序明细点</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Detail")
    @Expose
    private TimingDetail [] Detail;

    /**
     * Get <p>指标名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetricName <p>指标名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set <p>指标名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetricName <p>指标名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    /**
     * Get <p>区间累计值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Sum <p>区间累计值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getSum() {
        return this.Sum;
    }

    /**
     * Set <p>区间累计值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Sum <p>区间累计值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSum(Float Sum) {
        this.Sum = Sum;
    }

    /**
     * Get <p>区间最大值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Max <p>区间最大值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getMax() {
        return this.Max;
    }

    /**
     * Set <p>区间最大值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Max <p>区间最大值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMax(Float Max) {
        this.Max = Max;
    }

    /**
     * Get <p>区间均值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Avg <p>区间均值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getAvg() {
        return this.Avg;
    }

    /**
     * Set <p>区间均值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Avg <p>区间均值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAvg(Float Avg) {
        this.Avg = Avg;
    }

    /**
     * Get <p>时序明细点</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Detail <p>时序明细点</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TimingDetail [] getDetail() {
        return this.Detail;
    }

    /**
     * Set <p>时序明细点</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Detail <p>时序明细点</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDetail(TimingDetail [] Detail) {
        this.Detail = Detail;
    }

    public MetricTypeValue() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MetricTypeValue(MetricTypeValue source) {
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
        if (source.Sum != null) {
            this.Sum = new Float(source.Sum);
        }
        if (source.Max != null) {
            this.Max = new Float(source.Max);
        }
        if (source.Avg != null) {
            this.Avg = new Float(source.Avg);
        }
        if (source.Detail != null) {
            this.Detail = new TimingDetail[source.Detail.length];
            for (int i = 0; i < source.Detail.length; i++) {
                this.Detail[i] = new TimingDetail(source.Detail[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamSimple(map, prefix + "Sum", this.Sum);
        this.setParamSimple(map, prefix + "Max", this.Max);
        this.setParamSimple(map, prefix + "Avg", this.Avg);
        this.setParamArrayObj(map, prefix + "Detail.", this.Detail);

    }
}

