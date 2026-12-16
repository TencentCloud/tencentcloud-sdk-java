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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Cycle extends AbstractModel {

    /**
    * <p>周期类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Unit")
    @Expose
    private Long Unit;

    /**
    * <p>执行天数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Days")
    @Expose
    private Long [] Days;

    /**
    * <p>执行时间</p><p>参数格式：hh-mm-ss</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Time")
    @Expose
    private String Time;

    /**
     * Get <p>周期类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Unit <p>周期类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>周期类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Unit <p>周期类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUnit(Long Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>执行天数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Days <p>执行天数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long [] getDays() {
        return this.Days;
    }

    /**
     * Set <p>执行天数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Days <p>执行天数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDays(Long [] Days) {
        this.Days = Days;
    }

    /**
     * Get <p>执行时间</p><p>参数格式：hh-mm-ss</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Time <p>执行时间</p><p>参数格式：hh-mm-ss</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTime() {
        return this.Time;
    }

    /**
     * Set <p>执行时间</p><p>参数格式：hh-mm-ss</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Time <p>执行时间</p><p>参数格式：hh-mm-ss</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTime(String Time) {
        this.Time = Time;
    }

    public Cycle() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Cycle(Cycle source) {
        if (source.Unit != null) {
            this.Unit = new Long(source.Unit);
        }
        if (source.Days != null) {
            this.Days = new Long[source.Days.length];
            for (int i = 0; i < source.Days.length; i++) {
                this.Days[i] = new Long(source.Days[i]);
            }
        }
        if (source.Time != null) {
            this.Time = new String(source.Time);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamArraySimple(map, prefix + "Days.", this.Days);
        this.setParamSimple(map, prefix + "Time", this.Time);

    }
}

