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
package com.tencentcloudapi.oceanus.v20190422.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WorkSpaceSetItem extends AbstractModel {

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("SerialId")
    @Expose
    private String SerialId;

    /**
    * <p>用户 APPID</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>主账号 UIN</p>
    */
    @SerializedName("OwnerUin")
    @Expose
    private String OwnerUin;

    /**
    * <p>创建者 UIN</p>
    */
    @SerializedName("CreatorUin")
    @Expose
    private String CreatorUin;

    /**
    * <p>工作空间名称</p>
    */
    @SerializedName("WorkSpaceName")
    @Expose
    private String WorkSpaceName;

    /**
    * <p>区域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>1 未初始化 2 可用  -1 已删除</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>工作空间描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>工作空间包含集群信息</p>
    */
    @SerializedName("ClusterGroupSetItem")
    @Expose
    private ClusterGroupSetItem [] ClusterGroupSetItem;

    /**
    * <p>工作空间角色的信息</p>
    */
    @SerializedName("RoleAuth")
    @Expose
    private RoleAuth [] RoleAuth;

    /**
    * <p>工作空间成员数量</p>
    */
    @SerializedName("RoleAuthCount")
    @Expose
    private Long RoleAuthCount;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>1</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("JobsCount")
    @Expose
    private Long JobsCount;

    /**
    * <p>空间标签</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
     * Get <p>工作空间 SerialId</p> 
     * @return SerialId <p>工作空间 SerialId</p>
     */
    public String getSerialId() {
        return this.SerialId;
    }

    /**
     * Set <p>工作空间 SerialId</p>
     * @param SerialId <p>工作空间 SerialId</p>
     */
    public void setSerialId(String SerialId) {
        this.SerialId = SerialId;
    }

    /**
     * Get <p>用户 APPID</p> 
     * @return AppId <p>用户 APPID</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>用户 APPID</p>
     * @param AppId <p>用户 APPID</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>主账号 UIN</p> 
     * @return OwnerUin <p>主账号 UIN</p>
     */
    public String getOwnerUin() {
        return this.OwnerUin;
    }

    /**
     * Set <p>主账号 UIN</p>
     * @param OwnerUin <p>主账号 UIN</p>
     */
    public void setOwnerUin(String OwnerUin) {
        this.OwnerUin = OwnerUin;
    }

    /**
     * Get <p>创建者 UIN</p> 
     * @return CreatorUin <p>创建者 UIN</p>
     */
    public String getCreatorUin() {
        return this.CreatorUin;
    }

    /**
     * Set <p>创建者 UIN</p>
     * @param CreatorUin <p>创建者 UIN</p>
     */
    public void setCreatorUin(String CreatorUin) {
        this.CreatorUin = CreatorUin;
    }

    /**
     * Get <p>工作空间名称</p> 
     * @return WorkSpaceName <p>工作空间名称</p>
     */
    public String getWorkSpaceName() {
        return this.WorkSpaceName;
    }

    /**
     * Set <p>工作空间名称</p>
     * @param WorkSpaceName <p>工作空间名称</p>
     */
    public void setWorkSpaceName(String WorkSpaceName) {
        this.WorkSpaceName = WorkSpaceName;
    }

    /**
     * Get <p>区域</p> 
     * @return Region <p>区域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>区域</p>
     * @param Region <p>区域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间</p> 
     * @return UpdateTime <p>更新时间</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p>
     * @param UpdateTime <p>更新时间</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>1 未初始化 2 可用  -1 已删除</p> 
     * @return Status <p>1 未初始化 2 可用  -1 已删除</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>1 未初始化 2 可用  -1 已删除</p>
     * @param Status <p>1 未初始化 2 可用  -1 已删除</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>工作空间描述</p> 
     * @return Description <p>工作空间描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>工作空间描述</p>
     * @param Description <p>工作空间描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>工作空间包含集群信息</p> 
     * @return ClusterGroupSetItem <p>工作空间包含集群信息</p>
     */
    public ClusterGroupSetItem [] getClusterGroupSetItem() {
        return this.ClusterGroupSetItem;
    }

    /**
     * Set <p>工作空间包含集群信息</p>
     * @param ClusterGroupSetItem <p>工作空间包含集群信息</p>
     */
    public void setClusterGroupSetItem(ClusterGroupSetItem [] ClusterGroupSetItem) {
        this.ClusterGroupSetItem = ClusterGroupSetItem;
    }

    /**
     * Get <p>工作空间角色的信息</p> 
     * @return RoleAuth <p>工作空间角色的信息</p>
     */
    public RoleAuth [] getRoleAuth() {
        return this.RoleAuth;
    }

    /**
     * Set <p>工作空间角色的信息</p>
     * @param RoleAuth <p>工作空间角色的信息</p>
     */
    public void setRoleAuth(RoleAuth [] RoleAuth) {
        this.RoleAuth = RoleAuth;
    }

    /**
     * Get <p>工作空间成员数量</p> 
     * @return RoleAuthCount <p>工作空间成员数量</p>
     */
    public Long getRoleAuthCount() {
        return this.RoleAuthCount;
    }

    /**
     * Set <p>工作空间成员数量</p>
     * @param RoleAuthCount <p>工作空间成员数量</p>
     */
    public void setRoleAuthCount(Long RoleAuthCount) {
        this.RoleAuthCount = RoleAuthCount;
    }

    /**
     * Get <p>工作空间 SerialId</p> 
     * @return WorkSpaceId <p>工作空间 SerialId</p>
     */
    public String getWorkSpaceId() {
        return this.WorkSpaceId;
    }

    /**
     * Set <p>工作空间 SerialId</p>
     * @param WorkSpaceId <p>工作空间 SerialId</p>
     */
    public void setWorkSpaceId(String WorkSpaceId) {
        this.WorkSpaceId = WorkSpaceId;
    }

    /**
     * Get <p>1</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return JobsCount <p>1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getJobsCount() {
        return this.JobsCount;
    }

    /**
     * Set <p>1</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param JobsCount <p>1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setJobsCount(Long JobsCount) {
        this.JobsCount = JobsCount;
    }

    /**
     * Get <p>空间标签</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags <p>空间标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>空间标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags <p>空间标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    public WorkSpaceSetItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WorkSpaceSetItem(WorkSpaceSetItem source) {
        if (source.SerialId != null) {
            this.SerialId = new String(source.SerialId);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.OwnerUin != null) {
            this.OwnerUin = new String(source.OwnerUin);
        }
        if (source.CreatorUin != null) {
            this.CreatorUin = new String(source.CreatorUin);
        }
        if (source.WorkSpaceName != null) {
            this.WorkSpaceName = new String(source.WorkSpaceName);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ClusterGroupSetItem != null) {
            this.ClusterGroupSetItem = new ClusterGroupSetItem[source.ClusterGroupSetItem.length];
            for (int i = 0; i < source.ClusterGroupSetItem.length; i++) {
                this.ClusterGroupSetItem[i] = new ClusterGroupSetItem(source.ClusterGroupSetItem[i]);
            }
        }
        if (source.RoleAuth != null) {
            this.RoleAuth = new RoleAuth[source.RoleAuth.length];
            for (int i = 0; i < source.RoleAuth.length; i++) {
                this.RoleAuth[i] = new RoleAuth(source.RoleAuth[i]);
            }
        }
        if (source.RoleAuthCount != null) {
            this.RoleAuthCount = new Long(source.RoleAuthCount);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.JobsCount != null) {
            this.JobsCount = new Long(source.JobsCount);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SerialId", this.SerialId);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "OwnerUin", this.OwnerUin);
        this.setParamSimple(map, prefix + "CreatorUin", this.CreatorUin);
        this.setParamSimple(map, prefix + "WorkSpaceName", this.WorkSpaceName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "ClusterGroupSetItem.", this.ClusterGroupSetItem);
        this.setParamArrayObj(map, prefix + "RoleAuth.", this.RoleAuth);
        this.setParamSimple(map, prefix + "RoleAuthCount", this.RoleAuthCount);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamSimple(map, prefix + "JobsCount", this.JobsCount);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

