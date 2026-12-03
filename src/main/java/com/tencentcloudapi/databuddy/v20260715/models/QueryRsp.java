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

public class QueryRsp extends AbstractModel {

    /**
    * <p>应用ID</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>创建时间戳(毫秒)</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>SQL脚本创建人UIN</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>SQL脚本负责人UIN</p>
    */
    @SerializedName("InchargeUserUin")
    @Expose
    private String InchargeUserUin;

    /**
    * <p>父文件夹ID，根目录为空</p>
    */
    @SerializedName("ParentFolderId")
    @Expose
    private String ParentFolderId;

    /**
    * <p>节点全路径，由各节点名称组成，如 /aaa/bbb/ccc.sql</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>权限信息</p>
    */
    @SerializedName("Permissions")
    @Expose
    private String Permissions;

    /**
    * <p>SQL脚本配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("QueryConfig")
    @Expose
    private QueryConfig QueryConfig;

    /**
    * <p>SQL脚本ID</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>SQL脚本名称</p>
    */
    @SerializedName("QueryName")
    @Expose
    private String QueryName;

    /**
    * <p>是否已发布</p>
    */
    @SerializedName("ReleaseStatus")
    @Expose
    private Boolean ReleaseStatus;

    /**
    * <p>状态：active(活跃) 或 deleted(已删除)</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>SQL脚本存储信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Storage")
    @Expose
    private QueryStorage Storage;

    /**
    * <p>更新时间戳(毫秒)</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>SQL脚本最近一次操作人UIN</p>
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>应用ID</p> 
     * @return AppId <p>应用ID</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>应用ID</p>
     * @param AppId <p>应用ID</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>创建时间戳(毫秒)</p> 
     * @return CreateTime <p>创建时间戳(毫秒)</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间戳(毫秒)</p>
     * @param CreateTime <p>创建时间戳(毫秒)</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>SQL脚本创建人UIN</p> 
     * @return CreateUserUin <p>SQL脚本创建人UIN</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>SQL脚本创建人UIN</p>
     * @param CreateUserUin <p>SQL脚本创建人UIN</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>SQL脚本负责人UIN</p> 
     * @return InchargeUserUin <p>SQL脚本负责人UIN</p>
     */
    public String getInchargeUserUin() {
        return this.InchargeUserUin;
    }

    /**
     * Set <p>SQL脚本负责人UIN</p>
     * @param InchargeUserUin <p>SQL脚本负责人UIN</p>
     */
    public void setInchargeUserUin(String InchargeUserUin) {
        this.InchargeUserUin = InchargeUserUin;
    }

    /**
     * Get <p>父文件夹ID，根目录为空</p> 
     * @return ParentFolderId <p>父文件夹ID，根目录为空</p>
     */
    public String getParentFolderId() {
        return this.ParentFolderId;
    }

    /**
     * Set <p>父文件夹ID，根目录为空</p>
     * @param ParentFolderId <p>父文件夹ID，根目录为空</p>
     */
    public void setParentFolderId(String ParentFolderId) {
        this.ParentFolderId = ParentFolderId;
    }

    /**
     * Get <p>节点全路径，由各节点名称组成，如 /aaa/bbb/ccc.sql</p> 
     * @return Path <p>节点全路径，由各节点名称组成，如 /aaa/bbb/ccc.sql</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>节点全路径，由各节点名称组成，如 /aaa/bbb/ccc.sql</p>
     * @param Path <p>节点全路径，由各节点名称组成，如 /aaa/bbb/ccc.sql</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>权限信息</p> 
     * @return Permissions <p>权限信息</p>
     */
    public String getPermissions() {
        return this.Permissions;
    }

    /**
     * Set <p>权限信息</p>
     * @param Permissions <p>权限信息</p>
     */
    public void setPermissions(String Permissions) {
        this.Permissions = Permissions;
    }

    /**
     * Get <p>SQL脚本配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return QueryConfig <p>SQL脚本配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public QueryConfig getQueryConfig() {
        return this.QueryConfig;
    }

    /**
     * Set <p>SQL脚本配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param QueryConfig <p>SQL脚本配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setQueryConfig(QueryConfig QueryConfig) {
        this.QueryConfig = QueryConfig;
    }

    /**
     * Get <p>SQL脚本ID</p> 
     * @return QueryId <p>SQL脚本ID</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL脚本ID</p>
     * @param QueryId <p>SQL脚本ID</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>SQL脚本名称</p> 
     * @return QueryName <p>SQL脚本名称</p>
     */
    public String getQueryName() {
        return this.QueryName;
    }

    /**
     * Set <p>SQL脚本名称</p>
     * @param QueryName <p>SQL脚本名称</p>
     */
    public void setQueryName(String QueryName) {
        this.QueryName = QueryName;
    }

    /**
     * Get <p>是否已发布</p> 
     * @return ReleaseStatus <p>是否已发布</p>
     */
    public Boolean getReleaseStatus() {
        return this.ReleaseStatus;
    }

    /**
     * Set <p>是否已发布</p>
     * @param ReleaseStatus <p>是否已发布</p>
     */
    public void setReleaseStatus(Boolean ReleaseStatus) {
        this.ReleaseStatus = ReleaseStatus;
    }

    /**
     * Get <p>状态：active(活跃) 或 deleted(已删除)</p> 
     * @return Status <p>状态：active(活跃) 或 deleted(已删除)</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态：active(活跃) 或 deleted(已删除)</p>
     * @param Status <p>状态：active(活跃) 或 deleted(已删除)</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>SQL脚本存储信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Storage <p>SQL脚本存储信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public QueryStorage getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>SQL脚本存储信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Storage <p>SQL脚本存储信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorage(QueryStorage Storage) {
        this.Storage = Storage;
    }

    /**
     * Get <p>更新时间戳(毫秒)</p> 
     * @return UpdateTime <p>更新时间戳(毫秒)</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间戳(毫秒)</p>
     * @param UpdateTime <p>更新时间戳(毫秒)</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>SQL脚本最近一次操作人UIN</p> 
     * @return UpdateUserUin <p>SQL脚本最近一次操作人UIN</p>
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>SQL脚本最近一次操作人UIN</p>
     * @param UpdateUserUin <p>SQL脚本最近一次操作人UIN</p>
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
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

    public QueryRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryRsp(QueryRsp source) {
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.InchargeUserUin != null) {
            this.InchargeUserUin = new String(source.InchargeUserUin);
        }
        if (source.ParentFolderId != null) {
            this.ParentFolderId = new String(source.ParentFolderId);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Permissions != null) {
            this.Permissions = new String(source.Permissions);
        }
        if (source.QueryConfig != null) {
            this.QueryConfig = new QueryConfig(source.QueryConfig);
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.QueryName != null) {
            this.QueryName = new String(source.QueryName);
        }
        if (source.ReleaseStatus != null) {
            this.ReleaseStatus = new Boolean(source.ReleaseStatus);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Storage != null) {
            this.Storage = new QueryStorage(source.Storage);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "InchargeUserUin", this.InchargeUserUin);
        this.setParamSimple(map, prefix + "ParentFolderId", this.ParentFolderId);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Permissions", this.Permissions);
        this.setParamObj(map, prefix + "QueryConfig.", this.QueryConfig);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "QueryName", this.QueryName);
        this.setParamSimple(map, prefix + "ReleaseStatus", this.ReleaseStatus);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamObj(map, prefix + "Storage.", this.Storage);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

