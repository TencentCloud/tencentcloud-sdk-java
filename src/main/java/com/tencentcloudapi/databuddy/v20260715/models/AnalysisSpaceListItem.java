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

public class AnalysisSpaceListItem extends AbstractModel {

    /**
    * <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>分析空间名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>分析空间描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>创建人 UIN</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>创建时间，毫秒级 Unix 时间戳</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>分析空间绑定计算资源id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>分析空间绑定计算资源类型标签</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerName")
    @Expose
    private String OwnerName;

    /**
    * <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
    * <p>最新更新人uin</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>最新更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>健康度汇总（2026-11），用于列表页健康状态标签。</p>
    */
    @SerializedName("Health")
    @Expose
    private AnalysisAgentHealth Health;

    /**
    * <p>数据资产准备状态：READY / PREPARING / FAILED；PREPARING 时前端应禁用对话等入口</p>
    */
    @SerializedName("PrepareStatus")
    @Expose
    private String PrepareStatus;

    /**
    * <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
    */
    @SerializedName("PrepareError")
    @Expose
    private String PrepareError;

    /**
    * <p>分析智能体绑定知识库id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("KbId")
    @Expose
    private String KbId;

    /**
     * Get <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p> 
     * @return AnalysisSpaceId <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     * @param AnalysisSpaceId <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>分析空间名称</p> 
     * @return Name <p>分析空间名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>分析空间名称</p>
     * @param Name <p>分析空间名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>分析空间描述</p> 
     * @return Description <p>分析空间描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>分析空间描述</p>
     * @param Description <p>分析空间描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>创建人 UIN</p> 
     * @return CreateUserUin <p>创建人 UIN</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>创建人 UIN</p>
     * @param CreateUserUin <p>创建人 UIN</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>创建时间，毫秒级 Unix 时间戳</p> 
     * @return CreateTime <p>创建时间，毫秒级 Unix 时间戳</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间，毫秒级 Unix 时间戳</p>
     * @param CreateTime <p>创建时间，毫秒级 Unix 时间戳</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p> 
     * @return SpaceType <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
     * @param SpaceType <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>分析空间绑定计算资源id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ComputeResourceId <p>分析空间绑定计算资源id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>分析空间绑定计算资源id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ComputeResourceId <p>分析空间绑定计算资源id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>分析空间绑定计算资源类型标签</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClusterType <p>分析空间绑定计算资源类型标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>分析空间绑定计算资源类型标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClusterType <p>分析空间绑定计算资源类型标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerName <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerName() {
        return this.OwnerName;
    }

    /**
     * Set <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerName <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerName(String OwnerName) {
        this.OwnerName = OwnerName;
    }

    /**
     * Get <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Avatar <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAvatar() {
        return this.Avatar;
    }

    /**
     * Set <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Avatar <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAvatar(String Avatar) {
        this.Avatar = Avatar;
    }

    /**
     * Get <p>最新更新人uin</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateUserUin <p>最新更新人uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>最新更新人uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateUserUin <p>最新更新人uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get <p>最新更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModifyTime <p>最新更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>最新更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModifyTime <p>最新更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>健康度汇总（2026-11），用于列表页健康状态标签。</p> 
     * @return Health <p>健康度汇总（2026-11），用于列表页健康状态标签。</p>
     */
    public AnalysisAgentHealth getHealth() {
        return this.Health;
    }

    /**
     * Set <p>健康度汇总（2026-11），用于列表页健康状态标签。</p>
     * @param Health <p>健康度汇总（2026-11），用于列表页健康状态标签。</p>
     */
    public void setHealth(AnalysisAgentHealth Health) {
        this.Health = Health;
    }

    /**
     * Get <p>数据资产准备状态：READY / PREPARING / FAILED；PREPARING 时前端应禁用对话等入口</p> 
     * @return PrepareStatus <p>数据资产准备状态：READY / PREPARING / FAILED；PREPARING 时前端应禁用对话等入口</p>
     */
    public String getPrepareStatus() {
        return this.PrepareStatus;
    }

    /**
     * Set <p>数据资产准备状态：READY / PREPARING / FAILED；PREPARING 时前端应禁用对话等入口</p>
     * @param PrepareStatus <p>数据资产准备状态：READY / PREPARING / FAILED；PREPARING 时前端应禁用对话等入口</p>
     */
    public void setPrepareStatus(String PrepareStatus) {
        this.PrepareStatus = PrepareStatus;
    }

    /**
     * Get <p>最近一次准备失败的原因，仅 FAILED 时有值</p> 
     * @return PrepareError <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
     */
    public String getPrepareError() {
        return this.PrepareError;
    }

    /**
     * Set <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
     * @param PrepareError <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
     */
    public void setPrepareError(String PrepareError) {
        this.PrepareError = PrepareError;
    }

    /**
     * Get <p>分析智能体绑定知识库id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return KbId <p>分析智能体绑定知识库id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKbId() {
        return this.KbId;
    }

    /**
     * Set <p>分析智能体绑定知识库id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param KbId <p>分析智能体绑定知识库id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKbId(String KbId) {
        this.KbId = KbId;
    }

    public AnalysisSpaceListItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisSpaceListItem(AnalysisSpaceListItem source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.SpaceType != null) {
            this.SpaceType = new Long(source.SpaceType);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
        if (source.ClusterType != null) {
            this.ClusterType = new String(source.ClusterType);
        }
        if (source.OwnerName != null) {
            this.OwnerName = new String(source.OwnerName);
        }
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Health != null) {
            this.Health = new AnalysisAgentHealth(source.Health);
        }
        if (source.PrepareStatus != null) {
            this.PrepareStatus = new String(source.PrepareStatus);
        }
        if (source.PrepareError != null) {
            this.PrepareError = new String(source.PrepareError);
        }
        if (source.KbId != null) {
            this.KbId = new String(source.KbId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "OwnerName", this.OwnerName);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamObj(map, prefix + "Health.", this.Health);
        this.setParamSimple(map, prefix + "PrepareStatus", this.PrepareStatus);
        this.setParamSimple(map, prefix + "PrepareError", this.PrepareError);
        this.setParamSimple(map, prefix + "KbId", this.KbId);

    }
}

