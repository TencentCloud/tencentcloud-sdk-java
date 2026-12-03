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

public class CreateQueryRequest extends AbstractModel {

    /**
    * <p>SQL脚本名称，必填</p>
    */
    @SerializedName("QueryName")
    @Expose
    private String QueryName;

    /**
    * <p>工作空间ID，必填</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>父文件夹ID，根目录为空字符串。来源：ListFiles 接口返回的 FileId</p>
    */
    @SerializedName("ParentFolderId")
    @Expose
    private String ParentFolderId;

    /**
     * Get <p>SQL脚本名称，必填</p> 
     * @return QueryName <p>SQL脚本名称，必填</p>
     */
    public String getQueryName() {
        return this.QueryName;
    }

    /**
     * Set <p>SQL脚本名称，必填</p>
     * @param QueryName <p>SQL脚本名称，必填</p>
     */
    public void setQueryName(String QueryName) {
        this.QueryName = QueryName;
    }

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
     * Get <p>父文件夹ID，根目录为空字符串。来源：ListFiles 接口返回的 FileId</p> 
     * @return ParentFolderId <p>父文件夹ID，根目录为空字符串。来源：ListFiles 接口返回的 FileId</p>
     */
    public String getParentFolderId() {
        return this.ParentFolderId;
    }

    /**
     * Set <p>父文件夹ID，根目录为空字符串。来源：ListFiles 接口返回的 FileId</p>
     * @param ParentFolderId <p>父文件夹ID，根目录为空字符串。来源：ListFiles 接口返回的 FileId</p>
     */
    public void setParentFolderId(String ParentFolderId) {
        this.ParentFolderId = ParentFolderId;
    }

    public CreateQueryRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateQueryRequest(CreateQueryRequest source) {
        if (source.QueryName != null) {
            this.QueryName = new String(source.QueryName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ParentFolderId != null) {
            this.ParentFolderId = new String(source.ParentFolderId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryName", this.QueryName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "ParentFolderId", this.ParentFolderId);

    }
}

