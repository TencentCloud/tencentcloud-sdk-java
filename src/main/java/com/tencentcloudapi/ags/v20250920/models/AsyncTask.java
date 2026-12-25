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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AsyncTask extends AbstractModel {

    /**
    * <p>异步任务 ID。变配任务的 ID 由 ResizeSandboxInstance 接口返回。</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>异步任务类型。SANDBOX_INSTANCE_RESIZE 表示沙箱实例变配。</p>
    */
    @SerializedName("TaskType")
    @Expose
    private String TaskType;

    /**
    * <p>任务关联的资源 ID。变配任务中为沙箱实例 ID。</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>任务创建时间，采用 RFC 3339 格式，使用 UTC 时间。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>任务结束时间，采用 RFC 3339 格式，使用 UTC 时间。任务尚未结束时不返回。</p>
    */
    @SerializedName("FinishTime")
    @Expose
    private String FinishTime;

    /**
    * <p>任务失败时返回的错误码和错误描述。</p>
    */
    @SerializedName("Error")
    @Expose
    private AsyncTaskError Error;

    /**
    * <p>与任务类型对应的执行详情。沙箱实例变配任务可查看 Resize 字段。</p>
    */
    @SerializedName("Details")
    @Expose
    private AsyncTaskDetails Details;

    /**
     * Get <p>异步任务 ID。变配任务的 ID 由 ResizeSandboxInstance 接口返回。</p> 
     * @return TaskId <p>异步任务 ID。变配任务的 ID 由 ResizeSandboxInstance 接口返回。</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>异步任务 ID。变配任务的 ID 由 ResizeSandboxInstance 接口返回。</p>
     * @param TaskId <p>异步任务 ID。变配任务的 ID 由 ResizeSandboxInstance 接口返回。</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>异步任务类型。SANDBOX_INSTANCE_RESIZE 表示沙箱实例变配。</p> 
     * @return TaskType <p>异步任务类型。SANDBOX_INSTANCE_RESIZE 表示沙箱实例变配。</p>
     */
    public String getTaskType() {
        return this.TaskType;
    }

    /**
     * Set <p>异步任务类型。SANDBOX_INSTANCE_RESIZE 表示沙箱实例变配。</p>
     * @param TaskType <p>异步任务类型。SANDBOX_INSTANCE_RESIZE 表示沙箱实例变配。</p>
     */
    public void setTaskType(String TaskType) {
        this.TaskType = TaskType;
    }

    /**
     * Get <p>任务关联的资源 ID。变配任务中为沙箱实例 ID。</p> 
     * @return ResourceId <p>任务关联的资源 ID。变配任务中为沙箱实例 ID。</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>任务关联的资源 ID。变配任务中为沙箱实例 ID。</p>
     * @param ResourceId <p>任务关联的资源 ID。变配任务中为沙箱实例 ID。</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>任务创建时间，采用 RFC 3339 格式，使用 UTC 时间。</p> 
     * @return CreateTime <p>任务创建时间，采用 RFC 3339 格式，使用 UTC 时间。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>任务创建时间，采用 RFC 3339 格式，使用 UTC 时间。</p>
     * @param CreateTime <p>任务创建时间，采用 RFC 3339 格式，使用 UTC 时间。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>任务结束时间，采用 RFC 3339 格式，使用 UTC 时间。任务尚未结束时不返回。</p> 
     * @return FinishTime <p>任务结束时间，采用 RFC 3339 格式，使用 UTC 时间。任务尚未结束时不返回。</p>
     */
    public String getFinishTime() {
        return this.FinishTime;
    }

    /**
     * Set <p>任务结束时间，采用 RFC 3339 格式，使用 UTC 时间。任务尚未结束时不返回。</p>
     * @param FinishTime <p>任务结束时间，采用 RFC 3339 格式，使用 UTC 时间。任务尚未结束时不返回。</p>
     */
    public void setFinishTime(String FinishTime) {
        this.FinishTime = FinishTime;
    }

    /**
     * Get <p>任务失败时返回的错误码和错误描述。</p> 
     * @return Error <p>任务失败时返回的错误码和错误描述。</p>
     */
    public AsyncTaskError getError() {
        return this.Error;
    }

    /**
     * Set <p>任务失败时返回的错误码和错误描述。</p>
     * @param Error <p>任务失败时返回的错误码和错误描述。</p>
     */
    public void setError(AsyncTaskError Error) {
        this.Error = Error;
    }

    /**
     * Get <p>与任务类型对应的执行详情。沙箱实例变配任务可查看 Resize 字段。</p> 
     * @return Details <p>与任务类型对应的执行详情。沙箱实例变配任务可查看 Resize 字段。</p>
     */
    public AsyncTaskDetails getDetails() {
        return this.Details;
    }

    /**
     * Set <p>与任务类型对应的执行详情。沙箱实例变配任务可查看 Resize 字段。</p>
     * @param Details <p>与任务类型对应的执行详情。沙箱实例变配任务可查看 Resize 字段。</p>
     */
    public void setDetails(AsyncTaskDetails Details) {
        this.Details = Details;
    }

    public AsyncTask() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AsyncTask(AsyncTask source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskType != null) {
            this.TaskType = new String(source.TaskType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.FinishTime != null) {
            this.FinishTime = new String(source.FinishTime);
        }
        if (source.Error != null) {
            this.Error = new AsyncTaskError(source.Error);
        }
        if (source.Details != null) {
            this.Details = new AsyncTaskDetails(source.Details);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskType", this.TaskType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "FinishTime", this.FinishTime);
        this.setParamObj(map, prefix + "Error.", this.Error);
        this.setParamObj(map, prefix + "Details.", this.Details);

    }
}

