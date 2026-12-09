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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class APIKeyValidity extends AbstractModel {

    /**
    * <p>有效期模式：Permanent（永久）、Date（指定日期）、Duration（相对期限）。必填，区分大小写。</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>Mode=Date 时必填，格式 YYYY-MM-DD；按 TimeZone 当日最后一个有效整数秒计算。不允许其他模式携带，最终到期不得超过五个自然年。</p>
    */
    @SerializedName("Date")
    @Expose
    private String Date;

    /**
    * <p>Mode=Duration 时必填，正整数；Unit=Day 时最大 1827、Month 时最大 60、Year 时最大 5，且最终到期不得超过五个自然年。其他模式禁止携带。</p>
    */
    @SerializedName("Amount")
    @Expose
    private Long Amount;

    /**
    * <p>Mode=Duration 时必填，枚举 Day、Month、Year。其他模式禁止携带。</p>
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * <p>Mode=Date 或 Duration 时必填，IANA 时区，例如 Asia/Shanghai；不接受空值或 Local。Permanent 模式禁止携带。</p>
    */
    @SerializedName("TimeZone")
    @Expose
    private String TimeZone;

    /**
    * <p>到期前提醒天数。有限期省略时默认 [30,7,1]；最多 10 个不重复的整数，范围 1–1827，按降序保存。关闭提醒请显式设置 DisableReminder=true。后端兼容空数组关闭提醒，但云 API 转发可能省略空数组，不能仅依赖 [] 表达关闭意图。Permanent 仅允许空提醒配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReminderDays")
    @Expose
    private Long [] ReminderDays;

    /**
    * <p>是否关闭临期提醒。true 时将提醒天数清空；须省略 ReminderDays 或传空数组，不允许与非空 ReminderDays 同时设置。false 或省略时沿用 ReminderDays 规则，有限期未传 ReminderDays 默认 [30,7,1]。本字段不修改密钥的有效期、启停状态或明文展示次数。</p>
    */
    @SerializedName("DisableReminder")
    @Expose
    private Boolean DisableReminder;

    /**
     * Get <p>有效期模式：Permanent（永久）、Date（指定日期）、Duration（相对期限）。必填，区分大小写。</p> 
     * @return Mode <p>有效期模式：Permanent（永久）、Date（指定日期）、Duration（相对期限）。必填，区分大小写。</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>有效期模式：Permanent（永久）、Date（指定日期）、Duration（相对期限）。必填，区分大小写。</p>
     * @param Mode <p>有效期模式：Permanent（永久）、Date（指定日期）、Duration（相对期限）。必填，区分大小写。</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>Mode=Date 时必填，格式 YYYY-MM-DD；按 TimeZone 当日最后一个有效整数秒计算。不允许其他模式携带，最终到期不得超过五个自然年。</p> 
     * @return Date <p>Mode=Date 时必填，格式 YYYY-MM-DD；按 TimeZone 当日最后一个有效整数秒计算。不允许其他模式携带，最终到期不得超过五个自然年。</p>
     */
    public String getDate() {
        return this.Date;
    }

    /**
     * Set <p>Mode=Date 时必填，格式 YYYY-MM-DD；按 TimeZone 当日最后一个有效整数秒计算。不允许其他模式携带，最终到期不得超过五个自然年。</p>
     * @param Date <p>Mode=Date 时必填，格式 YYYY-MM-DD；按 TimeZone 当日最后一个有效整数秒计算。不允许其他模式携带，最终到期不得超过五个自然年。</p>
     */
    public void setDate(String Date) {
        this.Date = Date;
    }

    /**
     * Get <p>Mode=Duration 时必填，正整数；Unit=Day 时最大 1827、Month 时最大 60、Year 时最大 5，且最终到期不得超过五个自然年。其他模式禁止携带。</p> 
     * @return Amount <p>Mode=Duration 时必填，正整数；Unit=Day 时最大 1827、Month 时最大 60、Year 时最大 5，且最终到期不得超过五个自然年。其他模式禁止携带。</p>
     */
    public Long getAmount() {
        return this.Amount;
    }

    /**
     * Set <p>Mode=Duration 时必填，正整数；Unit=Day 时最大 1827、Month 时最大 60、Year 时最大 5，且最终到期不得超过五个自然年。其他模式禁止携带。</p>
     * @param Amount <p>Mode=Duration 时必填，正整数；Unit=Day 时最大 1827、Month 时最大 60、Year 时最大 5，且最终到期不得超过五个自然年。其他模式禁止携带。</p>
     */
    public void setAmount(Long Amount) {
        this.Amount = Amount;
    }

    /**
     * Get <p>Mode=Duration 时必填，枚举 Day、Month、Year。其他模式禁止携带。</p> 
     * @return Unit <p>Mode=Duration 时必填，枚举 Day、Month、Year。其他模式禁止携带。</p>
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>Mode=Duration 时必填，枚举 Day、Month、Year。其他模式禁止携带。</p>
     * @param Unit <p>Mode=Duration 时必填，枚举 Day、Month、Year。其他模式禁止携带。</p>
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>Mode=Date 或 Duration 时必填，IANA 时区，例如 Asia/Shanghai；不接受空值或 Local。Permanent 模式禁止携带。</p> 
     * @return TimeZone <p>Mode=Date 或 Duration 时必填，IANA 时区，例如 Asia/Shanghai；不接受空值或 Local。Permanent 模式禁止携带。</p>
     */
    public String getTimeZone() {
        return this.TimeZone;
    }

    /**
     * Set <p>Mode=Date 或 Duration 时必填，IANA 时区，例如 Asia/Shanghai；不接受空值或 Local。Permanent 模式禁止携带。</p>
     * @param TimeZone <p>Mode=Date 或 Duration 时必填，IANA 时区，例如 Asia/Shanghai；不接受空值或 Local。Permanent 模式禁止携带。</p>
     */
    public void setTimeZone(String TimeZone) {
        this.TimeZone = TimeZone;
    }

    /**
     * Get <p>到期前提醒天数。有限期省略时默认 [30,7,1]；最多 10 个不重复的整数，范围 1–1827，按降序保存。关闭提醒请显式设置 DisableReminder=true。后端兼容空数组关闭提醒，但云 API 转发可能省略空数组，不能仅依赖 [] 表达关闭意图。Permanent 仅允许空提醒配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReminderDays <p>到期前提醒天数。有限期省略时默认 [30,7,1]；最多 10 个不重复的整数，范围 1–1827，按降序保存。关闭提醒请显式设置 DisableReminder=true。后端兼容空数组关闭提醒，但云 API 转发可能省略空数组，不能仅依赖 [] 表达关闭意图。Permanent 仅允许空提醒配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long [] getReminderDays() {
        return this.ReminderDays;
    }

    /**
     * Set <p>到期前提醒天数。有限期省略时默认 [30,7,1]；最多 10 个不重复的整数，范围 1–1827，按降序保存。关闭提醒请显式设置 DisableReminder=true。后端兼容空数组关闭提醒，但云 API 转发可能省略空数组，不能仅依赖 [] 表达关闭意图。Permanent 仅允许空提醒配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReminderDays <p>到期前提醒天数。有限期省略时默认 [30,7,1]；最多 10 个不重复的整数，范围 1–1827，按降序保存。关闭提醒请显式设置 DisableReminder=true。后端兼容空数组关闭提醒，但云 API 转发可能省略空数组，不能仅依赖 [] 表达关闭意图。Permanent 仅允许空提醒配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReminderDays(Long [] ReminderDays) {
        this.ReminderDays = ReminderDays;
    }

    /**
     * Get <p>是否关闭临期提醒。true 时将提醒天数清空；须省略 ReminderDays 或传空数组，不允许与非空 ReminderDays 同时设置。false 或省略时沿用 ReminderDays 规则，有限期未传 ReminderDays 默认 [30,7,1]。本字段不修改密钥的有效期、启停状态或明文展示次数。</p> 
     * @return DisableReminder <p>是否关闭临期提醒。true 时将提醒天数清空；须省略 ReminderDays 或传空数组，不允许与非空 ReminderDays 同时设置。false 或省略时沿用 ReminderDays 规则，有限期未传 ReminderDays 默认 [30,7,1]。本字段不修改密钥的有效期、启停状态或明文展示次数。</p>
     */
    public Boolean getDisableReminder() {
        return this.DisableReminder;
    }

    /**
     * Set <p>是否关闭临期提醒。true 时将提醒天数清空；须省略 ReminderDays 或传空数组，不允许与非空 ReminderDays 同时设置。false 或省略时沿用 ReminderDays 规则，有限期未传 ReminderDays 默认 [30,7,1]。本字段不修改密钥的有效期、启停状态或明文展示次数。</p>
     * @param DisableReminder <p>是否关闭临期提醒。true 时将提醒天数清空；须省略 ReminderDays 或传空数组，不允许与非空 ReminderDays 同时设置。false 或省略时沿用 ReminderDays 规则，有限期未传 ReminderDays 默认 [30,7,1]。本字段不修改密钥的有效期、启停状态或明文展示次数。</p>
     */
    public void setDisableReminder(Boolean DisableReminder) {
        this.DisableReminder = DisableReminder;
    }

    public APIKeyValidity() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public APIKeyValidity(APIKeyValidity source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Date != null) {
            this.Date = new String(source.Date);
        }
        if (source.Amount != null) {
            this.Amount = new Long(source.Amount);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.TimeZone != null) {
            this.TimeZone = new String(source.TimeZone);
        }
        if (source.ReminderDays != null) {
            this.ReminderDays = new Long[source.ReminderDays.length];
            for (int i = 0; i < source.ReminderDays.length; i++) {
                this.ReminderDays[i] = new Long(source.ReminderDays[i]);
            }
        }
        if (source.DisableReminder != null) {
            this.DisableReminder = new Boolean(source.DisableReminder);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Date", this.Date);
        this.setParamSimple(map, prefix + "Amount", this.Amount);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "TimeZone", this.TimeZone);
        this.setParamArraySimple(map, prefix + "ReminderDays.", this.ReminderDays);
        this.setParamSimple(map, prefix + "DisableReminder", this.DisableReminder);

    }
}

