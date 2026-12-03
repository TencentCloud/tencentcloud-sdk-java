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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ObjevalEvent extends AbstractModel {

    /**
    * <p>// Subject 事件主题：<br>// <code>MODEL_DEPLOYMENT</code>: 模型部署 -&gt; 列表页<br>// <code>MODEL</code>: 评测当前模型 -&gt; 结果页<br>// <code>MODEL_DATASET</code>: 评测当前数据集 -&gt; 列表页 + 结果页</p>
    */
    @SerializedName("Subject")
    @Expose
    private String Subject;

    /**
    * <p>状态</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>关于哪个模型（从 1 开始）</p>
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
    * <p>关于哪个评测集（从 1 开始）</p>
    */
    @SerializedName("DatasetIndex")
    @Expose
    private Long DatasetIndex;

    /**
    * <p>进度的总量</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>进度的已完成量</p>
    */
    @SerializedName("FinishedCount")
    @Expose
    private Long FinishedCount;

    /**
    * <p>事件开始时间</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>事件结束时间</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>已持续时长（秒）</p>
    */
    @SerializedName("DurationInSeconds")
    @Expose
    private Long DurationInSeconds;

    /**
    * <p>预估剩余时长（秒）</p>
    */
    @SerializedName("RemainingDurationInSeconds")
    @Expose
    private Long RemainingDurationInSeconds;

    /**
    * <p>评测时间附属信息</p>
    */
    @SerializedName("Attachments")
    @Expose
    private EvaluationEventAttachment [] Attachments;

    /**
    * <p>评测集</p>
    */
    @SerializedName("Dataset")
    @Expose
    private SimpleCFSConfig Dataset;

    /**
    * <p>客观评测用户自定义评测集裁判员模型打分进度</p>
    */
    @SerializedName("JudgedCount")
    @Expose
    private Long JudgedCount;

    /**
    * <p>推理失败数量</p>
    */
    @SerializedName("InferenceFailureCount")
    @Expose
    private Long InferenceFailureCount;

    /**
    * <p>打分失败数量</p>
    */
    @SerializedName("JudgingFailureCount")
    @Expose
    private Long JudgingFailureCount;

    /**
    * <p>评测运行的模式</p>
    */
    @SerializedName("JobMode")
    @Expose
    private String JobMode;

    /**
    * <p>评测相关的模型</p>
    */
    @SerializedName("Model")
    @Expose
    private EvalModel Model;

    /**
    * <p>失败原因错误码；Status 为 PENDING 时可能承载排队原因对应的错误码；空字符串表示无</p>
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * <p>失败原因；Status 为 PENDING 时可能承载排队原因；空字符串表示无</p>
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
     * Get <p>// Subject 事件主题：<br>// <code>MODEL_DEPLOYMENT</code>: 模型部署 -&gt; 列表页<br>// <code>MODEL</code>: 评测当前模型 -&gt; 结果页<br>// <code>MODEL_DATASET</code>: 评测当前数据集 -&gt; 列表页 + 结果页</p> 
     * @return Subject <p>// Subject 事件主题：<br>// <code>MODEL_DEPLOYMENT</code>: 模型部署 -&gt; 列表页<br>// <code>MODEL</code>: 评测当前模型 -&gt; 结果页<br>// <code>MODEL_DATASET</code>: 评测当前数据集 -&gt; 列表页 + 结果页</p>
     */
    public String getSubject() {
        return this.Subject;
    }

    /**
     * Set <p>// Subject 事件主题：<br>// <code>MODEL_DEPLOYMENT</code>: 模型部署 -&gt; 列表页<br>// <code>MODEL</code>: 评测当前模型 -&gt; 结果页<br>// <code>MODEL_DATASET</code>: 评测当前数据集 -&gt; 列表页 + 结果页</p>
     * @param Subject <p>// Subject 事件主题：<br>// <code>MODEL_DEPLOYMENT</code>: 模型部署 -&gt; 列表页<br>// <code>MODEL</code>: 评测当前模型 -&gt; 结果页<br>// <code>MODEL_DATASET</code>: 评测当前数据集 -&gt; 列表页 + 结果页</p>
     */
    public void setSubject(String Subject) {
        this.Subject = Subject;
    }

    /**
     * Get <p>状态</p> 
     * @return Status <p>状态</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态</p>
     * @param Status <p>状态</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>关于哪个模型（从 1 开始）</p> 
     * @return ModelIndex <p>关于哪个模型（从 1 开始）</p>
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set <p>关于哪个模型（从 1 开始）</p>
     * @param ModelIndex <p>关于哪个模型（从 1 开始）</p>
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    /**
     * Get <p>关于哪个评测集（从 1 开始）</p> 
     * @return DatasetIndex <p>关于哪个评测集（从 1 开始）</p>
     */
    public Long getDatasetIndex() {
        return this.DatasetIndex;
    }

    /**
     * Set <p>关于哪个评测集（从 1 开始）</p>
     * @param DatasetIndex <p>关于哪个评测集（从 1 开始）</p>
     */
    public void setDatasetIndex(Long DatasetIndex) {
        this.DatasetIndex = DatasetIndex;
    }

    /**
     * Get <p>进度的总量</p> 
     * @return TotalCount <p>进度的总量</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>进度的总量</p>
     * @param TotalCount <p>进度的总量</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>进度的已完成量</p> 
     * @return FinishedCount <p>进度的已完成量</p>
     */
    public Long getFinishedCount() {
        return this.FinishedCount;
    }

    /**
     * Set <p>进度的已完成量</p>
     * @param FinishedCount <p>进度的已完成量</p>
     */
    public void setFinishedCount(Long FinishedCount) {
        this.FinishedCount = FinishedCount;
    }

    /**
     * Get <p>事件开始时间</p> 
     * @return StartTime <p>事件开始时间</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>事件开始时间</p>
     * @param StartTime <p>事件开始时间</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>事件结束时间</p> 
     * @return EndTime <p>事件结束时间</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>事件结束时间</p>
     * @param EndTime <p>事件结束时间</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>已持续时长（秒）</p> 
     * @return DurationInSeconds <p>已持续时长（秒）</p>
     */
    public Long getDurationInSeconds() {
        return this.DurationInSeconds;
    }

    /**
     * Set <p>已持续时长（秒）</p>
     * @param DurationInSeconds <p>已持续时长（秒）</p>
     */
    public void setDurationInSeconds(Long DurationInSeconds) {
        this.DurationInSeconds = DurationInSeconds;
    }

    /**
     * Get <p>预估剩余时长（秒）</p> 
     * @return RemainingDurationInSeconds <p>预估剩余时长（秒）</p>
     */
    public Long getRemainingDurationInSeconds() {
        return this.RemainingDurationInSeconds;
    }

    /**
     * Set <p>预估剩余时长（秒）</p>
     * @param RemainingDurationInSeconds <p>预估剩余时长（秒）</p>
     */
    public void setRemainingDurationInSeconds(Long RemainingDurationInSeconds) {
        this.RemainingDurationInSeconds = RemainingDurationInSeconds;
    }

    /**
     * Get <p>评测时间附属信息</p> 
     * @return Attachments <p>评测时间附属信息</p>
     */
    public EvaluationEventAttachment [] getAttachments() {
        return this.Attachments;
    }

    /**
     * Set <p>评测时间附属信息</p>
     * @param Attachments <p>评测时间附属信息</p>
     */
    public void setAttachments(EvaluationEventAttachment [] Attachments) {
        this.Attachments = Attachments;
    }

    /**
     * Get <p>评测集</p> 
     * @return Dataset <p>评测集</p>
     */
    public SimpleCFSConfig getDataset() {
        return this.Dataset;
    }

    /**
     * Set <p>评测集</p>
     * @param Dataset <p>评测集</p>
     */
    public void setDataset(SimpleCFSConfig Dataset) {
        this.Dataset = Dataset;
    }

    /**
     * Get <p>客观评测用户自定义评测集裁判员模型打分进度</p> 
     * @return JudgedCount <p>客观评测用户自定义评测集裁判员模型打分进度</p>
     */
    public Long getJudgedCount() {
        return this.JudgedCount;
    }

    /**
     * Set <p>客观评测用户自定义评测集裁判员模型打分进度</p>
     * @param JudgedCount <p>客观评测用户自定义评测集裁判员模型打分进度</p>
     */
    public void setJudgedCount(Long JudgedCount) {
        this.JudgedCount = JudgedCount;
    }

    /**
     * Get <p>推理失败数量</p> 
     * @return InferenceFailureCount <p>推理失败数量</p>
     */
    public Long getInferenceFailureCount() {
        return this.InferenceFailureCount;
    }

    /**
     * Set <p>推理失败数量</p>
     * @param InferenceFailureCount <p>推理失败数量</p>
     */
    public void setInferenceFailureCount(Long InferenceFailureCount) {
        this.InferenceFailureCount = InferenceFailureCount;
    }

    /**
     * Get <p>打分失败数量</p> 
     * @return JudgingFailureCount <p>打分失败数量</p>
     */
    public Long getJudgingFailureCount() {
        return this.JudgingFailureCount;
    }

    /**
     * Set <p>打分失败数量</p>
     * @param JudgingFailureCount <p>打分失败数量</p>
     */
    public void setJudgingFailureCount(Long JudgingFailureCount) {
        this.JudgingFailureCount = JudgingFailureCount;
    }

    /**
     * Get <p>评测运行的模式</p> 
     * @return JobMode <p>评测运行的模式</p>
     */
    public String getJobMode() {
        return this.JobMode;
    }

    /**
     * Set <p>评测运行的模式</p>
     * @param JobMode <p>评测运行的模式</p>
     */
    public void setJobMode(String JobMode) {
        this.JobMode = JobMode;
    }

    /**
     * Get <p>评测相关的模型</p> 
     * @return Model <p>评测相关的模型</p>
     */
    public EvalModel getModel() {
        return this.Model;
    }

    /**
     * Set <p>评测相关的模型</p>
     * @param Model <p>评测相关的模型</p>
     */
    public void setModel(EvalModel Model) {
        this.Model = Model;
    }

    /**
     * Get <p>失败原因错误码；Status 为 PENDING 时可能承载排队原因对应的错误码；空字符串表示无</p> 
     * @return FailureCode <p>失败原因错误码；Status 为 PENDING 时可能承载排队原因对应的错误码；空字符串表示无</p>
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set <p>失败原因错误码；Status 为 PENDING 时可能承载排队原因对应的错误码；空字符串表示无</p>
     * @param FailureCode <p>失败原因错误码；Status 为 PENDING 时可能承载排队原因对应的错误码；空字符串表示无</p>
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get <p>失败原因；Status 为 PENDING 时可能承载排队原因；空字符串表示无</p> 
     * @return FailureReason <p>失败原因；Status 为 PENDING 时可能承载排队原因；空字符串表示无</p>
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set <p>失败原因；Status 为 PENDING 时可能承载排队原因；空字符串表示无</p>
     * @param FailureReason <p>失败原因；Status 为 PENDING 时可能承载排队原因；空字符串表示无</p>
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    public ObjevalEvent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObjevalEvent(ObjevalEvent source) {
        if (source.Subject != null) {
            this.Subject = new String(source.Subject);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
        if (source.DatasetIndex != null) {
            this.DatasetIndex = new Long(source.DatasetIndex);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.FinishedCount != null) {
            this.FinishedCount = new Long(source.FinishedCount);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.DurationInSeconds != null) {
            this.DurationInSeconds = new Long(source.DurationInSeconds);
        }
        if (source.RemainingDurationInSeconds != null) {
            this.RemainingDurationInSeconds = new Long(source.RemainingDurationInSeconds);
        }
        if (source.Attachments != null) {
            this.Attachments = new EvaluationEventAttachment[source.Attachments.length];
            for (int i = 0; i < source.Attachments.length; i++) {
                this.Attachments[i] = new EvaluationEventAttachment(source.Attachments[i]);
            }
        }
        if (source.Dataset != null) {
            this.Dataset = new SimpleCFSConfig(source.Dataset);
        }
        if (source.JudgedCount != null) {
            this.JudgedCount = new Long(source.JudgedCount);
        }
        if (source.InferenceFailureCount != null) {
            this.InferenceFailureCount = new Long(source.InferenceFailureCount);
        }
        if (source.JudgingFailureCount != null) {
            this.JudgingFailureCount = new Long(source.JudgingFailureCount);
        }
        if (source.JobMode != null) {
            this.JobMode = new String(source.JobMode);
        }
        if (source.Model != null) {
            this.Model = new EvalModel(source.Model);
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Subject", this.Subject);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);
        this.setParamSimple(map, prefix + "DatasetIndex", this.DatasetIndex);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "FinishedCount", this.FinishedCount);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "DurationInSeconds", this.DurationInSeconds);
        this.setParamSimple(map, prefix + "RemainingDurationInSeconds", this.RemainingDurationInSeconds);
        this.setParamArrayObj(map, prefix + "Attachments.", this.Attachments);
        this.setParamObj(map, prefix + "Dataset.", this.Dataset);
        this.setParamSimple(map, prefix + "JudgedCount", this.JudgedCount);
        this.setParamSimple(map, prefix + "InferenceFailureCount", this.InferenceFailureCount);
        this.setParamSimple(map, prefix + "JudgingFailureCount", this.JudgingFailureCount);
        this.setParamSimple(map, prefix + "JobMode", this.JobMode);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);

    }
}

