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
package com.tencentcloudapi.wedata.v20250806.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WorkflowTriggerConfig extends AbstractModel {

    /**
    * <p>触发方式，非必填，外部结构的TriggerMode字段优先级比当前字段高</p><ul><li>定时触发：TIME_TRIGGER</li><li>文件到达：FILE_ARRIVAL </li><li>表更新：TABLE_UPDATE</li><li>持续运行：CONTINUE_RUN </li></ul><p>注意：</p><ul><li>TIME_TRIGGER 和 CONTINUE_RUN 模式下，SchedulerStatus、SchedulerTimeZone、StartTime、EndTime、ConfigMode、CycleType、CrontabExpression 必填；</li><li>FILE_ARRIVAL 模式下，FileArrivalPath、TriggerMinimumIntervalSecond、TriggerWaitTimeSecond 必填；</li><li>TABLE_UPDATE 模式下，TriggerMinimumIntervalSecond、TriggerWaitTimeSecond、tableQualifiers、triggerPolicy 必填；</li></ul><p>枚举值：</p><ul><li>TIME_TRIGGER： 定时触发</li><li>FILE_ARRIVAL： 文件到达</li><li>TABLE_UPDATE： 表更新</li><li>CONTINUE_RUN： 持续运行</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerMode")
    @Expose
    private String TriggerMode;

    /**
    * <p>WorkflowTriggerConfig转换成Json格式，对账使用</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExtraInfo")
    @Expose
    private String ExtraInfo;

    /**
    * <p>调度时区</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ScheduleTimeZone")
    @Expose
    private String ScheduleTimeZone;

    /**
    * <p>调度生效时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>调度结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>配置方式，常规：COMMON，CRON表达式：CRON_EXPRESSION</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConfigMode")
    @Expose
    private String ConfigMode;

    /**
    * <p>周期类型：支持的类型为<br>ONEOFF_CYCLE: 一次性<br>YEAR_CYCLE: 年<br>MONTH_CYCLE: 月<br>WEEK_CYCLE: 周<br>DAY_CYCLE: 天<br>HOUR_CYCLE: 小时<br>MINUTE_CYCLE: 分钟<br>CRONTAB_CYCLE: crontab表达式类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CycleType")
    @Expose
    private String CycleType;

    /**
    * <p>cron表达式</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CrontabExpression")
    @Expose
    private String CrontabExpression;

    /**
    * <p>triggerId, uuid</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerId")
    @Expose
    private String TriggerId;

    /**
    * <p>文件到达模式下    存储系统中的监听路径</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FileArrivalPath")
    @Expose
    private String FileArrivalPath;

    /**
    * <p>Trigger 状态 启动ACTIVE，暂停PAUSED。外部的TriggerStatus优先级大于当前值</p><p>枚举值：</p><ul><li>ACTIVE： 启动</li><li>PAUSED： 暂停</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SchedulerStatus")
    @Expose
    private String SchedulerStatus;

    /**
    * <p>文件到达模式下 文件匹配规则</p><p>入参限制：文件名匹配仅支持文件名和 *，不能包含路径分隔符 /</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FileNamePattern")
    @Expose
    private String FileNamePattern;

    /**
    * <p>文件到达模式下 是否递归检测子目录</p><p>取值范围：[0, 1]</p><p>默认值：1</p><p>默认 1（开启） 0 （关闭）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Recursive")
    @Expose
    private Long Recursive;

    /**
    * <p>文件到达、表更新 模式下 最小触发间隔</p><p>取值范围：[1, 1440]</p><p>单位：分钟</p><p>默认值：5</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerMinimumInterval")
    @Expose
    private Long TriggerMinimumInterval;

    /**
    * <p>文件到达、表更新 模式下 批次等待时间</p><p>取值范围：[1, 60]</p><p>单位：分钟</p><p>默认值：2</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerWaitTime")
    @Expose
    private Long TriggerWaitTime;

    /**
    * <p>文件到达、表更新 模式下，触发最短间隔时间</p><p>取值范围：[60, 86400]</p><p>单位：秒</p><p>默认值：300</p><p>只需填TriggerMinimumIntervalSecond，不用填TriggerMinimumInterval；两者都填取TriggerMinimumIntervalSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerMinimumIntervalSecond")
    @Expose
    private Long TriggerMinimumIntervalSecond;

    /**
    * <p>文件到达、表更新 模式下，触发等待时间</p><p>取值范围：[60, 3600]</p><p>单位：秒</p><p>默认值：120</p><p>只需填TriggerWaitTimeSecond，不用填TriggerWaitTime；两者都填取TriggerWaitTimeSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerWaitTimeSecond")
    @Expose
    private Long TriggerWaitTimeSecond;

    /**
    * <p>表更新 模式下，触发表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableQualifiers")
    @Expose
    private String [] TableQualifiers;

    /**
    * <p>表更新模式下，触发条件</p><p>枚举值：</p><ul><li>ALL： 所有表更新</li><li>ANY： 任一表更新</li></ul><p>默认值：ANY</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TriggerPolicy")
    @Expose
    private String TriggerPolicy;

    /**
     * Get <p>触发方式，非必填，外部结构的TriggerMode字段优先级比当前字段高</p><ul><li>定时触发：TIME_TRIGGER</li><li>文件到达：FILE_ARRIVAL </li><li>表更新：TABLE_UPDATE</li><li>持续运行：CONTINUE_RUN </li></ul><p>注意：</p><ul><li>TIME_TRIGGER 和 CONTINUE_RUN 模式下，SchedulerStatus、SchedulerTimeZone、StartTime、EndTime、ConfigMode、CycleType、CrontabExpression 必填；</li><li>FILE_ARRIVAL 模式下，FileArrivalPath、TriggerMinimumIntervalSecond、TriggerWaitTimeSecond 必填；</li><li>TABLE_UPDATE 模式下，TriggerMinimumIntervalSecond、TriggerWaitTimeSecond、tableQualifiers、triggerPolicy 必填；</li></ul><p>枚举值：</p><ul><li>TIME_TRIGGER： 定时触发</li><li>FILE_ARRIVAL： 文件到达</li><li>TABLE_UPDATE： 表更新</li><li>CONTINUE_RUN： 持续运行</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerMode <p>触发方式，非必填，外部结构的TriggerMode字段优先级比当前字段高</p><ul><li>定时触发：TIME_TRIGGER</li><li>文件到达：FILE_ARRIVAL </li><li>表更新：TABLE_UPDATE</li><li>持续运行：CONTINUE_RUN </li></ul><p>注意：</p><ul><li>TIME_TRIGGER 和 CONTINUE_RUN 模式下，SchedulerStatus、SchedulerTimeZone、StartTime、EndTime、ConfigMode、CycleType、CrontabExpression 必填；</li><li>FILE_ARRIVAL 模式下，FileArrivalPath、TriggerMinimumIntervalSecond、TriggerWaitTimeSecond 必填；</li><li>TABLE_UPDATE 模式下，TriggerMinimumIntervalSecond、TriggerWaitTimeSecond、tableQualifiers、triggerPolicy 必填；</li></ul><p>枚举值：</p><ul><li>TIME_TRIGGER： 定时触发</li><li>FILE_ARRIVAL： 文件到达</li><li>TABLE_UPDATE： 表更新</li><li>CONTINUE_RUN： 持续运行</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTriggerMode() {
        return this.TriggerMode;
    }

    /**
     * Set <p>触发方式，非必填，外部结构的TriggerMode字段优先级比当前字段高</p><ul><li>定时触发：TIME_TRIGGER</li><li>文件到达：FILE_ARRIVAL </li><li>表更新：TABLE_UPDATE</li><li>持续运行：CONTINUE_RUN </li></ul><p>注意：</p><ul><li>TIME_TRIGGER 和 CONTINUE_RUN 模式下，SchedulerStatus、SchedulerTimeZone、StartTime、EndTime、ConfigMode、CycleType、CrontabExpression 必填；</li><li>FILE_ARRIVAL 模式下，FileArrivalPath、TriggerMinimumIntervalSecond、TriggerWaitTimeSecond 必填；</li><li>TABLE_UPDATE 模式下，TriggerMinimumIntervalSecond、TriggerWaitTimeSecond、tableQualifiers、triggerPolicy 必填；</li></ul><p>枚举值：</p><ul><li>TIME_TRIGGER： 定时触发</li><li>FILE_ARRIVAL： 文件到达</li><li>TABLE_UPDATE： 表更新</li><li>CONTINUE_RUN： 持续运行</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerMode <p>触发方式，非必填，外部结构的TriggerMode字段优先级比当前字段高</p><ul><li>定时触发：TIME_TRIGGER</li><li>文件到达：FILE_ARRIVAL </li><li>表更新：TABLE_UPDATE</li><li>持续运行：CONTINUE_RUN </li></ul><p>注意：</p><ul><li>TIME_TRIGGER 和 CONTINUE_RUN 模式下，SchedulerStatus、SchedulerTimeZone、StartTime、EndTime、ConfigMode、CycleType、CrontabExpression 必填；</li><li>FILE_ARRIVAL 模式下，FileArrivalPath、TriggerMinimumIntervalSecond、TriggerWaitTimeSecond 必填；</li><li>TABLE_UPDATE 模式下，TriggerMinimumIntervalSecond、TriggerWaitTimeSecond、tableQualifiers、triggerPolicy 必填；</li></ul><p>枚举值：</p><ul><li>TIME_TRIGGER： 定时触发</li><li>FILE_ARRIVAL： 文件到达</li><li>TABLE_UPDATE： 表更新</li><li>CONTINUE_RUN： 持续运行</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerMode(String TriggerMode) {
        this.TriggerMode = TriggerMode;
    }

    /**
     * Get <p>WorkflowTriggerConfig转换成Json格式，对账使用</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExtraInfo <p>WorkflowTriggerConfig转换成Json格式，对账使用</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExtraInfo() {
        return this.ExtraInfo;
    }

    /**
     * Set <p>WorkflowTriggerConfig转换成Json格式，对账使用</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExtraInfo <p>WorkflowTriggerConfig转换成Json格式，对账使用</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExtraInfo(String ExtraInfo) {
        this.ExtraInfo = ExtraInfo;
    }

    /**
     * Get <p>调度时区</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ScheduleTimeZone <p>调度时区</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getScheduleTimeZone() {
        return this.ScheduleTimeZone;
    }

    /**
     * Set <p>调度时区</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ScheduleTimeZone <p>调度时区</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScheduleTimeZone(String ScheduleTimeZone) {
        this.ScheduleTimeZone = ScheduleTimeZone;
    }

    /**
     * Get <p>调度生效时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StartTime <p>调度生效时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>调度生效时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StartTime <p>调度生效时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>调度结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EndTime <p>调度结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>调度结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EndTime <p>调度结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>配置方式，常规：COMMON，CRON表达式：CRON_EXPRESSION</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConfigMode <p>配置方式，常规：COMMON，CRON表达式：CRON_EXPRESSION</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConfigMode() {
        return this.ConfigMode;
    }

    /**
     * Set <p>配置方式，常规：COMMON，CRON表达式：CRON_EXPRESSION</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConfigMode <p>配置方式，常规：COMMON，CRON表达式：CRON_EXPRESSION</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfigMode(String ConfigMode) {
        this.ConfigMode = ConfigMode;
    }

    /**
     * Get <p>周期类型：支持的类型为<br>ONEOFF_CYCLE: 一次性<br>YEAR_CYCLE: 年<br>MONTH_CYCLE: 月<br>WEEK_CYCLE: 周<br>DAY_CYCLE: 天<br>HOUR_CYCLE: 小时<br>MINUTE_CYCLE: 分钟<br>CRONTAB_CYCLE: crontab表达式类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CycleType <p>周期类型：支持的类型为<br>ONEOFF_CYCLE: 一次性<br>YEAR_CYCLE: 年<br>MONTH_CYCLE: 月<br>WEEK_CYCLE: 周<br>DAY_CYCLE: 天<br>HOUR_CYCLE: 小时<br>MINUTE_CYCLE: 分钟<br>CRONTAB_CYCLE: crontab表达式类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCycleType() {
        return this.CycleType;
    }

    /**
     * Set <p>周期类型：支持的类型为<br>ONEOFF_CYCLE: 一次性<br>YEAR_CYCLE: 年<br>MONTH_CYCLE: 月<br>WEEK_CYCLE: 周<br>DAY_CYCLE: 天<br>HOUR_CYCLE: 小时<br>MINUTE_CYCLE: 分钟<br>CRONTAB_CYCLE: crontab表达式类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CycleType <p>周期类型：支持的类型为<br>ONEOFF_CYCLE: 一次性<br>YEAR_CYCLE: 年<br>MONTH_CYCLE: 月<br>WEEK_CYCLE: 周<br>DAY_CYCLE: 天<br>HOUR_CYCLE: 小时<br>MINUTE_CYCLE: 分钟<br>CRONTAB_CYCLE: crontab表达式类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCycleType(String CycleType) {
        this.CycleType = CycleType;
    }

    /**
     * Get <p>cron表达式</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CrontabExpression <p>cron表达式</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCrontabExpression() {
        return this.CrontabExpression;
    }

    /**
     * Set <p>cron表达式</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CrontabExpression <p>cron表达式</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCrontabExpression(String CrontabExpression) {
        this.CrontabExpression = CrontabExpression;
    }

    /**
     * Get <p>triggerId, uuid</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerId <p>triggerId, uuid</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTriggerId() {
        return this.TriggerId;
    }

    /**
     * Set <p>triggerId, uuid</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerId <p>triggerId, uuid</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerId(String TriggerId) {
        this.TriggerId = TriggerId;
    }

    /**
     * Get <p>文件到达模式下    存储系统中的监听路径</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FileArrivalPath <p>文件到达模式下    存储系统中的监听路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFileArrivalPath() {
        return this.FileArrivalPath;
    }

    /**
     * Set <p>文件到达模式下    存储系统中的监听路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FileArrivalPath <p>文件到达模式下    存储系统中的监听路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFileArrivalPath(String FileArrivalPath) {
        this.FileArrivalPath = FileArrivalPath;
    }

    /**
     * Get <p>Trigger 状态 启动ACTIVE，暂停PAUSED。外部的TriggerStatus优先级大于当前值</p><p>枚举值：</p><ul><li>ACTIVE： 启动</li><li>PAUSED： 暂停</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SchedulerStatus <p>Trigger 状态 启动ACTIVE，暂停PAUSED。外部的TriggerStatus优先级大于当前值</p><p>枚举值：</p><ul><li>ACTIVE： 启动</li><li>PAUSED： 暂停</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSchedulerStatus() {
        return this.SchedulerStatus;
    }

    /**
     * Set <p>Trigger 状态 启动ACTIVE，暂停PAUSED。外部的TriggerStatus优先级大于当前值</p><p>枚举值：</p><ul><li>ACTIVE： 启动</li><li>PAUSED： 暂停</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SchedulerStatus <p>Trigger 状态 启动ACTIVE，暂停PAUSED。外部的TriggerStatus优先级大于当前值</p><p>枚举值：</p><ul><li>ACTIVE： 启动</li><li>PAUSED： 暂停</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSchedulerStatus(String SchedulerStatus) {
        this.SchedulerStatus = SchedulerStatus;
    }

    /**
     * Get <p>文件到达模式下 文件匹配规则</p><p>入参限制：文件名匹配仅支持文件名和 *，不能包含路径分隔符 /</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FileNamePattern <p>文件到达模式下 文件匹配规则</p><p>入参限制：文件名匹配仅支持文件名和 *，不能包含路径分隔符 /</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFileNamePattern() {
        return this.FileNamePattern;
    }

    /**
     * Set <p>文件到达模式下 文件匹配规则</p><p>入参限制：文件名匹配仅支持文件名和 *，不能包含路径分隔符 /</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FileNamePattern <p>文件到达模式下 文件匹配规则</p><p>入参限制：文件名匹配仅支持文件名和 *，不能包含路径分隔符 /</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFileNamePattern(String FileNamePattern) {
        this.FileNamePattern = FileNamePattern;
    }

    /**
     * Get <p>文件到达模式下 是否递归检测子目录</p><p>取值范围：[0, 1]</p><p>默认值：1</p><p>默认 1（开启） 0 （关闭）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Recursive <p>文件到达模式下 是否递归检测子目录</p><p>取值范围：[0, 1]</p><p>默认值：1</p><p>默认 1（开启） 0 （关闭）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getRecursive() {
        return this.Recursive;
    }

    /**
     * Set <p>文件到达模式下 是否递归检测子目录</p><p>取值范围：[0, 1]</p><p>默认值：1</p><p>默认 1（开启） 0 （关闭）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Recursive <p>文件到达模式下 是否递归检测子目录</p><p>取值范围：[0, 1]</p><p>默认值：1</p><p>默认 1（开启） 0 （关闭）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRecursive(Long Recursive) {
        this.Recursive = Recursive;
    }

    /**
     * Get <p>文件到达、表更新 模式下 最小触发间隔</p><p>取值范围：[1, 1440]</p><p>单位：分钟</p><p>默认值：5</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerMinimumInterval <p>文件到达、表更新 模式下 最小触发间隔</p><p>取值范围：[1, 1440]</p><p>单位：分钟</p><p>默认值：5</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTriggerMinimumInterval() {
        return this.TriggerMinimumInterval;
    }

    /**
     * Set <p>文件到达、表更新 模式下 最小触发间隔</p><p>取值范围：[1, 1440]</p><p>单位：分钟</p><p>默认值：5</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerMinimumInterval <p>文件到达、表更新 模式下 最小触发间隔</p><p>取值范围：[1, 1440]</p><p>单位：分钟</p><p>默认值：5</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerMinimumInterval(Long TriggerMinimumInterval) {
        this.TriggerMinimumInterval = TriggerMinimumInterval;
    }

    /**
     * Get <p>文件到达、表更新 模式下 批次等待时间</p><p>取值范围：[1, 60]</p><p>单位：分钟</p><p>默认值：2</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerWaitTime <p>文件到达、表更新 模式下 批次等待时间</p><p>取值范围：[1, 60]</p><p>单位：分钟</p><p>默认值：2</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTriggerWaitTime() {
        return this.TriggerWaitTime;
    }

    /**
     * Set <p>文件到达、表更新 模式下 批次等待时间</p><p>取值范围：[1, 60]</p><p>单位：分钟</p><p>默认值：2</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerWaitTime <p>文件到达、表更新 模式下 批次等待时间</p><p>取值范围：[1, 60]</p><p>单位：分钟</p><p>默认值：2</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerWaitTime(Long TriggerWaitTime) {
        this.TriggerWaitTime = TriggerWaitTime;
    }

    /**
     * Get <p>文件到达、表更新 模式下，触发最短间隔时间</p><p>取值范围：[60, 86400]</p><p>单位：秒</p><p>默认值：300</p><p>只需填TriggerMinimumIntervalSecond，不用填TriggerMinimumInterval；两者都填取TriggerMinimumIntervalSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerMinimumIntervalSecond <p>文件到达、表更新 模式下，触发最短间隔时间</p><p>取值范围：[60, 86400]</p><p>单位：秒</p><p>默认值：300</p><p>只需填TriggerMinimumIntervalSecond，不用填TriggerMinimumInterval；两者都填取TriggerMinimumIntervalSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTriggerMinimumIntervalSecond() {
        return this.TriggerMinimumIntervalSecond;
    }

    /**
     * Set <p>文件到达、表更新 模式下，触发最短间隔时间</p><p>取值范围：[60, 86400]</p><p>单位：秒</p><p>默认值：300</p><p>只需填TriggerMinimumIntervalSecond，不用填TriggerMinimumInterval；两者都填取TriggerMinimumIntervalSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerMinimumIntervalSecond <p>文件到达、表更新 模式下，触发最短间隔时间</p><p>取值范围：[60, 86400]</p><p>单位：秒</p><p>默认值：300</p><p>只需填TriggerMinimumIntervalSecond，不用填TriggerMinimumInterval；两者都填取TriggerMinimumIntervalSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerMinimumIntervalSecond(Long TriggerMinimumIntervalSecond) {
        this.TriggerMinimumIntervalSecond = TriggerMinimumIntervalSecond;
    }

    /**
     * Get <p>文件到达、表更新 模式下，触发等待时间</p><p>取值范围：[60, 3600]</p><p>单位：秒</p><p>默认值：120</p><p>只需填TriggerWaitTimeSecond，不用填TriggerWaitTime；两者都填取TriggerWaitTimeSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerWaitTimeSecond <p>文件到达、表更新 模式下，触发等待时间</p><p>取值范围：[60, 3600]</p><p>单位：秒</p><p>默认值：120</p><p>只需填TriggerWaitTimeSecond，不用填TriggerWaitTime；两者都填取TriggerWaitTimeSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTriggerWaitTimeSecond() {
        return this.TriggerWaitTimeSecond;
    }

    /**
     * Set <p>文件到达、表更新 模式下，触发等待时间</p><p>取值范围：[60, 3600]</p><p>单位：秒</p><p>默认值：120</p><p>只需填TriggerWaitTimeSecond，不用填TriggerWaitTime；两者都填取TriggerWaitTimeSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerWaitTimeSecond <p>文件到达、表更新 模式下，触发等待时间</p><p>取值范围：[60, 3600]</p><p>单位：秒</p><p>默认值：120</p><p>只需填TriggerWaitTimeSecond，不用填TriggerWaitTime；两者都填取TriggerWaitTimeSecond；</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerWaitTimeSecond(Long TriggerWaitTimeSecond) {
        this.TriggerWaitTimeSecond = TriggerWaitTimeSecond;
    }

    /**
     * Get <p>表更新 模式下，触发表列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableQualifiers <p>表更新 模式下，触发表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getTableQualifiers() {
        return this.TableQualifiers;
    }

    /**
     * Set <p>表更新 模式下，触发表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableQualifiers <p>表更新 模式下，触发表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableQualifiers(String [] TableQualifiers) {
        this.TableQualifiers = TableQualifiers;
    }

    /**
     * Get <p>表更新模式下，触发条件</p><p>枚举值：</p><ul><li>ALL： 所有表更新</li><li>ANY： 任一表更新</li></ul><p>默认值：ANY</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TriggerPolicy <p>表更新模式下，触发条件</p><p>枚举值：</p><ul><li>ALL： 所有表更新</li><li>ANY： 任一表更新</li></ul><p>默认值：ANY</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTriggerPolicy() {
        return this.TriggerPolicy;
    }

    /**
     * Set <p>表更新模式下，触发条件</p><p>枚举值：</p><ul><li>ALL： 所有表更新</li><li>ANY： 任一表更新</li></ul><p>默认值：ANY</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TriggerPolicy <p>表更新模式下，触发条件</p><p>枚举值：</p><ul><li>ALL： 所有表更新</li><li>ANY： 任一表更新</li></ul><p>默认值：ANY</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTriggerPolicy(String TriggerPolicy) {
        this.TriggerPolicy = TriggerPolicy;
    }

    public WorkflowTriggerConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WorkflowTriggerConfig(WorkflowTriggerConfig source) {
        if (source.TriggerMode != null) {
            this.TriggerMode = new String(source.TriggerMode);
        }
        if (source.ExtraInfo != null) {
            this.ExtraInfo = new String(source.ExtraInfo);
        }
        if (source.ScheduleTimeZone != null) {
            this.ScheduleTimeZone = new String(source.ScheduleTimeZone);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ConfigMode != null) {
            this.ConfigMode = new String(source.ConfigMode);
        }
        if (source.CycleType != null) {
            this.CycleType = new String(source.CycleType);
        }
        if (source.CrontabExpression != null) {
            this.CrontabExpression = new String(source.CrontabExpression);
        }
        if (source.TriggerId != null) {
            this.TriggerId = new String(source.TriggerId);
        }
        if (source.FileArrivalPath != null) {
            this.FileArrivalPath = new String(source.FileArrivalPath);
        }
        if (source.SchedulerStatus != null) {
            this.SchedulerStatus = new String(source.SchedulerStatus);
        }
        if (source.FileNamePattern != null) {
            this.FileNamePattern = new String(source.FileNamePattern);
        }
        if (source.Recursive != null) {
            this.Recursive = new Long(source.Recursive);
        }
        if (source.TriggerMinimumInterval != null) {
            this.TriggerMinimumInterval = new Long(source.TriggerMinimumInterval);
        }
        if (source.TriggerWaitTime != null) {
            this.TriggerWaitTime = new Long(source.TriggerWaitTime);
        }
        if (source.TriggerMinimumIntervalSecond != null) {
            this.TriggerMinimumIntervalSecond = new Long(source.TriggerMinimumIntervalSecond);
        }
        if (source.TriggerWaitTimeSecond != null) {
            this.TriggerWaitTimeSecond = new Long(source.TriggerWaitTimeSecond);
        }
        if (source.TableQualifiers != null) {
            this.TableQualifiers = new String[source.TableQualifiers.length];
            for (int i = 0; i < source.TableQualifiers.length; i++) {
                this.TableQualifiers[i] = new String(source.TableQualifiers[i]);
            }
        }
        if (source.TriggerPolicy != null) {
            this.TriggerPolicy = new String(source.TriggerPolicy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TriggerMode", this.TriggerMode);
        this.setParamSimple(map, prefix + "ExtraInfo", this.ExtraInfo);
        this.setParamSimple(map, prefix + "ScheduleTimeZone", this.ScheduleTimeZone);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ConfigMode", this.ConfigMode);
        this.setParamSimple(map, prefix + "CycleType", this.CycleType);
        this.setParamSimple(map, prefix + "CrontabExpression", this.CrontabExpression);
        this.setParamSimple(map, prefix + "TriggerId", this.TriggerId);
        this.setParamSimple(map, prefix + "FileArrivalPath", this.FileArrivalPath);
        this.setParamSimple(map, prefix + "SchedulerStatus", this.SchedulerStatus);
        this.setParamSimple(map, prefix + "FileNamePattern", this.FileNamePattern);
        this.setParamSimple(map, prefix + "Recursive", this.Recursive);
        this.setParamSimple(map, prefix + "TriggerMinimumInterval", this.TriggerMinimumInterval);
        this.setParamSimple(map, prefix + "TriggerWaitTime", this.TriggerWaitTime);
        this.setParamSimple(map, prefix + "TriggerMinimumIntervalSecond", this.TriggerMinimumIntervalSecond);
        this.setParamSimple(map, prefix + "TriggerWaitTimeSecond", this.TriggerWaitTimeSecond);
        this.setParamArraySimple(map, prefix + "TableQualifiers.", this.TableQualifiers);
        this.setParamSimple(map, prefix + "TriggerPolicy", this.TriggerPolicy);

    }
}

