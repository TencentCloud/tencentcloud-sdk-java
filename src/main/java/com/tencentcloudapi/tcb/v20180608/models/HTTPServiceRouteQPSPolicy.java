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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class HTTPServiceRouteQPSPolicy extends AbstractModel {

    /**
    * <p>总QPS限制，0 或者-1 表示不限制</p><p>取值范围：[100, 100000]</p><p>默认值：0</p>
    */
    @SerializedName("QPSTotal")
    @Expose
    private Long QPSTotal;

    /**
    * <p>客户端限频配置</p>
    */
    @SerializedName("QPSPerClient")
    @Expose
    private HTTPServiceQPSPerClient QPSPerClient;

    /**
     * Get <p>总QPS限制，0 或者-1 表示不限制</p><p>取值范围：[100, 100000]</p><p>默认值：0</p> 
     * @return QPSTotal <p>总QPS限制，0 或者-1 表示不限制</p><p>取值范围：[100, 100000]</p><p>默认值：0</p>
     */
    public Long getQPSTotal() {
        return this.QPSTotal;
    }

    /**
     * Set <p>总QPS限制，0 或者-1 表示不限制</p><p>取值范围：[100, 100000]</p><p>默认值：0</p>
     * @param QPSTotal <p>总QPS限制，0 或者-1 表示不限制</p><p>取值范围：[100, 100000]</p><p>默认值：0</p>
     */
    public void setQPSTotal(Long QPSTotal) {
        this.QPSTotal = QPSTotal;
    }

    /**
     * Get <p>客户端限频配置</p> 
     * @return QPSPerClient <p>客户端限频配置</p>
     */
    public HTTPServiceQPSPerClient getQPSPerClient() {
        return this.QPSPerClient;
    }

    /**
     * Set <p>客户端限频配置</p>
     * @param QPSPerClient <p>客户端限频配置</p>
     */
    public void setQPSPerClient(HTTPServiceQPSPerClient QPSPerClient) {
        this.QPSPerClient = QPSPerClient;
    }

    public HTTPServiceRouteQPSPolicy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public HTTPServiceRouteQPSPolicy(HTTPServiceRouteQPSPolicy source) {
        if (source.QPSTotal != null) {
            this.QPSTotal = new Long(source.QPSTotal);
        }
        if (source.QPSPerClient != null) {
            this.QPSPerClient = new HTTPServiceQPSPerClient(source.QPSPerClient);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QPSTotal", this.QPSTotal);
        this.setParamObj(map, prefix + "QPSPerClient.", this.QPSPerClient);

    }
}

