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

public class AIGWModelPriceTimePeriodItem extends AbstractModel {

    /**
    * <p>时段序号，取值范围 1～10；在同一 <code>TimePeriods</code> 数组内必须从 1 连续编号。</p><p>取值范围：[1, 10]</p>
    */
    @SerializedName("PeriodIndex")
    @Expose
    private Long PeriodIndex;

    /**
    * <p>计费时段展示名称，允许不同时段使用相同名称。</p>
    */
    @SerializedName("PeriodName")
    @Expose
    private String PeriodName;

    /**
    * <p>适用日：<code>Everyday</code>（每天）、<code>Weekday</code>（周一至周五）或 <code>Weekend</code>（周六、周日）。按请求时间戳和实例时区判定。</p><p>枚举值：</p><ul><li>Everyday： 每天</li><li>Weekday： 工作日</li><li>Weekend： 周末</li></ul>
    */
    @SerializedName("ApplicableDay")
    @Expose
    private String ApplicableDay;

    /**
    * <p>网关实例所在时区的开始时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，包含该边界。</p><p>参数格式：HH:MM</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>网关实例所在时区的结束时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，不包含该边界；<code>00:00</code>～<code>00:00</code> 表示全天，其他相同起止时间非法，早于开始时间表示跨零点。</p><p>参数格式：HH:MM</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>模型输入单价</p>
    */
    @SerializedName("InputPrice")
    @Expose
    private String InputPrice;

    /**
    * <p>模型输出单价</p>
    */
    @SerializedName("OutputPrice")
    @Expose
    private String OutputPrice;

    /**
    * <p>缓存命中模型输入单价</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
     * Get <p>时段序号，取值范围 1～10；在同一 <code>TimePeriods</code> 数组内必须从 1 连续编号。</p><p>取值范围：[1, 10]</p> 
     * @return PeriodIndex <p>时段序号，取值范围 1～10；在同一 <code>TimePeriods</code> 数组内必须从 1 连续编号。</p><p>取值范围：[1, 10]</p>
     */
    public Long getPeriodIndex() {
        return this.PeriodIndex;
    }

    /**
     * Set <p>时段序号，取值范围 1～10；在同一 <code>TimePeriods</code> 数组内必须从 1 连续编号。</p><p>取值范围：[1, 10]</p>
     * @param PeriodIndex <p>时段序号，取值范围 1～10；在同一 <code>TimePeriods</code> 数组内必须从 1 连续编号。</p><p>取值范围：[1, 10]</p>
     */
    public void setPeriodIndex(Long PeriodIndex) {
        this.PeriodIndex = PeriodIndex;
    }

    /**
     * Get <p>计费时段展示名称，允许不同时段使用相同名称。</p> 
     * @return PeriodName <p>计费时段展示名称，允许不同时段使用相同名称。</p>
     */
    public String getPeriodName() {
        return this.PeriodName;
    }

    /**
     * Set <p>计费时段展示名称，允许不同时段使用相同名称。</p>
     * @param PeriodName <p>计费时段展示名称，允许不同时段使用相同名称。</p>
     */
    public void setPeriodName(String PeriodName) {
        this.PeriodName = PeriodName;
    }

    /**
     * Get <p>适用日：<code>Everyday</code>（每天）、<code>Weekday</code>（周一至周五）或 <code>Weekend</code>（周六、周日）。按请求时间戳和实例时区判定。</p><p>枚举值：</p><ul><li>Everyday： 每天</li><li>Weekday： 工作日</li><li>Weekend： 周末</li></ul> 
     * @return ApplicableDay <p>适用日：<code>Everyday</code>（每天）、<code>Weekday</code>（周一至周五）或 <code>Weekend</code>（周六、周日）。按请求时间戳和实例时区判定。</p><p>枚举值：</p><ul><li>Everyday： 每天</li><li>Weekday： 工作日</li><li>Weekend： 周末</li></ul>
     */
    public String getApplicableDay() {
        return this.ApplicableDay;
    }

    /**
     * Set <p>适用日：<code>Everyday</code>（每天）、<code>Weekday</code>（周一至周五）或 <code>Weekend</code>（周六、周日）。按请求时间戳和实例时区判定。</p><p>枚举值：</p><ul><li>Everyday： 每天</li><li>Weekday： 工作日</li><li>Weekend： 周末</li></ul>
     * @param ApplicableDay <p>适用日：<code>Everyday</code>（每天）、<code>Weekday</code>（周一至周五）或 <code>Weekend</code>（周六、周日）。按请求时间戳和实例时区判定。</p><p>枚举值：</p><ul><li>Everyday： 每天</li><li>Weekday： 工作日</li><li>Weekend： 周末</li></ul>
     */
    public void setApplicableDay(String ApplicableDay) {
        this.ApplicableDay = ApplicableDay;
    }

    /**
     * Get <p>网关实例所在时区的开始时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，包含该边界。</p><p>参数格式：HH:MM</p> 
     * @return StartTime <p>网关实例所在时区的开始时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，包含该边界。</p><p>参数格式：HH:MM</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>网关实例所在时区的开始时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，包含该边界。</p><p>参数格式：HH:MM</p>
     * @param StartTime <p>网关实例所在时区的开始时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，包含该边界。</p><p>参数格式：HH:MM</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>网关实例所在时区的结束时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，不包含该边界；<code>00:00</code>～<code>00:00</code> 表示全天，其他相同起止时间非法，早于开始时间表示跨零点。</p><p>参数格式：HH:MM</p> 
     * @return EndTime <p>网关实例所在时区的结束时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，不包含该边界；<code>00:00</code>～<code>00:00</code> 表示全天，其他相同起止时间非法，早于开始时间表示跨零点。</p><p>参数格式：HH:MM</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>网关实例所在时区的结束时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，不包含该边界；<code>00:00</code>～<code>00:00</code> 表示全天，其他相同起止时间非法，早于开始时间表示跨零点。</p><p>参数格式：HH:MM</p>
     * @param EndTime <p>网关实例所在时区的结束时间，严格使用 <code>HH:MM</code> 格式，取值范围 <code>00:00</code>～<code>23:59</code>，不包含该边界；<code>00:00</code>～<code>00:00</code> 表示全天，其他相同起止时间非法，早于开始时间表示跨零点。</p><p>参数格式：HH:MM</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>模型输入单价</p> 
     * @return InputPrice <p>模型输入单价</p>
     */
    public String getInputPrice() {
        return this.InputPrice;
    }

    /**
     * Set <p>模型输入单价</p>
     * @param InputPrice <p>模型输入单价</p>
     */
    public void setInputPrice(String InputPrice) {
        this.InputPrice = InputPrice;
    }

    /**
     * Get <p>模型输出单价</p> 
     * @return OutputPrice <p>模型输出单价</p>
     */
    public String getOutputPrice() {
        return this.OutputPrice;
    }

    /**
     * Set <p>模型输出单价</p>
     * @param OutputPrice <p>模型输出单价</p>
     */
    public void setOutputPrice(String OutputPrice) {
        this.OutputPrice = OutputPrice;
    }

    /**
     * Get <p>缓存命中模型输入单价</p> 
     * @return CachedInputPrice <p>缓存命中模型输入单价</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>缓存命中模型输入单价</p>
     * @param CachedInputPrice <p>缓存命中模型输入单价</p>
     */
    public void setCachedInputPrice(String CachedInputPrice) {
        this.CachedInputPrice = CachedInputPrice;
    }

    public AIGWModelPriceTimePeriodItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWModelPriceTimePeriodItem(AIGWModelPriceTimePeriodItem source) {
        if (source.PeriodIndex != null) {
            this.PeriodIndex = new Long(source.PeriodIndex);
        }
        if (source.PeriodName != null) {
            this.PeriodName = new String(source.PeriodName);
        }
        if (source.ApplicableDay != null) {
            this.ApplicableDay = new String(source.ApplicableDay);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PeriodIndex", this.PeriodIndex);
        this.setParamSimple(map, prefix + "PeriodName", this.PeriodName);
        this.setParamSimple(map, prefix + "ApplicableDay", this.ApplicableDay);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);

    }
}

