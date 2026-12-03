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

public class MetaCollectTriggerConfig extends AbstractModel {

    /**
    * <p>周期类型，必填。取值：</p><ul><li>ONE_TIME_CYCLE：一次性（不周期触发，创建时立即运行一次，CrontabExpression 不填）</li><li>HOUR_CYCLE：每小时，CrontabExpression 形如 0 30 * * * ?</li><li>DAY_CYCLE：每天，CrontabExpression 形如 0 0 2 * * ?</li><li>WEEK_CYCLE：每周，CrontabExpression 形如 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE：每月，CrontabExpression 形如 0 0 2 1,15,L * ?</li></ul><p>不支持分钟级、年级周期；最小触发间隔 1 小时</p>
    */
    @SerializedName("CycleType")
    @Expose
    private String CycleType;

    /**
    * <p>配置方式，选填。仅支持 COMMON（常规，按 CycleType 配置周期），不填默认 COMMON</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConfigMode")
    @Expose
    private String ConfigMode;

    /**
    * <p>Cron 表达式（Quartz 6 段：秒 分 时 日 月 周），CycleType 非 ONE_TIME_CYCLE 时必填；须与 CycleType 及 Minute / Hour / WeekDays / MonthDays 明细一致</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CrontabExpression")
    @Expose
    private String CrontabExpression;

    /**
    * <p>调度时区（IANA 时区名），选填，如 Asia/Shanghai、UTC；不填默认 Asia/Shanghai</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SchedulerTimeZone")
    @Expose
    private String SchedulerTimeZone;

    /**
    * <p>调度生效起始时间（毫秒时间戳），选填，0 表示不限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>调度生效截止时间（毫秒时间戳），选填，0 表示不限；非 0 时必须大于 StartTime</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>周期明细-分钟（0~59），选填；HOUR_CYCLE 时用于前端回显，须与 CrontabExpression 分钟位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Minute")
    @Expose
    private Long Minute;

    /**
    * <p>周期明细-小时（0~23），选填；DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE 时用于前端回显，须与 CrontabExpression 小时位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Hour")
    @Expose
    private Long Hour;

    /**
    * <p>周期明细-星期，选填；WEEK_CYCLE 时用于前端回显。取值 1~7（1=周一 … 7=周日），须与 CrontabExpression 星期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WeekDays")
    @Expose
    private Long [] WeekDays;

    /**
    * <p>周期明细-日期，选填；MONTH_CYCLE 时用于前端回显。取值 1~31，-1 表示月末（Cron 中的 L），须与 CrontabExpression 日期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MonthDays")
    @Expose
    private Long [] MonthDays;

    /**
     * Get <p>周期类型，必填。取值：</p><ul><li>ONE_TIME_CYCLE：一次性（不周期触发，创建时立即运行一次，CrontabExpression 不填）</li><li>HOUR_CYCLE：每小时，CrontabExpression 形如 0 30 * * * ?</li><li>DAY_CYCLE：每天，CrontabExpression 形如 0 0 2 * * ?</li><li>WEEK_CYCLE：每周，CrontabExpression 形如 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE：每月，CrontabExpression 形如 0 0 2 1,15,L * ?</li></ul><p>不支持分钟级、年级周期；最小触发间隔 1 小时</p> 
     * @return CycleType <p>周期类型，必填。取值：</p><ul><li>ONE_TIME_CYCLE：一次性（不周期触发，创建时立即运行一次，CrontabExpression 不填）</li><li>HOUR_CYCLE：每小时，CrontabExpression 形如 0 30 * * * ?</li><li>DAY_CYCLE：每天，CrontabExpression 形如 0 0 2 * * ?</li><li>WEEK_CYCLE：每周，CrontabExpression 形如 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE：每月，CrontabExpression 形如 0 0 2 1,15,L * ?</li></ul><p>不支持分钟级、年级周期；最小触发间隔 1 小时</p>
     */
    public String getCycleType() {
        return this.CycleType;
    }

    /**
     * Set <p>周期类型，必填。取值：</p><ul><li>ONE_TIME_CYCLE：一次性（不周期触发，创建时立即运行一次，CrontabExpression 不填）</li><li>HOUR_CYCLE：每小时，CrontabExpression 形如 0 30 * * * ?</li><li>DAY_CYCLE：每天，CrontabExpression 形如 0 0 2 * * ?</li><li>WEEK_CYCLE：每周，CrontabExpression 形如 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE：每月，CrontabExpression 形如 0 0 2 1,15,L * ?</li></ul><p>不支持分钟级、年级周期；最小触发间隔 1 小时</p>
     * @param CycleType <p>周期类型，必填。取值：</p><ul><li>ONE_TIME_CYCLE：一次性（不周期触发，创建时立即运行一次，CrontabExpression 不填）</li><li>HOUR_CYCLE：每小时，CrontabExpression 形如 0 30 * * * ?</li><li>DAY_CYCLE：每天，CrontabExpression 形如 0 0 2 * * ?</li><li>WEEK_CYCLE：每周，CrontabExpression 形如 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE：每月，CrontabExpression 形如 0 0 2 1,15,L * ?</li></ul><p>不支持分钟级、年级周期；最小触发间隔 1 小时</p>
     */
    public void setCycleType(String CycleType) {
        this.CycleType = CycleType;
    }

    /**
     * Get <p>配置方式，选填。仅支持 COMMON（常规，按 CycleType 配置周期），不填默认 COMMON</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConfigMode <p>配置方式，选填。仅支持 COMMON（常规，按 CycleType 配置周期），不填默认 COMMON</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConfigMode() {
        return this.ConfigMode;
    }

    /**
     * Set <p>配置方式，选填。仅支持 COMMON（常规，按 CycleType 配置周期），不填默认 COMMON</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConfigMode <p>配置方式，选填。仅支持 COMMON（常规，按 CycleType 配置周期），不填默认 COMMON</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfigMode(String ConfigMode) {
        this.ConfigMode = ConfigMode;
    }

    /**
     * Get <p>Cron 表达式（Quartz 6 段：秒 分 时 日 月 周），CycleType 非 ONE_TIME_CYCLE 时必填；须与 CycleType 及 Minute / Hour / WeekDays / MonthDays 明细一致</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CrontabExpression <p>Cron 表达式（Quartz 6 段：秒 分 时 日 月 周），CycleType 非 ONE_TIME_CYCLE 时必填；须与 CycleType 及 Minute / Hour / WeekDays / MonthDays 明细一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCrontabExpression() {
        return this.CrontabExpression;
    }

    /**
     * Set <p>Cron 表达式（Quartz 6 段：秒 分 时 日 月 周），CycleType 非 ONE_TIME_CYCLE 时必填；须与 CycleType 及 Minute / Hour / WeekDays / MonthDays 明细一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CrontabExpression <p>Cron 表达式（Quartz 6 段：秒 分 时 日 月 周），CycleType 非 ONE_TIME_CYCLE 时必填；须与 CycleType 及 Minute / Hour / WeekDays / MonthDays 明细一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCrontabExpression(String CrontabExpression) {
        this.CrontabExpression = CrontabExpression;
    }

    /**
     * Get <p>调度时区（IANA 时区名），选填，如 Asia/Shanghai、UTC；不填默认 Asia/Shanghai</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SchedulerTimeZone <p>调度时区（IANA 时区名），选填，如 Asia/Shanghai、UTC；不填默认 Asia/Shanghai</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSchedulerTimeZone() {
        return this.SchedulerTimeZone;
    }

    /**
     * Set <p>调度时区（IANA 时区名），选填，如 Asia/Shanghai、UTC；不填默认 Asia/Shanghai</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SchedulerTimeZone <p>调度时区（IANA 时区名），选填，如 Asia/Shanghai、UTC；不填默认 Asia/Shanghai</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSchedulerTimeZone(String SchedulerTimeZone) {
        this.SchedulerTimeZone = SchedulerTimeZone;
    }

    /**
     * Get <p>调度生效起始时间（毫秒时间戳），选填，0 表示不限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StartTime <p>调度生效起始时间（毫秒时间戳），选填，0 表示不限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>调度生效起始时间（毫秒时间戳），选填，0 表示不限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StartTime <p>调度生效起始时间（毫秒时间戳），选填，0 表示不限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>调度生效截止时间（毫秒时间戳），选填，0 表示不限；非 0 时必须大于 StartTime</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EndTime <p>调度生效截止时间（毫秒时间戳），选填，0 表示不限；非 0 时必须大于 StartTime</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>调度生效截止时间（毫秒时间戳），选填，0 表示不限；非 0 时必须大于 StartTime</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EndTime <p>调度生效截止时间（毫秒时间戳），选填，0 表示不限；非 0 时必须大于 StartTime</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>周期明细-分钟（0~59），选填；HOUR_CYCLE 时用于前端回显，须与 CrontabExpression 分钟位一致</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Minute <p>周期明细-分钟（0~59），选填；HOUR_CYCLE 时用于前端回显，须与 CrontabExpression 分钟位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMinute() {
        return this.Minute;
    }

    /**
     * Set <p>周期明细-分钟（0~59），选填；HOUR_CYCLE 时用于前端回显，须与 CrontabExpression 分钟位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Minute <p>周期明细-分钟（0~59），选填；HOUR_CYCLE 时用于前端回显，须与 CrontabExpression 分钟位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMinute(Long Minute) {
        this.Minute = Minute;
    }

    /**
     * Get <p>周期明细-小时（0~23），选填；DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE 时用于前端回显，须与 CrontabExpression 小时位一致</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Hour <p>周期明细-小时（0~23），选填；DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE 时用于前端回显，须与 CrontabExpression 小时位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getHour() {
        return this.Hour;
    }

    /**
     * Set <p>周期明细-小时（0~23），选填；DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE 时用于前端回显，须与 CrontabExpression 小时位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Hour <p>周期明细-小时（0~23），选填；DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE 时用于前端回显，须与 CrontabExpression 小时位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHour(Long Hour) {
        this.Hour = Hour;
    }

    /**
     * Get <p>周期明细-星期，选填；WEEK_CYCLE 时用于前端回显。取值 1~7（1=周一 … 7=周日），须与 CrontabExpression 星期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WeekDays <p>周期明细-星期，选填；WEEK_CYCLE 时用于前端回显。取值 1~7（1=周一 … 7=周日），须与 CrontabExpression 星期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long [] getWeekDays() {
        return this.WeekDays;
    }

    /**
     * Set <p>周期明细-星期，选填；WEEK_CYCLE 时用于前端回显。取值 1~7（1=周一 … 7=周日），须与 CrontabExpression 星期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param WeekDays <p>周期明细-星期，选填；WEEK_CYCLE 时用于前端回显。取值 1~7（1=周一 … 7=周日），须与 CrontabExpression 星期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWeekDays(Long [] WeekDays) {
        this.WeekDays = WeekDays;
    }

    /**
     * Get <p>周期明细-日期，选填；MONTH_CYCLE 时用于前端回显。取值 1~31，-1 表示月末（Cron 中的 L），须与 CrontabExpression 日期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MonthDays <p>周期明细-日期，选填；MONTH_CYCLE 时用于前端回显。取值 1~31，-1 表示月末（Cron 中的 L），须与 CrontabExpression 日期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long [] getMonthDays() {
        return this.MonthDays;
    }

    /**
     * Set <p>周期明细-日期，选填；MONTH_CYCLE 时用于前端回显。取值 1~31，-1 表示月末（Cron 中的 L），须与 CrontabExpression 日期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MonthDays <p>周期明细-日期，选填；MONTH_CYCLE 时用于前端回显。取值 1~31，-1 表示月末（Cron 中的 L），须与 CrontabExpression 日期位一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMonthDays(Long [] MonthDays) {
        this.MonthDays = MonthDays;
    }

    public MetaCollectTriggerConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MetaCollectTriggerConfig(MetaCollectTriggerConfig source) {
        if (source.CycleType != null) {
            this.CycleType = new String(source.CycleType);
        }
        if (source.ConfigMode != null) {
            this.ConfigMode = new String(source.ConfigMode);
        }
        if (source.CrontabExpression != null) {
            this.CrontabExpression = new String(source.CrontabExpression);
        }
        if (source.SchedulerTimeZone != null) {
            this.SchedulerTimeZone = new String(source.SchedulerTimeZone);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Minute != null) {
            this.Minute = new Long(source.Minute);
        }
        if (source.Hour != null) {
            this.Hour = new Long(source.Hour);
        }
        if (source.WeekDays != null) {
            this.WeekDays = new Long[source.WeekDays.length];
            for (int i = 0; i < source.WeekDays.length; i++) {
                this.WeekDays[i] = new Long(source.WeekDays[i]);
            }
        }
        if (source.MonthDays != null) {
            this.MonthDays = new Long[source.MonthDays.length];
            for (int i = 0; i < source.MonthDays.length; i++) {
                this.MonthDays[i] = new Long(source.MonthDays[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CycleType", this.CycleType);
        this.setParamSimple(map, prefix + "ConfigMode", this.ConfigMode);
        this.setParamSimple(map, prefix + "CrontabExpression", this.CrontabExpression);
        this.setParamSimple(map, prefix + "SchedulerTimeZone", this.SchedulerTimeZone);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Minute", this.Minute);
        this.setParamSimple(map, prefix + "Hour", this.Hour);
        this.setParamArraySimple(map, prefix + "WeekDays.", this.WeekDays);
        this.setParamArraySimple(map, prefix + "MonthDays.", this.MonthDays);

    }
}

