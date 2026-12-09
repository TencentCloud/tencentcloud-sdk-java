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
package com.tencentcloudapi.trocket.v20230308.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RoleItem extends AbstractModel {

    /**
    * <p>角色名称</p>
    */
    @SerializedName("RoleName")
    @Expose
    private String RoleName;

    /**
    * <p>是否开启消费</p>
    */
    @SerializedName("PermRead")
    @Expose
    private Boolean PermRead;

    /**
    * <p>是否开启生产</p>
    */
    @SerializedName("PermWrite")
    @Expose
    private Boolean PermWrite;

    /**
    * <p>Access Key</p>
    */
    @SerializedName("AccessKey")
    @Expose
    private String AccessKey;

    /**
    * <p>Secret Key</p>
    */
    @SerializedName("SecretKey")
    @Expose
    private String SecretKey;

    /**
    * <p>备注信息</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>角色的创建时间，<strong>Unix时间戳（毫秒）</strong></p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private Long CreatedTime;

    /**
    * <p>角色的更新时间，<strong>Unix时间戳（毫秒）</strong></p>
    */
    @SerializedName("ModifiedTime")
    @Expose
    private Long ModifiedTime;

    /**
    * <p>权限类型，默认按集群授权（Cluster：集群级别；TopicAndGroup：主题&amp;消费组级别）</p>
    */
    @SerializedName("PermType")
    @Expose
    private String PermType;

    /**
    * <p>Topic和Group维度权限配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DetailedRolePerms")
    @Expose
    private DetailedRolePerm [] DetailedRolePerms;

    /**
    * <p>此角色对相关Topic的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TopicPerm")
    @Expose
    private ResourcePermVo TopicPerm;

    /**
    * <p>此角色对相关ConsumeGroup的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GroupPerm")
    @Expose
    private ResourcePermVo GroupPerm;

    /**
     * Get <p>角色名称</p> 
     * @return RoleName <p>角色名称</p>
     */
    public String getRoleName() {
        return this.RoleName;
    }

    /**
     * Set <p>角色名称</p>
     * @param RoleName <p>角色名称</p>
     */
    public void setRoleName(String RoleName) {
        this.RoleName = RoleName;
    }

    /**
     * Get <p>是否开启消费</p> 
     * @return PermRead <p>是否开启消费</p>
     */
    public Boolean getPermRead() {
        return this.PermRead;
    }

    /**
     * Set <p>是否开启消费</p>
     * @param PermRead <p>是否开启消费</p>
     */
    public void setPermRead(Boolean PermRead) {
        this.PermRead = PermRead;
    }

    /**
     * Get <p>是否开启生产</p> 
     * @return PermWrite <p>是否开启生产</p>
     */
    public Boolean getPermWrite() {
        return this.PermWrite;
    }

    /**
     * Set <p>是否开启生产</p>
     * @param PermWrite <p>是否开启生产</p>
     */
    public void setPermWrite(Boolean PermWrite) {
        this.PermWrite = PermWrite;
    }

    /**
     * Get <p>Access Key</p> 
     * @return AccessKey <p>Access Key</p>
     */
    public String getAccessKey() {
        return this.AccessKey;
    }

    /**
     * Set <p>Access Key</p>
     * @param AccessKey <p>Access Key</p>
     */
    public void setAccessKey(String AccessKey) {
        this.AccessKey = AccessKey;
    }

    /**
     * Get <p>Secret Key</p> 
     * @return SecretKey <p>Secret Key</p>
     */
    public String getSecretKey() {
        return this.SecretKey;
    }

    /**
     * Set <p>Secret Key</p>
     * @param SecretKey <p>Secret Key</p>
     */
    public void setSecretKey(String SecretKey) {
        this.SecretKey = SecretKey;
    }

    /**
     * Get <p>备注信息</p> 
     * @return Remark <p>备注信息</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注信息</p>
     * @param Remark <p>备注信息</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>角色的创建时间，<strong>Unix时间戳（毫秒）</strong></p> 
     * @return CreatedTime <p>角色的创建时间，<strong>Unix时间戳（毫秒）</strong></p>
     */
    public Long getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>角色的创建时间，<strong>Unix时间戳（毫秒）</strong></p>
     * @param CreatedTime <p>角色的创建时间，<strong>Unix时间戳（毫秒）</strong></p>
     */
    public void setCreatedTime(Long CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>角色的更新时间，<strong>Unix时间戳（毫秒）</strong></p> 
     * @return ModifiedTime <p>角色的更新时间，<strong>Unix时间戳（毫秒）</strong></p>
     */
    public Long getModifiedTime() {
        return this.ModifiedTime;
    }

    /**
     * Set <p>角色的更新时间，<strong>Unix时间戳（毫秒）</strong></p>
     * @param ModifiedTime <p>角色的更新时间，<strong>Unix时间戳（毫秒）</strong></p>
     */
    public void setModifiedTime(Long ModifiedTime) {
        this.ModifiedTime = ModifiedTime;
    }

    /**
     * Get <p>权限类型，默认按集群授权（Cluster：集群级别；TopicAndGroup：主题&amp;消费组级别）</p> 
     * @return PermType <p>权限类型，默认按集群授权（Cluster：集群级别；TopicAndGroup：主题&amp;消费组级别）</p>
     */
    public String getPermType() {
        return this.PermType;
    }

    /**
     * Set <p>权限类型，默认按集群授权（Cluster：集群级别；TopicAndGroup：主题&amp;消费组级别）</p>
     * @param PermType <p>权限类型，默认按集群授权（Cluster：集群级别；TopicAndGroup：主题&amp;消费组级别）</p>
     */
    public void setPermType(String PermType) {
        this.PermType = PermType;
    }

    /**
     * Get <p>Topic和Group维度权限配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DetailedRolePerms <p>Topic和Group维度权限配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DetailedRolePerm [] getDetailedRolePerms() {
        return this.DetailedRolePerms;
    }

    /**
     * Set <p>Topic和Group维度权限配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DetailedRolePerms <p>Topic和Group维度权限配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDetailedRolePerms(DetailedRolePerm [] DetailedRolePerms) {
        this.DetailedRolePerms = DetailedRolePerms;
    }

    /**
     * Get <p>此角色对相关Topic的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TopicPerm <p>此角色对相关Topic的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourcePermVo getTopicPerm() {
        return this.TopicPerm;
    }

    /**
     * Set <p>此角色对相关Topic的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TopicPerm <p>此角色对相关Topic的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTopicPerm(ResourcePermVo TopicPerm) {
        this.TopicPerm = TopicPerm;
    }

    /**
     * Get <p>此角色对相关ConsumeGroup的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GroupPerm <p>此角色对相关ConsumeGroup的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourcePermVo getGroupPerm() {
        return this.GroupPerm;
    }

    /**
     * Set <p>此角色对相关ConsumeGroup的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GroupPerm <p>此角色对相关ConsumeGroup的权限明细</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGroupPerm(ResourcePermVo GroupPerm) {
        this.GroupPerm = GroupPerm;
    }

    public RoleItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RoleItem(RoleItem source) {
        if (source.RoleName != null) {
            this.RoleName = new String(source.RoleName);
        }
        if (source.PermRead != null) {
            this.PermRead = new Boolean(source.PermRead);
        }
        if (source.PermWrite != null) {
            this.PermWrite = new Boolean(source.PermWrite);
        }
        if (source.AccessKey != null) {
            this.AccessKey = new String(source.AccessKey);
        }
        if (source.SecretKey != null) {
            this.SecretKey = new String(source.SecretKey);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new Long(source.CreatedTime);
        }
        if (source.ModifiedTime != null) {
            this.ModifiedTime = new Long(source.ModifiedTime);
        }
        if (source.PermType != null) {
            this.PermType = new String(source.PermType);
        }
        if (source.DetailedRolePerms != null) {
            this.DetailedRolePerms = new DetailedRolePerm[source.DetailedRolePerms.length];
            for (int i = 0; i < source.DetailedRolePerms.length; i++) {
                this.DetailedRolePerms[i] = new DetailedRolePerm(source.DetailedRolePerms[i]);
            }
        }
        if (source.TopicPerm != null) {
            this.TopicPerm = new ResourcePermVo(source.TopicPerm);
        }
        if (source.GroupPerm != null) {
            this.GroupPerm = new ResourcePermVo(source.GroupPerm);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RoleName", this.RoleName);
        this.setParamSimple(map, prefix + "PermRead", this.PermRead);
        this.setParamSimple(map, prefix + "PermWrite", this.PermWrite);
        this.setParamSimple(map, prefix + "AccessKey", this.AccessKey);
        this.setParamSimple(map, prefix + "SecretKey", this.SecretKey);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "ModifiedTime", this.ModifiedTime);
        this.setParamSimple(map, prefix + "PermType", this.PermType);
        this.setParamArrayObj(map, prefix + "DetailedRolePerms.", this.DetailedRolePerms);
        this.setParamObj(map, prefix + "TopicPerm.", this.TopicPerm);
        this.setParamObj(map, prefix + "GroupPerm.", this.GroupPerm);

    }
}

