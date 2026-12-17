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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DestroyInstancesResponse extends AbstractModel {

    /**
    * <p>异步任务流ID，为第一个实际启动成功的销毁流程ID，格式为 {InstanceId}-destroy-instance-{唯一后缀}；不存在或未启动任何流程时为空字符串。仅用于日志追踪，不代表整批任务的进度</p>
    */
    @SerializedName("FlowId")
    @Expose
    private String FlowId;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>异步任务流ID，为第一个实际启动成功的销毁流程ID，格式为 {InstanceId}-destroy-instance-{唯一后缀}；不存在或未启动任何流程时为空字符串。仅用于日志追踪，不代表整批任务的进度</p> 
     * @return FlowId <p>异步任务流ID，为第一个实际启动成功的销毁流程ID，格式为 {InstanceId}-destroy-instance-{唯一后缀}；不存在或未启动任何流程时为空字符串。仅用于日志追踪，不代表整批任务的进度</p>
     */
    public String getFlowId() {
        return this.FlowId;
    }

    /**
     * Set <p>异步任务流ID，为第一个实际启动成功的销毁流程ID，格式为 {InstanceId}-destroy-instance-{唯一后缀}；不存在或未启动任何流程时为空字符串。仅用于日志追踪，不代表整批任务的进度</p>
     * @param FlowId <p>异步任务流ID，为第一个实际启动成功的销毁流程ID，格式为 {InstanceId}-destroy-instance-{唯一后缀}；不存在或未启动任何流程时为空字符串。仅用于日志追踪，不代表整批任务的进度</p>
     */
    public void setFlowId(String FlowId) {
        this.FlowId = FlowId;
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

    public DestroyInstancesResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DestroyInstancesResponse(DestroyInstancesResponse source) {
        if (source.FlowId != null) {
            this.FlowId = new String(source.FlowId);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FlowId", this.FlowId);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

