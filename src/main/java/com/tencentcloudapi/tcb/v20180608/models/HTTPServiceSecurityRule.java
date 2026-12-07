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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class HTTPServiceSecurityRule extends AbstractModel {

    /**
    * <p>前端自定义描述，最多 128 字节</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>规则开关：nil/true 启用，false 禁用</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>规则类型</p><p>枚举值：</p><ul><li>BASIC： 基础防护</li><li>PRECISE： 精确匹配防护</li></ul><p>默认值：BASIC</p>
    */
    @SerializedName("RuleType")
    @Expose
    private String RuleType;

    /**
    * <p>处置动作</p><p>枚举值：</p><ul><li>DENY： 拦截</li><li>OBSERVE： 观察</li><li>ALLOW： 放行</li></ul><p>默认值：DENY</p>
    */
    @SerializedName("Action")
    @Expose
    private String Action;

    /**
    * <p>规则优先级，仅 PRECISE 支持 Priority，数值越小优先级越高；同优先级按动作顺序 OBSERVE&gt;ALLOW&gt;DENY</p><p>取值范围：[0, 100]</p><p>默认值：0</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * <p>基础防护与精确匹配统一条件结构；BASIC 仅允许 1 条，PRECISE 最多 20 条</p>
    */
    @SerializedName("Conditions")
    @Expose
    private HTTPServiceSecurityRuleCondition [] Conditions;

    /**
     * Get <p>前端自定义描述，最多 128 字节</p> 
     * @return Description <p>前端自定义描述，最多 128 字节</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>前端自定义描述，最多 128 字节</p>
     * @param Description <p>前端自定义描述，最多 128 字节</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>规则开关：nil/true 启用，false 禁用</p> 
     * @return Enable <p>规则开关：nil/true 启用，false 禁用</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>规则开关：nil/true 启用，false 禁用</p>
     * @param Enable <p>规则开关：nil/true 启用，false 禁用</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>规则类型</p><p>枚举值：</p><ul><li>BASIC： 基础防护</li><li>PRECISE： 精确匹配防护</li></ul><p>默认值：BASIC</p> 
     * @return RuleType <p>规则类型</p><p>枚举值：</p><ul><li>BASIC： 基础防护</li><li>PRECISE： 精确匹配防护</li></ul><p>默认值：BASIC</p>
     */
    public String getRuleType() {
        return this.RuleType;
    }

    /**
     * Set <p>规则类型</p><p>枚举值：</p><ul><li>BASIC： 基础防护</li><li>PRECISE： 精确匹配防护</li></ul><p>默认值：BASIC</p>
     * @param RuleType <p>规则类型</p><p>枚举值：</p><ul><li>BASIC： 基础防护</li><li>PRECISE： 精确匹配防护</li></ul><p>默认值：BASIC</p>
     */
    public void setRuleType(String RuleType) {
        this.RuleType = RuleType;
    }

    /**
     * Get <p>处置动作</p><p>枚举值：</p><ul><li>DENY： 拦截</li><li>OBSERVE： 观察</li><li>ALLOW： 放行</li></ul><p>默认值：DENY</p> 
     * @return Action <p>处置动作</p><p>枚举值：</p><ul><li>DENY： 拦截</li><li>OBSERVE： 观察</li><li>ALLOW： 放行</li></ul><p>默认值：DENY</p>
     */
    public String getAction() {
        return this.Action;
    }

    /**
     * Set <p>处置动作</p><p>枚举值：</p><ul><li>DENY： 拦截</li><li>OBSERVE： 观察</li><li>ALLOW： 放行</li></ul><p>默认值：DENY</p>
     * @param Action <p>处置动作</p><p>枚举值：</p><ul><li>DENY： 拦截</li><li>OBSERVE： 观察</li><li>ALLOW： 放行</li></ul><p>默认值：DENY</p>
     */
    public void setAction(String Action) {
        this.Action = Action;
    }

    /**
     * Get <p>规则优先级，仅 PRECISE 支持 Priority，数值越小优先级越高；同优先级按动作顺序 OBSERVE&gt;ALLOW&gt;DENY</p><p>取值范围：[0, 100]</p><p>默认值：0</p> 
     * @return Priority <p>规则优先级，仅 PRECISE 支持 Priority，数值越小优先级越高；同优先级按动作顺序 OBSERVE&gt;ALLOW&gt;DENY</p><p>取值范围：[0, 100]</p><p>默认值：0</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>规则优先级，仅 PRECISE 支持 Priority，数值越小优先级越高；同优先级按动作顺序 OBSERVE&gt;ALLOW&gt;DENY</p><p>取值范围：[0, 100]</p><p>默认值：0</p>
     * @param Priority <p>规则优先级，仅 PRECISE 支持 Priority，数值越小优先级越高；同优先级按动作顺序 OBSERVE&gt;ALLOW&gt;DENY</p><p>取值范围：[0, 100]</p><p>默认值：0</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>基础防护与精确匹配统一条件结构；BASIC 仅允许 1 条，PRECISE 最多 20 条</p> 
     * @return Conditions <p>基础防护与精确匹配统一条件结构；BASIC 仅允许 1 条，PRECISE 最多 20 条</p>
     */
    public HTTPServiceSecurityRuleCondition [] getConditions() {
        return this.Conditions;
    }

    /**
     * Set <p>基础防护与精确匹配统一条件结构；BASIC 仅允许 1 条，PRECISE 最多 20 条</p>
     * @param Conditions <p>基础防护与精确匹配统一条件结构；BASIC 仅允许 1 条，PRECISE 最多 20 条</p>
     */
    public void setConditions(HTTPServiceSecurityRuleCondition [] Conditions) {
        this.Conditions = Conditions;
    }

    public HTTPServiceSecurityRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public HTTPServiceSecurityRule(HTTPServiceSecurityRule source) {
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.RuleType != null) {
            this.RuleType = new String(source.RuleType);
        }
        if (source.Action != null) {
            this.Action = new String(source.Action);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.Conditions != null) {
            this.Conditions = new HTTPServiceSecurityRuleCondition[source.Conditions.length];
            for (int i = 0; i < source.Conditions.length; i++) {
                this.Conditions[i] = new HTTPServiceSecurityRuleCondition(source.Conditions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "RuleType", this.RuleType);
        this.setParamSimple(map, prefix + "Action", this.Action);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamArrayObj(map, prefix + "Conditions.", this.Conditions);

    }
}

