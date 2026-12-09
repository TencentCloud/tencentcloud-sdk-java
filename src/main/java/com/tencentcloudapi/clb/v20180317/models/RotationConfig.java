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
package com.tencentcloudapi.clb.v20180317.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RotationConfig extends AbstractModel {

    /**
    * <p>是否开启轮转</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>轮转间隔单位</p><p>枚举值：</p><ul><li>Week： 周</li><li>Month： 月</li></ul>
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

    /**
    * <p>轮转间隔，Week：1、2；Month：1、2、3</p><p>取值范围：[1, 3]</p>
    */
    @SerializedName("PeriodInterval")
    @Expose
    private Long PeriodInterval;

    /**
    * <p>每周几轮转</p><p>取值范围：[1, 7]</p>
    */
    @SerializedName("DayOfWeek")
    @Expose
    private Long DayOfWeek;

    /**
    * <p>每月几号轮转</p><p>取值范围：[1, 31]</p>
    */
    @SerializedName("DayOfMonth")
    @Expose
    private Long DayOfMonth;

    /**
    * <p>轮转时间，取值：00:00～23:59</p>
    */
    @SerializedName("Time")
    @Expose
    private String Time;

    /**
    * <p>旧凭证过期时间，取值0～720，并且不超过一个周期</p><p>取值范围：[0, 720]</p>
    */
    @SerializedName("OldKeyRetentionPeriod")
    @Expose
    private Long OldKeyRetentionPeriod;

    /**
    * <p>下次轮转时间</p>
    */
    @SerializedName("NextRotationTime")
    @Expose
    private String NextRotationTime;

    /**
     * Get <p>是否开启轮转</p> 
     * @return Enabled <p>是否开启轮转</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否开启轮转</p>
     * @param Enabled <p>是否开启轮转</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>轮转间隔单位</p><p>枚举值：</p><ul><li>Week： 周</li><li>Month： 月</li></ul> 
     * @return PeriodUnit <p>轮转间隔单位</p><p>枚举值：</p><ul><li>Week： 周</li><li>Month： 月</li></ul>
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set <p>轮转间隔单位</p><p>枚举值：</p><ul><li>Week： 周</li><li>Month： 月</li></ul>
     * @param PeriodUnit <p>轮转间隔单位</p><p>枚举值：</p><ul><li>Week： 周</li><li>Month： 月</li></ul>
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    /**
     * Get <p>轮转间隔，Week：1、2；Month：1、2、3</p><p>取值范围：[1, 3]</p> 
     * @return PeriodInterval <p>轮转间隔，Week：1、2；Month：1、2、3</p><p>取值范围：[1, 3]</p>
     */
    public Long getPeriodInterval() {
        return this.PeriodInterval;
    }

    /**
     * Set <p>轮转间隔，Week：1、2；Month：1、2、3</p><p>取值范围：[1, 3]</p>
     * @param PeriodInterval <p>轮转间隔，Week：1、2；Month：1、2、3</p><p>取值范围：[1, 3]</p>
     */
    public void setPeriodInterval(Long PeriodInterval) {
        this.PeriodInterval = PeriodInterval;
    }

    /**
     * Get <p>每周几轮转</p><p>取值范围：[1, 7]</p> 
     * @return DayOfWeek <p>每周几轮转</p><p>取值范围：[1, 7]</p>
     */
    public Long getDayOfWeek() {
        return this.DayOfWeek;
    }

    /**
     * Set <p>每周几轮转</p><p>取值范围：[1, 7]</p>
     * @param DayOfWeek <p>每周几轮转</p><p>取值范围：[1, 7]</p>
     */
    public void setDayOfWeek(Long DayOfWeek) {
        this.DayOfWeek = DayOfWeek;
    }

    /**
     * Get <p>每月几号轮转</p><p>取值范围：[1, 31]</p> 
     * @return DayOfMonth <p>每月几号轮转</p><p>取值范围：[1, 31]</p>
     */
    public Long getDayOfMonth() {
        return this.DayOfMonth;
    }

    /**
     * Set <p>每月几号轮转</p><p>取值范围：[1, 31]</p>
     * @param DayOfMonth <p>每月几号轮转</p><p>取值范围：[1, 31]</p>
     */
    public void setDayOfMonth(Long DayOfMonth) {
        this.DayOfMonth = DayOfMonth;
    }

    /**
     * Get <p>轮转时间，取值：00:00～23:59</p> 
     * @return Time <p>轮转时间，取值：00:00～23:59</p>
     */
    public String getTime() {
        return this.Time;
    }

    /**
     * Set <p>轮转时间，取值：00:00～23:59</p>
     * @param Time <p>轮转时间，取值：00:00～23:59</p>
     */
    public void setTime(String Time) {
        this.Time = Time;
    }

    /**
     * Get <p>旧凭证过期时间，取值0～720，并且不超过一个周期</p><p>取值范围：[0, 720]</p> 
     * @return OldKeyRetentionPeriod <p>旧凭证过期时间，取值0～720，并且不超过一个周期</p><p>取值范围：[0, 720]</p>
     */
    public Long getOldKeyRetentionPeriod() {
        return this.OldKeyRetentionPeriod;
    }

    /**
     * Set <p>旧凭证过期时间，取值0～720，并且不超过一个周期</p><p>取值范围：[0, 720]</p>
     * @param OldKeyRetentionPeriod <p>旧凭证过期时间，取值0～720，并且不超过一个周期</p><p>取值范围：[0, 720]</p>
     */
    public void setOldKeyRetentionPeriod(Long OldKeyRetentionPeriod) {
        this.OldKeyRetentionPeriod = OldKeyRetentionPeriod;
    }

    /**
     * Get <p>下次轮转时间</p> 
     * @return NextRotationTime <p>下次轮转时间</p>
     */
    public String getNextRotationTime() {
        return this.NextRotationTime;
    }

    /**
     * Set <p>下次轮转时间</p>
     * @param NextRotationTime <p>下次轮转时间</p>
     */
    public void setNextRotationTime(String NextRotationTime) {
        this.NextRotationTime = NextRotationTime;
    }

    public RotationConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RotationConfig(RotationConfig source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
        if (source.PeriodInterval != null) {
            this.PeriodInterval = new Long(source.PeriodInterval);
        }
        if (source.DayOfWeek != null) {
            this.DayOfWeek = new Long(source.DayOfWeek);
        }
        if (source.DayOfMonth != null) {
            this.DayOfMonth = new Long(source.DayOfMonth);
        }
        if (source.Time != null) {
            this.Time = new String(source.Time);
        }
        if (source.OldKeyRetentionPeriod != null) {
            this.OldKeyRetentionPeriod = new Long(source.OldKeyRetentionPeriod);
        }
        if (source.NextRotationTime != null) {
            this.NextRotationTime = new String(source.NextRotationTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamSimple(map, prefix + "PeriodInterval", this.PeriodInterval);
        this.setParamSimple(map, prefix + "DayOfWeek", this.DayOfWeek);
        this.setParamSimple(map, prefix + "DayOfMonth", this.DayOfMonth);
        this.setParamSimple(map, prefix + "Time", this.Time);
        this.setParamSimple(map, prefix + "OldKeyRetentionPeriod", this.OldKeyRetentionPeriod);
        this.setParamSimple(map, prefix + "NextRotationTime", this.NextRotationTime);

    }
}

