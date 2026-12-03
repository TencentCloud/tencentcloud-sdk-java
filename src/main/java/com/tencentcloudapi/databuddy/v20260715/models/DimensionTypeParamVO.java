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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DimensionTypeParamVO extends AbstractModel {

    /**
    * 时间单位: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WindowUnit")
    @Expose
    private Long WindowUnit;

    /**
    * 时间格式
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeFormat")
    @Expose
    private String TimeFormat;

    /**
    * 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimePrecision")
    @Expose
    private Long TimePrecision;

    /**
    * 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * 是否开始时间
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsStart")
    @Expose
    private Boolean IsStart;

    /**
    * 是否结束时间
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsEnd")
    @Expose
    private Boolean IsEnd;

    /**
    * 字典项列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DictItems")
    @Expose
    private DictItemVO [] DictItems;

    /**
     * Get 时间单位: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WindowUnit 时间单位: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getWindowUnit() {
        return this.WindowUnit;
    }

    /**
     * Set 时间单位: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     * @param WindowUnit 时间单位: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWindowUnit(Long WindowUnit) {
        this.WindowUnit = WindowUnit;
    }

    /**
     * Get 时间格式
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeFormat 时间格式
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTimeFormat() {
        return this.TimeFormat;
    }

    /**
     * Set 时间格式
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeFormat 时间格式
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeFormat(String TimeFormat) {
        this.TimeFormat = TimeFormat;
    }

    /**
     * Get 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimePrecision 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimePrecision() {
        return this.TimePrecision;
    }

    /**
     * Set 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimePrecision 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimePrecision(Long TimePrecision) {
        this.TimePrecision = TimePrecision;
    }

    /**
     * Get 字典表ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DictCodeId 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param DictCodeId 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get 是否开始时间
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsStart 是否开始时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsStart() {
        return this.IsStart;
    }

    /**
     * Set 是否开始时间
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsStart 是否开始时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsStart(Boolean IsStart) {
        this.IsStart = IsStart;
    }

    /**
     * Get 是否结束时间
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsEnd 是否结束时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsEnd() {
        return this.IsEnd;
    }

    /**
     * Set 是否结束时间
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsEnd 是否结束时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsEnd(Boolean IsEnd) {
        this.IsEnd = IsEnd;
    }

    /**
     * Get 字典项列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DictItems 字典项列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DictItemVO [] getDictItems() {
        return this.DictItems;
    }

    /**
     * Set 字典项列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param DictItems 字典项列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDictItems(DictItemVO [] DictItems) {
        this.DictItems = DictItems;
    }

    public DimensionTypeParamVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DimensionTypeParamVO(DimensionTypeParamVO source) {
        if (source.WindowUnit != null) {
            this.WindowUnit = new Long(source.WindowUnit);
        }
        if (source.TimeFormat != null) {
            this.TimeFormat = new String(source.TimeFormat);
        }
        if (source.TimePrecision != null) {
            this.TimePrecision = new Long(source.TimePrecision);
        }
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.IsStart != null) {
            this.IsStart = new Boolean(source.IsStart);
        }
        if (source.IsEnd != null) {
            this.IsEnd = new Boolean(source.IsEnd);
        }
        if (source.DictItems != null) {
            this.DictItems = new DictItemVO[source.DictItems.length];
            for (int i = 0; i < source.DictItems.length; i++) {
                this.DictItems[i] = new DictItemVO(source.DictItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WindowUnit", this.WindowUnit);
        this.setParamSimple(map, prefix + "TimeFormat", this.TimeFormat);
        this.setParamSimple(map, prefix + "TimePrecision", this.TimePrecision);
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamSimple(map, prefix + "IsStart", this.IsStart);
        this.setParamSimple(map, prefix + "IsEnd", this.IsEnd);
        this.setParamArrayObj(map, prefix + "DictItems.", this.DictItems);

    }
}

