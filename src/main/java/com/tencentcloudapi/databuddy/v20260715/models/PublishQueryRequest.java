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

public class PublishQueryRequest extends AbstractModel {

    /**
    * <p>SQL脚本ID，必填。来源：CreateQuery / ListQueries 接口返回的 QueryId</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>工作空间ID，必填</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>SQL脚本配置，可选</p>
    */
    @SerializedName("QueryConfig")
    @Expose
    private QueryConfig QueryConfig;

    /**
    * <p>SQL脚本存储信息（含脚本内容），可选</p>
    */
    @SerializedName("Storage")
    @Expose
    private QueryStorage Storage;

    /**
     * Get <p>SQL脚本ID，必填。来源：CreateQuery / ListQueries 接口返回的 QueryId</p> 
     * @return QueryId <p>SQL脚本ID，必填。来源：CreateQuery / ListQueries 接口返回的 QueryId</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL脚本ID，必填。来源：CreateQuery / ListQueries 接口返回的 QueryId</p>
     * @param QueryId <p>SQL脚本ID，必填。来源：CreateQuery / ListQueries 接口返回的 QueryId</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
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
     * Get <p>SQL脚本配置，可选</p> 
     * @return QueryConfig <p>SQL脚本配置，可选</p>
     */
    public QueryConfig getQueryConfig() {
        return this.QueryConfig;
    }

    /**
     * Set <p>SQL脚本配置，可选</p>
     * @param QueryConfig <p>SQL脚本配置，可选</p>
     */
    public void setQueryConfig(QueryConfig QueryConfig) {
        this.QueryConfig = QueryConfig;
    }

    /**
     * Get <p>SQL脚本存储信息（含脚本内容），可选</p> 
     * @return Storage <p>SQL脚本存储信息（含脚本内容），可选</p>
     */
    public QueryStorage getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>SQL脚本存储信息（含脚本内容），可选</p>
     * @param Storage <p>SQL脚本存储信息（含脚本内容），可选</p>
     */
    public void setStorage(QueryStorage Storage) {
        this.Storage = Storage;
    }

    public PublishQueryRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PublishQueryRequest(PublishQueryRequest source) {
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.QueryConfig != null) {
            this.QueryConfig = new QueryConfig(source.QueryConfig);
        }
        if (source.Storage != null) {
            this.Storage = new QueryStorage(source.Storage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamObj(map, prefix + "QueryConfig.", this.QueryConfig);
        this.setParamObj(map, prefix + "Storage.", this.Storage);

    }
}

