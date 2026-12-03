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

public class ListQueriesRequest extends AbstractModel {

    /**
    * <p>工作空间ID，必填</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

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
    * <p>要查询的起始更新时间戳(毫秒)，可选</p>
    */
    @SerializedName("StartUpdateTime")
    @Expose
    private Long StartUpdateTime;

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
     * Get <p>要查询的起始更新时间戳(毫秒)，可选</p> 
     * @return StartUpdateTime <p>要查询的起始更新时间戳(毫秒)，可选</p>
     */
    public Long getStartUpdateTime() {
        return this.StartUpdateTime;
    }

    /**
     * Set <p>要查询的起始更新时间戳(毫秒)，可选</p>
     * @param StartUpdateTime <p>要查询的起始更新时间戳(毫秒)，可选</p>
     */
    public void setStartUpdateTime(Long StartUpdateTime) {
        this.StartUpdateTime = StartUpdateTime;
    }

    public ListQueriesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListQueriesRequest(ListQueriesRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.StartUpdateTime != null) {
            this.StartUpdateTime = new Long(source.StartUpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "StartUpdateTime", this.StartUpdateTime);

    }
}

