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
package com.tencentcloudapi.ga2.v20250115.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RuleCondition extends AbstractModel {

    /**
    * <p>七层转发规则条件类型</p><p>枚举值：</p><ul><li>Path： Path</li></ul>
    */
    @SerializedName("RuleConditionType")
    @Expose
    private String RuleConditionType;

    /**
    * <p>七层转发规则条件值</p><p>参数格式：当 PathMatchType 为 LEGACY 时，只允许大小写字母、数字及 $ - _ . + / &amp; ~ @ : 单引号；当 PathMatchType 为 REGEX 或 REGEX_IGNORE_CASE 时，为 PCRE 兼容的正则表达式（不带 ~ 前缀），只允许大小写字母、数字及 . - _ / = ? ~ ^ * $ : ( ) [ ] + | ! &amp; 单引号 @ 反斜杠；</p><p>入参限制：数组长度不能超过1</p>
    */
    @SerializedName("RuleConditionValue")
    @Expose
    private String [] RuleConditionValue;

    /**
    * <p>七层转发规则路径匹配类型</p><p>枚举值：</p><ul><li>LEGACY： 精确匹配</li><li>REGEX： 正则匹配（区分大小写）</li><li>REGEX_IGNORE_CASE： 正则匹配（不区分大小写）</li></ul><p>默认值：LEGACY</p>
    */
    @SerializedName("PathMatchType")
    @Expose
    private String PathMatchType;

    /**
     * Get <p>七层转发规则条件类型</p><p>枚举值：</p><ul><li>Path： Path</li></ul> 
     * @return RuleConditionType <p>七层转发规则条件类型</p><p>枚举值：</p><ul><li>Path： Path</li></ul>
     */
    public String getRuleConditionType() {
        return this.RuleConditionType;
    }

    /**
     * Set <p>七层转发规则条件类型</p><p>枚举值：</p><ul><li>Path： Path</li></ul>
     * @param RuleConditionType <p>七层转发规则条件类型</p><p>枚举值：</p><ul><li>Path： Path</li></ul>
     */
    public void setRuleConditionType(String RuleConditionType) {
        this.RuleConditionType = RuleConditionType;
    }

    /**
     * Get <p>七层转发规则条件值</p><p>参数格式：当 PathMatchType 为 LEGACY 时，只允许大小写字母、数字及 $ - _ . + / &amp; ~ @ : 单引号；当 PathMatchType 为 REGEX 或 REGEX_IGNORE_CASE 时，为 PCRE 兼容的正则表达式（不带 ~ 前缀），只允许大小写字母、数字及 . - _ / = ? ~ ^ * $ : ( ) [ ] + | ! &amp; 单引号 @ 反斜杠；</p><p>入参限制：数组长度不能超过1</p> 
     * @return RuleConditionValue <p>七层转发规则条件值</p><p>参数格式：当 PathMatchType 为 LEGACY 时，只允许大小写字母、数字及 $ - _ . + / &amp; ~ @ : 单引号；当 PathMatchType 为 REGEX 或 REGEX_IGNORE_CASE 时，为 PCRE 兼容的正则表达式（不带 ~ 前缀），只允许大小写字母、数字及 . - _ / = ? ~ ^ * $ : ( ) [ ] + | ! &amp; 单引号 @ 反斜杠；</p><p>入参限制：数组长度不能超过1</p>
     */
    public String [] getRuleConditionValue() {
        return this.RuleConditionValue;
    }

    /**
     * Set <p>七层转发规则条件值</p><p>参数格式：当 PathMatchType 为 LEGACY 时，只允许大小写字母、数字及 $ - _ . + / &amp; ~ @ : 单引号；当 PathMatchType 为 REGEX 或 REGEX_IGNORE_CASE 时，为 PCRE 兼容的正则表达式（不带 ~ 前缀），只允许大小写字母、数字及 . - _ / = ? ~ ^ * $ : ( ) [ ] + | ! &amp; 单引号 @ 反斜杠；</p><p>入参限制：数组长度不能超过1</p>
     * @param RuleConditionValue <p>七层转发规则条件值</p><p>参数格式：当 PathMatchType 为 LEGACY 时，只允许大小写字母、数字及 $ - _ . + / &amp; ~ @ : 单引号；当 PathMatchType 为 REGEX 或 REGEX_IGNORE_CASE 时，为 PCRE 兼容的正则表达式（不带 ~ 前缀），只允许大小写字母、数字及 . - _ / = ? ~ ^ * $ : ( ) [ ] + | ! &amp; 单引号 @ 反斜杠；</p><p>入参限制：数组长度不能超过1</p>
     */
    public void setRuleConditionValue(String [] RuleConditionValue) {
        this.RuleConditionValue = RuleConditionValue;
    }

    /**
     * Get <p>七层转发规则路径匹配类型</p><p>枚举值：</p><ul><li>LEGACY： 精确匹配</li><li>REGEX： 正则匹配（区分大小写）</li><li>REGEX_IGNORE_CASE： 正则匹配（不区分大小写）</li></ul><p>默认值：LEGACY</p> 
     * @return PathMatchType <p>七层转发规则路径匹配类型</p><p>枚举值：</p><ul><li>LEGACY： 精确匹配</li><li>REGEX： 正则匹配（区分大小写）</li><li>REGEX_IGNORE_CASE： 正则匹配（不区分大小写）</li></ul><p>默认值：LEGACY</p>
     */
    public String getPathMatchType() {
        return this.PathMatchType;
    }

    /**
     * Set <p>七层转发规则路径匹配类型</p><p>枚举值：</p><ul><li>LEGACY： 精确匹配</li><li>REGEX： 正则匹配（区分大小写）</li><li>REGEX_IGNORE_CASE： 正则匹配（不区分大小写）</li></ul><p>默认值：LEGACY</p>
     * @param PathMatchType <p>七层转发规则路径匹配类型</p><p>枚举值：</p><ul><li>LEGACY： 精确匹配</li><li>REGEX： 正则匹配（区分大小写）</li><li>REGEX_IGNORE_CASE： 正则匹配（不区分大小写）</li></ul><p>默认值：LEGACY</p>
     */
    public void setPathMatchType(String PathMatchType) {
        this.PathMatchType = PathMatchType;
    }

    public RuleCondition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleCondition(RuleCondition source) {
        if (source.RuleConditionType != null) {
            this.RuleConditionType = new String(source.RuleConditionType);
        }
        if (source.RuleConditionValue != null) {
            this.RuleConditionValue = new String[source.RuleConditionValue.length];
            for (int i = 0; i < source.RuleConditionValue.length; i++) {
                this.RuleConditionValue[i] = new String(source.RuleConditionValue[i]);
            }
        }
        if (source.PathMatchType != null) {
            this.PathMatchType = new String(source.PathMatchType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleConditionType", this.RuleConditionType);
        this.setParamArraySimple(map, prefix + "RuleConditionValue.", this.RuleConditionValue);
        this.setParamSimple(map, prefix + "PathMatchType", this.PathMatchType);

    }
}

