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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRiskRuleParamsResponse extends AbstractModel {

    /**
    * <p>规则ID</p>
    */
    @SerializedName("RuleID")
    @Expose
    private String RuleID;

    /**
    * <p>规则名称</p>
    */
    @SerializedName("RuleName")
    @Expose
    private String RuleName;

    /**
    * <p>自定义字段配置</p>
    */
    @SerializedName("Fields")
    @Expose
    private RiskRuleParamField [] Fields;

    /**
    * <p>当前账号配置信息</p>
    */
    @SerializedName("AccountParams")
    @Expose
    private RiskRuleAccountParams [] AccountParams;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>规则ID</p> 
     * @return RuleID <p>规则ID</p>
     */
    public String getRuleID() {
        return this.RuleID;
    }

    /**
     * Set <p>规则ID</p>
     * @param RuleID <p>规则ID</p>
     */
    public void setRuleID(String RuleID) {
        this.RuleID = RuleID;
    }

    /**
     * Get <p>规则名称</p> 
     * @return RuleName <p>规则名称</p>
     */
    public String getRuleName() {
        return this.RuleName;
    }

    /**
     * Set <p>规则名称</p>
     * @param RuleName <p>规则名称</p>
     */
    public void setRuleName(String RuleName) {
        this.RuleName = RuleName;
    }

    /**
     * Get <p>自定义字段配置</p> 
     * @return Fields <p>自定义字段配置</p>
     */
    public RiskRuleParamField [] getFields() {
        return this.Fields;
    }

    /**
     * Set <p>自定义字段配置</p>
     * @param Fields <p>自定义字段配置</p>
     */
    public void setFields(RiskRuleParamField [] Fields) {
        this.Fields = Fields;
    }

    /**
     * Get <p>当前账号配置信息</p> 
     * @return AccountParams <p>当前账号配置信息</p>
     */
    public RiskRuleAccountParams [] getAccountParams() {
        return this.AccountParams;
    }

    /**
     * Set <p>当前账号配置信息</p>
     * @param AccountParams <p>当前账号配置信息</p>
     */
    public void setAccountParams(RiskRuleAccountParams [] AccountParams) {
        this.AccountParams = AccountParams;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeRiskRuleParamsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRiskRuleParamsResponse(DescribeRiskRuleParamsResponse source) {
        if (source.RuleID != null) {
            this.RuleID = new String(source.RuleID);
        }
        if (source.RuleName != null) {
            this.RuleName = new String(source.RuleName);
        }
        if (source.Fields != null) {
            this.Fields = new RiskRuleParamField[source.Fields.length];
            for (int i = 0; i < source.Fields.length; i++) {
                this.Fields[i] = new RiskRuleParamField(source.Fields[i]);
            }
        }
        if (source.AccountParams != null) {
            this.AccountParams = new RiskRuleAccountParams[source.AccountParams.length];
            for (int i = 0; i < source.AccountParams.length; i++) {
                this.AccountParams[i] = new RiskRuleAccountParams(source.AccountParams[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleID", this.RuleID);
        this.setParamSimple(map, prefix + "RuleName", this.RuleName);
        this.setParamArrayObj(map, prefix + "Fields.", this.Fields);
        this.setParamArrayObj(map, prefix + "AccountParams.", this.AccountParams);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

