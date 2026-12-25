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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateBillingResourceGroupRequest extends AbstractModel {

    /**
    * <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>资源组标签列表<br>注意：此字段从腾讯云标签服务获取。</p>
    */
    @SerializedName("TagSet")
    @Expose
    private Tag [] TagSet;

    /**
    * <p>纳管资源组类型，可填空、NORMAL、SW</p>
    */
    @SerializedName("SWType")
    @Expose
    private String SWType;

    /**
    * <p>调度策略</p>
    */
    @SerializedName("ScheduleStrategy")
    @Expose
    private String ScheduleStrategy;

    /**
    * <p>是否限制GPU按比例申请资源</p>
    */
    @SerializedName("GpuPackageEnabled")
    @Expose
    private Boolean GpuPackageEnabled;

    /**
    * <p>资源组负责人</p>
    */
    @SerializedName("SupervisorUins")
    @Expose
    private String [] SupervisorUins;

    /**
    * <p>资源出借范围</p>
    */
    @SerializedName("ResourceLendingScopes")
    @Expose
    private String [] ResourceLendingScopes;

    /**
    * <p>是否热备资源组</p>
    */
    @SerializedName("IsHotBackupResourceGroup")
    @Expose
    private Boolean IsHotBackupResourceGroup;

    /**
    * <p>需要关联的工作空间ID列表</p>
    */
    @SerializedName("AttachedWorkspaceIds")
    @Expose
    private String [] AttachedWorkspaceIds;

    /**
    * <p>是否启用空间编辑, true-启用，false-禁用</p>
    */
    @SerializedName("SpaceEditEnabled")
    @Expose
    private Boolean SpaceEditEnabled;

    /**
    * <p>第三方资源组关联的VpcId</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>第三方资源组关联的子网ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>资源组节点来源类型</p><p>枚举值：</p><ul><li>TIDE： 潮汐</li><li>EXCLUSIVE： 独占</li></ul>
    */
    @SerializedName("ResourceMode")
    @Expose
    private String ResourceMode;

    /**
    * <p>调度策略模式：form=表单模式，json=JSON模式；不传默认 json</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
    */
    @SerializedName("ScheduleStrategyMode")
    @Expose
    private String ScheduleStrategyMode;

    /**
    * <p>表单模式调度策略参数</p>
    */
    @SerializedName("ScheduleStrategyForm")
    @Expose
    private ScheduleStrategyForm ScheduleStrategyForm;

    /**
     * Get <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p> 
     * @return Name <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
     * @param Name <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p> 
     * @return Type <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
     * @param Type <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>资源组标签列表<br>注意：此字段从腾讯云标签服务获取。</p> 
     * @return TagSet <p>资源组标签列表<br>注意：此字段从腾讯云标签服务获取。</p>
     */
    public Tag [] getTagSet() {
        return this.TagSet;
    }

    /**
     * Set <p>资源组标签列表<br>注意：此字段从腾讯云标签服务获取。</p>
     * @param TagSet <p>资源组标签列表<br>注意：此字段从腾讯云标签服务获取。</p>
     */
    public void setTagSet(Tag [] TagSet) {
        this.TagSet = TagSet;
    }

    /**
     * Get <p>纳管资源组类型，可填空、NORMAL、SW</p> 
     * @return SWType <p>纳管资源组类型，可填空、NORMAL、SW</p>
     */
    public String getSWType() {
        return this.SWType;
    }

    /**
     * Set <p>纳管资源组类型，可填空、NORMAL、SW</p>
     * @param SWType <p>纳管资源组类型，可填空、NORMAL、SW</p>
     */
    public void setSWType(String SWType) {
        this.SWType = SWType;
    }

    /**
     * Get <p>调度策略</p> 
     * @return ScheduleStrategy <p>调度策略</p>
     */
    public String getScheduleStrategy() {
        return this.ScheduleStrategy;
    }

    /**
     * Set <p>调度策略</p>
     * @param ScheduleStrategy <p>调度策略</p>
     */
    public void setScheduleStrategy(String ScheduleStrategy) {
        this.ScheduleStrategy = ScheduleStrategy;
    }

    /**
     * Get <p>是否限制GPU按比例申请资源</p> 
     * @return GpuPackageEnabled <p>是否限制GPU按比例申请资源</p>
     */
    public Boolean getGpuPackageEnabled() {
        return this.GpuPackageEnabled;
    }

    /**
     * Set <p>是否限制GPU按比例申请资源</p>
     * @param GpuPackageEnabled <p>是否限制GPU按比例申请资源</p>
     */
    public void setGpuPackageEnabled(Boolean GpuPackageEnabled) {
        this.GpuPackageEnabled = GpuPackageEnabled;
    }

    /**
     * Get <p>资源组负责人</p> 
     * @return SupervisorUins <p>资源组负责人</p>
     */
    public String [] getSupervisorUins() {
        return this.SupervisorUins;
    }

    /**
     * Set <p>资源组负责人</p>
     * @param SupervisorUins <p>资源组负责人</p>
     */
    public void setSupervisorUins(String [] SupervisorUins) {
        this.SupervisorUins = SupervisorUins;
    }

    /**
     * Get <p>资源出借范围</p> 
     * @return ResourceLendingScopes <p>资源出借范围</p>
     */
    public String [] getResourceLendingScopes() {
        return this.ResourceLendingScopes;
    }

    /**
     * Set <p>资源出借范围</p>
     * @param ResourceLendingScopes <p>资源出借范围</p>
     */
    public void setResourceLendingScopes(String [] ResourceLendingScopes) {
        this.ResourceLendingScopes = ResourceLendingScopes;
    }

    /**
     * Get <p>是否热备资源组</p> 
     * @return IsHotBackupResourceGroup <p>是否热备资源组</p>
     */
    public Boolean getIsHotBackupResourceGroup() {
        return this.IsHotBackupResourceGroup;
    }

    /**
     * Set <p>是否热备资源组</p>
     * @param IsHotBackupResourceGroup <p>是否热备资源组</p>
     */
    public void setIsHotBackupResourceGroup(Boolean IsHotBackupResourceGroup) {
        this.IsHotBackupResourceGroup = IsHotBackupResourceGroup;
    }

    /**
     * Get <p>需要关联的工作空间ID列表</p> 
     * @return AttachedWorkspaceIds <p>需要关联的工作空间ID列表</p>
     */
    public String [] getAttachedWorkspaceIds() {
        return this.AttachedWorkspaceIds;
    }

    /**
     * Set <p>需要关联的工作空间ID列表</p>
     * @param AttachedWorkspaceIds <p>需要关联的工作空间ID列表</p>
     */
    public void setAttachedWorkspaceIds(String [] AttachedWorkspaceIds) {
        this.AttachedWorkspaceIds = AttachedWorkspaceIds;
    }

    /**
     * Get <p>是否启用空间编辑, true-启用，false-禁用</p> 
     * @return SpaceEditEnabled <p>是否启用空间编辑, true-启用，false-禁用</p>
     */
    public Boolean getSpaceEditEnabled() {
        return this.SpaceEditEnabled;
    }

    /**
     * Set <p>是否启用空间编辑, true-启用，false-禁用</p>
     * @param SpaceEditEnabled <p>是否启用空间编辑, true-启用，false-禁用</p>
     */
    public void setSpaceEditEnabled(Boolean SpaceEditEnabled) {
        this.SpaceEditEnabled = SpaceEditEnabled;
    }

    /**
     * Get <p>第三方资源组关联的VpcId</p> 
     * @return VpcId <p>第三方资源组关联的VpcId</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>第三方资源组关联的VpcId</p>
     * @param VpcId <p>第三方资源组关联的VpcId</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>第三方资源组关联的子网ID</p> 
     * @return SubnetId <p>第三方资源组关联的子网ID</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>第三方资源组关联的子网ID</p>
     * @param SubnetId <p>第三方资源组关联的子网ID</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>资源组节点来源类型</p><p>枚举值：</p><ul><li>TIDE： 潮汐</li><li>EXCLUSIVE： 独占</li></ul> 
     * @return ResourceMode <p>资源组节点来源类型</p><p>枚举值：</p><ul><li>TIDE： 潮汐</li><li>EXCLUSIVE： 独占</li></ul>
     */
    public String getResourceMode() {
        return this.ResourceMode;
    }

    /**
     * Set <p>资源组节点来源类型</p><p>枚举值：</p><ul><li>TIDE： 潮汐</li><li>EXCLUSIVE： 独占</li></ul>
     * @param ResourceMode <p>资源组节点来源类型</p><p>枚举值：</p><ul><li>TIDE： 潮汐</li><li>EXCLUSIVE： 独占</li></ul>
     */
    public void setResourceMode(String ResourceMode) {
        this.ResourceMode = ResourceMode;
    }

    /**
     * Get <p>调度策略模式：form=表单模式，json=JSON模式；不传默认 json</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul> 
     * @return ScheduleStrategyMode <p>调度策略模式：form=表单模式，json=JSON模式；不传默认 json</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
     */
    public String getScheduleStrategyMode() {
        return this.ScheduleStrategyMode;
    }

    /**
     * Set <p>调度策略模式：form=表单模式，json=JSON模式；不传默认 json</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
     * @param ScheduleStrategyMode <p>调度策略模式：form=表单模式，json=JSON模式；不传默认 json</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
     */
    public void setScheduleStrategyMode(String ScheduleStrategyMode) {
        this.ScheduleStrategyMode = ScheduleStrategyMode;
    }

    /**
     * Get <p>表单模式调度策略参数</p> 
     * @return ScheduleStrategyForm <p>表单模式调度策略参数</p>
     */
    public ScheduleStrategyForm getScheduleStrategyForm() {
        return this.ScheduleStrategyForm;
    }

    /**
     * Set <p>表单模式调度策略参数</p>
     * @param ScheduleStrategyForm <p>表单模式调度策略参数</p>
     */
    public void setScheduleStrategyForm(ScheduleStrategyForm ScheduleStrategyForm) {
        this.ScheduleStrategyForm = ScheduleStrategyForm;
    }

    public CreateBillingResourceGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateBillingResourceGroupRequest(CreateBillingResourceGroupRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.TagSet != null) {
            this.TagSet = new Tag[source.TagSet.length];
            for (int i = 0; i < source.TagSet.length; i++) {
                this.TagSet[i] = new Tag(source.TagSet[i]);
            }
        }
        if (source.SWType != null) {
            this.SWType = new String(source.SWType);
        }
        if (source.ScheduleStrategy != null) {
            this.ScheduleStrategy = new String(source.ScheduleStrategy);
        }
        if (source.GpuPackageEnabled != null) {
            this.GpuPackageEnabled = new Boolean(source.GpuPackageEnabled);
        }
        if (source.SupervisorUins != null) {
            this.SupervisorUins = new String[source.SupervisorUins.length];
            for (int i = 0; i < source.SupervisorUins.length; i++) {
                this.SupervisorUins[i] = new String(source.SupervisorUins[i]);
            }
        }
        if (source.ResourceLendingScopes != null) {
            this.ResourceLendingScopes = new String[source.ResourceLendingScopes.length];
            for (int i = 0; i < source.ResourceLendingScopes.length; i++) {
                this.ResourceLendingScopes[i] = new String(source.ResourceLendingScopes[i]);
            }
        }
        if (source.IsHotBackupResourceGroup != null) {
            this.IsHotBackupResourceGroup = new Boolean(source.IsHotBackupResourceGroup);
        }
        if (source.AttachedWorkspaceIds != null) {
            this.AttachedWorkspaceIds = new String[source.AttachedWorkspaceIds.length];
            for (int i = 0; i < source.AttachedWorkspaceIds.length; i++) {
                this.AttachedWorkspaceIds[i] = new String(source.AttachedWorkspaceIds[i]);
            }
        }
        if (source.SpaceEditEnabled != null) {
            this.SpaceEditEnabled = new Boolean(source.SpaceEditEnabled);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.ResourceMode != null) {
            this.ResourceMode = new String(source.ResourceMode);
        }
        if (source.ScheduleStrategyMode != null) {
            this.ScheduleStrategyMode = new String(source.ScheduleStrategyMode);
        }
        if (source.ScheduleStrategyForm != null) {
            this.ScheduleStrategyForm = new ScheduleStrategyForm(source.ScheduleStrategyForm);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArrayObj(map, prefix + "TagSet.", this.TagSet);
        this.setParamSimple(map, prefix + "SWType", this.SWType);
        this.setParamSimple(map, prefix + "ScheduleStrategy", this.ScheduleStrategy);
        this.setParamSimple(map, prefix + "GpuPackageEnabled", this.GpuPackageEnabled);
        this.setParamArraySimple(map, prefix + "SupervisorUins.", this.SupervisorUins);
        this.setParamArraySimple(map, prefix + "ResourceLendingScopes.", this.ResourceLendingScopes);
        this.setParamSimple(map, prefix + "IsHotBackupResourceGroup", this.IsHotBackupResourceGroup);
        this.setParamArraySimple(map, prefix + "AttachedWorkspaceIds.", this.AttachedWorkspaceIds);
        this.setParamSimple(map, prefix + "SpaceEditEnabled", this.SpaceEditEnabled);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "ResourceMode", this.ResourceMode);
        this.setParamSimple(map, prefix + "ScheduleStrategyMode", this.ScheduleStrategyMode);
        this.setParamObj(map, prefix + "ScheduleStrategyForm.", this.ScheduleStrategyForm);

    }
}

