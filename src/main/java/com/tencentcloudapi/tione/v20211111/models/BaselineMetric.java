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

public class BaselineMetric extends AbstractModel {

    /**
    * 基线指标名，仅支持中英文、数字、下划线、短横，只能以中英文、数字开头，最大长度256
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 指标值
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
    * 上偏差
    */
    @SerializedName("UpperDeviation")
    @Expose
    private Float UpperDeviation;

    /**
    * 下偏差
    */
    @SerializedName("LowerDeviation")
    @Expose
    private Float LowerDeviation;

    /**
     * Get 基线指标名，仅支持中英文、数字、下划线、短横，只能以中英文、数字开头，最大长度256 
     * @return Name 基线指标名，仅支持中英文、数字、下划线、短横，只能以中英文、数字开头，最大长度256
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 基线指标名，仅支持中英文、数字、下划线、短横，只能以中英文、数字开头，最大长度256
     * @param Name 基线指标名，仅支持中英文、数字、下划线、短横，只能以中英文、数字开头，最大长度256
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 指标值 
     * @return Value 指标值
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set 指标值
     * @param Value 指标值
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    /**
     * Get 上偏差 
     * @return UpperDeviation 上偏差
     */
    public Float getUpperDeviation() {
        return this.UpperDeviation;
    }

    /**
     * Set 上偏差
     * @param UpperDeviation 上偏差
     */
    public void setUpperDeviation(Float UpperDeviation) {
        this.UpperDeviation = UpperDeviation;
    }

    /**
     * Get 下偏差 
     * @return LowerDeviation 下偏差
     */
    public Float getLowerDeviation() {
        return this.LowerDeviation;
    }

    /**
     * Set 下偏差
     * @param LowerDeviation 下偏差
     */
    public void setLowerDeviation(Float LowerDeviation) {
        this.LowerDeviation = LowerDeviation;
    }

    public BaselineMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BaselineMetric(BaselineMetric source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
        if (source.UpperDeviation != null) {
            this.UpperDeviation = new Float(source.UpperDeviation);
        }
        if (source.LowerDeviation != null) {
            this.LowerDeviation = new Float(source.LowerDeviation);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "UpperDeviation", this.UpperDeviation);
        this.setParamSimple(map, prefix + "LowerDeviation", this.LowerDeviation);

    }
}

