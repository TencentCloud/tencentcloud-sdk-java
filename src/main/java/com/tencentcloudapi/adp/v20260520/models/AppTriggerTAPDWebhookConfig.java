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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AppTriggerTAPDWebhookConfig extends AbstractModel {

    /**
    * <p>监听的 TAPD 事件标识，原值传递，1 至 20 个，如 story::create、bug::update。</p>
    */
    @SerializedName("EventList")
    @Expose
    private String [] EventList;

    /**
    * <p>TAPD 项目 ID，不能为空。</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>项目名称</p>
    */
    @SerializedName("ProjectName")
    @Expose
    private String ProjectName;

    /**
     * Get <p>监听的 TAPD 事件标识，原值传递，1 至 20 个，如 story::create、bug::update。</p> 
     * @return EventList <p>监听的 TAPD 事件标识，原值传递，1 至 20 个，如 story::create、bug::update。</p>
     */
    public String [] getEventList() {
        return this.EventList;
    }

    /**
     * Set <p>监听的 TAPD 事件标识，原值传递，1 至 20 个，如 story::create、bug::update。</p>
     * @param EventList <p>监听的 TAPD 事件标识，原值传递，1 至 20 个，如 story::create、bug::update。</p>
     */
    public void setEventList(String [] EventList) {
        this.EventList = EventList;
    }

    /**
     * Get <p>TAPD 项目 ID，不能为空。</p> 
     * @return ProjectId <p>TAPD 项目 ID，不能为空。</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>TAPD 项目 ID，不能为空。</p>
     * @param ProjectId <p>TAPD 项目 ID，不能为空。</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>项目名称</p> 
     * @return ProjectName <p>项目名称</p>
     */
    public String getProjectName() {
        return this.ProjectName;
    }

    /**
     * Set <p>项目名称</p>
     * @param ProjectName <p>项目名称</p>
     */
    public void setProjectName(String ProjectName) {
        this.ProjectName = ProjectName;
    }

    public AppTriggerTAPDWebhookConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AppTriggerTAPDWebhookConfig(AppTriggerTAPDWebhookConfig source) {
        if (source.EventList != null) {
            this.EventList = new String[source.EventList.length];
            for (int i = 0; i < source.EventList.length; i++) {
                this.EventList[i] = new String(source.EventList[i]);
            }
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.ProjectName != null) {
            this.ProjectName = new String(source.ProjectName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "EventList.", this.EventList);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "ProjectName", this.ProjectName);

    }
}

