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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ResetWorkflowRequest extends AbstractModel {

    /**
    * <p>工作流 ID。</p>
    */
    @SerializedName("WorkflowId")
    @Expose
    private Long WorkflowId;

    /**
    * <p>工作流名称，最多128字符。同一个用户该名称唯一。</p>
    */
    @SerializedName("WorkflowName")
    @Expose
    private String WorkflowName;

    /**
    * <p>工作流绑定的触发规则，当上传视频命中该规则到该对象时即触发工作流。</p>
    */
    @SerializedName("Trigger")
    @Expose
    private WorkflowTrigger Trigger;

    /**
    * <p>视频处理的文件输出配置。不填则继承 Trigger 中的存储位置。</p>
    */
    @SerializedName("OutputStorage")
    @Expose
    private TaskOutputStorage OutputStorage;

    /**
    * <p>视频处理生成的文件输出的目标目录，必须以 / 开头和结尾，如<code>/movie/201907/</code>。<br>如果不填，表示与触发文件所在的目录一致，即<code>{inputDir}</code>。</p>
    */
    @SerializedName("OutputDir")
    @Expose
    private String OutputDir;

    /**
    * <p>视频处理类型任务参数。</p>
    */
    @SerializedName("MediaProcessTask")
    @Expose
    private MediaProcessTaskInput MediaProcessTask;

    /**
    * <p>视频内容审核类型任务参数。</p>
    */
    @SerializedName("AiContentReviewTask")
    @Expose
    private AiContentReviewTaskInput AiContentReviewTask;

    /**
    * <p>视频内容分析类型任务参数。</p>
    */
    @SerializedName("AiAnalysisTask")
    @Expose
    private AiAnalysisTaskInput AiAnalysisTask;

    /**
    * <p>视频内容识别类型任务参数。</p>
    */
    @SerializedName("AiRecognitionTask")
    @Expose
    private AiRecognitionTaskInput AiRecognitionTask;

    /**
    * <p>工作流的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
    */
    @SerializedName("TaskPriority")
    @Expose
    private Long TaskPriority;

    /**
    * <p>任务的事件通知信息，不填代表不获取事件通知。</p>
    */
    @SerializedName("TaskNotifyConfig")
    @Expose
    private TaskNotifyConfig TaskNotifyConfig;

    /**
     * Get <p>工作流 ID。</p> 
     * @return WorkflowId <p>工作流 ID。</p>
     */
    public Long getWorkflowId() {
        return this.WorkflowId;
    }

    /**
     * Set <p>工作流 ID。</p>
     * @param WorkflowId <p>工作流 ID。</p>
     */
    public void setWorkflowId(Long WorkflowId) {
        this.WorkflowId = WorkflowId;
    }

    /**
     * Get <p>工作流名称，最多128字符。同一个用户该名称唯一。</p> 
     * @return WorkflowName <p>工作流名称，最多128字符。同一个用户该名称唯一。</p>
     */
    public String getWorkflowName() {
        return this.WorkflowName;
    }

    /**
     * Set <p>工作流名称，最多128字符。同一个用户该名称唯一。</p>
     * @param WorkflowName <p>工作流名称，最多128字符。同一个用户该名称唯一。</p>
     */
    public void setWorkflowName(String WorkflowName) {
        this.WorkflowName = WorkflowName;
    }

    /**
     * Get <p>工作流绑定的触发规则，当上传视频命中该规则到该对象时即触发工作流。</p> 
     * @return Trigger <p>工作流绑定的触发规则，当上传视频命中该规则到该对象时即触发工作流。</p>
     */
    public WorkflowTrigger getTrigger() {
        return this.Trigger;
    }

    /**
     * Set <p>工作流绑定的触发规则，当上传视频命中该规则到该对象时即触发工作流。</p>
     * @param Trigger <p>工作流绑定的触发规则，当上传视频命中该规则到该对象时即触发工作流。</p>
     */
    public void setTrigger(WorkflowTrigger Trigger) {
        this.Trigger = Trigger;
    }

    /**
     * Get <p>视频处理的文件输出配置。不填则继承 Trigger 中的存储位置。</p> 
     * @return OutputStorage <p>视频处理的文件输出配置。不填则继承 Trigger 中的存储位置。</p>
     */
    public TaskOutputStorage getOutputStorage() {
        return this.OutputStorage;
    }

    /**
     * Set <p>视频处理的文件输出配置。不填则继承 Trigger 中的存储位置。</p>
     * @param OutputStorage <p>视频处理的文件输出配置。不填则继承 Trigger 中的存储位置。</p>
     */
    public void setOutputStorage(TaskOutputStorage OutputStorage) {
        this.OutputStorage = OutputStorage;
    }

    /**
     * Get <p>视频处理生成的文件输出的目标目录，必须以 / 开头和结尾，如<code>/movie/201907/</code>。<br>如果不填，表示与触发文件所在的目录一致，即<code>{inputDir}</code>。</p> 
     * @return OutputDir <p>视频处理生成的文件输出的目标目录，必须以 / 开头和结尾，如<code>/movie/201907/</code>。<br>如果不填，表示与触发文件所在的目录一致，即<code>{inputDir}</code>。</p>
     */
    public String getOutputDir() {
        return this.OutputDir;
    }

    /**
     * Set <p>视频处理生成的文件输出的目标目录，必须以 / 开头和结尾，如<code>/movie/201907/</code>。<br>如果不填，表示与触发文件所在的目录一致，即<code>{inputDir}</code>。</p>
     * @param OutputDir <p>视频处理生成的文件输出的目标目录，必须以 / 开头和结尾，如<code>/movie/201907/</code>。<br>如果不填，表示与触发文件所在的目录一致，即<code>{inputDir}</code>。</p>
     */
    public void setOutputDir(String OutputDir) {
        this.OutputDir = OutputDir;
    }

    /**
     * Get <p>视频处理类型任务参数。</p> 
     * @return MediaProcessTask <p>视频处理类型任务参数。</p>
     */
    public MediaProcessTaskInput getMediaProcessTask() {
        return this.MediaProcessTask;
    }

    /**
     * Set <p>视频处理类型任务参数。</p>
     * @param MediaProcessTask <p>视频处理类型任务参数。</p>
     */
    public void setMediaProcessTask(MediaProcessTaskInput MediaProcessTask) {
        this.MediaProcessTask = MediaProcessTask;
    }

    /**
     * Get <p>视频内容审核类型任务参数。</p> 
     * @return AiContentReviewTask <p>视频内容审核类型任务参数。</p>
     */
    public AiContentReviewTaskInput getAiContentReviewTask() {
        return this.AiContentReviewTask;
    }

    /**
     * Set <p>视频内容审核类型任务参数。</p>
     * @param AiContentReviewTask <p>视频内容审核类型任务参数。</p>
     */
    public void setAiContentReviewTask(AiContentReviewTaskInput AiContentReviewTask) {
        this.AiContentReviewTask = AiContentReviewTask;
    }

    /**
     * Get <p>视频内容分析类型任务参数。</p> 
     * @return AiAnalysisTask <p>视频内容分析类型任务参数。</p>
     */
    public AiAnalysisTaskInput getAiAnalysisTask() {
        return this.AiAnalysisTask;
    }

    /**
     * Set <p>视频内容分析类型任务参数。</p>
     * @param AiAnalysisTask <p>视频内容分析类型任务参数。</p>
     */
    public void setAiAnalysisTask(AiAnalysisTaskInput AiAnalysisTask) {
        this.AiAnalysisTask = AiAnalysisTask;
    }

    /**
     * Get <p>视频内容识别类型任务参数。</p> 
     * @return AiRecognitionTask <p>视频内容识别类型任务参数。</p>
     */
    public AiRecognitionTaskInput getAiRecognitionTask() {
        return this.AiRecognitionTask;
    }

    /**
     * Set <p>视频内容识别类型任务参数。</p>
     * @param AiRecognitionTask <p>视频内容识别类型任务参数。</p>
     */
    public void setAiRecognitionTask(AiRecognitionTaskInput AiRecognitionTask) {
        this.AiRecognitionTask = AiRecognitionTask;
    }

    /**
     * Get <p>工作流的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p> 
     * @return TaskPriority <p>工作流的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
     */
    public Long getTaskPriority() {
        return this.TaskPriority;
    }

    /**
     * Set <p>工作流的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
     * @param TaskPriority <p>工作流的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
     */
    public void setTaskPriority(Long TaskPriority) {
        this.TaskPriority = TaskPriority;
    }

    /**
     * Get <p>任务的事件通知信息，不填代表不获取事件通知。</p> 
     * @return TaskNotifyConfig <p>任务的事件通知信息，不填代表不获取事件通知。</p>
     */
    public TaskNotifyConfig getTaskNotifyConfig() {
        return this.TaskNotifyConfig;
    }

    /**
     * Set <p>任务的事件通知信息，不填代表不获取事件通知。</p>
     * @param TaskNotifyConfig <p>任务的事件通知信息，不填代表不获取事件通知。</p>
     */
    public void setTaskNotifyConfig(TaskNotifyConfig TaskNotifyConfig) {
        this.TaskNotifyConfig = TaskNotifyConfig;
    }

    public ResetWorkflowRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResetWorkflowRequest(ResetWorkflowRequest source) {
        if (source.WorkflowId != null) {
            this.WorkflowId = new Long(source.WorkflowId);
        }
        if (source.WorkflowName != null) {
            this.WorkflowName = new String(source.WorkflowName);
        }
        if (source.Trigger != null) {
            this.Trigger = new WorkflowTrigger(source.Trigger);
        }
        if (source.OutputStorage != null) {
            this.OutputStorage = new TaskOutputStorage(source.OutputStorage);
        }
        if (source.OutputDir != null) {
            this.OutputDir = new String(source.OutputDir);
        }
        if (source.MediaProcessTask != null) {
            this.MediaProcessTask = new MediaProcessTaskInput(source.MediaProcessTask);
        }
        if (source.AiContentReviewTask != null) {
            this.AiContentReviewTask = new AiContentReviewTaskInput(source.AiContentReviewTask);
        }
        if (source.AiAnalysisTask != null) {
            this.AiAnalysisTask = new AiAnalysisTaskInput(source.AiAnalysisTask);
        }
        if (source.AiRecognitionTask != null) {
            this.AiRecognitionTask = new AiRecognitionTaskInput(source.AiRecognitionTask);
        }
        if (source.TaskPriority != null) {
            this.TaskPriority = new Long(source.TaskPriority);
        }
        if (source.TaskNotifyConfig != null) {
            this.TaskNotifyConfig = new TaskNotifyConfig(source.TaskNotifyConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkflowId", this.WorkflowId);
        this.setParamSimple(map, prefix + "WorkflowName", this.WorkflowName);
        this.setParamObj(map, prefix + "Trigger.", this.Trigger);
        this.setParamObj(map, prefix + "OutputStorage.", this.OutputStorage);
        this.setParamSimple(map, prefix + "OutputDir", this.OutputDir);
        this.setParamObj(map, prefix + "MediaProcessTask.", this.MediaProcessTask);
        this.setParamObj(map, prefix + "AiContentReviewTask.", this.AiContentReviewTask);
        this.setParamObj(map, prefix + "AiAnalysisTask.", this.AiAnalysisTask);
        this.setParamObj(map, prefix + "AiRecognitionTask.", this.AiRecognitionTask);
        this.setParamSimple(map, prefix + "TaskPriority", this.TaskPriority);
        this.setParamObj(map, prefix + "TaskNotifyConfig.", this.TaskNotifyConfig);

    }
}

