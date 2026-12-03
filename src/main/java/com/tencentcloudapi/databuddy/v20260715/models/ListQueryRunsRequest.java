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

public class ListQueryRunsRequest extends AbstractModel {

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
    * <p>结束时间戳(毫秒)，可选</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>请求的数据页数，默认值为1，取值大于等于1</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页显示的数据条数，默认值为10，最小值为10，最大值为200</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>运行记录ID列表，可选（不传返回全部）来源：ListQueryRuns 接口返回的 RunId</p>
    */
    @SerializedName("RunIds")
    @Expose
    private String [] RunIds;

    /**
    * <p>起始时间戳(毫秒)，可选，默认查询近30天</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>SQL脚本版本ID，获取指定版本下的运行记录，可选。来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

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
     * Get <p>结束时间戳(毫秒)，可选</p> 
     * @return EndTime <p>结束时间戳(毫秒)，可选</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间戳(毫秒)，可选</p>
     * @param EndTime <p>结束时间戳(毫秒)，可选</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>请求的数据页数，默认值为1，取值大于等于1</p> 
     * @return PageNumber <p>请求的数据页数，默认值为1，取值大于等于1</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>请求的数据页数，默认值为1，取值大于等于1</p>
     * @param PageNumber <p>请求的数据页数，默认值为1，取值大于等于1</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页显示的数据条数，默认值为10，最小值为10，最大值为200</p> 
     * @return PageSize <p>每页显示的数据条数，默认值为10，最小值为10，最大值为200</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页显示的数据条数，默认值为10，最小值为10，最大值为200</p>
     * @param PageSize <p>每页显示的数据条数，默认值为10，最小值为10，最大值为200</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>运行记录ID列表，可选（不传返回全部）来源：ListQueryRuns 接口返回的 RunId</p> 
     * @return RunIds <p>运行记录ID列表，可选（不传返回全部）来源：ListQueryRuns 接口返回的 RunId</p>
     */
    public String [] getRunIds() {
        return this.RunIds;
    }

    /**
     * Set <p>运行记录ID列表，可选（不传返回全部）来源：ListQueryRuns 接口返回的 RunId</p>
     * @param RunIds <p>运行记录ID列表，可选（不传返回全部）来源：ListQueryRuns 接口返回的 RunId</p>
     */
    public void setRunIds(String [] RunIds) {
        this.RunIds = RunIds;
    }

    /**
     * Get <p>起始时间戳(毫秒)，可选，默认查询近30天</p> 
     * @return StartTime <p>起始时间戳(毫秒)，可选，默认查询近30天</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>起始时间戳(毫秒)，可选，默认查询近30天</p>
     * @param StartTime <p>起始时间戳(毫秒)，可选，默认查询近30天</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>SQL脚本版本ID，获取指定版本下的运行记录，可选。来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p> 
     * @return VersionId <p>SQL脚本版本ID，获取指定版本下的运行记录，可选。来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>SQL脚本版本ID，获取指定版本下的运行记录，可选。来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
     * @param VersionId <p>SQL脚本版本ID，获取指定版本下的运行记录，可选。来源：ListCodeFileVersions 接口返回的 VersionId。不传则读取最新版本</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    public ListQueryRunsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListQueryRunsRequest(ListQueryRunsRequest source) {
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.RunIds != null) {
            this.RunIds = new String[source.RunIds.length];
            for (int i = 0; i < source.RunIds.length; i++) {
                this.RunIds[i] = new String(source.RunIds[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamArraySimple(map, prefix + "RunIds.", this.RunIds);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);

    }
}

