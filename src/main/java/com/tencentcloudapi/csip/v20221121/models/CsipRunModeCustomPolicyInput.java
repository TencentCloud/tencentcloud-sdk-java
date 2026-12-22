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

public class CsipRunModeCustomPolicyInput extends AbstractModel {

    /**
    * <p>CPU 限制，可选 10/20/30/40/50/60</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>内存限制（MB），可选 0/200/300/500</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>网络包速率限制（pps）</p>
    */
    @SerializedName("NetworkPps")
    @Expose
    private Long NetworkPps;

    /**
     * Get <p>CPU 限制，可选 10/20/30/40/50/60</p> 
     * @return Cpu <p>CPU 限制，可选 10/20/30/40/50/60</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>CPU 限制，可选 10/20/30/40/50/60</p>
     * @param Cpu <p>CPU 限制，可选 10/20/30/40/50/60</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>内存限制（MB），可选 0/200/300/500</p> 
     * @return Memory <p>内存限制（MB），可选 0/200/300/500</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>内存限制（MB），可选 0/200/300/500</p>
     * @param Memory <p>内存限制（MB），可选 0/200/300/500</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>网络包速率限制（pps）</p> 
     * @return NetworkPps <p>网络包速率限制（pps）</p>
     */
    public Long getNetworkPps() {
        return this.NetworkPps;
    }

    /**
     * Set <p>网络包速率限制（pps）</p>
     * @param NetworkPps <p>网络包速率限制（pps）</p>
     */
    public void setNetworkPps(Long NetworkPps) {
        this.NetworkPps = NetworkPps;
    }

    public CsipRunModeCustomPolicyInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CsipRunModeCustomPolicyInput(CsipRunModeCustomPolicyInput source) {
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.NetworkPps != null) {
            this.NetworkPps = new Long(source.NetworkPps);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "NetworkPps", this.NetworkPps);

    }
}

