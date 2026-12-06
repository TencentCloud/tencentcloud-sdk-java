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
package com.tencentcloudapi.clb.v20180317.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelWatermarks extends AbstractModel {

    /**
    * <p>BYOK模型的对外名称</p><p>BYOK模型的对外名称也即用户请求访问的模型名称。仅支持生文模型。</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>指定名称的BYOK模型的各优先级水位配置</p><p>需满足0 &lt; W(2) ≤ W(1) ≤ W(0) ≤ 100，即更高优先级的水位配置必须大于等于低一级优先级的水位配置。</p>
    */
    @SerializedName("Watermarks")
    @Expose
    private Watermarks [] Watermarks;

    /**
     * Get <p>BYOK模型的对外名称</p><p>BYOK模型的对外名称也即用户请求访问的模型名称。仅支持生文模型。</p> 
     * @return ModelName <p>BYOK模型的对外名称</p><p>BYOK模型的对外名称也即用户请求访问的模型名称。仅支持生文模型。</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>BYOK模型的对外名称</p><p>BYOK模型的对外名称也即用户请求访问的模型名称。仅支持生文模型。</p>
     * @param ModelName <p>BYOK模型的对外名称</p><p>BYOK模型的对外名称也即用户请求访问的模型名称。仅支持生文模型。</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>指定名称的BYOK模型的各优先级水位配置</p><p>需满足0 &lt; W(2) ≤ W(1) ≤ W(0) ≤ 100，即更高优先级的水位配置必须大于等于低一级优先级的水位配置。</p> 
     * @return Watermarks <p>指定名称的BYOK模型的各优先级水位配置</p><p>需满足0 &lt; W(2) ≤ W(1) ≤ W(0) ≤ 100，即更高优先级的水位配置必须大于等于低一级优先级的水位配置。</p>
     */
    public Watermarks [] getWatermarks() {
        return this.Watermarks;
    }

    /**
     * Set <p>指定名称的BYOK模型的各优先级水位配置</p><p>需满足0 &lt; W(2) ≤ W(1) ≤ W(0) ≤ 100，即更高优先级的水位配置必须大于等于低一级优先级的水位配置。</p>
     * @param Watermarks <p>指定名称的BYOK模型的各优先级水位配置</p><p>需满足0 &lt; W(2) ≤ W(1) ≤ W(0) ≤ 100，即更高优先级的水位配置必须大于等于低一级优先级的水位配置。</p>
     */
    public void setWatermarks(Watermarks [] Watermarks) {
        this.Watermarks = Watermarks;
    }

    public ModelWatermarks() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelWatermarks(ModelWatermarks source) {
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Watermarks != null) {
            this.Watermarks = new Watermarks[source.Watermarks.length];
            for (int i = 0; i < source.Watermarks.length; i++) {
                this.Watermarks[i] = new Watermarks(source.Watermarks[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamArrayObj(map, prefix + "Watermarks.", this.Watermarks);

    }
}

