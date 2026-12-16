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

public class TagItem extends AbstractModel {

    /**
    * 标签主键ID
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 标签名称
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * 标签描述
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 工作空间：all-跨工作空间，其他值-工作空间隔离
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * 管控状态；枚举值：1-UNCONTROLLED:未管控，2-SYSTEM_CONTROLLED:系统定义已管控，3-CUSTOMER_CONTROLLED:用户自定义已管控
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * 创建人腾讯云子账号UIN
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * 最后修改人腾讯云子账号UIN
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * 创建时间（毫秒时间戳）
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 更新时间（毫秒时间戳）
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * 标签值列表；TagType=4（脱敏标签）时可为空
    */
    @SerializedName("TagValues")
    @Expose
    private TagValueItem [] TagValues;

    /**
    * 标签类型；枚举值：1-GOVERNANCE_LABEL:治理标签，2-CUSTOM_LABEL:自定义标签，3-PROPERTY_LABEL:属性标签，4-DESENSITIZATION_LABEL:脱敏标签
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * 标签来源类型：1-系统，2-自定义
    */
    @SerializedName("SourceType")
    @Expose
    private Long SourceType;

    /**
    * 安全规范类型（仅Type=4有效）；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
    * 关联的脱敏策略简要信息（仅Type=4时回填）
    */
    @SerializedName("MaskPolicy")
    @Expose
    private TagMaskPolicyBrief MaskPolicy;

    /**
    * 是否已软删进回收站（v3.5 新增）；ListTags 恒返回 false（回收站不通过 OpenAPI 暴露）
    */
    @SerializedName("IsDeleted")
    @Expose
    private Boolean IsDeleted;

    /**
    * 删除人 UIN（仅 IsDeleted=true 时有值）
    */
    @SerializedName("DeletedBy")
    @Expose
    private String DeletedBy;

    /**
    * 删除时间（13 位毫秒时间戳，仅 IsDeleted=true 时有值；0 表示未知）
    */
    @SerializedName("DeletedTime")
    @Expose
    private String DeletedTime;

    /**
     * Get 标签主键ID 
     * @return TagId 标签主键ID
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签主键ID
     * @param TagId 标签主键ID
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 标签名称 
     * @return TagName 标签名称
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set 标签名称
     * @param TagName 标签名称
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get 标签描述 
     * @return Description 标签描述
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 标签描述
     * @param Description 标签描述
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 工作空间：all-跨工作空间，其他值-工作空间隔离 
     * @return WorkspaceId 工作空间：all-跨工作空间，其他值-工作空间隔离
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set 工作空间：all-跨工作空间，其他值-工作空间隔离
     * @param WorkspaceId 工作空间：all-跨工作空间，其他值-工作空间隔离
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get 管控状态；枚举值：1-UNCONTROLLED:未管控，2-SYSTEM_CONTROLLED:系统定义已管控，3-CUSTOMER_CONTROLLED:用户自定义已管控 
     * @return Control 管控状态；枚举值：1-UNCONTROLLED:未管控，2-SYSTEM_CONTROLLED:系统定义已管控，3-CUSTOMER_CONTROLLED:用户自定义已管控
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set 管控状态；枚举值：1-UNCONTROLLED:未管控，2-SYSTEM_CONTROLLED:系统定义已管控，3-CUSTOMER_CONTROLLED:用户自定义已管控
     * @param Control 管控状态；枚举值：1-UNCONTROLLED:未管控，2-SYSTEM_CONTROLLED:系统定义已管控，3-CUSTOMER_CONTROLLED:用户自定义已管控
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get 创建人腾讯云子账号UIN 
     * @return CreateUserUin 创建人腾讯云子账号UIN
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set 创建人腾讯云子账号UIN
     * @param CreateUserUin 创建人腾讯云子账号UIN
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get 最后修改人腾讯云子账号UIN 
     * @return UpdateUserUin 最后修改人腾讯云子账号UIN
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set 最后修改人腾讯云子账号UIN
     * @param UpdateUserUin 最后修改人腾讯云子账号UIN
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get 创建时间（毫秒时间戳） 
     * @return CreateTime 创建时间（毫秒时间戳）
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间（毫秒时间戳）
     * @param CreateTime 创建时间（毫秒时间戳）
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 更新时间（毫秒时间戳） 
     * @return ModifyTime 更新时间（毫秒时间戳）
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set 更新时间（毫秒时间戳）
     * @param ModifyTime 更新时间（毫秒时间戳）
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get 标签值列表；TagType=4（脱敏标签）时可为空 
     * @return TagValues 标签值列表；TagType=4（脱敏标签）时可为空
     */
    public TagValueItem [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set 标签值列表；TagType=4（脱敏标签）时可为空
     * @param TagValues 标签值列表；TagType=4（脱敏标签）时可为空
     */
    public void setTagValues(TagValueItem [] TagValues) {
        this.TagValues = TagValues;
    }

    /**
     * Get 标签类型；枚举值：1-GOVERNANCE_LABEL:治理标签，2-CUSTOM_LABEL:自定义标签，3-PROPERTY_LABEL:属性标签，4-DESENSITIZATION_LABEL:脱敏标签 
     * @return Type 标签类型；枚举值：1-GOVERNANCE_LABEL:治理标签，2-CUSTOM_LABEL:自定义标签，3-PROPERTY_LABEL:属性标签，4-DESENSITIZATION_LABEL:脱敏标签
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set 标签类型；枚举值：1-GOVERNANCE_LABEL:治理标签，2-CUSTOM_LABEL:自定义标签，3-PROPERTY_LABEL:属性标签，4-DESENSITIZATION_LABEL:脱敏标签
     * @param Type 标签类型；枚举值：1-GOVERNANCE_LABEL:治理标签，2-CUSTOM_LABEL:自定义标签，3-PROPERTY_LABEL:属性标签，4-DESENSITIZATION_LABEL:脱敏标签
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get 标签来源类型：1-系统，2-自定义 
     * @return SourceType 标签来源类型：1-系统，2-自定义
     */
    public Long getSourceType() {
        return this.SourceType;
    }

    /**
     * Set 标签来源类型：1-系统，2-自定义
     * @param SourceType 标签来源类型：1-系统，2-自定义
     */
    public void setSourceType(Long SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get 安全规范类型（仅Type=4有效）；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA 
     * @return SecurityTypes 安全规范类型（仅Type=4有效）；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set 安全规范类型（仅Type=4有效）；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
     * @param SecurityTypes 安全规范类型（仅Type=4有效）；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get 关联的脱敏策略简要信息（仅Type=4时回填） 
     * @return MaskPolicy 关联的脱敏策略简要信息（仅Type=4时回填）
     */
    public TagMaskPolicyBrief getMaskPolicy() {
        return this.MaskPolicy;
    }

    /**
     * Set 关联的脱敏策略简要信息（仅Type=4时回填）
     * @param MaskPolicy 关联的脱敏策略简要信息（仅Type=4时回填）
     */
    public void setMaskPolicy(TagMaskPolicyBrief MaskPolicy) {
        this.MaskPolicy = MaskPolicy;
    }

    /**
     * Get 是否已软删进回收站（v3.5 新增）；ListTags 恒返回 false（回收站不通过 OpenAPI 暴露） 
     * @return IsDeleted 是否已软删进回收站（v3.5 新增）；ListTags 恒返回 false（回收站不通过 OpenAPI 暴露）
     */
    public Boolean getIsDeleted() {
        return this.IsDeleted;
    }

    /**
     * Set 是否已软删进回收站（v3.5 新增）；ListTags 恒返回 false（回收站不通过 OpenAPI 暴露）
     * @param IsDeleted 是否已软删进回收站（v3.5 新增）；ListTags 恒返回 false（回收站不通过 OpenAPI 暴露）
     */
    public void setIsDeleted(Boolean IsDeleted) {
        this.IsDeleted = IsDeleted;
    }

    /**
     * Get 删除人 UIN（仅 IsDeleted=true 时有值） 
     * @return DeletedBy 删除人 UIN（仅 IsDeleted=true 时有值）
     */
    public String getDeletedBy() {
        return this.DeletedBy;
    }

    /**
     * Set 删除人 UIN（仅 IsDeleted=true 时有值）
     * @param DeletedBy 删除人 UIN（仅 IsDeleted=true 时有值）
     */
    public void setDeletedBy(String DeletedBy) {
        this.DeletedBy = DeletedBy;
    }

    /**
     * Get 删除时间（13 位毫秒时间戳，仅 IsDeleted=true 时有值；0 表示未知） 
     * @return DeletedTime 删除时间（13 位毫秒时间戳，仅 IsDeleted=true 时有值；0 表示未知）
     */
    public String getDeletedTime() {
        return this.DeletedTime;
    }

    /**
     * Set 删除时间（13 位毫秒时间戳，仅 IsDeleted=true 时有值；0 表示未知）
     * @param DeletedTime 删除时间（13 位毫秒时间戳，仅 IsDeleted=true 时有值；0 表示未知）
     */
    public void setDeletedTime(String DeletedTime) {
        this.DeletedTime = DeletedTime;
    }

    public TagItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagItem(TagItem source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Control != null) {
            this.Control = new Long(source.Control);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.TagValues != null) {
            this.TagValues = new TagValueItem[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new TagValueItem(source.TagValues[i]);
            }
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.SourceType != null) {
            this.SourceType = new Long(source.SourceType);
        }
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new String[source.SecurityTypes.length];
            for (int i = 0; i < source.SecurityTypes.length; i++) {
                this.SecurityTypes[i] = new String(source.SecurityTypes[i]);
            }
        }
        if (source.MaskPolicy != null) {
            this.MaskPolicy = new TagMaskPolicyBrief(source.MaskPolicy);
        }
        if (source.IsDeleted != null) {
            this.IsDeleted = new Boolean(source.IsDeleted);
        }
        if (source.DeletedBy != null) {
            this.DeletedBy = new String(source.DeletedBy);
        }
        if (source.DeletedTime != null) {
            this.DeletedTime = new String(source.DeletedTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamObj(map, prefix + "MaskPolicy.", this.MaskPolicy);
        this.setParamSimple(map, prefix + "IsDeleted", this.IsDeleted);
        this.setParamSimple(map, prefix + "DeletedBy", this.DeletedBy);
        this.setParamSimple(map, prefix + "DeletedTime", this.DeletedTime);

    }
}

