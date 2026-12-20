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

public class CreateSemanticModelRequest extends AbstractModel {

    /**
    * <p>YAML</p>
    */
    @SerializedName("YamlContent")
    @Expose
    private String YamlContent;

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>异步开关,缺省false保持同步;true时始终返回TaskId+TaskStatus=RUNNING</p>
    */
    @SerializedName("Async")
    @Expose
    private Boolean Async;

    /**
     * Get <p>YAML</p> 
     * @return YamlContent <p>YAML</p>
     */
    public String getYamlContent() {
        return this.YamlContent;
    }

    /**
     * Set <p>YAML</p>
     * @param YamlContent <p>YAML</p>
     */
    public void setYamlContent(String YamlContent) {
        this.YamlContent = YamlContent;
    }

    /**
     * Get <p>工作空间ID</p> 
     * @return WorkspaceId <p>工作空间ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID</p>
     * @param WorkspaceId <p>工作空间ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>异步开关,缺省false保持同步;true时始终返回TaskId+TaskStatus=RUNNING</p> 
     * @return Async <p>异步开关,缺省false保持同步;true时始终返回TaskId+TaskStatus=RUNNING</p>
     */
    public Boolean getAsync() {
        return this.Async;
    }

    /**
     * Set <p>异步开关,缺省false保持同步;true时始终返回TaskId+TaskStatus=RUNNING</p>
     * @param Async <p>异步开关,缺省false保持同步;true时始终返回TaskId+TaskStatus=RUNNING</p>
     */
    public void setAsync(Boolean Async) {
        this.Async = Async;
    }

    public CreateSemanticModelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateSemanticModelRequest(CreateSemanticModelRequest source) {
        if (source.YamlContent != null) {
            this.YamlContent = new String(source.YamlContent);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Async != null) {
            this.Async = new Boolean(source.Async);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "YamlContent", this.YamlContent);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Async", this.Async);

    }
}

