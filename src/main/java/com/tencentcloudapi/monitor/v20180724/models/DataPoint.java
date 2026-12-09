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
package com.tencentcloudapi.monitor.v20180724.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DataPoint extends AbstractModel {

    /**
    * <p>实例对象维度组合</p>
    */
    @SerializedName("Dimensions")
    @Expose
    private Dimension [] Dimensions;

    /**
    * <p>时间戳数组，表示那些时间点有数据，缺失的时间戳，没有数据点，可以理解为掉点了</p>
    */
    @SerializedName("Timestamps")
    @Expose
    private Long [] Timestamps;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
    */
    @SerializedName("Values")
    @Expose
    private Float [] Values;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaxValues")
    @Expose
    private Float [] MaxValues;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MinValues")
    @Expose
    private Float [] MinValues;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AvgValues")
    @Expose
    private Float [] AvgValues;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("P50Values")
    @Expose
    private Float [] P50Values;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("P90Values")
    @Expose
    private Float [] P90Values;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("P95Values")
    @Expose
    private Float [] P95Values;

    /**
    * <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("P99Values")
    @Expose
    private Float [] P99Values;

    /**
     * Get <p>实例对象维度组合</p> 
     * @return Dimensions <p>实例对象维度组合</p>
     */
    public Dimension [] getDimensions() {
        return this.Dimensions;
    }

    /**
     * Set <p>实例对象维度组合</p>
     * @param Dimensions <p>实例对象维度组合</p>
     */
    public void setDimensions(Dimension [] Dimensions) {
        this.Dimensions = Dimensions;
    }

    /**
     * Get <p>时间戳数组，表示那些时间点有数据，缺失的时间戳，没有数据点，可以理解为掉点了</p> 
     * @return Timestamps <p>时间戳数组，表示那些时间点有数据，缺失的时间戳，没有数据点，可以理解为掉点了</p>
     */
    public Long [] getTimestamps() {
        return this.Timestamps;
    }

    /**
     * Set <p>时间戳数组，表示那些时间点有数据，缺失的时间戳，没有数据点，可以理解为掉点了</p>
     * @param Timestamps <p>时间戳数组，表示那些时间点有数据，缺失的时间戳，没有数据点，可以理解为掉点了</p>
     */
    public void setTimestamps(Long [] Timestamps) {
        this.Timestamps = Timestamps;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p> 
     * @return Values <p>监控值数组，该数组和Timestamps一一对应</p>
     */
    public Float [] getValues() {
        return this.Values;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
     * @param Values <p>监控值数组，该数组和Timestamps一一对应</p>
     */
    public void setValues(Float [] Values) {
        this.Values = Values;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaxValues <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getMaxValues() {
        return this.MaxValues;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaxValues <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaxValues(Float [] MaxValues) {
        this.MaxValues = MaxValues;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MinValues <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getMinValues() {
        return this.MinValues;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MinValues <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMinValues(Float [] MinValues) {
        this.MinValues = MinValues;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AvgValues <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getAvgValues() {
        return this.AvgValues;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AvgValues <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAvgValues(Float [] AvgValues) {
        this.AvgValues = AvgValues;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return P50Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getP50Values() {
        return this.P50Values;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param P50Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setP50Values(Float [] P50Values) {
        this.P50Values = P50Values;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return P90Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getP90Values() {
        return this.P90Values;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param P90Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setP90Values(Float [] P90Values) {
        this.P90Values = P90Values;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return P95Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getP95Values() {
        return this.P95Values;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param P95Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setP95Values(Float [] P95Values) {
        this.P95Values = P95Values;
    }

    /**
     * Get <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return P99Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float [] getP99Values() {
        return this.P99Values;
    }

    /**
     * Set <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param P99Values <p>监控值数组，该数组和Timestamps一一对应</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setP99Values(Float [] P99Values) {
        this.P99Values = P99Values;
    }

    public DataPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DataPoint(DataPoint source) {
        if (source.Dimensions != null) {
            this.Dimensions = new Dimension[source.Dimensions.length];
            for (int i = 0; i < source.Dimensions.length; i++) {
                this.Dimensions[i] = new Dimension(source.Dimensions[i]);
            }
        }
        if (source.Timestamps != null) {
            this.Timestamps = new Long[source.Timestamps.length];
            for (int i = 0; i < source.Timestamps.length; i++) {
                this.Timestamps[i] = new Long(source.Timestamps[i]);
            }
        }
        if (source.Values != null) {
            this.Values = new Float[source.Values.length];
            for (int i = 0; i < source.Values.length; i++) {
                this.Values[i] = new Float(source.Values[i]);
            }
        }
        if (source.MaxValues != null) {
            this.MaxValues = new Float[source.MaxValues.length];
            for (int i = 0; i < source.MaxValues.length; i++) {
                this.MaxValues[i] = new Float(source.MaxValues[i]);
            }
        }
        if (source.MinValues != null) {
            this.MinValues = new Float[source.MinValues.length];
            for (int i = 0; i < source.MinValues.length; i++) {
                this.MinValues[i] = new Float(source.MinValues[i]);
            }
        }
        if (source.AvgValues != null) {
            this.AvgValues = new Float[source.AvgValues.length];
            for (int i = 0; i < source.AvgValues.length; i++) {
                this.AvgValues[i] = new Float(source.AvgValues[i]);
            }
        }
        if (source.P50Values != null) {
            this.P50Values = new Float[source.P50Values.length];
            for (int i = 0; i < source.P50Values.length; i++) {
                this.P50Values[i] = new Float(source.P50Values[i]);
            }
        }
        if (source.P90Values != null) {
            this.P90Values = new Float[source.P90Values.length];
            for (int i = 0; i < source.P90Values.length; i++) {
                this.P90Values[i] = new Float(source.P90Values[i]);
            }
        }
        if (source.P95Values != null) {
            this.P95Values = new Float[source.P95Values.length];
            for (int i = 0; i < source.P95Values.length; i++) {
                this.P95Values[i] = new Float(source.P95Values[i]);
            }
        }
        if (source.P99Values != null) {
            this.P99Values = new Float[source.P99Values.length];
            for (int i = 0; i < source.P99Values.length; i++) {
                this.P99Values[i] = new Float(source.P99Values[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Dimensions.", this.Dimensions);
        this.setParamArraySimple(map, prefix + "Timestamps.", this.Timestamps);
        this.setParamArraySimple(map, prefix + "Values.", this.Values);
        this.setParamArraySimple(map, prefix + "MaxValues.", this.MaxValues);
        this.setParamArraySimple(map, prefix + "MinValues.", this.MinValues);
        this.setParamArraySimple(map, prefix + "AvgValues.", this.AvgValues);
        this.setParamArraySimple(map, prefix + "P50Values.", this.P50Values);
        this.setParamArraySimple(map, prefix + "P90Values.", this.P90Values);
        this.setParamArraySimple(map, prefix + "P95Values.", this.P95Values);
        this.setParamArraySimple(map, prefix + "P99Values.", this.P99Values);

    }
}

