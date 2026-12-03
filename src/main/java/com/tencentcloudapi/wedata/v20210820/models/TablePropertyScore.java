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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TablePropertyScore extends AbstractModel {

    /**
    * <p>表ID</p>
    */
    @SerializedName("TableId")
    @Expose
    private String TableId;

    /**
    * <p>统计日期</p>
    */
    @SerializedName("DayTime")
    @Expose
    private String DayTime;

    /**
    * <p>表完整性评分</p>
    */
    @SerializedName("Integrity")
    @Expose
    private Float Integrity;

    /**
    * <p>表保障性评分</p>
    */
    @SerializedName("Safety")
    @Expose
    private Float Safety;

    /**
    * <p>表及时性评分</p>
    */
    @SerializedName("Timeliness")
    @Expose
    private Float Timeliness;

    /**
    * <p>表稳定性评分</p>
    */
    @SerializedName("Stability")
    @Expose
    private Float Stability;

    /**
    * <p>表规范性评分</p>
    */
    @SerializedName("Normative")
    @Expose
    private Float Normative;

    /**
    * <p>资产评分平均分</p>
    */
    @SerializedName("Average")
    @Expose
    private Float Average;

    /**
     * Get <p>表ID</p> 
     * @return TableId <p>表ID</p>
     */
    public String getTableId() {
        return this.TableId;
    }

    /**
     * Set <p>表ID</p>
     * @param TableId <p>表ID</p>
     */
    public void setTableId(String TableId) {
        this.TableId = TableId;
    }

    /**
     * Get <p>统计日期</p> 
     * @return DayTime <p>统计日期</p>
     */
    public String getDayTime() {
        return this.DayTime;
    }

    /**
     * Set <p>统计日期</p>
     * @param DayTime <p>统计日期</p>
     */
    public void setDayTime(String DayTime) {
        this.DayTime = DayTime;
    }

    /**
     * Get <p>表完整性评分</p> 
     * @return Integrity <p>表完整性评分</p>
     */
    public Float getIntegrity() {
        return this.Integrity;
    }

    /**
     * Set <p>表完整性评分</p>
     * @param Integrity <p>表完整性评分</p>
     */
    public void setIntegrity(Float Integrity) {
        this.Integrity = Integrity;
    }

    /**
     * Get <p>表保障性评分</p> 
     * @return Safety <p>表保障性评分</p>
     */
    public Float getSafety() {
        return this.Safety;
    }

    /**
     * Set <p>表保障性评分</p>
     * @param Safety <p>表保障性评分</p>
     */
    public void setSafety(Float Safety) {
        this.Safety = Safety;
    }

    /**
     * Get <p>表及时性评分</p> 
     * @return Timeliness <p>表及时性评分</p>
     */
    public Float getTimeliness() {
        return this.Timeliness;
    }

    /**
     * Set <p>表及时性评分</p>
     * @param Timeliness <p>表及时性评分</p>
     */
    public void setTimeliness(Float Timeliness) {
        this.Timeliness = Timeliness;
    }

    /**
     * Get <p>表稳定性评分</p> 
     * @return Stability <p>表稳定性评分</p>
     */
    public Float getStability() {
        return this.Stability;
    }

    /**
     * Set <p>表稳定性评分</p>
     * @param Stability <p>表稳定性评分</p>
     */
    public void setStability(Float Stability) {
        this.Stability = Stability;
    }

    /**
     * Get <p>表规范性评分</p> 
     * @return Normative <p>表规范性评分</p>
     */
    public Float getNormative() {
        return this.Normative;
    }

    /**
     * Set <p>表规范性评分</p>
     * @param Normative <p>表规范性评分</p>
     */
    public void setNormative(Float Normative) {
        this.Normative = Normative;
    }

    /**
     * Get <p>资产评分平均分</p> 
     * @return Average <p>资产评分平均分</p>
     */
    public Float getAverage() {
        return this.Average;
    }

    /**
     * Set <p>资产评分平均分</p>
     * @param Average <p>资产评分平均分</p>
     */
    public void setAverage(Float Average) {
        this.Average = Average;
    }

    public TablePropertyScore() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TablePropertyScore(TablePropertyScore source) {
        if (source.TableId != null) {
            this.TableId = new String(source.TableId);
        }
        if (source.DayTime != null) {
            this.DayTime = new String(source.DayTime);
        }
        if (source.Integrity != null) {
            this.Integrity = new Float(source.Integrity);
        }
        if (source.Safety != null) {
            this.Safety = new Float(source.Safety);
        }
        if (source.Timeliness != null) {
            this.Timeliness = new Float(source.Timeliness);
        }
        if (source.Stability != null) {
            this.Stability = new Float(source.Stability);
        }
        if (source.Normative != null) {
            this.Normative = new Float(source.Normative);
        }
        if (source.Average != null) {
            this.Average = new Float(source.Average);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TableId", this.TableId);
        this.setParamSimple(map, prefix + "DayTime", this.DayTime);
        this.setParamSimple(map, prefix + "Integrity", this.Integrity);
        this.setParamSimple(map, prefix + "Safety", this.Safety);
        this.setParamSimple(map, prefix + "Timeliness", this.Timeliness);
        this.setParamSimple(map, prefix + "Stability", this.Stability);
        this.setParamSimple(map, prefix + "Normative", this.Normative);
        this.setParamSimple(map, prefix + "Average", this.Average);

    }
}

