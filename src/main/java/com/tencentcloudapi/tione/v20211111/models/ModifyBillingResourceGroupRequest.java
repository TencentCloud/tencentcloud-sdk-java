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

public class ModifyBillingResourceGroupRequest extends AbstractModel {

    /**
    * <p>资源组id</p>
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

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
    * <p>资源组标签列表</p>
    */
    @SerializedName("TagSet")
    @Expose
    private Tag [] TagSet;

    /**
    * <p>资源组调度策略</p>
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
    * <p>更多配置开启模块</p>
    */
    @SerializedName("EnableModels")
    @Expose
    private String [] EnableModels;

    /**
    * <p>规格模版</p>
    */
    @SerializedName("SpecTemps")
    @Expose
    private SpecTemp [] SpecTemps;

    /**
    * <p>预设资源开关：枚举值： CLOSE,GPU.TEMPLATE</p>
    */
    @SerializedName("PresetResourceSwitch")
    @Expose
    private String PresetResourceSwitch;

    /**
    * <p>是否可修改预设资源</p>
    */
    @SerializedName("IsCanModifyPreset")
    @Expose
    private Boolean IsCanModifyPreset;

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
    * <p>源组回收策略，取值范围：unified-scheduling（统一调度）或 force-reclaim（强制回收）</p>
    */
    @SerializedName("ReclaimPolicy")
    @Expose
    private String ReclaimPolicy;

    /**
    * <p>是否启用空间编辑, true-启用，false-禁用</p>
    */
    @SerializedName("SpaceEditEnabled")
    @Expose
    private Boolean SpaceEditEnabled;

    /**
    * <p>调度策略模式</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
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
     * Get <p>资源组id</p> 
     * @return ResourceGroupId <p>资源组id</p>
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set <p>资源组id</p>
     * @param ResourceGroupId <p>资源组id</p>
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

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
     * Get <p>资源组标签列表</p> 
     * @return TagSet <p>资源组标签列表</p>
     */
    public Tag [] getTagSet() {
        return this.TagSet;
    }

    /**
     * Set <p>资源组标签列表</p>
     * @param TagSet <p>资源组标签列表</p>
     */
    public void setTagSet(Tag [] TagSet) {
        this.TagSet = TagSet;
    }

    /**
     * Get <p>资源组调度策略</p> 
     * @return ScheduleStrategy <p>资源组调度策略</p>
     */
    public String getScheduleStrategy() {
        return this.ScheduleStrategy;
    }

    /**
     * Set <p>资源组调度策略</p>
     * @param ScheduleStrategy <p>资源组调度策略</p>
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
     * Get <p>更多配置开启模块</p> 
     * @return EnableModels <p>更多配置开启模块</p>
     */
    public String [] getEnableModels() {
        return this.EnableModels;
    }

    /**
     * Set <p>更多配置开启模块</p>
     * @param EnableModels <p>更多配置开启模块</p>
     */
    public void setEnableModels(String [] EnableModels) {
        this.EnableModels = EnableModels;
    }

    /**
     * Get <p>规格模版</p> 
     * @return SpecTemps <p>规格模版</p>
     */
    public SpecTemp [] getSpecTemps() {
        return this.SpecTemps;
    }

    /**
     * Set <p>规格模版</p>
     * @param SpecTemps <p>规格模版</p>
     */
    public void setSpecTemps(SpecTemp [] SpecTemps) {
        this.SpecTemps = SpecTemps;
    }

    /**
     * Get <p>预设资源开关：枚举值： CLOSE,GPU.TEMPLATE</p> 
     * @return PresetResourceSwitch <p>预设资源开关：枚举值： CLOSE,GPU.TEMPLATE</p>
     */
    public String getPresetResourceSwitch() {
        return this.PresetResourceSwitch;
    }

    /**
     * Set <p>预设资源开关：枚举值： CLOSE,GPU.TEMPLATE</p>
     * @param PresetResourceSwitch <p>预设资源开关：枚举值： CLOSE,GPU.TEMPLATE</p>
     */
    public void setPresetResourceSwitch(String PresetResourceSwitch) {
        this.PresetResourceSwitch = PresetResourceSwitch;
    }

    /**
     * Get <p>是否可修改预设资源</p> 
     * @return IsCanModifyPreset <p>是否可修改预设资源</p>
     */
    public Boolean getIsCanModifyPreset() {
        return this.IsCanModifyPreset;
    }

    /**
     * Set <p>是否可修改预设资源</p>
     * @param IsCanModifyPreset <p>是否可修改预设资源</p>
     */
    public void setIsCanModifyPreset(Boolean IsCanModifyPreset) {
        this.IsCanModifyPreset = IsCanModifyPreset;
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
     * Get <p>源组回收策略，取值范围：unified-scheduling（统一调度）或 force-reclaim（强制回收）</p> 
     * @return ReclaimPolicy <p>源组回收策略，取值范围：unified-scheduling（统一调度）或 force-reclaim（强制回收）</p>
     */
    public String getReclaimPolicy() {
        return this.ReclaimPolicy;
    }

    /**
     * Set <p>源组回收策略，取值范围：unified-scheduling（统一调度）或 force-reclaim（强制回收）</p>
     * @param ReclaimPolicy <p>源组回收策略，取值范围：unified-scheduling（统一调度）或 force-reclaim（强制回收）</p>
     */
    public void setReclaimPolicy(String ReclaimPolicy) {
        this.ReclaimPolicy = ReclaimPolicy;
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
     * Get <p>调度策略模式</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul> 
     * @return ScheduleStrategyMode <p>调度策略模式</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
     */
    public String getScheduleStrategyMode() {
        return this.ScheduleStrategyMode;
    }

    /**
     * Set <p>调度策略模式</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
     * @param ScheduleStrategyMode <p>调度策略模式</p><p>枚举值：</p><ul><li>form： 表单模式</li><li>json： JSON模式</li></ul>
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

    public ModifyBillingResourceGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyBillingResourceGroupRequest(ModifyBillingResourceGroupRequest source) {
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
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
        if (source.ScheduleStrategy != null) {
            this.ScheduleStrategy = new String(source.ScheduleStrategy);
        }
        if (source.GpuPackageEnabled != null) {
            this.GpuPackageEnabled = new Boolean(source.GpuPackageEnabled);
        }
        if (source.EnableModels != null) {
            this.EnableModels = new String[source.EnableModels.length];
            for (int i = 0; i < source.EnableModels.length; i++) {
                this.EnableModels[i] = new String(source.EnableModels[i]);
            }
        }
        if (source.SpecTemps != null) {
            this.SpecTemps = new SpecTemp[source.SpecTemps.length];
            for (int i = 0; i < source.SpecTemps.length; i++) {
                this.SpecTemps[i] = new SpecTemp(source.SpecTemps[i]);
            }
        }
        if (source.PresetResourceSwitch != null) {
            this.PresetResourceSwitch = new String(source.PresetResourceSwitch);
        }
        if (source.IsCanModifyPreset != null) {
            this.IsCanModifyPreset = new Boolean(source.IsCanModifyPreset);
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
        if (source.ReclaimPolicy != null) {
            this.ReclaimPolicy = new String(source.ReclaimPolicy);
        }
        if (source.SpaceEditEnabled != null) {
            this.SpaceEditEnabled = new Boolean(source.SpaceEditEnabled);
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
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArrayObj(map, prefix + "TagSet.", this.TagSet);
        this.setParamSimple(map, prefix + "ScheduleStrategy", this.ScheduleStrategy);
        this.setParamSimple(map, prefix + "GpuPackageEnabled", this.GpuPackageEnabled);
        this.setParamArraySimple(map, prefix + "EnableModels.", this.EnableModels);
        this.setParamArrayObj(map, prefix + "SpecTemps.", this.SpecTemps);
        this.setParamSimple(map, prefix + "PresetResourceSwitch", this.PresetResourceSwitch);
        this.setParamSimple(map, prefix + "IsCanModifyPreset", this.IsCanModifyPreset);
        this.setParamArraySimple(map, prefix + "SupervisorUins.", this.SupervisorUins);
        this.setParamArraySimple(map, prefix + "ResourceLendingScopes.", this.ResourceLendingScopes);
        this.setParamSimple(map, prefix + "ReclaimPolicy", this.ReclaimPolicy);
        this.setParamSimple(map, prefix + "SpaceEditEnabled", this.SpaceEditEnabled);
        this.setParamSimple(map, prefix + "ScheduleStrategyMode", this.ScheduleStrategyMode);
        this.setParamObj(map, prefix + "ScheduleStrategyForm.", this.ScheduleStrategyForm);

    }
}

