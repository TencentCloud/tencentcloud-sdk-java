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

public class ListTagsRequest extends AbstractModel {

    /**
    * <p>工作空间ID（必填）</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>标签ID列表（可选，精确过滤，多个ID用数组传入）<br>来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]</p>
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * <p>标签名称列表（可选，精确查询，多个名称用数组传入；KeyWord 优先级更高）</p>
    */
    @SerializedName("TagNames")
    @Expose
    private String [] TagNames;

    /**
    * <p>管控状态过滤（可选，不传则不过滤）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * <p>标签类型列表（可选，多选，不传默认查询类型1和2）</p><p>枚举值：</p><ul><li>1：GOVERNANCE_LABEL：治理标签</li><li>2：CUSTOM_LABEL：自定义标签</li><li>3：PROPERTY_LABEL：属性标签</li><li>4：DESENSITIZATION_LABEL：脱敏标签</li></ul>
    */
    @SerializedName("Types")
    @Expose
    private Long [] Types;

    /**
    * <p>已废弃，请使用Keyword。关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
    */
    @SerializedName("KeyWord")
    @Expose
    private String KeyWord;

    /**
    * <p>排序方式列表（可选），不传默认按 ID 降序；每项格式为 "字段名 方向"</p><p>支持字段：</p><ul><li>CreateTime：创建时间</li><li>Id：标签ID</li></ul><p>支持方向：asc（升序）、desc（降序），不区分大小写</p><p>⚠️ 字段名或方向非法时返回参数错误</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String [] OrderBy;

    /**
    * <p>来源类型筛选（可选，不传不过滤）</p><p>枚举值：</p><ul><li>1：系统标签（由系统初始化注入）</li><li>2：自定义标签（用户创建）</li></ul>
    */
    @SerializedName("SourceTypes")
    @Expose
    private Long [] SourceTypes;

    /**
    * <p>安全规范筛选（可选，仅对 Type=4 脱敏标签有效，不传不过滤，大小写敏感）</p><p>枚举值：</p><ul><li>PII：个人身份信息</li><li>GDPR：欧盟通用数据保护条例</li><li>HIPAA：美国健康保险可携性和责任法案</li><li>PCI-DSS：支付卡行业数据安全标准</li><li>CCPA：加州消费者隐私法案</li><li>PDPA：个人数据保护法</li></ul>
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
    * <p>策略关联状态筛选（可选，仅对 Type=4 脱敏标签有效）</p><p>枚举值：</p><ul><li>0：不过滤（默认）</li><li>1：已关联脱敏策略</li><li>2：未关联脱敏策略</li></ul>
    */
    @SerializedName("PolicyBindStatus")
    @Expose
    private Long PolicyBindStatus;

    /**
    * <p>是否查询租户共享标签（可选）：true-跨工作空间共享标签，false-当前工作空间标签</p>
    */
    @SerializedName("Shared")
    @Expose
    private Boolean Shared;

    /**
    * <p>页码（可选），从1开始，默认为1</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页返回数量（可选），默认10，最小10，最大200</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
     * Get <p>工作空间ID（必填）</p> 
     * @return WorkspaceId <p>工作空间ID（必填）</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID（必填）</p>
     * @param WorkspaceId <p>工作空间ID（必填）</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>标签ID列表（可选，精确过滤，多个ID用数组传入）<br>来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]</p> 
     * @return TagIds <p>标签ID列表（可选，精确过滤，多个ID用数组传入）<br>来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]</p>
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>标签ID列表（可选，精确过滤，多个ID用数组传入）<br>来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]</p>
     * @param TagIds <p>标签ID列表（可选，精确过滤，多个ID用数组传入）<br>来源：ListTags 返回的 Items[].TagId 或 CreateTags 返回的 TagIds[]</p>
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>标签名称列表（可选，精确查询，多个名称用数组传入；KeyWord 优先级更高）</p> 
     * @return TagNames <p>标签名称列表（可选，精确查询，多个名称用数组传入；KeyWord 优先级更高）</p>
     */
    public String [] getTagNames() {
        return this.TagNames;
    }

    /**
     * Set <p>标签名称列表（可选，精确查询，多个名称用数组传入；KeyWord 优先级更高）</p>
     * @param TagNames <p>标签名称列表（可选，精确查询，多个名称用数组传入；KeyWord 优先级更高）</p>
     */
    public void setTagNames(String [] TagNames) {
        this.TagNames = TagNames;
    }

    /**
     * Get <p>管控状态过滤（可选，不传则不过滤）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul> 
     * @return Control <p>管控状态过滤（可选，不传则不过滤）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set <p>管控状态过滤（可选，不传则不过滤）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
     * @param Control <p>管控状态过滤（可选，不传则不过滤）</p><p>枚举值：</p><ul><li>1：UNCONTROLLED：未管控</li><li>2：SYSTEM_CONTROLLED：系统定义已管控</li><li>3：CUSTOMER_CONTROLLED：用户自定义已管控</li></ul>
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get <p>标签类型列表（可选，多选，不传默认查询类型1和2）</p><p>枚举值：</p><ul><li>1：GOVERNANCE_LABEL：治理标签</li><li>2：CUSTOM_LABEL：自定义标签</li><li>3：PROPERTY_LABEL：属性标签</li><li>4：DESENSITIZATION_LABEL：脱敏标签</li></ul> 
     * @return Types <p>标签类型列表（可选，多选，不传默认查询类型1和2）</p><p>枚举值：</p><ul><li>1：GOVERNANCE_LABEL：治理标签</li><li>2：CUSTOM_LABEL：自定义标签</li><li>3：PROPERTY_LABEL：属性标签</li><li>4：DESENSITIZATION_LABEL：脱敏标签</li></ul>
     */
    public Long [] getTypes() {
        return this.Types;
    }

    /**
     * Set <p>标签类型列表（可选，多选，不传默认查询类型1和2）</p><p>枚举值：</p><ul><li>1：GOVERNANCE_LABEL：治理标签</li><li>2：CUSTOM_LABEL：自定义标签</li><li>3：PROPERTY_LABEL：属性标签</li><li>4：DESENSITIZATION_LABEL：脱敏标签</li></ul>
     * @param Types <p>标签类型列表（可选，多选，不传默认查询类型1和2）</p><p>枚举值：</p><ul><li>1：GOVERNANCE_LABEL：治理标签</li><li>2：CUSTOM_LABEL：自定义标签</li><li>3：PROPERTY_LABEL：属性标签</li><li>4：DESENSITIZATION_LABEL：脱敏标签</li></ul>
     */
    public void setTypes(Long [] Types) {
        this.Types = Types;
    }

    /**
     * Get <p>已废弃，请使用Keyword。关键词（可选，模糊查询标签名称，优先级高于TagNames）</p> 
     * @return KeyWord <p>已废弃，请使用Keyword。关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
     */
    public String getKeyWord() {
        return this.KeyWord;
    }

    /**
     * Set <p>已废弃，请使用Keyword。关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
     * @param KeyWord <p>已废弃，请使用Keyword。关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
     */
    public void setKeyWord(String KeyWord) {
        this.KeyWord = KeyWord;
    }

    /**
     * Get <p>排序方式列表（可选），不传默认按 ID 降序；每项格式为 "字段名 方向"</p><p>支持字段：</p><ul><li>CreateTime：创建时间</li><li>Id：标签ID</li></ul><p>支持方向：asc（升序）、desc（降序），不区分大小写</p><p>⚠️ 字段名或方向非法时返回参数错误</p> 
     * @return OrderBy <p>排序方式列表（可选），不传默认按 ID 降序；每项格式为 "字段名 方向"</p><p>支持字段：</p><ul><li>CreateTime：创建时间</li><li>Id：标签ID</li></ul><p>支持方向：asc（升序）、desc（降序），不区分大小写</p><p>⚠️ 字段名或方向非法时返回参数错误</p>
     */
    public String [] getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>排序方式列表（可选），不传默认按 ID 降序；每项格式为 "字段名 方向"</p><p>支持字段：</p><ul><li>CreateTime：创建时间</li><li>Id：标签ID</li></ul><p>支持方向：asc（升序）、desc（降序），不区分大小写</p><p>⚠️ 字段名或方向非法时返回参数错误</p>
     * @param OrderBy <p>排序方式列表（可选），不传默认按 ID 降序；每项格式为 "字段名 方向"</p><p>支持字段：</p><ul><li>CreateTime：创建时间</li><li>Id：标签ID</li></ul><p>支持方向：asc（升序）、desc（降序），不区分大小写</p><p>⚠️ 字段名或方向非法时返回参数错误</p>
     */
    public void setOrderBy(String [] OrderBy) {
        this.OrderBy = OrderBy;
    }

    /**
     * Get <p>来源类型筛选（可选，不传不过滤）</p><p>枚举值：</p><ul><li>1：系统标签（由系统初始化注入）</li><li>2：自定义标签（用户创建）</li></ul> 
     * @return SourceTypes <p>来源类型筛选（可选，不传不过滤）</p><p>枚举值：</p><ul><li>1：系统标签（由系统初始化注入）</li><li>2：自定义标签（用户创建）</li></ul>
     */
    public Long [] getSourceTypes() {
        return this.SourceTypes;
    }

    /**
     * Set <p>来源类型筛选（可选，不传不过滤）</p><p>枚举值：</p><ul><li>1：系统标签（由系统初始化注入）</li><li>2：自定义标签（用户创建）</li></ul>
     * @param SourceTypes <p>来源类型筛选（可选，不传不过滤）</p><p>枚举值：</p><ul><li>1：系统标签（由系统初始化注入）</li><li>2：自定义标签（用户创建）</li></ul>
     */
    public void setSourceTypes(Long [] SourceTypes) {
        this.SourceTypes = SourceTypes;
    }

    /**
     * Get <p>安全规范筛选（可选，仅对 Type=4 脱敏标签有效，不传不过滤，大小写敏感）</p><p>枚举值：</p><ul><li>PII：个人身份信息</li><li>GDPR：欧盟通用数据保护条例</li><li>HIPAA：美国健康保险可携性和责任法案</li><li>PCI-DSS：支付卡行业数据安全标准</li><li>CCPA：加州消费者隐私法案</li><li>PDPA：个人数据保护法</li></ul> 
     * @return SecurityTypes <p>安全规范筛选（可选，仅对 Type=4 脱敏标签有效，不传不过滤，大小写敏感）</p><p>枚举值：</p><ul><li>PII：个人身份信息</li><li>GDPR：欧盟通用数据保护条例</li><li>HIPAA：美国健康保险可携性和责任法案</li><li>PCI-DSS：支付卡行业数据安全标准</li><li>CCPA：加州消费者隐私法案</li><li>PDPA：个人数据保护法</li></ul>
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set <p>安全规范筛选（可选，仅对 Type=4 脱敏标签有效，不传不过滤，大小写敏感）</p><p>枚举值：</p><ul><li>PII：个人身份信息</li><li>GDPR：欧盟通用数据保护条例</li><li>HIPAA：美国健康保险可携性和责任法案</li><li>PCI-DSS：支付卡行业数据安全标准</li><li>CCPA：加州消费者隐私法案</li><li>PDPA：个人数据保护法</li></ul>
     * @param SecurityTypes <p>安全规范筛选（可选，仅对 Type=4 脱敏标签有效，不传不过滤，大小写敏感）</p><p>枚举值：</p><ul><li>PII：个人身份信息</li><li>GDPR：欧盟通用数据保护条例</li><li>HIPAA：美国健康保险可携性和责任法案</li><li>PCI-DSS：支付卡行业数据安全标准</li><li>CCPA：加州消费者隐私法案</li><li>PDPA：个人数据保护法</li></ul>
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get <p>策略关联状态筛选（可选，仅对 Type=4 脱敏标签有效）</p><p>枚举值：</p><ul><li>0：不过滤（默认）</li><li>1：已关联脱敏策略</li><li>2：未关联脱敏策略</li></ul> 
     * @return PolicyBindStatus <p>策略关联状态筛选（可选，仅对 Type=4 脱敏标签有效）</p><p>枚举值：</p><ul><li>0：不过滤（默认）</li><li>1：已关联脱敏策略</li><li>2：未关联脱敏策略</li></ul>
     */
    public Long getPolicyBindStatus() {
        return this.PolicyBindStatus;
    }

    /**
     * Set <p>策略关联状态筛选（可选，仅对 Type=4 脱敏标签有效）</p><p>枚举值：</p><ul><li>0：不过滤（默认）</li><li>1：已关联脱敏策略</li><li>2：未关联脱敏策略</li></ul>
     * @param PolicyBindStatus <p>策略关联状态筛选（可选，仅对 Type=4 脱敏标签有效）</p><p>枚举值：</p><ul><li>0：不过滤（默认）</li><li>1：已关联脱敏策略</li><li>2：未关联脱敏策略</li></ul>
     */
    public void setPolicyBindStatus(Long PolicyBindStatus) {
        this.PolicyBindStatus = PolicyBindStatus;
    }

    /**
     * Get <p>是否查询租户共享标签（可选）：true-跨工作空间共享标签，false-当前工作空间标签</p> 
     * @return Shared <p>是否查询租户共享标签（可选）：true-跨工作空间共享标签，false-当前工作空间标签</p>
     */
    public Boolean getShared() {
        return this.Shared;
    }

    /**
     * Set <p>是否查询租户共享标签（可选）：true-跨工作空间共享标签，false-当前工作空间标签</p>
     * @param Shared <p>是否查询租户共享标签（可选）：true-跨工作空间共享标签，false-当前工作空间标签</p>
     */
    public void setShared(Boolean Shared) {
        this.Shared = Shared;
    }

    /**
     * Get <p>页码（可选），从1开始，默认为1</p> 
     * @return PageNumber <p>页码（可选），从1开始，默认为1</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码（可选），从1开始，默认为1</p>
     * @param PageNumber <p>页码（可选），从1开始，默认为1</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页返回数量（可选），默认10，最小10，最大200</p> 
     * @return PageSize <p>每页返回数量（可选），默认10，最小10，最大200</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页返回数量（可选），默认10，最小10，最大200</p>
     * @param PageSize <p>每页返回数量（可选），默认10，最小10，最大200</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>关键词（可选，模糊查询标签名称，优先级高于TagNames）</p> 
     * @return Keyword <p>关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
     * @param Keyword <p>关键词（可选，模糊查询标签名称，优先级高于TagNames）</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    public ListTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListTagsRequest(ListTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.TagNames != null) {
            this.TagNames = new String[source.TagNames.length];
            for (int i = 0; i < source.TagNames.length; i++) {
                this.TagNames[i] = new String(source.TagNames[i]);
            }
        }
        if (source.Control != null) {
            this.Control = new Long(source.Control);
        }
        if (source.Types != null) {
            this.Types = new Long[source.Types.length];
            for (int i = 0; i < source.Types.length; i++) {
                this.Types[i] = new Long(source.Types[i]);
            }
        }
        if (source.KeyWord != null) {
            this.KeyWord = new String(source.KeyWord);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String[source.OrderBy.length];
            for (int i = 0; i < source.OrderBy.length; i++) {
                this.OrderBy[i] = new String(source.OrderBy[i]);
            }
        }
        if (source.SourceTypes != null) {
            this.SourceTypes = new Long[source.SourceTypes.length];
            for (int i = 0; i < source.SourceTypes.length; i++) {
                this.SourceTypes[i] = new Long(source.SourceTypes[i]);
            }
        }
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new String[source.SecurityTypes.length];
            for (int i = 0; i < source.SecurityTypes.length; i++) {
                this.SecurityTypes[i] = new String(source.SecurityTypes[i]);
            }
        }
        if (source.PolicyBindStatus != null) {
            this.PolicyBindStatus = new Long(source.PolicyBindStatus);
        }
        if (source.Shared != null) {
            this.Shared = new Boolean(source.Shared);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArraySimple(map, prefix + "TagNames.", this.TagNames);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamArraySimple(map, prefix + "Types.", this.Types);
        this.setParamSimple(map, prefix + "KeyWord", this.KeyWord);
        this.setParamArraySimple(map, prefix + "OrderBy.", this.OrderBy);
        this.setParamArraySimple(map, prefix + "SourceTypes.", this.SourceTypes);
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamSimple(map, prefix + "PolicyBindStatus", this.PolicyBindStatus);
        this.setParamSimple(map, prefix + "Shared", this.Shared);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);

    }
}

