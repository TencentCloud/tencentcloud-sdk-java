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
package com.tencentcloudapi.scf.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PutReservedConcurrencyConfigRequest extends AbstractModel {

    /**
    * <p>需要设置最大独占配额的函数的名称</p>
    */
    @SerializedName("FunctionName")
    @Expose
    private String FunctionName;

    /**
    * <p>函数最大独占配额，取值为非负整数，单位为 MB。实际可配置额度受账号、命名空间的可用配额和函数当前并发配置限制。传入 0 表示尝试将最大独占配额设为 0。如需解除最大独占配额，请调用 DeleteReservedConcurrencyConfig。</p>
    */
    @SerializedName("ReservedConcurrencyMem")
    @Expose
    private Long ReservedConcurrencyMem;

    /**
    * <p>函数所属命名空间，默认为default</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
     * Get <p>需要设置最大独占配额的函数的名称</p> 
     * @return FunctionName <p>需要设置最大独占配额的函数的名称</p>
     */
    public String getFunctionName() {
        return this.FunctionName;
    }

    /**
     * Set <p>需要设置最大独占配额的函数的名称</p>
     * @param FunctionName <p>需要设置最大独占配额的函数的名称</p>
     */
    public void setFunctionName(String FunctionName) {
        this.FunctionName = FunctionName;
    }

    /**
     * Get <p>函数最大独占配额，取值为非负整数，单位为 MB。实际可配置额度受账号、命名空间的可用配额和函数当前并发配置限制。传入 0 表示尝试将最大独占配额设为 0。如需解除最大独占配额，请调用 DeleteReservedConcurrencyConfig。</p> 
     * @return ReservedConcurrencyMem <p>函数最大独占配额，取值为非负整数，单位为 MB。实际可配置额度受账号、命名空间的可用配额和函数当前并发配置限制。传入 0 表示尝试将最大独占配额设为 0。如需解除最大独占配额，请调用 DeleteReservedConcurrencyConfig。</p>
     */
    public Long getReservedConcurrencyMem() {
        return this.ReservedConcurrencyMem;
    }

    /**
     * Set <p>函数最大独占配额，取值为非负整数，单位为 MB。实际可配置额度受账号、命名空间的可用配额和函数当前并发配置限制。传入 0 表示尝试将最大独占配额设为 0。如需解除最大独占配额，请调用 DeleteReservedConcurrencyConfig。</p>
     * @param ReservedConcurrencyMem <p>函数最大独占配额，取值为非负整数，单位为 MB。实际可配置额度受账号、命名空间的可用配额和函数当前并发配置限制。传入 0 表示尝试将最大独占配额设为 0。如需解除最大独占配额，请调用 DeleteReservedConcurrencyConfig。</p>
     */
    public void setReservedConcurrencyMem(Long ReservedConcurrencyMem) {
        this.ReservedConcurrencyMem = ReservedConcurrencyMem;
    }

    /**
     * Get <p>函数所属命名空间，默认为default</p> 
     * @return Namespace <p>函数所属命名空间，默认为default</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>函数所属命名空间，默认为default</p>
     * @param Namespace <p>函数所属命名空间，默认为default</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    public PutReservedConcurrencyConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PutReservedConcurrencyConfigRequest(PutReservedConcurrencyConfigRequest source) {
        if (source.FunctionName != null) {
            this.FunctionName = new String(source.FunctionName);
        }
        if (source.ReservedConcurrencyMem != null) {
            this.ReservedConcurrencyMem = new Long(source.ReservedConcurrencyMem);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FunctionName", this.FunctionName);
        this.setParamSimple(map, prefix + "ReservedConcurrencyMem", this.ReservedConcurrencyMem);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);

    }
}

