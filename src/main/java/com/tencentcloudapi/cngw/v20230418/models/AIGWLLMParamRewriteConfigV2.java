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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWLLMParamRewriteConfigV2 extends AbstractModel {

    /**
    * 规则格式。取值：v2。
    */
    @SerializedName("Schema")
    @Expose
    private String Schema;

    /**
    * 是否启用参数改写。true 表示启用，false 表示停用。停用后已保存的规则不生效。
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * 是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。
    */
    @SerializedName("Legacy")
    @Expose
    private Boolean Legacy;

    /**
    * 请求阶段规则列表。最多 32 条。规则位置只允许 req-body 或 req-query。
    */
    @SerializedName("RequestRules")
    @Expose
    private AIGWLLMParamRewriteRuleV2 [] RequestRules;

    /**
    * 响应阶段规则列表。最多 32 条。规则位置只允许 resp-body。非空数组按元素改写，空数组保持为空数组，空对象可以写入子字段。
    */
    @SerializedName("ResponseRules")
    @Expose
    private AIGWLLMParamRewriteRuleV2 [] ResponseRules;

    /**
     * Get 规则格式。取值：v2。 
     * @return Schema 规则格式。取值：v2。
     */
    public String getSchema() {
        return this.Schema;
    }

    /**
     * Set 规则格式。取值：v2。
     * @param Schema 规则格式。取值：v2。
     */
    public void setSchema(String Schema) {
        this.Schema = Schema;
    }

    /**
     * Get 是否启用参数改写。true 表示启用，false 表示停用。停用后已保存的规则不生效。 
     * @return Enabled 是否启用参数改写。true 表示启用，false 表示停用。停用后已保存的规则不生效。
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set 是否启用参数改写。true 表示启用，false 表示停用。停用后已保存的规则不生效。
     * @param Enabled 是否启用参数改写。true 表示启用，false 表示停用。停用后已保存的规则不生效。
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get 是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。 
     * @return Legacy 是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。
     */
    public Boolean getLegacy() {
        return this.Legacy;
    }

    /**
     * Set 是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。
     * @param Legacy 是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。
     */
    public void setLegacy(Boolean Legacy) {
        this.Legacy = Legacy;
    }

    /**
     * Get 请求阶段规则列表。最多 32 条。规则位置只允许 req-body 或 req-query。 
     * @return RequestRules 请求阶段规则列表。最多 32 条。规则位置只允许 req-body 或 req-query。
     */
    public AIGWLLMParamRewriteRuleV2 [] getRequestRules() {
        return this.RequestRules;
    }

    /**
     * Set 请求阶段规则列表。最多 32 条。规则位置只允许 req-body 或 req-query。
     * @param RequestRules 请求阶段规则列表。最多 32 条。规则位置只允许 req-body 或 req-query。
     */
    public void setRequestRules(AIGWLLMParamRewriteRuleV2 [] RequestRules) {
        this.RequestRules = RequestRules;
    }

    /**
     * Get 响应阶段规则列表。最多 32 条。规则位置只允许 resp-body。非空数组按元素改写，空数组保持为空数组，空对象可以写入子字段。 
     * @return ResponseRules 响应阶段规则列表。最多 32 条。规则位置只允许 resp-body。非空数组按元素改写，空数组保持为空数组，空对象可以写入子字段。
     */
    public AIGWLLMParamRewriteRuleV2 [] getResponseRules() {
        return this.ResponseRules;
    }

    /**
     * Set 响应阶段规则列表。最多 32 条。规则位置只允许 resp-body。非空数组按元素改写，空数组保持为空数组，空对象可以写入子字段。
     * @param ResponseRules 响应阶段规则列表。最多 32 条。规则位置只允许 resp-body。非空数组按元素改写，空数组保持为空数组，空对象可以写入子字段。
     */
    public void setResponseRules(AIGWLLMParamRewriteRuleV2 [] ResponseRules) {
        this.ResponseRules = ResponseRules;
    }

    public AIGWLLMParamRewriteConfigV2() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMParamRewriteConfigV2(AIGWLLMParamRewriteConfigV2 source) {
        if (source.Schema != null) {
            this.Schema = new String(source.Schema);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.Legacy != null) {
            this.Legacy = new Boolean(source.Legacy);
        }
        if (source.RequestRules != null) {
            this.RequestRules = new AIGWLLMParamRewriteRuleV2[source.RequestRules.length];
            for (int i = 0; i < source.RequestRules.length; i++) {
                this.RequestRules[i] = new AIGWLLMParamRewriteRuleV2(source.RequestRules[i]);
            }
        }
        if (source.ResponseRules != null) {
            this.ResponseRules = new AIGWLLMParamRewriteRuleV2[source.ResponseRules.length];
            for (int i = 0; i < source.ResponseRules.length; i++) {
                this.ResponseRules[i] = new AIGWLLMParamRewriteRuleV2(source.ResponseRules[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Schema", this.Schema);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "Legacy", this.Legacy);
        this.setParamArrayObj(map, prefix + "RequestRules.", this.RequestRules);
        this.setParamArrayObj(map, prefix + "ResponseRules.", this.ResponseRules);

    }
}

