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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWAllowedModel extends AbstractModel {

    /**
    * <p>模型名称。</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>模型供应商标识；请求按所属接口要求填写，历史响应可能省略。</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
     * Get <p>模型名称。</p> 
     * @return Model <p>模型名称。</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>模型名称。</p>
     * @param Model <p>模型名称。</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>模型供应商标识；请求按所属接口要求填写，历史响应可能省略。</p> 
     * @return Provider <p>模型供应商标识；请求按所属接口要求填写，历史响应可能省略。</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>模型供应商标识；请求按所属接口要求填写，历史响应可能省略。</p>
     * @param Provider <p>模型供应商标识；请求按所属接口要求填写，历史响应可能省略。</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    public AIGWAllowedModel() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAllowedModel(AIGWAllowedModel source) {
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "Provider", this.Provider);

    }
}

