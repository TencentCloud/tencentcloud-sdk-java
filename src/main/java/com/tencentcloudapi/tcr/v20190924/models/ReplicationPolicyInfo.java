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
package com.tencentcloudapi.tcr.v20190924.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ReplicationPolicyInfo extends AbstractModel {

    /**
    * <p>策略ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ID")
    @Expose
    private Long ID;

    /**
    * <p>策略名字</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>策略描述信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>策略过滤条件</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Filters")
    @Expose
    private PolicyFilter [] Filters;

    /**
    * <p>是否覆盖对端同名镜像</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Override")
    @Expose
    private Boolean Override;

    /**
    * <p>是否删除对端同名镜像</p>
    */
    @SerializedName("Deletion")
    @Expose
    private Boolean Deletion;

    /**
    * <p>是否开启</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>源信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SrcResource")
    @Expose
    private String SrcResource;

    /**
    * <p>目的资源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DestResource")
    @Expose
    private String DestResource;

    /**
    * <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreationTime")
    @Expose
    private String CreationTime;

    /**
    * <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>策略ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ID <p>策略ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getID() {
        return this.ID;
    }

    /**
     * Set <p>策略ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ID <p>策略ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setID(Long ID) {
        this.ID = ID;
    }

    /**
     * Get <p>策略名字</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>策略名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>策略名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>策略名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>策略描述信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description <p>策略描述信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>策略描述信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description <p>策略描述信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>策略过滤条件</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Filters <p>策略过滤条件</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PolicyFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>策略过滤条件</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Filters <p>策略过滤条件</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFilters(PolicyFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>是否覆盖对端同名镜像</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Override <p>是否覆盖对端同名镜像</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getOverride() {
        return this.Override;
    }

    /**
     * Set <p>是否覆盖对端同名镜像</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Override <p>是否覆盖对端同名镜像</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOverride(Boolean Override) {
        this.Override = Override;
    }

    /**
     * Get <p>是否删除对端同名镜像</p> 
     * @return Deletion <p>是否删除对端同名镜像</p>
     */
    public Boolean getDeletion() {
        return this.Deletion;
    }

    /**
     * Set <p>是否删除对端同名镜像</p>
     * @param Deletion <p>是否删除对端同名镜像</p>
     */
    public void setDeletion(Boolean Deletion) {
        this.Deletion = Deletion;
    }

    /**
     * Get <p>是否开启</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Enabled <p>是否开启</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否开启</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Enabled <p>是否开启</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>源信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SrcResource <p>源信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSrcResource() {
        return this.SrcResource;
    }

    /**
     * Set <p>源信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SrcResource <p>源信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSrcResource(String SrcResource) {
        this.SrcResource = SrcResource;
    }

    /**
     * Get <p>目的资源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DestResource <p>目的资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDestResource() {
        return this.DestResource;
    }

    /**
     * Set <p>目的资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DestResource <p>目的资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDestResource(String DestResource) {
        this.DestResource = DestResource;
    }

    /**
     * Get <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreationTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreationTime() {
        return this.CreationTime;
    }

    /**
     * Set <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreationTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreationTime(String CreationTime) {
        this.CreationTime = CreationTime;
    }

    /**
     * Get <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateTime <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateTime <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public ReplicationPolicyInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ReplicationPolicyInfo(ReplicationPolicyInfo source) {
        if (source.ID != null) {
            this.ID = new Long(source.ID);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Filters != null) {
            this.Filters = new PolicyFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new PolicyFilter(source.Filters[i]);
            }
        }
        if (source.Override != null) {
            this.Override = new Boolean(source.Override);
        }
        if (source.Deletion != null) {
            this.Deletion = new Boolean(source.Deletion);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.SrcResource != null) {
            this.SrcResource = new String(source.SrcResource);
        }
        if (source.DestResource != null) {
            this.DestResource = new String(source.DestResource);
        }
        if (source.CreationTime != null) {
            this.CreationTime = new String(source.CreationTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Override", this.Override);
        this.setParamSimple(map, prefix + "Deletion", this.Deletion);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "SrcResource", this.SrcResource);
        this.setParamSimple(map, prefix + "DestResource", this.DestResource);
        this.setParamSimple(map, prefix + "CreationTime", this.CreationTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

