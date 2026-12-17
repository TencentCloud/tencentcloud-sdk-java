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

public class AIGWLLMModelBillingItemDefinition extends AbstractModel {

    /**
    * 固定计费项编码。
    */
    @SerializedName("ItemCode")
    @Expose
    private String ItemCode;

    /**
    * 计费项或固定档位的展示说明。
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
     * Get 固定计费项编码。 
     * @return ItemCode 固定计费项编码。
     */
    public String getItemCode() {
        return this.ItemCode;
    }

    /**
     * Set 固定计费项编码。
     * @param ItemCode 固定计费项编码。
     */
    public void setItemCode(String ItemCode) {
        this.ItemCode = ItemCode;
    }

    /**
     * Get 计费项或固定档位的展示说明。 
     * @return DisplayName 计费项或固定档位的展示说明。
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set 计费项或固定档位的展示说明。
     * @param DisplayName 计费项或固定档位的展示说明。
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    public AIGWLLMModelBillingItemDefinition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelBillingItemDefinition(AIGWLLMModelBillingItemDefinition source) {
        if (source.ItemCode != null) {
            this.ItemCode = new String(source.ItemCode);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemCode", this.ItemCode);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);

    }
}

