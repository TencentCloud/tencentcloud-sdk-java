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

public class ModifyFlowApproverPinCodesResponse extends AbstractModel {

    /**
    * <p>逐合同更新结果（顺序与请求一致）；同一合同下各签署方独立成败，允许部分成功</p>
    */
    @SerializedName("FlowResults")
    @Expose
    private FlowPinUpdateResult [] FlowResults;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>逐合同更新结果（顺序与请求一致）；同一合同下各签署方独立成败，允许部分成功</p> 
     * @return FlowResults <p>逐合同更新结果（顺序与请求一致）；同一合同下各签署方独立成败，允许部分成功</p>
     */
    public FlowPinUpdateResult [] getFlowResults() {
        return this.FlowResults;
    }

    /**
     * Set <p>逐合同更新结果（顺序与请求一致）；同一合同下各签署方独立成败，允许部分成功</p>
     * @param FlowResults <p>逐合同更新结果（顺序与请求一致）；同一合同下各签署方独立成败，允许部分成功</p>
     */
    public void setFlowResults(FlowPinUpdateResult [] FlowResults) {
        this.FlowResults = FlowResults;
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

    public ModifyFlowApproverPinCodesResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyFlowApproverPinCodesResponse(ModifyFlowApproverPinCodesResponse source) {
        if (source.FlowResults != null) {
            this.FlowResults = new FlowPinUpdateResult[source.FlowResults.length];
            for (int i = 0; i < source.FlowResults.length; i++) {
                this.FlowResults[i] = new FlowPinUpdateResult(source.FlowResults[i]);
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
        this.setParamArrayObj(map, prefix + "FlowResults.", this.FlowResults);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

