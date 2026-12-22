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

public class ModifyLogAnalysisKafkaDeliveryDetailRequest extends AbstractModel {

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>按日志分类聚合的投递配置</p>
    */
    @SerializedName("DeliveryCategories")
    @Expose
    private LogAnalysisDeliveryCategory [] DeliveryCategories;

    /**
     * Get <p>集团账号的成员id</p> 
     * @return MemberId <p>集团账号的成员id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>集团账号的成员id</p>
     * @param MemberId <p>集团账号的成员id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>按日志分类聚合的投递配置</p> 
     * @return DeliveryCategories <p>按日志分类聚合的投递配置</p>
     */
    public LogAnalysisDeliveryCategory [] getDeliveryCategories() {
        return this.DeliveryCategories;
    }

    /**
     * Set <p>按日志分类聚合的投递配置</p>
     * @param DeliveryCategories <p>按日志分类聚合的投递配置</p>
     */
    public void setDeliveryCategories(LogAnalysisDeliveryCategory [] DeliveryCategories) {
        this.DeliveryCategories = DeliveryCategories;
    }

    public ModifyLogAnalysisKafkaDeliveryDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisKafkaDeliveryDetailRequest(ModifyLogAnalysisKafkaDeliveryDetailRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.DeliveryCategories != null) {
            this.DeliveryCategories = new LogAnalysisDeliveryCategory[source.DeliveryCategories.length];
            for (int i = 0; i < source.DeliveryCategories.length; i++) {
                this.DeliveryCategories[i] = new LogAnalysisDeliveryCategory(source.DeliveryCategories[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArrayObj(map, prefix + "DeliveryCategories.", this.DeliveryCategories);

    }
}

