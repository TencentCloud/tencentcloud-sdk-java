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

public class YamlOpRsp extends AbstractModel {

    /**
    * <p>成功</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>消息</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>汇总</p>
    */
    @SerializedName("Summary")
    @Expose
    private YamlSummary Summary;

    /**
    * <p>模型</p>
    */
    @SerializedName("Model")
    @Expose
    private YamlDetail Model;

    /**
    * <p>维度</p>
    */
    @SerializedName("Dimensions")
    @Expose
    private YamlDetail [] Dimensions;

    /**
    * <p>指标</p>
    */
    @SerializedName("Metrics")
    @Expose
    private YamlDetail [] Metrics;

    /**
    * <p>模型操作结果列表（YAML 用 models 数组写法时回填；YAML 用 model 单数写法时该字段为空，请读 Model）。model 与 models 在同一 YAML 内互斥；多 models 允许同时携带 metrics（通过 model_ref 归属）/ dimensions（与 model 解耦）</p>
    */
    @SerializedName("Models")
    @Expose
    private YamlDetail [] Models;

    /**
    * <p>实体操作结果列表（YAML 用 entities 数组写法时回填；YAML 用 entity 单数写法时该字段为空）。entity 与 entities 在同一 YAML 内互斥，不会同时出现</p>
    */
    @SerializedName("Entities")
    @Expose
    private YamlDetail [] Entities;

    /**
    * <p>异步任务ID(Async=true时返回,同步为0)</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>任务状态 PENDING/RUNNING/SUCCESS/FAILED</p>
    */
    @SerializedName("TaskStatus")
    @Expose
    private String TaskStatus;

    /**
    * <p>错误摘要(仅FAILED时非空)</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>Force级联下线时因无权限等原因被跳过下线的对象明细（design §3.6）。整体仍Success，这些对象未下线并在此逐项列出（含可读Reason）。同步/预算内异步等价响应均回填此字段。</p>
    */
    @SerializedName("SkippedOfflineItems")
    @Expose
    private SemanticSkippedOfflineItem [] SkippedOfflineItems;

    /**
     * Get <p>成功</p> 
     * @return Success <p>成功</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>成功</p>
     * @param Success <p>成功</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>消息</p> 
     * @return Message <p>消息</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>消息</p>
     * @param Message <p>消息</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>汇总</p> 
     * @return Summary <p>汇总</p>
     */
    public YamlSummary getSummary() {
        return this.Summary;
    }

    /**
     * Set <p>汇总</p>
     * @param Summary <p>汇总</p>
     */
    public void setSummary(YamlSummary Summary) {
        this.Summary = Summary;
    }

    /**
     * Get <p>模型</p> 
     * @return Model <p>模型</p>
     */
    public YamlDetail getModel() {
        return this.Model;
    }

    /**
     * Set <p>模型</p>
     * @param Model <p>模型</p>
     */
    public void setModel(YamlDetail Model) {
        this.Model = Model;
    }

    /**
     * Get <p>维度</p> 
     * @return Dimensions <p>维度</p>
     */
    public YamlDetail [] getDimensions() {
        return this.Dimensions;
    }

    /**
     * Set <p>维度</p>
     * @param Dimensions <p>维度</p>
     */
    public void setDimensions(YamlDetail [] Dimensions) {
        this.Dimensions = Dimensions;
    }

    /**
     * Get <p>指标</p> 
     * @return Metrics <p>指标</p>
     */
    public YamlDetail [] getMetrics() {
        return this.Metrics;
    }

    /**
     * Set <p>指标</p>
     * @param Metrics <p>指标</p>
     */
    public void setMetrics(YamlDetail [] Metrics) {
        this.Metrics = Metrics;
    }

    /**
     * Get <p>模型操作结果列表（YAML 用 models 数组写法时回填；YAML 用 model 单数写法时该字段为空，请读 Model）。model 与 models 在同一 YAML 内互斥；多 models 允许同时携带 metrics（通过 model_ref 归属）/ dimensions（与 model 解耦）</p> 
     * @return Models <p>模型操作结果列表（YAML 用 models 数组写法时回填；YAML 用 model 单数写法时该字段为空，请读 Model）。model 与 models 在同一 YAML 内互斥；多 models 允许同时携带 metrics（通过 model_ref 归属）/ dimensions（与 model 解耦）</p>
     */
    public YamlDetail [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>模型操作结果列表（YAML 用 models 数组写法时回填；YAML 用 model 单数写法时该字段为空，请读 Model）。model 与 models 在同一 YAML 内互斥；多 models 允许同时携带 metrics（通过 model_ref 归属）/ dimensions（与 model 解耦）</p>
     * @param Models <p>模型操作结果列表（YAML 用 models 数组写法时回填；YAML 用 model 单数写法时该字段为空，请读 Model）。model 与 models 在同一 YAML 内互斥；多 models 允许同时携带 metrics（通过 model_ref 归属）/ dimensions（与 model 解耦）</p>
     */
    public void setModels(YamlDetail [] Models) {
        this.Models = Models;
    }

    /**
     * Get <p>实体操作结果列表（YAML 用 entities 数组写法时回填；YAML 用 entity 单数写法时该字段为空）。entity 与 entities 在同一 YAML 内互斥，不会同时出现</p> 
     * @return Entities <p>实体操作结果列表（YAML 用 entities 数组写法时回填；YAML 用 entity 单数写法时该字段为空）。entity 与 entities 在同一 YAML 内互斥，不会同时出现</p>
     */
    public YamlDetail [] getEntities() {
        return this.Entities;
    }

    /**
     * Set <p>实体操作结果列表（YAML 用 entities 数组写法时回填；YAML 用 entity 单数写法时该字段为空）。entity 与 entities 在同一 YAML 内互斥，不会同时出现</p>
     * @param Entities <p>实体操作结果列表（YAML 用 entities 数组写法时回填；YAML 用 entity 单数写法时该字段为空）。entity 与 entities 在同一 YAML 内互斥，不会同时出现</p>
     */
    public void setEntities(YamlDetail [] Entities) {
        this.Entities = Entities;
    }

    /**
     * Get <p>异步任务ID(Async=true时返回,同步为0)</p> 
     * @return TaskId <p>异步任务ID(Async=true时返回,同步为0)</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>异步任务ID(Async=true时返回,同步为0)</p>
     * @param TaskId <p>异步任务ID(Async=true时返回,同步为0)</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>任务状态 PENDING/RUNNING/SUCCESS/FAILED</p> 
     * @return TaskStatus <p>任务状态 PENDING/RUNNING/SUCCESS/FAILED</p>
     */
    public String getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>任务状态 PENDING/RUNNING/SUCCESS/FAILED</p>
     * @param TaskStatus <p>任务状态 PENDING/RUNNING/SUCCESS/FAILED</p>
     */
    public void setTaskStatus(String TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>错误摘要(仅FAILED时非空)</p> 
     * @return ErrorMessage <p>错误摘要(仅FAILED时非空)</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>错误摘要(仅FAILED时非空)</p>
     * @param ErrorMessage <p>错误摘要(仅FAILED时非空)</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>Force级联下线时因无权限等原因被跳过下线的对象明细（design §3.6）。整体仍Success，这些对象未下线并在此逐项列出（含可读Reason）。同步/预算内异步等价响应均回填此字段。</p> 
     * @return SkippedOfflineItems <p>Force级联下线时因无权限等原因被跳过下线的对象明细（design §3.6）。整体仍Success，这些对象未下线并在此逐项列出（含可读Reason）。同步/预算内异步等价响应均回填此字段。</p>
     */
    public SemanticSkippedOfflineItem [] getSkippedOfflineItems() {
        return this.SkippedOfflineItems;
    }

    /**
     * Set <p>Force级联下线时因无权限等原因被跳过下线的对象明细（design §3.6）。整体仍Success，这些对象未下线并在此逐项列出（含可读Reason）。同步/预算内异步等价响应均回填此字段。</p>
     * @param SkippedOfflineItems <p>Force级联下线时因无权限等原因被跳过下线的对象明细（design §3.6）。整体仍Success，这些对象未下线并在此逐项列出（含可读Reason）。同步/预算内异步等价响应均回填此字段。</p>
     */
    public void setSkippedOfflineItems(SemanticSkippedOfflineItem [] SkippedOfflineItems) {
        this.SkippedOfflineItems = SkippedOfflineItems;
    }

    public YamlOpRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public YamlOpRsp(YamlOpRsp source) {
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Summary != null) {
            this.Summary = new YamlSummary(source.Summary);
        }
        if (source.Model != null) {
            this.Model = new YamlDetail(source.Model);
        }
        if (source.Dimensions != null) {
            this.Dimensions = new YamlDetail[source.Dimensions.length];
            for (int i = 0; i < source.Dimensions.length; i++) {
                this.Dimensions[i] = new YamlDetail(source.Dimensions[i]);
            }
        }
        if (source.Metrics != null) {
            this.Metrics = new YamlDetail[source.Metrics.length];
            for (int i = 0; i < source.Metrics.length; i++) {
                this.Metrics[i] = new YamlDetail(source.Metrics[i]);
            }
        }
        if (source.Models != null) {
            this.Models = new YamlDetail[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new YamlDetail(source.Models[i]);
            }
        }
        if (source.Entities != null) {
            this.Entities = new YamlDetail[source.Entities.length];
            for (int i = 0; i < source.Entities.length; i++) {
                this.Entities[i] = new YamlDetail(source.Entities[i]);
            }
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskStatus != null) {
            this.TaskStatus = new String(source.TaskStatus);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.SkippedOfflineItems != null) {
            this.SkippedOfflineItems = new SemanticSkippedOfflineItem[source.SkippedOfflineItems.length];
            for (int i = 0; i < source.SkippedOfflineItems.length; i++) {
                this.SkippedOfflineItems[i] = new SemanticSkippedOfflineItem(source.SkippedOfflineItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamObj(map, prefix + "Summary.", this.Summary);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamArrayObj(map, prefix + "Dimensions.", this.Dimensions);
        this.setParamArrayObj(map, prefix + "Metrics.", this.Metrics);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamArrayObj(map, prefix + "Entities.", this.Entities);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamArrayObj(map, prefix + "SkippedOfflineItems.", this.SkippedOfflineItems);

    }
}

