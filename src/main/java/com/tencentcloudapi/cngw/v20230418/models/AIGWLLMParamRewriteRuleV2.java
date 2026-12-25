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

public class AIGWLLMParamRewriteRuleV2 extends AbstractModel {

    /**
    * 规则 ID。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
    */
    @SerializedName("Location")
    @Expose
    private String Location;

    /**
    * 匹配条件列表。最多 5 条，全部满足才执行。条件按改写前的原始内容判断。
    */
    @SerializedName("Conditions")
    @Expose
    private AIGWLLMParamRewriteCondition [] Conditions;

    /**
    * 动作列表。按数组顺序执行，后一条可以看到前一条的写入结果。
    */
    @SerializedName("Actions")
    @Expose
    private AIGWLLMParamRewriteAction [] Actions;

    /**
     * Get 规则 ID。 
     * @return Id 规则 ID。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 规则 ID。
     * @param Id 规则 ID。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。 
     * @return Location 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
     */
    public String getLocation() {
        return this.Location;
    }

    /**
     * Set 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
     * @param Location 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
     */
    public void setLocation(String Location) {
        this.Location = Location;
    }

    /**
     * Get 匹配条件列表。最多 5 条，全部满足才执行。条件按改写前的原始内容判断。 
     * @return Conditions 匹配条件列表。最多 5 条，全部满足才执行。条件按改写前的原始内容判断。
     */
    public AIGWLLMParamRewriteCondition [] getConditions() {
        return this.Conditions;
    }

    /**
     * Set 匹配条件列表。最多 5 条，全部满足才执行。条件按改写前的原始内容判断。
     * @param Conditions 匹配条件列表。最多 5 条，全部满足才执行。条件按改写前的原始内容判断。
     */
    public void setConditions(AIGWLLMParamRewriteCondition [] Conditions) {
        this.Conditions = Conditions;
    }

    /**
     * Get 动作列表。按数组顺序执行，后一条可以看到前一条的写入结果。 
     * @return Actions 动作列表。按数组顺序执行，后一条可以看到前一条的写入结果。
     */
    public AIGWLLMParamRewriteAction [] getActions() {
        return this.Actions;
    }

    /**
     * Set 动作列表。按数组顺序执行，后一条可以看到前一条的写入结果。
     * @param Actions 动作列表。按数组顺序执行，后一条可以看到前一条的写入结果。
     */
    public void setActions(AIGWLLMParamRewriteAction [] Actions) {
        this.Actions = Actions;
    }

    public AIGWLLMParamRewriteRuleV2() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMParamRewriteRuleV2(AIGWLLMParamRewriteRuleV2 source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Location != null) {
            this.Location = new String(source.Location);
        }
        if (source.Conditions != null) {
            this.Conditions = new AIGWLLMParamRewriteCondition[source.Conditions.length];
            for (int i = 0; i < source.Conditions.length; i++) {
                this.Conditions[i] = new AIGWLLMParamRewriteCondition(source.Conditions[i]);
            }
        }
        if (source.Actions != null) {
            this.Actions = new AIGWLLMParamRewriteAction[source.Actions.length];
            for (int i = 0; i < source.Actions.length; i++) {
                this.Actions[i] = new AIGWLLMParamRewriteAction(source.Actions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Location", this.Location);
        this.setParamArrayObj(map, prefix + "Conditions.", this.Conditions);
        this.setParamArrayObj(map, prefix + "Actions.", this.Actions);

    }
}

