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
package com.tencentcloudapi.essbasic.v20210526.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyFlowApproverPinCodesRequest extends AbstractModel {

    /**
    * <p>应用相关信息。 此接口Agent.ProxyOrganizationOpenId、Agent. ProxyOperator.OpenId、Agent.AppId 必填。</p>
    */
    @SerializedName("Agent")
    @Expose
    private Agent Agent;

    /**
    * <p>待更新的合同及其签署方PIN码，单次最多100个合同（合同组请传子合同id）</p>
    */
    @SerializedName("FlowPinCodes")
    @Expose
    private FlowApproverPinCodeInfo [] FlowPinCodes;

    /**
     * Get <p>应用相关信息。 此接口Agent.ProxyOrganizationOpenId、Agent. ProxyOperator.OpenId、Agent.AppId 必填。</p> 
     * @return Agent <p>应用相关信息。 此接口Agent.ProxyOrganizationOpenId、Agent. ProxyOperator.OpenId、Agent.AppId 必填。</p>
     */
    public Agent getAgent() {
        return this.Agent;
    }

    /**
     * Set <p>应用相关信息。 此接口Agent.ProxyOrganizationOpenId、Agent. ProxyOperator.OpenId、Agent.AppId 必填。</p>
     * @param Agent <p>应用相关信息。 此接口Agent.ProxyOrganizationOpenId、Agent. ProxyOperator.OpenId、Agent.AppId 必填。</p>
     */
    public void setAgent(Agent Agent) {
        this.Agent = Agent;
    }

    /**
     * Get <p>待更新的合同及其签署方PIN码，单次最多100个合同（合同组请传子合同id）</p> 
     * @return FlowPinCodes <p>待更新的合同及其签署方PIN码，单次最多100个合同（合同组请传子合同id）</p>
     */
    public FlowApproverPinCodeInfo [] getFlowPinCodes() {
        return this.FlowPinCodes;
    }

    /**
     * Set <p>待更新的合同及其签署方PIN码，单次最多100个合同（合同组请传子合同id）</p>
     * @param FlowPinCodes <p>待更新的合同及其签署方PIN码，单次最多100个合同（合同组请传子合同id）</p>
     */
    public void setFlowPinCodes(FlowApproverPinCodeInfo [] FlowPinCodes) {
        this.FlowPinCodes = FlowPinCodes;
    }

    public ModifyFlowApproverPinCodesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyFlowApproverPinCodesRequest(ModifyFlowApproverPinCodesRequest source) {
        if (source.Agent != null) {
            this.Agent = new Agent(source.Agent);
        }
        if (source.FlowPinCodes != null) {
            this.FlowPinCodes = new FlowApproverPinCodeInfo[source.FlowPinCodes.length];
            for (int i = 0; i < source.FlowPinCodes.length; i++) {
                this.FlowPinCodes[i] = new FlowApproverPinCodeInfo(source.FlowPinCodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Agent.", this.Agent);
        this.setParamArrayObj(map, prefix + "FlowPinCodes.", this.FlowPinCodes);

    }
}

