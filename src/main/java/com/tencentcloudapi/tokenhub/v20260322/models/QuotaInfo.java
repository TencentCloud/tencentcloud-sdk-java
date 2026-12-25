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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QuotaInfo extends AbstractModel {

    /**
    * <p>限额包 ID。</p>
    */
    @SerializedName("PkgId")
    @Expose
    private String PkgId;

    /**
    * <p>限额包状态。取值：1（正常）、3（已耗尽）、4（已销毁）。</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>限额周期。取值：d（按日）、m（按月）、lifetime（总额度，不重置）。</p>
    */
    @SerializedName("CycleUnit")
    @Expose
    private String CycleUnit;

    /**
    * <p>维度当期限额总量（Token 数）。使用字符串避免大数精度丢失。</p>
    */
    @SerializedName("CycleCredits")
    @Expose
    private String CycleCredits;

    /**
    * <p>维度当期已使用量（Token 数）。使用字符串避免大数精度丢失。</p>
    */
    @SerializedName("CycleUsed")
    @Expose
    private String CycleUsed;

    /**
    * <p>限额生效起始时间。</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>限额过期时间。</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * <p>月度重置日，1–31；仅月度周期返回。</p>
    */
    @SerializedName("MonthStartDay")
    @Expose
    private Long MonthStartDay;

    /**
     * Get <p>限额包 ID。</p> 
     * @return PkgId <p>限额包 ID。</p>
     */
    public String getPkgId() {
        return this.PkgId;
    }

    /**
     * Set <p>限额包 ID。</p>
     * @param PkgId <p>限额包 ID。</p>
     */
    public void setPkgId(String PkgId) {
        this.PkgId = PkgId;
    }

    /**
     * Get <p>限额包状态。取值：1（正常）、3（已耗尽）、4（已销毁）。</p> 
     * @return Status <p>限额包状态。取值：1（正常）、3（已耗尽）、4（已销毁）。</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>限额包状态。取值：1（正常）、3（已耗尽）、4（已销毁）。</p>
     * @param Status <p>限额包状态。取值：1（正常）、3（已耗尽）、4（已销毁）。</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>限额周期。取值：d（按日）、m（按月）、lifetime（总额度，不重置）。</p> 
     * @return CycleUnit <p>限额周期。取值：d（按日）、m（按月）、lifetime（总额度，不重置）。</p>
     */
    public String getCycleUnit() {
        return this.CycleUnit;
    }

    /**
     * Set <p>限额周期。取值：d（按日）、m（按月）、lifetime（总额度，不重置）。</p>
     * @param CycleUnit <p>限额周期。取值：d（按日）、m（按月）、lifetime（总额度，不重置）。</p>
     */
    public void setCycleUnit(String CycleUnit) {
        this.CycleUnit = CycleUnit;
    }

    /**
     * Get <p>维度当期限额总量（Token 数）。使用字符串避免大数精度丢失。</p> 
     * @return CycleCredits <p>维度当期限额总量（Token 数）。使用字符串避免大数精度丢失。</p>
     */
    public String getCycleCredits() {
        return this.CycleCredits;
    }

    /**
     * Set <p>维度当期限额总量（Token 数）。使用字符串避免大数精度丢失。</p>
     * @param CycleCredits <p>维度当期限额总量（Token 数）。使用字符串避免大数精度丢失。</p>
     */
    public void setCycleCredits(String CycleCredits) {
        this.CycleCredits = CycleCredits;
    }

    /**
     * Get <p>维度当期已使用量（Token 数）。使用字符串避免大数精度丢失。</p> 
     * @return CycleUsed <p>维度当期已使用量（Token 数）。使用字符串避免大数精度丢失。</p>
     */
    public String getCycleUsed() {
        return this.CycleUsed;
    }

    /**
     * Set <p>维度当期已使用量（Token 数）。使用字符串避免大数精度丢失。</p>
     * @param CycleUsed <p>维度当期已使用量（Token 数）。使用字符串避免大数精度丢失。</p>
     */
    public void setCycleUsed(String CycleUsed) {
        this.CycleUsed = CycleUsed;
    }

    /**
     * Get <p>限额生效起始时间。</p> 
     * @return StartTime <p>限额生效起始时间。</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>限额生效起始时间。</p>
     * @param StartTime <p>限额生效起始时间。</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>限额过期时间。</p> 
     * @return ExpireTime <p>限额过期时间。</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>限额过期时间。</p>
     * @param ExpireTime <p>限额过期时间。</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get <p>月度重置日，1–31；仅月度周期返回。</p> 
     * @return MonthStartDay <p>月度重置日，1–31；仅月度周期返回。</p>
     */
    public Long getMonthStartDay() {
        return this.MonthStartDay;
    }

    /**
     * Set <p>月度重置日，1–31；仅月度周期返回。</p>
     * @param MonthStartDay <p>月度重置日，1–31；仅月度周期返回。</p>
     */
    public void setMonthStartDay(Long MonthStartDay) {
        this.MonthStartDay = MonthStartDay;
    }

    public QuotaInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QuotaInfo(QuotaInfo source) {
        if (source.PkgId != null) {
            this.PkgId = new String(source.PkgId);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.CycleUnit != null) {
            this.CycleUnit = new String(source.CycleUnit);
        }
        if (source.CycleCredits != null) {
            this.CycleCredits = new String(source.CycleCredits);
        }
        if (source.CycleUsed != null) {
            this.CycleUsed = new String(source.CycleUsed);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.MonthStartDay != null) {
            this.MonthStartDay = new Long(source.MonthStartDay);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PkgId", this.PkgId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "CycleUnit", this.CycleUnit);
        this.setParamSimple(map, prefix + "CycleCredits", this.CycleCredits);
        this.setParamSimple(map, prefix + "CycleUsed", this.CycleUsed);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "MonthStartDay", this.MonthStartDay);

    }
}

