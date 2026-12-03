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

public class DeleteAnalysisSpaceRequest extends AbstractModel {

    /**
    * <p>分析空间唯一标识。可通过 CreateAnalysisSpace 的返回值、ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>分析空间唯一标识。可通过 CreateAnalysisSpace 的返回值、ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p> 
     * @return AnalysisSpaceId <p>分析空间唯一标识。可通过 CreateAnalysisSpace 的返回值、ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>分析空间唯一标识。可通过 CreateAnalysisSpace 的返回值、ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     * @param AnalysisSpaceId <p>分析空间唯一标识。可通过 CreateAnalysisSpace 的返回值、ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p> 
     * @return WorkspaceId <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
     * @param WorkspaceId <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public DeleteAnalysisSpaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAnalysisSpaceRequest(DeleteAnalysisSpaceRequest source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

