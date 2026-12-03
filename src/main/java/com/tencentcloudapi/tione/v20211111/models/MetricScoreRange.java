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

public class MetricScoreRange extends AbstractModel {

    /**
    * <p>评测指标名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>该评测指标下最小评分值</p>
    */
    @SerializedName("Min")
    @Expose
    private Float Min;

    /**
    * <p>该评测指标下最大评分值</p>
    */
    @SerializedName("Max")
    @Expose
    private Float Max;

    /**
     * Get <p>评测指标名称</p> 
     * @return Name <p>评测指标名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>评测指标名称</p>
     * @param Name <p>评测指标名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>该评测指标下最小评分值</p> 
     * @return Min <p>该评测指标下最小评分值</p>
     */
    public Float getMin() {
        return this.Min;
    }

    /**
     * Set <p>该评测指标下最小评分值</p>
     * @param Min <p>该评测指标下最小评分值</p>
     */
    public void setMin(Float Min) {
        this.Min = Min;
    }

    /**
     * Get <p>该评测指标下最大评分值</p> 
     * @return Max <p>该评测指标下最大评分值</p>
     */
    public Float getMax() {
        return this.Max;
    }

    /**
     * Set <p>该评测指标下最大评分值</p>
     * @param Max <p>该评测指标下最大评分值</p>
     */
    public void setMax(Float Max) {
        this.Max = Max;
    }

    public MetricScoreRange() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MetricScoreRange(MetricScoreRange source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Min != null) {
            this.Min = new Float(source.Min);
        }
        if (source.Max != null) {
            this.Max = new Float(source.Max);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Min", this.Min);
        this.setParamSimple(map, prefix + "Max", this.Max);

    }
}

