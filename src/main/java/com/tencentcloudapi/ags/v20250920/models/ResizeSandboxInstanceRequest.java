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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ResizeSandboxInstanceRequest extends AbstractModel {

    /**
    * <p>待变配的自定义沙箱实例 ID。</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>主容器的目标规格。需同时指定 CPU 和内存。</p>
    */
    @SerializedName("Resources")
    @Expose
    private ResizeResources Resources;

    /**
    * <p>是否保留进程内存。当前仅支持传入 false，运行中的实例会重启，进程内存不会保留。</p>
    */
    @SerializedName("PreserveMemory")
    @Expose
    private Boolean PreserveMemory;

    /**
    * <p>用于保证请求幂等性的客户端令牌，区分大小写，最长 64 个字符。重试同一请求时请保持令牌和请求参数不变。</p>
    */
    @SerializedName("ClientToken")
    @Expose
    private String ClientToken;

    /**
     * Get <p>待变配的自定义沙箱实例 ID。</p> 
     * @return InstanceId <p>待变配的自定义沙箱实例 ID。</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>待变配的自定义沙箱实例 ID。</p>
     * @param InstanceId <p>待变配的自定义沙箱实例 ID。</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>主容器的目标规格。需同时指定 CPU 和内存。</p> 
     * @return Resources <p>主容器的目标规格。需同时指定 CPU 和内存。</p>
     */
    public ResizeResources getResources() {
        return this.Resources;
    }

    /**
     * Set <p>主容器的目标规格。需同时指定 CPU 和内存。</p>
     * @param Resources <p>主容器的目标规格。需同时指定 CPU 和内存。</p>
     */
    public void setResources(ResizeResources Resources) {
        this.Resources = Resources;
    }

    /**
     * Get <p>是否保留进程内存。当前仅支持传入 false，运行中的实例会重启，进程内存不会保留。</p> 
     * @return PreserveMemory <p>是否保留进程内存。当前仅支持传入 false，运行中的实例会重启，进程内存不会保留。</p>
     */
    public Boolean getPreserveMemory() {
        return this.PreserveMemory;
    }

    /**
     * Set <p>是否保留进程内存。当前仅支持传入 false，运行中的实例会重启，进程内存不会保留。</p>
     * @param PreserveMemory <p>是否保留进程内存。当前仅支持传入 false，运行中的实例会重启，进程内存不会保留。</p>
     */
    public void setPreserveMemory(Boolean PreserveMemory) {
        this.PreserveMemory = PreserveMemory;
    }

    /**
     * Get <p>用于保证请求幂等性的客户端令牌，区分大小写，最长 64 个字符。重试同一请求时请保持令牌和请求参数不变。</p> 
     * @return ClientToken <p>用于保证请求幂等性的客户端令牌，区分大小写，最长 64 个字符。重试同一请求时请保持令牌和请求参数不变。</p>
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set <p>用于保证请求幂等性的客户端令牌，区分大小写，最长 64 个字符。重试同一请求时请保持令牌和请求参数不变。</p>
     * @param ClientToken <p>用于保证请求幂等性的客户端令牌，区分大小写，最长 64 个字符。重试同一请求时请保持令牌和请求参数不变。</p>
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    public ResizeSandboxInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResizeSandboxInstanceRequest(ResizeSandboxInstanceRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Resources != null) {
            this.Resources = new ResizeResources(source.Resources);
        }
        if (source.PreserveMemory != null) {
            this.PreserveMemory = new Boolean(source.PreserveMemory);
        }
        if (source.ClientToken != null) {
            this.ClientToken = new String(source.ClientToken);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamSimple(map, prefix + "PreserveMemory", this.PreserveMemory);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);

    }
}

