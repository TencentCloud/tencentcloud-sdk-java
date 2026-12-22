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

public class DescribeAgentRunModePolicyResponse extends AbstractModel {

    /**
    * <p>有效自定义运行参数</p>
    */
    @SerializedName("CustomPolicy")
    @Expose
    private CsipRunModeCustomPolicyInfo CustomPolicy;

    /**
    * <p>安全优先机器列表</p>
    */
    @SerializedName("AdvanceMachines")
    @Expose
    private CsipRunModePolicyMachine [] AdvanceMachines;

    /**
    * <p>搜索后安全优先机器总数</p>
    */
    @SerializedName("AdvanceTotalCount")
    @Expose
    private Long AdvanceTotalCount;

    /**
    * <p>自定义机器列表</p>
    */
    @SerializedName("CustomMachines")
    @Expose
    private CsipRunModePolicyMachine [] CustomMachines;

    /**
    * <p>搜索后自定义机器总数</p>
    */
    @SerializedName("CustomTotalCount")
    @Expose
    private Long CustomTotalCount;

    /**
    * <p>业务优先模式主机，排除启用的安全优先和自定义绑定</p>
    */
    @SerializedName("BasicMachines")
    @Expose
    private CsipRunModePolicyMachine [] BasicMachines;

    /**
    * <p>过滤后的业务优先主机总数</p>
    */
    @SerializedName("BasicTotalCount")
    @Expose
    private Long BasicTotalCount;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>有效自定义运行参数</p> 
     * @return CustomPolicy <p>有效自定义运行参数</p>
     */
    public CsipRunModeCustomPolicyInfo getCustomPolicy() {
        return this.CustomPolicy;
    }

    /**
     * Set <p>有效自定义运行参数</p>
     * @param CustomPolicy <p>有效自定义运行参数</p>
     */
    public void setCustomPolicy(CsipRunModeCustomPolicyInfo CustomPolicy) {
        this.CustomPolicy = CustomPolicy;
    }

    /**
     * Get <p>安全优先机器列表</p> 
     * @return AdvanceMachines <p>安全优先机器列表</p>
     */
    public CsipRunModePolicyMachine [] getAdvanceMachines() {
        return this.AdvanceMachines;
    }

    /**
     * Set <p>安全优先机器列表</p>
     * @param AdvanceMachines <p>安全优先机器列表</p>
     */
    public void setAdvanceMachines(CsipRunModePolicyMachine [] AdvanceMachines) {
        this.AdvanceMachines = AdvanceMachines;
    }

    /**
     * Get <p>搜索后安全优先机器总数</p> 
     * @return AdvanceTotalCount <p>搜索后安全优先机器总数</p>
     */
    public Long getAdvanceTotalCount() {
        return this.AdvanceTotalCount;
    }

    /**
     * Set <p>搜索后安全优先机器总数</p>
     * @param AdvanceTotalCount <p>搜索后安全优先机器总数</p>
     */
    public void setAdvanceTotalCount(Long AdvanceTotalCount) {
        this.AdvanceTotalCount = AdvanceTotalCount;
    }

    /**
     * Get <p>自定义机器列表</p> 
     * @return CustomMachines <p>自定义机器列表</p>
     */
    public CsipRunModePolicyMachine [] getCustomMachines() {
        return this.CustomMachines;
    }

    /**
     * Set <p>自定义机器列表</p>
     * @param CustomMachines <p>自定义机器列表</p>
     */
    public void setCustomMachines(CsipRunModePolicyMachine [] CustomMachines) {
        this.CustomMachines = CustomMachines;
    }

    /**
     * Get <p>搜索后自定义机器总数</p> 
     * @return CustomTotalCount <p>搜索后自定义机器总数</p>
     */
    public Long getCustomTotalCount() {
        return this.CustomTotalCount;
    }

    /**
     * Set <p>搜索后自定义机器总数</p>
     * @param CustomTotalCount <p>搜索后自定义机器总数</p>
     */
    public void setCustomTotalCount(Long CustomTotalCount) {
        this.CustomTotalCount = CustomTotalCount;
    }

    /**
     * Get <p>业务优先模式主机，排除启用的安全优先和自定义绑定</p> 
     * @return BasicMachines <p>业务优先模式主机，排除启用的安全优先和自定义绑定</p>
     */
    public CsipRunModePolicyMachine [] getBasicMachines() {
        return this.BasicMachines;
    }

    /**
     * Set <p>业务优先模式主机，排除启用的安全优先和自定义绑定</p>
     * @param BasicMachines <p>业务优先模式主机，排除启用的安全优先和自定义绑定</p>
     */
    public void setBasicMachines(CsipRunModePolicyMachine [] BasicMachines) {
        this.BasicMachines = BasicMachines;
    }

    /**
     * Get <p>过滤后的业务优先主机总数</p> 
     * @return BasicTotalCount <p>过滤后的业务优先主机总数</p>
     */
    public Long getBasicTotalCount() {
        return this.BasicTotalCount;
    }

    /**
     * Set <p>过滤后的业务优先主机总数</p>
     * @param BasicTotalCount <p>过滤后的业务优先主机总数</p>
     */
    public void setBasicTotalCount(Long BasicTotalCount) {
        this.BasicTotalCount = BasicTotalCount;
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

    public DescribeAgentRunModePolicyResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentRunModePolicyResponse(DescribeAgentRunModePolicyResponse source) {
        if (source.CustomPolicy != null) {
            this.CustomPolicy = new CsipRunModeCustomPolicyInfo(source.CustomPolicy);
        }
        if (source.AdvanceMachines != null) {
            this.AdvanceMachines = new CsipRunModePolicyMachine[source.AdvanceMachines.length];
            for (int i = 0; i < source.AdvanceMachines.length; i++) {
                this.AdvanceMachines[i] = new CsipRunModePolicyMachine(source.AdvanceMachines[i]);
            }
        }
        if (source.AdvanceTotalCount != null) {
            this.AdvanceTotalCount = new Long(source.AdvanceTotalCount);
        }
        if (source.CustomMachines != null) {
            this.CustomMachines = new CsipRunModePolicyMachine[source.CustomMachines.length];
            for (int i = 0; i < source.CustomMachines.length; i++) {
                this.CustomMachines[i] = new CsipRunModePolicyMachine(source.CustomMachines[i]);
            }
        }
        if (source.CustomTotalCount != null) {
            this.CustomTotalCount = new Long(source.CustomTotalCount);
        }
        if (source.BasicMachines != null) {
            this.BasicMachines = new CsipRunModePolicyMachine[source.BasicMachines.length];
            for (int i = 0; i < source.BasicMachines.length; i++) {
                this.BasicMachines[i] = new CsipRunModePolicyMachine(source.BasicMachines[i]);
            }
        }
        if (source.BasicTotalCount != null) {
            this.BasicTotalCount = new Long(source.BasicTotalCount);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "CustomPolicy.", this.CustomPolicy);
        this.setParamArrayObj(map, prefix + "AdvanceMachines.", this.AdvanceMachines);
        this.setParamSimple(map, prefix + "AdvanceTotalCount", this.AdvanceTotalCount);
        this.setParamArrayObj(map, prefix + "CustomMachines.", this.CustomMachines);
        this.setParamSimple(map, prefix + "CustomTotalCount", this.CustomTotalCount);
        this.setParamArrayObj(map, prefix + "BasicMachines.", this.BasicMachines);
        this.setParamSimple(map, prefix + "BasicTotalCount", this.BasicTotalCount);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

