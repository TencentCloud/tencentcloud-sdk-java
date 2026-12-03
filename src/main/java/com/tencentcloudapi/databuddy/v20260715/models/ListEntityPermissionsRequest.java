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

public class ListEntityPermissionsRequest extends AbstractModel {

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>实体ID，目标资源的唯一标识，与 EntityType 对应；可通过对应资源类型的列表接口获取，如工作流可通过 ListWorkflows、文件/文件夹可通过 ListFiles、数据连接可通过 ListConnections、仪表盘可通过 ListDashboards、计算资源可通过 ListComputes、离线接入任务可通过 ListBatchIngestionTasks 获取。</p>
    */
    @SerializedName("EntityId")
    @Expose
    private String EntityId;

    /**
    * <p>实体类型。取值范围可通过 ListEntityTypeMetas 接口查询（返回当前工作空间支持的全部实体类型），常见取值如 WORKFLOW（工作流）、FOLDER（文件夹）、FILE（文件）、DASHBOARD（仪表盘）等。</p><p>传入取值范围外的类型时，接口返回空列表而非报错。</p>
    */
    @SerializedName("EntityType")
    @Expose
    private String EntityType;

    /**
    * <p>页码，默认1，小于1时按1处理</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页数量，默认10，取值范围为 [10,200]，越界时自动收敛到边界值</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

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
     * Get <p>实体ID，目标资源的唯一标识，与 EntityType 对应；可通过对应资源类型的列表接口获取，如工作流可通过 ListWorkflows、文件/文件夹可通过 ListFiles、数据连接可通过 ListConnections、仪表盘可通过 ListDashboards、计算资源可通过 ListComputes、离线接入任务可通过 ListBatchIngestionTasks 获取。</p> 
     * @return EntityId <p>实体ID，目标资源的唯一标识，与 EntityType 对应；可通过对应资源类型的列表接口获取，如工作流可通过 ListWorkflows、文件/文件夹可通过 ListFiles、数据连接可通过 ListConnections、仪表盘可通过 ListDashboards、计算资源可通过 ListComputes、离线接入任务可通过 ListBatchIngestionTasks 获取。</p>
     */
    public String getEntityId() {
        return this.EntityId;
    }

    /**
     * Set <p>实体ID，目标资源的唯一标识，与 EntityType 对应；可通过对应资源类型的列表接口获取，如工作流可通过 ListWorkflows、文件/文件夹可通过 ListFiles、数据连接可通过 ListConnections、仪表盘可通过 ListDashboards、计算资源可通过 ListComputes、离线接入任务可通过 ListBatchIngestionTasks 获取。</p>
     * @param EntityId <p>实体ID，目标资源的唯一标识，与 EntityType 对应；可通过对应资源类型的列表接口获取，如工作流可通过 ListWorkflows、文件/文件夹可通过 ListFiles、数据连接可通过 ListConnections、仪表盘可通过 ListDashboards、计算资源可通过 ListComputes、离线接入任务可通过 ListBatchIngestionTasks 获取。</p>
     */
    public void setEntityId(String EntityId) {
        this.EntityId = EntityId;
    }

    /**
     * Get <p>实体类型。取值范围可通过 ListEntityTypeMetas 接口查询（返回当前工作空间支持的全部实体类型），常见取值如 WORKFLOW（工作流）、FOLDER（文件夹）、FILE（文件）、DASHBOARD（仪表盘）等。</p><p>传入取值范围外的类型时，接口返回空列表而非报错。</p> 
     * @return EntityType <p>实体类型。取值范围可通过 ListEntityTypeMetas 接口查询（返回当前工作空间支持的全部实体类型），常见取值如 WORKFLOW（工作流）、FOLDER（文件夹）、FILE（文件）、DASHBOARD（仪表盘）等。</p><p>传入取值范围外的类型时，接口返回空列表而非报错。</p>
     */
    public String getEntityType() {
        return this.EntityType;
    }

    /**
     * Set <p>实体类型。取值范围可通过 ListEntityTypeMetas 接口查询（返回当前工作空间支持的全部实体类型），常见取值如 WORKFLOW（工作流）、FOLDER（文件夹）、FILE（文件）、DASHBOARD（仪表盘）等。</p><p>传入取值范围外的类型时，接口返回空列表而非报错。</p>
     * @param EntityType <p>实体类型。取值范围可通过 ListEntityTypeMetas 接口查询（返回当前工作空间支持的全部实体类型），常见取值如 WORKFLOW（工作流）、FOLDER（文件夹）、FILE（文件）、DASHBOARD（仪表盘）等。</p><p>传入取值范围外的类型时，接口返回空列表而非报错。</p>
     */
    public void setEntityType(String EntityType) {
        this.EntityType = EntityType;
    }

    /**
     * Get <p>页码，默认1，小于1时按1处理</p> 
     * @return PageNumber <p>页码，默认1，小于1时按1处理</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码，默认1，小于1时按1处理</p>
     * @param PageNumber <p>页码，默认1，小于1时按1处理</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页数量，默认10，取值范围为 [10,200]，越界时自动收敛到边界值</p> 
     * @return PageSize <p>每页数量，默认10，取值范围为 [10,200]，越界时自动收敛到边界值</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页数量，默认10，取值范围为 [10,200]，越界时自动收敛到边界值</p>
     * @param PageSize <p>每页数量，默认10，取值范围为 [10,200]，越界时自动收敛到边界值</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    public ListEntityPermissionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListEntityPermissionsRequest(ListEntityPermissionsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.EntityId != null) {
            this.EntityId = new String(source.EntityId);
        }
        if (source.EntityType != null) {
            this.EntityType = new String(source.EntityType);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "EntityId", this.EntityId);
        this.setParamSimple(map, prefix + "EntityType", this.EntityType);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);

    }
}

