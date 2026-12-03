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

public class UpdateScheduledTaskRequest extends AbstractModel {

    /**
    * <p>工作空间 ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>定时任务唯一标识</p>
    */
    @SerializedName("ScheduledTaskId")
    @Expose
    private String ScheduledTaskId;

    /**
    * <p>本次编辑新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；只需传本次新增的文件，历史文件已在沙箱中无需重传。</p>
    */
    @SerializedName("Files")
    @Expose
    private ScheduledTaskFile [] Files;

    /**
     * Get <p>工作空间 ID</p> 
     * @return WorkspaceId <p>工作空间 ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间 ID</p>
     * @param WorkspaceId <p>工作空间 ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>定时任务唯一标识</p> 
     * @return ScheduledTaskId <p>定时任务唯一标识</p>
     */
    public String getScheduledTaskId() {
        return this.ScheduledTaskId;
    }

    /**
     * Set <p>定时任务唯一标识</p>
     * @param ScheduledTaskId <p>定时任务唯一标识</p>
     */
    public void setScheduledTaskId(String ScheduledTaskId) {
        this.ScheduledTaskId = ScheduledTaskId;
    }

    /**
     * Get <p>本次编辑新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；只需传本次新增的文件，历史文件已在沙箱中无需重传。</p> 
     * @return Files <p>本次编辑新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；只需传本次新增的文件，历史文件已在沙箱中无需重传。</p>
     */
    public ScheduledTaskFile [] getFiles() {
        return this.Files;
    }

    /**
     * Set <p>本次编辑新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；只需传本次新增的文件，历史文件已在沙箱中无需重传。</p>
     * @param Files <p>本次编辑新上传的文件列表，在 Prompt 中通过占位符 [file:FileId/Name] 引用；只需传本次新增的文件，历史文件已在沙箱中无需重传。</p>
     */
    public void setFiles(ScheduledTaskFile [] Files) {
        this.Files = Files;
    }

    public UpdateScheduledTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateScheduledTaskRequest(UpdateScheduledTaskRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ScheduledTaskId != null) {
            this.ScheduledTaskId = new String(source.ScheduledTaskId);
        }
        if (source.Files != null) {
            this.Files = new ScheduledTaskFile[source.Files.length];
            for (int i = 0; i < source.Files.length; i++) {
                this.Files[i] = new ScheduledTaskFile(source.Files[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "ScheduledTaskId", this.ScheduledTaskId);
        this.setParamArrayObj(map, prefix + "Files.", this.Files);

    }
}

