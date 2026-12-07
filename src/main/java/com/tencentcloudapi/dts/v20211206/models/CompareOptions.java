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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CompareOptions extends AbstractModel {

    /**
    * <p>对比方式：dataCheck(完整数据对比)、sampleDataCheck(抽样数据对比)、rowsCount(行数对比), 默认为dataCheck</p>
    */
    @SerializedName("Method")
    @Expose
    private String Method;

    /**
    * <p>抽样比例;范围0,100。默认为100</p>
    */
    @SerializedName("SampleRate")
    @Expose
    private Long SampleRate;

    /**
    * <p>线程数，取值1-8，默认为1</p>
    */
    @SerializedName("ThreadCount")
    @Expose
    private Long ThreadCount;

    /**
    * <p>对比类型：builtin（内置校验）、independent（独立校验）。默认为builtin，mongodb及redis链路不支持独立校验。</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>校验类型，枚举值：structureCheck-结构校验(目前仅postgresql支持)、full-全量校验、increment-增量校验(如果勾选了增量校验，Method只能选dataCheck)、advanceObject-数据库信息校验(目前仅mongodb支持)</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CompareMode")
    @Expose
    private String [] CompareMode;

    /**
    * <p>复检次数</p>
    */
    @SerializedName("ReCheckTime")
    @Expose
    private Long ReCheckTime;

    /**
    * <p>复检时间间隔，单位为分钟，取值 1-60</p>
    */
    @SerializedName("ReCheckInterval")
    @Expose
    private Long ReCheckInterval;

    /**
     * Get <p>对比方式：dataCheck(完整数据对比)、sampleDataCheck(抽样数据对比)、rowsCount(行数对比), 默认为dataCheck</p> 
     * @return Method <p>对比方式：dataCheck(完整数据对比)、sampleDataCheck(抽样数据对比)、rowsCount(行数对比), 默认为dataCheck</p>
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set <p>对比方式：dataCheck(完整数据对比)、sampleDataCheck(抽样数据对比)、rowsCount(行数对比), 默认为dataCheck</p>
     * @param Method <p>对比方式：dataCheck(完整数据对比)、sampleDataCheck(抽样数据对比)、rowsCount(行数对比), 默认为dataCheck</p>
     */
    public void setMethod(String Method) {
        this.Method = Method;
    }

    /**
     * Get <p>抽样比例;范围0,100。默认为100</p> 
     * @return SampleRate <p>抽样比例;范围0,100。默认为100</p>
     */
    public Long getSampleRate() {
        return this.SampleRate;
    }

    /**
     * Set <p>抽样比例;范围0,100。默认为100</p>
     * @param SampleRate <p>抽样比例;范围0,100。默认为100</p>
     */
    public void setSampleRate(Long SampleRate) {
        this.SampleRate = SampleRate;
    }

    /**
     * Get <p>线程数，取值1-8，默认为1</p> 
     * @return ThreadCount <p>线程数，取值1-8，默认为1</p>
     */
    public Long getThreadCount() {
        return this.ThreadCount;
    }

    /**
     * Set <p>线程数，取值1-8，默认为1</p>
     * @param ThreadCount <p>线程数，取值1-8，默认为1</p>
     */
    public void setThreadCount(Long ThreadCount) {
        this.ThreadCount = ThreadCount;
    }

    /**
     * Get <p>对比类型：builtin（内置校验）、independent（独立校验）。默认为builtin，mongodb及redis链路不支持独立校验。</p> 
     * @return Type <p>对比类型：builtin（内置校验）、independent（独立校验）。默认为builtin，mongodb及redis链路不支持独立校验。</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>对比类型：builtin（内置校验）、independent（独立校验）。默认为builtin，mongodb及redis链路不支持独立校验。</p>
     * @param Type <p>对比类型：builtin（内置校验）、independent（独立校验）。默认为builtin，mongodb及redis链路不支持独立校验。</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>校验类型，枚举值：structureCheck-结构校验(目前仅postgresql支持)、full-全量校验、increment-增量校验(如果勾选了增量校验，Method只能选dataCheck)、advanceObject-数据库信息校验(目前仅mongodb支持)</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CompareMode <p>校验类型，枚举值：structureCheck-结构校验(目前仅postgresql支持)、full-全量校验、increment-增量校验(如果勾选了增量校验，Method只能选dataCheck)、advanceObject-数据库信息校验(目前仅mongodb支持)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getCompareMode() {
        return this.CompareMode;
    }

    /**
     * Set <p>校验类型，枚举值：structureCheck-结构校验(目前仅postgresql支持)、full-全量校验、increment-增量校验(如果勾选了增量校验，Method只能选dataCheck)、advanceObject-数据库信息校验(目前仅mongodb支持)</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CompareMode <p>校验类型，枚举值：structureCheck-结构校验(目前仅postgresql支持)、full-全量校验、increment-增量校验(如果勾选了增量校验，Method只能选dataCheck)、advanceObject-数据库信息校验(目前仅mongodb支持)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCompareMode(String [] CompareMode) {
        this.CompareMode = CompareMode;
    }

    /**
     * Get <p>复检次数</p> 
     * @return ReCheckTime <p>复检次数</p>
     */
    public Long getReCheckTime() {
        return this.ReCheckTime;
    }

    /**
     * Set <p>复检次数</p>
     * @param ReCheckTime <p>复检次数</p>
     */
    public void setReCheckTime(Long ReCheckTime) {
        this.ReCheckTime = ReCheckTime;
    }

    /**
     * Get <p>复检时间间隔，单位为分钟，取值 1-60</p> 
     * @return ReCheckInterval <p>复检时间间隔，单位为分钟，取值 1-60</p>
     */
    public Long getReCheckInterval() {
        return this.ReCheckInterval;
    }

    /**
     * Set <p>复检时间间隔，单位为分钟，取值 1-60</p>
     * @param ReCheckInterval <p>复检时间间隔，单位为分钟，取值 1-60</p>
     */
    public void setReCheckInterval(Long ReCheckInterval) {
        this.ReCheckInterval = ReCheckInterval;
    }

    public CompareOptions() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CompareOptions(CompareOptions source) {
        if (source.Method != null) {
            this.Method = new String(source.Method);
        }
        if (source.SampleRate != null) {
            this.SampleRate = new Long(source.SampleRate);
        }
        if (source.ThreadCount != null) {
            this.ThreadCount = new Long(source.ThreadCount);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.CompareMode != null) {
            this.CompareMode = new String[source.CompareMode.length];
            for (int i = 0; i < source.CompareMode.length; i++) {
                this.CompareMode[i] = new String(source.CompareMode[i]);
            }
        }
        if (source.ReCheckTime != null) {
            this.ReCheckTime = new Long(source.ReCheckTime);
        }
        if (source.ReCheckInterval != null) {
            this.ReCheckInterval = new Long(source.ReCheckInterval);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamSimple(map, prefix + "SampleRate", this.SampleRate);
        this.setParamSimple(map, prefix + "ThreadCount", this.ThreadCount);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArraySimple(map, prefix + "CompareMode.", this.CompareMode);
        this.setParamSimple(map, prefix + "ReCheckTime", this.ReCheckTime);
        this.setParamSimple(map, prefix + "ReCheckInterval", this.ReCheckInterval);

    }
}

