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

public class ComparisonMetricOption extends AbstractModel {

    /**
    * 指标名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 指标单位；效果指标取落库结果里的单位，性能指标按既有约定含在指标名中，此时为空
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
     * Get 指标名称 
     * @return Name 指标名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 指标名称
     * @param Name 指标名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 指标单位；效果指标取落库结果里的单位，性能指标按既有约定含在指标名中，此时为空 
     * @return Unit 指标单位；效果指标取落库结果里的单位，性能指标按既有约定含在指标名中，此时为空
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set 指标单位；效果指标取落库结果里的单位，性能指标按既有约定含在指标名中，此时为空
     * @param Unit 指标单位；效果指标取落库结果里的单位，性能指标按既有约定含在指标名中，此时为空
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    public ComparisonMetricOption() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonMetricOption(ComparisonMetricOption source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Unit", this.Unit);

    }
}

