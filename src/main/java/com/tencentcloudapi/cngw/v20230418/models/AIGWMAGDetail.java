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

public class AIGWMAGDetail extends AbstractModel {

    /**
    * <p>MAG 基础信息</p>
    */
    @SerializedName("MagInfo")
    @Expose
    private AIGWMAGInfo MagInfo;

    /**
    * <p>引用该 MAG 的消费者组 ID 列表</p>
    */
    @SerializedName("ReferencedByConsumerGroups")
    @Expose
    private String [] ReferencedByConsumerGroups;

    /**
     * Get <p>MAG 基础信息</p> 
     * @return MagInfo <p>MAG 基础信息</p>
     */
    public AIGWMAGInfo getMagInfo() {
        return this.MagInfo;
    }

    /**
     * Set <p>MAG 基础信息</p>
     * @param MagInfo <p>MAG 基础信息</p>
     */
    public void setMagInfo(AIGWMAGInfo MagInfo) {
        this.MagInfo = MagInfo;
    }

    /**
     * Get <p>引用该 MAG 的消费者组 ID 列表</p> 
     * @return ReferencedByConsumerGroups <p>引用该 MAG 的消费者组 ID 列表</p>
     */
    public String [] getReferencedByConsumerGroups() {
        return this.ReferencedByConsumerGroups;
    }

    /**
     * Set <p>引用该 MAG 的消费者组 ID 列表</p>
     * @param ReferencedByConsumerGroups <p>引用该 MAG 的消费者组 ID 列表</p>
     */
    public void setReferencedByConsumerGroups(String [] ReferencedByConsumerGroups) {
        this.ReferencedByConsumerGroups = ReferencedByConsumerGroups;
    }

    public AIGWMAGDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMAGDetail(AIGWMAGDetail source) {
        if (source.MagInfo != null) {
            this.MagInfo = new AIGWMAGInfo(source.MagInfo);
        }
        if (source.ReferencedByConsumerGroups != null) {
            this.ReferencedByConsumerGroups = new String[source.ReferencedByConsumerGroups.length];
            for (int i = 0; i < source.ReferencedByConsumerGroups.length; i++) {
                this.ReferencedByConsumerGroups[i] = new String(source.ReferencedByConsumerGroups[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "MagInfo.", this.MagInfo);
        this.setParamArraySimple(map, prefix + "ReferencedByConsumerGroups.", this.ReferencedByConsumerGroups);

    }
}

