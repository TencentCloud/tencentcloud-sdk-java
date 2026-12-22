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

public class CreateScheduledTaskRequest extends AbstractModel {

    /**
    * <p>工作空间 ID（通过listWorkSpaces接口获取）</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>任务名称，最大 256 字符</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>六段 cron 表达式</p>
    */
    @SerializedName("Schedule")
    @Expose
    private String Schedule;

    /**
    * <p>会话类型：1=数据分析，2=数据工程</p>
    */
    @SerializedName("SessionType")
    @Expose
    private Long SessionType;

    /**
    * <p>调度类型：1=每天，2=间隔，3=单次</p>
    */
    @SerializedName("ScheduleType")
    @Expose
    private Long ScheduleType;

    /**
    * <p>任务提示词（与 Prompts 二选一——结构化块模式下可不传本字段）</p><p>任务提示词</p>
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * <p>分析空间 ID（可选，含数据分析任务；通过 listAnalysisSpaces 接口获取）。不传时，执行前由后端默认创建隐藏智能体；传了则必须是当前工作空间下存在的分析空间</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>技能 ID 列表（通过listCustomSkills接口获取）</p>
    */
    @SerializedName("SkillIds")
    @Expose
    private String SkillIds;

    /**
    * <p>模型 ID（通过listAIModels接口获取）</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>mcpid列表（mcpconnectionid），通过listMcpConnectors接口获取</p>
    */
    @SerializedName("MCPIds")
    @Expose
    private String MCPIds;

    /**
    * <p>本次新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；创建时一次性写入任务沙箱 /root/uploads/{FileId}/{Name}，不落库。</p>
    */
    @SerializedName("Files")
    @Expose
    private ScheduledTaskFile [] Files;

    /**
    * <p>标准时区，如 <code>Asia/Shanghai</code></p>
    */
    @SerializedName("Timezone")
    @Expose
    private String Timezone;

    /**
    * <p>是否开启失败告警</p>
    */
    @SerializedName("AlarmEnabled")
    @Expose
    private Boolean AlarmEnabled;

    /**
    * <p>告警渠道</p><p>参数格式：<code>AlarmEnabled=true</code> 时必填且必须是合法 JSON 数组（元素含 <code>notificationId</code>），≤512 字符</p>
    */
    @SerializedName("AlarmChannels")
    @Expose
    private String AlarmChannels;

    /**
    * <p>结构化提示词块（与 ChatDataClaw prompt[] 对齐；与 Prompt 互斥，同传报错；文件类块的临时 URL 不可持久化，按 Name 与 Files 匹配转稳定引用）</p>
    */
    @SerializedName("Prompts")
    @Expose
    private ScheduledTaskPromptBlock [] Prompts;

    /**
    * <p>模板 Tags，英文逗号分隔，整体最多 256 字符；不传表示无标签。</p>
    */
    @SerializedName("Tags")
    @Expose
    private String Tags;

    /**
     * Get <p>工作空间 ID（通过listWorkSpaces接口获取）</p> 
     * @return WorkspaceId <p>工作空间 ID（通过listWorkSpaces接口获取）</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间 ID（通过listWorkSpaces接口获取）</p>
     * @param WorkspaceId <p>工作空间 ID（通过listWorkSpaces接口获取）</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>任务名称，最大 256 字符</p> 
     * @return Name <p>任务名称，最大 256 字符</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>任务名称，最大 256 字符</p>
     * @param Name <p>任务名称，最大 256 字符</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>六段 cron 表达式</p> 
     * @return Schedule <p>六段 cron 表达式</p>
     */
    public String getSchedule() {
        return this.Schedule;
    }

    /**
     * Set <p>六段 cron 表达式</p>
     * @param Schedule <p>六段 cron 表达式</p>
     */
    public void setSchedule(String Schedule) {
        this.Schedule = Schedule;
    }

    /**
     * Get <p>会话类型：1=数据分析，2=数据工程</p> 
     * @return SessionType <p>会话类型：1=数据分析，2=数据工程</p>
     */
    public Long getSessionType() {
        return this.SessionType;
    }

    /**
     * Set <p>会话类型：1=数据分析，2=数据工程</p>
     * @param SessionType <p>会话类型：1=数据分析，2=数据工程</p>
     */
    public void setSessionType(Long SessionType) {
        this.SessionType = SessionType;
    }

    /**
     * Get <p>调度类型：1=每天，2=间隔，3=单次</p> 
     * @return ScheduleType <p>调度类型：1=每天，2=间隔，3=单次</p>
     */
    public Long getScheduleType() {
        return this.ScheduleType;
    }

    /**
     * Set <p>调度类型：1=每天，2=间隔，3=单次</p>
     * @param ScheduleType <p>调度类型：1=每天，2=间隔，3=单次</p>
     */
    public void setScheduleType(Long ScheduleType) {
        this.ScheduleType = ScheduleType;
    }

    /**
     * Get <p>任务提示词（与 Prompts 二选一——结构化块模式下可不传本字段）</p><p>任务提示词</p> 
     * @return Prompt <p>任务提示词（与 Prompts 二选一——结构化块模式下可不传本字段）</p><p>任务提示词</p>
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set <p>任务提示词（与 Prompts 二选一——结构化块模式下可不传本字段）</p><p>任务提示词</p>
     * @param Prompt <p>任务提示词（与 Prompts 二选一——结构化块模式下可不传本字段）</p><p>任务提示词</p>
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get <p>分析空间 ID（可选，含数据分析任务；通过 listAnalysisSpaces 接口获取）。不传时，执行前由后端默认创建隐藏智能体；传了则必须是当前工作空间下存在的分析空间</p> 
     * @return AnalysisSpaceId <p>分析空间 ID（可选，含数据分析任务；通过 listAnalysisSpaces 接口获取）。不传时，执行前由后端默认创建隐藏智能体；传了则必须是当前工作空间下存在的分析空间</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>分析空间 ID（可选，含数据分析任务；通过 listAnalysisSpaces 接口获取）。不传时，执行前由后端默认创建隐藏智能体；传了则必须是当前工作空间下存在的分析空间</p>
     * @param AnalysisSpaceId <p>分析空间 ID（可选，含数据分析任务；通过 listAnalysisSpaces 接口获取）。不传时，执行前由后端默认创建隐藏智能体；传了则必须是当前工作空间下存在的分析空间</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>技能 ID 列表（通过listCustomSkills接口获取）</p> 
     * @return SkillIds <p>技能 ID 列表（通过listCustomSkills接口获取）</p>
     */
    public String getSkillIds() {
        return this.SkillIds;
    }

    /**
     * Set <p>技能 ID 列表（通过listCustomSkills接口获取）</p>
     * @param SkillIds <p>技能 ID 列表（通过listCustomSkills接口获取）</p>
     */
    public void setSkillIds(String SkillIds) {
        this.SkillIds = SkillIds;
    }

    /**
     * Get <p>模型 ID（通过listAIModels接口获取）</p> 
     * @return ModelId <p>模型 ID（通过listAIModels接口获取）</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>模型 ID（通过listAIModels接口获取）</p>
     * @param ModelId <p>模型 ID（通过listAIModels接口获取）</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p> 
     * @return StartTime <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
     * @param StartTime <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p> 
     * @return EndTime <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
     * @param EndTime <p>上海时区本地零点的毫秒时间戳字符串；0 表示不传</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>mcpid列表（mcpconnectionid），通过listMcpConnectors接口获取</p> 
     * @return MCPIds <p>mcpid列表（mcpconnectionid），通过listMcpConnectors接口获取</p>
     */
    public String getMCPIds() {
        return this.MCPIds;
    }

    /**
     * Set <p>mcpid列表（mcpconnectionid），通过listMcpConnectors接口获取</p>
     * @param MCPIds <p>mcpid列表（mcpconnectionid），通过listMcpConnectors接口获取</p>
     */
    public void setMCPIds(String MCPIds) {
        this.MCPIds = MCPIds;
    }

    /**
     * Get <p>本次新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；创建时一次性写入任务沙箱 /root/uploads/{FileId}/{Name}，不落库。</p> 
     * @return Files <p>本次新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；创建时一次性写入任务沙箱 /root/uploads/{FileId}/{Name}，不落库。</p>
     */
    public ScheduledTaskFile [] getFiles() {
        return this.Files;
    }

    /**
     * Set <p>本次新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；创建时一次性写入任务沙箱 /root/uploads/{FileId}/{Name}，不落库。</p>
     * @param Files <p>本次新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；创建时一次性写入任务沙箱 /root/uploads/{FileId}/{Name}，不落库。</p>
     */
    public void setFiles(ScheduledTaskFile [] Files) {
        this.Files = Files;
    }

    /**
     * Get <p>标准时区，如 <code>Asia/Shanghai</code></p> 
     * @return Timezone <p>标准时区，如 <code>Asia/Shanghai</code></p>
     */
    public String getTimezone() {
        return this.Timezone;
    }

    /**
     * Set <p>标准时区，如 <code>Asia/Shanghai</code></p>
     * @param Timezone <p>标准时区，如 <code>Asia/Shanghai</code></p>
     */
    public void setTimezone(String Timezone) {
        this.Timezone = Timezone;
    }

    /**
     * Get <p>是否开启失败告警</p> 
     * @return AlarmEnabled <p>是否开启失败告警</p>
     */
    public Boolean getAlarmEnabled() {
        return this.AlarmEnabled;
    }

    /**
     * Set <p>是否开启失败告警</p>
     * @param AlarmEnabled <p>是否开启失败告警</p>
     */
    public void setAlarmEnabled(Boolean AlarmEnabled) {
        this.AlarmEnabled = AlarmEnabled;
    }

    /**
     * Get <p>告警渠道</p><p>参数格式：<code>AlarmEnabled=true</code> 时必填且必须是合法 JSON 数组（元素含 <code>notificationId</code>），≤512 字符</p> 
     * @return AlarmChannels <p>告警渠道</p><p>参数格式：<code>AlarmEnabled=true</code> 时必填且必须是合法 JSON 数组（元素含 <code>notificationId</code>），≤512 字符</p>
     */
    public String getAlarmChannels() {
        return this.AlarmChannels;
    }

    /**
     * Set <p>告警渠道</p><p>参数格式：<code>AlarmEnabled=true</code> 时必填且必须是合法 JSON 数组（元素含 <code>notificationId</code>），≤512 字符</p>
     * @param AlarmChannels <p>告警渠道</p><p>参数格式：<code>AlarmEnabled=true</code> 时必填且必须是合法 JSON 数组（元素含 <code>notificationId</code>），≤512 字符</p>
     */
    public void setAlarmChannels(String AlarmChannels) {
        this.AlarmChannels = AlarmChannels;
    }

    /**
     * Get <p>结构化提示词块（与 ChatDataClaw prompt[] 对齐；与 Prompt 互斥，同传报错；文件类块的临时 URL 不可持久化，按 Name 与 Files 匹配转稳定引用）</p> 
     * @return Prompts <p>结构化提示词块（与 ChatDataClaw prompt[] 对齐；与 Prompt 互斥，同传报错；文件类块的临时 URL 不可持久化，按 Name 与 Files 匹配转稳定引用）</p>
     */
    public ScheduledTaskPromptBlock [] getPrompts() {
        return this.Prompts;
    }

    /**
     * Set <p>结构化提示词块（与 ChatDataClaw prompt[] 对齐；与 Prompt 互斥，同传报错；文件类块的临时 URL 不可持久化，按 Name 与 Files 匹配转稳定引用）</p>
     * @param Prompts <p>结构化提示词块（与 ChatDataClaw prompt[] 对齐；与 Prompt 互斥，同传报错；文件类块的临时 URL 不可持久化，按 Name 与 Files 匹配转稳定引用）</p>
     */
    public void setPrompts(ScheduledTaskPromptBlock [] Prompts) {
        this.Prompts = Prompts;
    }

    /**
     * Get <p>模板 Tags，英文逗号分隔，整体最多 256 字符；不传表示无标签。</p> 
     * @return Tags <p>模板 Tags，英文逗号分隔，整体最多 256 字符；不传表示无标签。</p>
     */
    public String getTags() {
        return this.Tags;
    }

    /**
     * Set <p>模板 Tags，英文逗号分隔，整体最多 256 字符；不传表示无标签。</p>
     * @param Tags <p>模板 Tags，英文逗号分隔，整体最多 256 字符；不传表示无标签。</p>
     */
    public void setTags(String Tags) {
        this.Tags = Tags;
    }

    public CreateScheduledTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateScheduledTaskRequest(CreateScheduledTaskRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Schedule != null) {
            this.Schedule = new String(source.Schedule);
        }
        if (source.SessionType != null) {
            this.SessionType = new Long(source.SessionType);
        }
        if (source.ScheduleType != null) {
            this.ScheduleType = new Long(source.ScheduleType);
        }
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.SkillIds != null) {
            this.SkillIds = new String(source.SkillIds);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.MCPIds != null) {
            this.MCPIds = new String(source.MCPIds);
        }
        if (source.Files != null) {
            this.Files = new ScheduledTaskFile[source.Files.length];
            for (int i = 0; i < source.Files.length; i++) {
                this.Files[i] = new ScheduledTaskFile(source.Files[i]);
            }
        }
        if (source.Timezone != null) {
            this.Timezone = new String(source.Timezone);
        }
        if (source.AlarmEnabled != null) {
            this.AlarmEnabled = new Boolean(source.AlarmEnabled);
        }
        if (source.AlarmChannels != null) {
            this.AlarmChannels = new String(source.AlarmChannels);
        }
        if (source.Prompts != null) {
            this.Prompts = new ScheduledTaskPromptBlock[source.Prompts.length];
            for (int i = 0; i < source.Prompts.length; i++) {
                this.Prompts[i] = new ScheduledTaskPromptBlock(source.Prompts[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new String(source.Tags);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Schedule", this.Schedule);
        this.setParamSimple(map, prefix + "SessionType", this.SessionType);
        this.setParamSimple(map, prefix + "ScheduleType", this.ScheduleType);
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "SkillIds", this.SkillIds);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "MCPIds", this.MCPIds);
        this.setParamArrayObj(map, prefix + "Files.", this.Files);
        this.setParamSimple(map, prefix + "Timezone", this.Timezone);
        this.setParamSimple(map, prefix + "AlarmEnabled", this.AlarmEnabled);
        this.setParamSimple(map, prefix + "AlarmChannels", this.AlarmChannels);
        this.setParamArrayObj(map, prefix + "Prompts.", this.Prompts);
        this.setParamSimple(map, prefix + "Tags", this.Tags);

    }
}

