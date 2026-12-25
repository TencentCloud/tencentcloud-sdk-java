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

public class FlowApproverPinCodeInfo extends AbstractModel {

    /**
    * <p>合同ID</p>
    */
    @SerializedName("FlowId")
    @Expose
    private String FlowId;

    /**
    * <p>签署方PinCode信息</p>
    */
    @SerializedName("ApproverPinCodes")
    @Expose
    private ApproverPinCode [] ApproverPinCodes;

    /**
     * Get <p>合同ID</p> 
     * @return FlowId <p>合同ID</p>
     */
    public String getFlowId() {
        return this.FlowId;
    }

    /**
     * Set <p>合同ID</p>
     * @param FlowId <p>合同ID</p>
     */
    public void setFlowId(String FlowId) {
        this.FlowId = FlowId;
    }

    /**
     * Get <p>签署方PinCode信息</p> 
     * @return ApproverPinCodes <p>签署方PinCode信息</p>
     */
    public ApproverPinCode [] getApproverPinCodes() {
        return this.ApproverPinCodes;
    }

    /**
     * Set <p>签署方PinCode信息</p>
     * @param ApproverPinCodes <p>签署方PinCode信息</p>
     */
    public void setApproverPinCodes(ApproverPinCode [] ApproverPinCodes) {
        this.ApproverPinCodes = ApproverPinCodes;
    }

    public FlowApproverPinCodeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FlowApproverPinCodeInfo(FlowApproverPinCodeInfo source) {
        if (source.FlowId != null) {
            this.FlowId = new String(source.FlowId);
        }
        if (source.ApproverPinCodes != null) {
            this.ApproverPinCodes = new ApproverPinCode[source.ApproverPinCodes.length];
            for (int i = 0; i < source.ApproverPinCodes.length; i++) {
                this.ApproverPinCodes[i] = new ApproverPinCode(source.ApproverPinCodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FlowId", this.FlowId);
        this.setParamArrayObj(map, prefix + "ApproverPinCodes.", this.ApproverPinCodes);

    }
}

