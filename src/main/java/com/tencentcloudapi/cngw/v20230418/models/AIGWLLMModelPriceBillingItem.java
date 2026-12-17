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

public class AIGWLLMModelPriceBillingItem extends AbstractModel {

    /**
    * 目录返回的固定计费项编码，不支持自定义条件表达式。
    */
    @SerializedName("ItemCode")
    @Expose
    private String ItemCode;

    /**
    * 非负十进制人民币单价字符串，最多8位整数和8位小数，允许零价，不支持科学计数法。
    */
    @SerializedName("Price")
    @Expose
    private String Price;

    /**
     * Get 目录返回的固定计费项编码，不支持自定义条件表达式。 
     * @return ItemCode 目录返回的固定计费项编码，不支持自定义条件表达式。
     */
    public String getItemCode() {
        return this.ItemCode;
    }

    /**
     * Set 目录返回的固定计费项编码，不支持自定义条件表达式。
     * @param ItemCode 目录返回的固定计费项编码，不支持自定义条件表达式。
     */
    public void setItemCode(String ItemCode) {
        this.ItemCode = ItemCode;
    }

    /**
     * Get 非负十进制人民币单价字符串，最多8位整数和8位小数，允许零价，不支持科学计数法。 
     * @return Price 非负十进制人民币单价字符串，最多8位整数和8位小数，允许零价，不支持科学计数法。
     */
    public String getPrice() {
        return this.Price;
    }

    /**
     * Set 非负十进制人民币单价字符串，最多8位整数和8位小数，允许零价，不支持科学计数法。
     * @param Price 非负十进制人民币单价字符串，最多8位整数和8位小数，允许零价，不支持科学计数法。
     */
    public void setPrice(String Price) {
        this.Price = Price;
    }

    public AIGWLLMModelPriceBillingItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPriceBillingItem(AIGWLLMModelPriceBillingItem source) {
        if (source.ItemCode != null) {
            this.ItemCode = new String(source.ItemCode);
        }
        if (source.Price != null) {
            this.Price = new String(source.Price);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemCode", this.ItemCode);
        this.setParamSimple(map, prefix + "Price", this.Price);

    }
}

