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

public class ProductAccessStatus extends AbstractModel {

    /**
    * <p>产品编码</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>该产品是否已配置接入</p>
枚举值：
0：未配置
1：已配置
    */
    @SerializedName("IsConfig")
    @Expose
    private Long IsConfig;

    /**
     * Get <p>产品编码</p> 
     * @return Product <p>产品编码</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品编码</p>
     * @param Product <p>产品编码</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>该产品是否已配置接入</p>
枚举值：
0：未配置
1：已配置 
     * @return IsConfig <p>该产品是否已配置接入</p>
枚举值：
0：未配置
1：已配置
     */
    public Long getIsConfig() {
        return this.IsConfig;
    }

    /**
     * Set <p>该产品是否已配置接入</p>
枚举值：
0：未配置
1：已配置
     * @param IsConfig <p>该产品是否已配置接入</p>
枚举值：
0：未配置
1：已配置
     */
    public void setIsConfig(Long IsConfig) {
        this.IsConfig = IsConfig;
    }

    public ProductAccessStatus() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProductAccessStatus(ProductAccessStatus source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.IsConfig != null) {
            this.IsConfig = new Long(source.IsConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "IsConfig", this.IsConfig);

    }
}

