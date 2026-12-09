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

public class AIGWTimeWindowRule extends AbstractModel {

    /**
    * <p>时间窗规则名称。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>时间窗规则优先级，未指定时按 100 处理。</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * <p>生效星期列表，1 表示周一，7 表示周日。</p>
    */
    @SerializedName("Weekdays")
    @Expose
    private Long [] Weekdays;

    /**
    * <p>规则开始时间，格式 HH:mm。</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>规则结束时间，格式 HH:mm。</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>只读；按网关时区计算当前是否命中规则，请求传入时忽略。</p>
    */
    @SerializedName("CurrentHit")
    @Expose
    private Boolean CurrentHit;

    /**
     * Get <p>时间窗规则名称。</p> 
     * @return Name <p>时间窗规则名称。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>时间窗规则名称。</p>
     * @param Name <p>时间窗规则名称。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>时间窗规则优先级，未指定时按 100 处理。</p> 
     * @return Priority <p>时间窗规则优先级，未指定时按 100 处理。</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>时间窗规则优先级，未指定时按 100 处理。</p>
     * @param Priority <p>时间窗规则优先级，未指定时按 100 处理。</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>生效星期列表，1 表示周一，7 表示周日。</p> 
     * @return Weekdays <p>生效星期列表，1 表示周一，7 表示周日。</p>
     */
    public Long [] getWeekdays() {
        return this.Weekdays;
    }

    /**
     * Set <p>生效星期列表，1 表示周一，7 表示周日。</p>
     * @param Weekdays <p>生效星期列表，1 表示周一，7 表示周日。</p>
     */
    public void setWeekdays(Long [] Weekdays) {
        this.Weekdays = Weekdays;
    }

    /**
     * Get <p>规则开始时间，格式 HH:mm。</p> 
     * @return StartTime <p>规则开始时间，格式 HH:mm。</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>规则开始时间，格式 HH:mm。</p>
     * @param StartTime <p>规则开始时间，格式 HH:mm。</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>规则结束时间，格式 HH:mm。</p> 
     * @return EndTime <p>规则结束时间，格式 HH:mm。</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>规则结束时间，格式 HH:mm。</p>
     * @param EndTime <p>规则结束时间，格式 HH:mm。</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>只读；按网关时区计算当前是否命中规则，请求传入时忽略。</p> 
     * @return CurrentHit <p>只读；按网关时区计算当前是否命中规则，请求传入时忽略。</p>
     */
    public Boolean getCurrentHit() {
        return this.CurrentHit;
    }

    /**
     * Set <p>只读；按网关时区计算当前是否命中规则，请求传入时忽略。</p>
     * @param CurrentHit <p>只读；按网关时区计算当前是否命中规则，请求传入时忽略。</p>
     */
    public void setCurrentHit(Boolean CurrentHit) {
        this.CurrentHit = CurrentHit;
    }

    public AIGWTimeWindowRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWTimeWindowRule(AIGWTimeWindowRule source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.Weekdays != null) {
            this.Weekdays = new Long[source.Weekdays.length];
            for (int i = 0; i < source.Weekdays.length; i++) {
                this.Weekdays[i] = new Long(source.Weekdays[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.CurrentHit != null) {
            this.CurrentHit = new Boolean(source.CurrentHit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamArraySimple(map, prefix + "Weekdays.", this.Weekdays);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "CurrentHit", this.CurrentHit);

    }
}

