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

public class ListAnalysisSpacesRequest extends AbstractModel {

    /**
    * <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>分析空间类型过滤，枚举值：1=普通空间（默认），2=临时分析空间；null/0 视为 1</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>页码，从 1 开始；未传默认 1，显式传入必须大于等于 1。</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页数量；未传默认 10，显式传入必须在 10 到 200 之间。</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>名称关键字</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>分析空间id列表（通过listAnalysisSpace接口获取）</p>
    */
    @SerializedName("AnalysisSpaceIds")
    @Expose
    private String [] AnalysisSpaceIds;

    /**
    * <p>起始更新时间，毫秒时间戳</p>
    */
    @SerializedName("StartUpdateTime")
    @Expose
    private Long StartUpdateTime;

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

    /**
     * Get <p>分析空间类型过滤，枚举值：1=普通空间（默认），2=临时分析空间；null/0 视为 1</p> 
     * @return SpaceType <p>分析空间类型过滤，枚举值：1=普通空间（默认），2=临时分析空间；null/0 视为 1</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>分析空间类型过滤，枚举值：1=普通空间（默认），2=临时分析空间；null/0 视为 1</p>
     * @param SpaceType <p>分析空间类型过滤，枚举值：1=普通空间（默认），2=临时分析空间；null/0 视为 1</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>页码，从 1 开始；未传默认 1，显式传入必须大于等于 1。</p> 
     * @return PageNumber <p>页码，从 1 开始；未传默认 1，显式传入必须大于等于 1。</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码，从 1 开始；未传默认 1，显式传入必须大于等于 1。</p>
     * @param PageNumber <p>页码，从 1 开始；未传默认 1，显式传入必须大于等于 1。</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页数量；未传默认 10，显式传入必须在 10 到 200 之间。</p> 
     * @return PageSize <p>每页数量；未传默认 10，显式传入必须在 10 到 200 之间。</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页数量；未传默认 10，显式传入必须在 10 到 200 之间。</p>
     * @param PageSize <p>每页数量；未传默认 10，显式传入必须在 10 到 200 之间。</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>名称关键字</p> 
     * @return Keyword <p>名称关键字</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>名称关键字</p>
     * @param Keyword <p>名称关键字</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>分析空间id列表（通过listAnalysisSpace接口获取）</p> 
     * @return AnalysisSpaceIds <p>分析空间id列表（通过listAnalysisSpace接口获取）</p>
     */
    public String [] getAnalysisSpaceIds() {
        return this.AnalysisSpaceIds;
    }

    /**
     * Set <p>分析空间id列表（通过listAnalysisSpace接口获取）</p>
     * @param AnalysisSpaceIds <p>分析空间id列表（通过listAnalysisSpace接口获取）</p>
     */
    public void setAnalysisSpaceIds(String [] AnalysisSpaceIds) {
        this.AnalysisSpaceIds = AnalysisSpaceIds;
    }

    /**
     * Get <p>起始更新时间，毫秒时间戳</p> 
     * @return StartUpdateTime <p>起始更新时间，毫秒时间戳</p>
     */
    public Long getStartUpdateTime() {
        return this.StartUpdateTime;
    }

    /**
     * Set <p>起始更新时间，毫秒时间戳</p>
     * @param StartUpdateTime <p>起始更新时间，毫秒时间戳</p>
     */
    public void setStartUpdateTime(Long StartUpdateTime) {
        this.StartUpdateTime = StartUpdateTime;
    }

    public ListAnalysisSpacesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListAnalysisSpacesRequest(ListAnalysisSpacesRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.SpaceType != null) {
            this.SpaceType = new Long(source.SpaceType);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.AnalysisSpaceIds != null) {
            this.AnalysisSpaceIds = new String[source.AnalysisSpaceIds.length];
            for (int i = 0; i < source.AnalysisSpaceIds.length; i++) {
                this.AnalysisSpaceIds[i] = new String(source.AnalysisSpaceIds[i]);
            }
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
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArraySimple(map, prefix + "AnalysisSpaceIds.", this.AnalysisSpaceIds);
        this.setParamSimple(map, prefix + "StartUpdateTime", this.StartUpdateTime);

    }
}

