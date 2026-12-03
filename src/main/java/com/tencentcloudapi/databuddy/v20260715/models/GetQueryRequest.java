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

public class GetQueryRequest extends AbstractModel {

    /**
    * <p>工作空间ID，必填</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>是否返回SQL脚本内容，true：返回，false：不返回，默认false</p>
    */
    @SerializedName("IncludeContent")
    @Expose
    private Boolean IncludeContent;

    /**
    * <p>SQL脚本ID，与QueryPath二选一。来源CreateQuery / ListQueryRuns 接口返回的 QueryId</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>SQL脚本路径，与QueryId入参二选一</p>
    */
    @SerializedName("QueryPath")
    @Expose
    private String QueryPath;

    /**
    * <p>版本id（不带就读当前版本）来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
     * Get <p>工作空间ID，必填</p> 
     * @return WorkspaceId <p>工作空间ID，必填</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID，必填</p>
     * @param WorkspaceId <p>工作空间ID，必填</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>是否返回SQL脚本内容，true：返回，false：不返回，默认false</p> 
     * @return IncludeContent <p>是否返回SQL脚本内容，true：返回，false：不返回，默认false</p>
     */
    public Boolean getIncludeContent() {
        return this.IncludeContent;
    }

    /**
     * Set <p>是否返回SQL脚本内容，true：返回，false：不返回，默认false</p>
     * @param IncludeContent <p>是否返回SQL脚本内容，true：返回，false：不返回，默认false</p>
     */
    public void setIncludeContent(Boolean IncludeContent) {
        this.IncludeContent = IncludeContent;
    }

    /**
     * Get <p>SQL脚本ID，与QueryPath二选一。来源CreateQuery / ListQueryRuns 接口返回的 QueryId</p> 
     * @return QueryId <p>SQL脚本ID，与QueryPath二选一。来源CreateQuery / ListQueryRuns 接口返回的 QueryId</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL脚本ID，与QueryPath二选一。来源CreateQuery / ListQueryRuns 接口返回的 QueryId</p>
     * @param QueryId <p>SQL脚本ID，与QueryPath二选一。来源CreateQuery / ListQueryRuns 接口返回的 QueryId</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>SQL脚本路径，与QueryId入参二选一</p> 
     * @return QueryPath <p>SQL脚本路径，与QueryId入参二选一</p>
     */
    public String getQueryPath() {
        return this.QueryPath;
    }

    /**
     * Set <p>SQL脚本路径，与QueryId入参二选一</p>
     * @param QueryPath <p>SQL脚本路径，与QueryId入参二选一</p>
     */
    public void setQueryPath(String QueryPath) {
        this.QueryPath = QueryPath;
    }

    /**
     * Get <p>版本id（不带就读当前版本）来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p> 
     * @return VersionId <p>版本id（不带就读当前版本）来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>版本id（不带就读当前版本）来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
     * @param VersionId <p>版本id（不带就读当前版本）来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    public GetQueryRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetQueryRequest(GetQueryRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.IncludeContent != null) {
            this.IncludeContent = new Boolean(source.IncludeContent);
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.QueryPath != null) {
            this.QueryPath = new String(source.QueryPath);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "IncludeContent", this.IncludeContent);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "QueryPath", this.QueryPath);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);

    }
}

