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

public class CreateTagInfo extends AbstractModel {

    /**
    * <p>标签名称（必填，最大长度255）</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>标签描述（可选，最大长度1000）</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>管控状态（可选，默认为 1 未管控）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * <p>标签值列表（可选）；Type=4（脱敏标签）时非必填</p>
    */
    @SerializedName("TagValues")
    @Expose
    private CreateTagValueInfo [] TagValues;

    /**
    * <p>标签类型</p><p>枚举值：</p><ul><li>1：治理标签</li><li>2：自定义标签</li><li>3：属性标签</li><li>4：脱敏标签</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>标签来源类型</p><p>枚举值：</p><ul><li>1：系统标签</li><li>2：自定义标签</li></ul>
    */
    @SerializedName("SourceType")
    @Expose
    private Long SourceType;

    /**
    * <p>安全规范类型列表，仅对脱敏标签（Type=4）有效</p><p>枚举值：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA</p>
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
    * <p>关联的脱敏策略ID（仅当 Type=4 脱敏标签时有效，可空）。空字符串=不关联策略，仅创建标签</p>
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * <p>关联调用方的工作空间ID（仅当 PolicyId 非空时有效）</p>
    */
    @SerializedName("PolicyBindingWorkspaceId")
    @Expose
    private String PolicyBindingWorkspaceId;

    /**
     * Get <p>标签名称（必填，最大长度255）</p> 
     * @return Name <p>标签名称（必填，最大长度255）</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>标签名称（必填，最大长度255）</p>
     * @param Name <p>标签名称（必填，最大长度255）</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>标签描述（可选，最大长度1000）</p> 
     * @return Description <p>标签描述（可选，最大长度1000）</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>标签描述（可选，最大长度1000）</p>
     * @param Description <p>标签描述（可选，最大长度1000）</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>管控状态（可选，默认为 1 未管控）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul> 
     * @return Control <p>管控状态（可选，默认为 1 未管控）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set <p>管控状态（可选，默认为 1 未管控）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
     * @param Control <p>管控状态（可选，默认为 1 未管控）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get <p>标签值列表（可选）；Type=4（脱敏标签）时非必填</p> 
     * @return TagValues <p>标签值列表（可选）；Type=4（脱敏标签）时非必填</p>
     */
    public CreateTagValueInfo [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set <p>标签值列表（可选）；Type=4（脱敏标签）时非必填</p>
     * @param TagValues <p>标签值列表（可选）；Type=4（脱敏标签）时非必填</p>
     */
    public void setTagValues(CreateTagValueInfo [] TagValues) {
        this.TagValues = TagValues;
    }

    /**
     * Get <p>标签类型</p><p>枚举值：</p><ul><li>1：治理标签</li><li>2：自定义标签</li><li>3：属性标签</li><li>4：脱敏标签</li></ul> 
     * @return Type <p>标签类型</p><p>枚举值：</p><ul><li>1：治理标签</li><li>2：自定义标签</li><li>3：属性标签</li><li>4：脱敏标签</li></ul>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>标签类型</p><p>枚举值：</p><ul><li>1：治理标签</li><li>2：自定义标签</li><li>3：属性标签</li><li>4：脱敏标签</li></ul>
     * @param Type <p>标签类型</p><p>枚举值：</p><ul><li>1：治理标签</li><li>2：自定义标签</li><li>3：属性标签</li><li>4：脱敏标签</li></ul>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>标签来源类型</p><p>枚举值：</p><ul><li>1：系统标签</li><li>2：自定义标签</li></ul> 
     * @return SourceType <p>标签来源类型</p><p>枚举值：</p><ul><li>1：系统标签</li><li>2：自定义标签</li></ul>
     */
    public Long getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>标签来源类型</p><p>枚举值：</p><ul><li>1：系统标签</li><li>2：自定义标签</li></ul>
     * @param SourceType <p>标签来源类型</p><p>枚举值：</p><ul><li>1：系统标签</li><li>2：自定义标签</li></ul>
     */
    public void setSourceType(Long SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>安全规范类型列表，仅对脱敏标签（Type=4）有效</p><p>枚举值：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA</p> 
     * @return SecurityTypes <p>安全规范类型列表，仅对脱敏标签（Type=4）有效</p><p>枚举值：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA</p>
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set <p>安全规范类型列表，仅对脱敏标签（Type=4）有效</p><p>枚举值：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA</p>
     * @param SecurityTypes <p>安全规范类型列表，仅对脱敏标签（Type=4）有效</p><p>枚举值：PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA</p>
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get <p>关联的脱敏策略ID（仅当 Type=4 脱敏标签时有效，可空）。空字符串=不关联策略，仅创建标签</p> 
     * @return PolicyId <p>关联的脱敏策略ID（仅当 Type=4 脱敏标签时有效，可空）。空字符串=不关联策略，仅创建标签</p>
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set <p>关联的脱敏策略ID（仅当 Type=4 脱敏标签时有效，可空）。空字符串=不关联策略，仅创建标签</p>
     * @param PolicyId <p>关联的脱敏策略ID（仅当 Type=4 脱敏标签时有效，可空）。空字符串=不关联策略，仅创建标签</p>
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get <p>关联调用方的工作空间ID（仅当 PolicyId 非空时有效）</p> 
     * @return PolicyBindingWorkspaceId <p>关联调用方的工作空间ID（仅当 PolicyId 非空时有效）</p>
     */
    public String getPolicyBindingWorkspaceId() {
        return this.PolicyBindingWorkspaceId;
    }

    /**
     * Set <p>关联调用方的工作空间ID（仅当 PolicyId 非空时有效）</p>
     * @param PolicyBindingWorkspaceId <p>关联调用方的工作空间ID（仅当 PolicyId 非空时有效）</p>
     */
    public void setPolicyBindingWorkspaceId(String PolicyBindingWorkspaceId) {
        this.PolicyBindingWorkspaceId = PolicyBindingWorkspaceId;
    }

    public CreateTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagInfo(CreateTagInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Control != null) {
            this.Control = new Long(source.Control);
        }
        if (source.TagValues != null) {
            this.TagValues = new CreateTagValueInfo[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new CreateTagValueInfo(source.TagValues[i]);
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
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.PolicyBindingWorkspaceId != null) {
            this.PolicyBindingWorkspaceId = new String(source.PolicyBindingWorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "PolicyBindingWorkspaceId", this.PolicyBindingWorkspaceId);

    }
}

