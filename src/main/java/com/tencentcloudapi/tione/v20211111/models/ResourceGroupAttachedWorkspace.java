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

public class ResourceGroupAttachedWorkspace extends AbstractModel {

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>工作空间名</p>
    */
    @SerializedName("TiProjectName")
    @Expose
    private String TiProjectName;

    /**
    * <p>资源组在当前工作空间下占用资源的任务列表</p>
    */
    @SerializedName("RunningJobs")
    @Expose
    private JobBrief [] RunningJobs;

    /**
     * Get <p>工作空间ID</p> 
     * @return TiProjectId <p>工作空间ID</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>工作空间ID</p>
     * @param TiProjectId <p>工作空间ID</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get <p>工作空间名</p> 
     * @return TiProjectName <p>工作空间名</p>
     */
    public String getTiProjectName() {
        return this.TiProjectName;
    }

    /**
     * Set <p>工作空间名</p>
     * @param TiProjectName <p>工作空间名</p>
     */
    public void setTiProjectName(String TiProjectName) {
        this.TiProjectName = TiProjectName;
    }

    /**
     * Get <p>资源组在当前工作空间下占用资源的任务列表</p> 
     * @return RunningJobs <p>资源组在当前工作空间下占用资源的任务列表</p>
     */
    public JobBrief [] getRunningJobs() {
        return this.RunningJobs;
    }

    /**
     * Set <p>资源组在当前工作空间下占用资源的任务列表</p>
     * @param RunningJobs <p>资源组在当前工作空间下占用资源的任务列表</p>
     */
    public void setRunningJobs(JobBrief [] RunningJobs) {
        this.RunningJobs = RunningJobs;
    }

    public ResourceGroupAttachedWorkspace() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourceGroupAttachedWorkspace(ResourceGroupAttachedWorkspace source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TiProjectName != null) {
            this.TiProjectName = new String(source.TiProjectName);
        }
        if (source.RunningJobs != null) {
            this.RunningJobs = new JobBrief[source.RunningJobs.length];
            for (int i = 0; i < source.RunningJobs.length; i++) {
                this.RunningJobs[i] = new JobBrief(source.RunningJobs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TiProjectName", this.TiProjectName);
        this.setParamArrayObj(map, prefix + "RunningJobs.", this.RunningJobs);

    }
}

