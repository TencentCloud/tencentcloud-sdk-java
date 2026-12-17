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

public class AIGWModelPriceDefaultPrice extends AbstractModel {

    /**
    * <p>模型输入单价</p>
    */
    @SerializedName("InputPrice")
    @Expose
    private String InputPrice;

    /**
    * <p>模型缓存命中输入单价</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
    * <p>模型输出单价</p>
    */
    @SerializedName("OutputPrice")
    @Expose
    private String OutputPrice;

    /**
     * Get <p>模型输入单价</p> 
     * @return InputPrice <p>模型输入单价</p>
     */
    public String getInputPrice() {
        return this.InputPrice;
    }

    /**
     * Set <p>模型输入单价</p>
     * @param InputPrice <p>模型输入单价</p>
     */
    public void setInputPrice(String InputPrice) {
        this.InputPrice = InputPrice;
    }

    /**
     * Get <p>模型缓存命中输入单价</p> 
     * @return CachedInputPrice <p>模型缓存命中输入单价</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>模型缓存命中输入单价</p>
     * @param CachedInputPrice <p>模型缓存命中输入单价</p>
     */
    public void setCachedInputPrice(String CachedInputPrice) {
        this.CachedInputPrice = CachedInputPrice;
    }

    /**
     * Get <p>模型输出单价</p> 
     * @return OutputPrice <p>模型输出单价</p>
     */
    public String getOutputPrice() {
        return this.OutputPrice;
    }

    /**
     * Set <p>模型输出单价</p>
     * @param OutputPrice <p>模型输出单价</p>
     */
    public void setOutputPrice(String OutputPrice) {
        this.OutputPrice = OutputPrice;
    }

    public AIGWModelPriceDefaultPrice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWModelPriceDefaultPrice(AIGWModelPriceDefaultPrice source) {
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);

    }
}

