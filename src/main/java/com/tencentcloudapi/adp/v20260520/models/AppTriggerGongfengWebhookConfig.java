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

public class AppTriggerGongfengWebhookConfig extends AbstractModel {

    /**
    * <p>监听的工蜂事件标识，原值传递，1 至 20 个，如 push、merge_request。</p>
    */
    @SerializedName("EventList")
    @Expose
    private String [] EventList;

    /**
    * <p>工蜂项目 ID 或项目路径，不能为空。</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>分支规则列表，最多 20 个；空表示全部分支。</p>
    */
    @SerializedName("BranchRuleList")
    @Expose
    private String [] BranchRuleList;

    /**
    * <p>合并请求动作标识，最多 20 个；监听 merge_request 时必填，如 open、merge。</p>
    */
    @SerializedName("MRActionList")
    @Expose
    private String [] MRActionList;

    /**
    * <p>项目名称</p>
    */
    @SerializedName("ProjectName")
    @Expose
    private String ProjectName;

    /**
     * Get <p>监听的工蜂事件标识，原值传递，1 至 20 个，如 push、merge_request。</p> 
     * @return EventList <p>监听的工蜂事件标识，原值传递，1 至 20 个，如 push、merge_request。</p>
     */
    public String [] getEventList() {
        return this.EventList;
    }

    /**
     * Set <p>监听的工蜂事件标识，原值传递，1 至 20 个，如 push、merge_request。</p>
     * @param EventList <p>监听的工蜂事件标识，原值传递，1 至 20 个，如 push、merge_request。</p>
     */
    public void setEventList(String [] EventList) {
        this.EventList = EventList;
    }

    /**
     * Get <p>工蜂项目 ID 或项目路径，不能为空。</p> 
     * @return ProjectId <p>工蜂项目 ID 或项目路径，不能为空。</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>工蜂项目 ID 或项目路径，不能为空。</p>
     * @param ProjectId <p>工蜂项目 ID 或项目路径，不能为空。</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>分支规则列表，最多 20 个；空表示全部分支。</p> 
     * @return BranchRuleList <p>分支规则列表，最多 20 个；空表示全部分支。</p>
     */
    public String [] getBranchRuleList() {
        return this.BranchRuleList;
    }

    /**
     * Set <p>分支规则列表，最多 20 个；空表示全部分支。</p>
     * @param BranchRuleList <p>分支规则列表，最多 20 个；空表示全部分支。</p>
     */
    public void setBranchRuleList(String [] BranchRuleList) {
        this.BranchRuleList = BranchRuleList;
    }

    /**
     * Get <p>合并请求动作标识，最多 20 个；监听 merge_request 时必填，如 open、merge。</p> 
     * @return MRActionList <p>合并请求动作标识，最多 20 个；监听 merge_request 时必填，如 open、merge。</p>
     */
    public String [] getMRActionList() {
        return this.MRActionList;
    }

    /**
     * Set <p>合并请求动作标识，最多 20 个；监听 merge_request 时必填，如 open、merge。</p>
     * @param MRActionList <p>合并请求动作标识，最多 20 个；监听 merge_request 时必填，如 open、merge。</p>
     */
    public void setMRActionList(String [] MRActionList) {
        this.MRActionList = MRActionList;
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

    public AppTriggerGongfengWebhookConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AppTriggerGongfengWebhookConfig(AppTriggerGongfengWebhookConfig source) {
        if (source.EventList != null) {
            this.EventList = new String[source.EventList.length];
            for (int i = 0; i < source.EventList.length; i++) {
                this.EventList[i] = new String(source.EventList[i]);
            }
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.BranchRuleList != null) {
            this.BranchRuleList = new String[source.BranchRuleList.length];
            for (int i = 0; i < source.BranchRuleList.length; i++) {
                this.BranchRuleList[i] = new String(source.BranchRuleList[i]);
            }
        }
        if (source.MRActionList != null) {
            this.MRActionList = new String[source.MRActionList.length];
            for (int i = 0; i < source.MRActionList.length; i++) {
                this.MRActionList[i] = new String(source.MRActionList[i]);
            }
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
        this.setParamArraySimple(map, prefix + "BranchRuleList.", this.BranchRuleList);
        this.setParamArraySimple(map, prefix + "MRActionList.", this.MRActionList);
        this.setParamSimple(map, prefix + "ProjectName", this.ProjectName);

    }
}

