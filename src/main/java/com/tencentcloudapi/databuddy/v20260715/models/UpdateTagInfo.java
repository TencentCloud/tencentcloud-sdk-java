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

public class UpdateTagInfo extends AbstractModel {

    /**
    * 标签ID（必填）；来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]
    */
    @SerializedName("TagId")
    @Expose
    private Long TagId;

    /**
    * 标签名称（可选；系统标签 SourceType=1 不可改）
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 标签描述（可选）
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 管控状态（可选，不传则保持原值不变）；枚举值：1-UNCONTROLLED，2-SYSTEM_CONTROLLED，3-CUSTOMER_CONTROLLED
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * 标签值列表（可选；系统标签 SourceType=1 不可改）；TagValues[].TagValueId 来源：ListTags 返回的 Items[].TagValues[].TagValueId（0 表示新增）
    */
    @SerializedName("TagValues")
    @Expose
    private UpdateTagValueInfo [] TagValues;

    /**
    * 安全规范变更（仅 Type=4 脱敏标签有效）；不传=保持原值；传 SecurityTypes.Values=[]（空数组）=显式清空；传非空=覆盖更新；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
    */
    @SerializedName("SecurityTypes")
    @Expose
    private UpdateSecurityTypes SecurityTypes;

    /**
    * 脱敏策略关联变更（仅 Type=4 脱敏标签有效）；不传=保持原关联不动；PolicyId 非空=关联/更换；PolicyId 空字符串=解绑；⚠️ 一个脱敏标签同一时刻只能关联 1 个脱敏策略
    */
    @SerializedName("Policy")
    @Expose
    private UpdatePolicyAttaching Policy;

    /**
     * Get 标签ID（必填）；来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[] 
     * @return TagId 标签ID（必填）；来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]
     */
    public Long getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签ID（必填）；来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]
     * @param TagId 标签ID（必填）；来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]
     */
    public void setTagId(Long TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 标签名称（可选；系统标签 SourceType=1 不可改） 
     * @return Name 标签名称（可选；系统标签 SourceType=1 不可改）
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 标签名称（可选；系统标签 SourceType=1 不可改）
     * @param Name 标签名称（可选；系统标签 SourceType=1 不可改）
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 标签描述（可选） 
     * @return Description 标签描述（可选）
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 标签描述（可选）
     * @param Description 标签描述（可选）
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 管控状态（可选，不传则保持原值不变）；枚举值：1-UNCONTROLLED，2-SYSTEM_CONTROLLED，3-CUSTOMER_CONTROLLED 
     * @return Control 管控状态（可选，不传则保持原值不变）；枚举值：1-UNCONTROLLED，2-SYSTEM_CONTROLLED，3-CUSTOMER_CONTROLLED
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set 管控状态（可选，不传则保持原值不变）；枚举值：1-UNCONTROLLED，2-SYSTEM_CONTROLLED，3-CUSTOMER_CONTROLLED
     * @param Control 管控状态（可选，不传则保持原值不变）；枚举值：1-UNCONTROLLED，2-SYSTEM_CONTROLLED，3-CUSTOMER_CONTROLLED
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get 标签值列表（可选；系统标签 SourceType=1 不可改）；TagValues[].TagValueId 来源：ListTags 返回的 Items[].TagValues[].TagValueId（0 表示新增） 
     * @return TagValues 标签值列表（可选；系统标签 SourceType=1 不可改）；TagValues[].TagValueId 来源：ListTags 返回的 Items[].TagValues[].TagValueId（0 表示新增）
     */
    public UpdateTagValueInfo [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set 标签值列表（可选；系统标签 SourceType=1 不可改）；TagValues[].TagValueId 来源：ListTags 返回的 Items[].TagValues[].TagValueId（0 表示新增）
     * @param TagValues 标签值列表（可选；系统标签 SourceType=1 不可改）；TagValues[].TagValueId 来源：ListTags 返回的 Items[].TagValues[].TagValueId（0 表示新增）
     */
    public void setTagValues(UpdateTagValueInfo [] TagValues) {
        this.TagValues = TagValues;
    }

    /**
     * Get 安全规范变更（仅 Type=4 脱敏标签有效）；不传=保持原值；传 SecurityTypes.Values=[]（空数组）=显式清空；传非空=覆盖更新；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA 
     * @return SecurityTypes 安全规范变更（仅 Type=4 脱敏标签有效）；不传=保持原值；传 SecurityTypes.Values=[]（空数组）=显式清空；传非空=覆盖更新；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
     */
    public UpdateSecurityTypes getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set 安全规范变更（仅 Type=4 脱敏标签有效）；不传=保持原值；传 SecurityTypes.Values=[]（空数组）=显式清空；传非空=覆盖更新；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
     * @param SecurityTypes 安全规范变更（仅 Type=4 脱敏标签有效）；不传=保持原值；传 SecurityTypes.Values=[]（空数组）=显式清空；传非空=覆盖更新；枚举值：PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA
     */
    public void setSecurityTypes(UpdateSecurityTypes SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get 脱敏策略关联变更（仅 Type=4 脱敏标签有效）；不传=保持原关联不动；PolicyId 非空=关联/更换；PolicyId 空字符串=解绑；⚠️ 一个脱敏标签同一时刻只能关联 1 个脱敏策略 
     * @return Policy 脱敏策略关联变更（仅 Type=4 脱敏标签有效）；不传=保持原关联不动；PolicyId 非空=关联/更换；PolicyId 空字符串=解绑；⚠️ 一个脱敏标签同一时刻只能关联 1 个脱敏策略
     */
    public UpdatePolicyAttaching getPolicy() {
        return this.Policy;
    }

    /**
     * Set 脱敏策略关联变更（仅 Type=4 脱敏标签有效）；不传=保持原关联不动；PolicyId 非空=关联/更换；PolicyId 空字符串=解绑；⚠️ 一个脱敏标签同一时刻只能关联 1 个脱敏策略
     * @param Policy 脱敏策略关联变更（仅 Type=4 脱敏标签有效）；不传=保持原关联不动；PolicyId 非空=关联/更换；PolicyId 空字符串=解绑；⚠️ 一个脱敏标签同一时刻只能关联 1 个脱敏策略
     */
    public void setPolicy(UpdatePolicyAttaching Policy) {
        this.Policy = Policy;
    }

    public UpdateTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTagInfo(UpdateTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new Long(source.TagId);
        }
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
            this.TagValues = new UpdateTagValueInfo[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new UpdateTagValueInfo(source.TagValues[i]);
            }
        }
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new UpdateSecurityTypes(source.SecurityTypes);
        }
        if (source.Policy != null) {
            this.Policy = new UpdatePolicyAttaching(source.Policy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);
        this.setParamObj(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamObj(map, prefix + "Policy.", this.Policy);

    }
}

