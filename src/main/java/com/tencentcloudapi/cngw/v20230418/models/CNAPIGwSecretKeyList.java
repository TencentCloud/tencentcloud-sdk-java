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

public class CNAPIGwSecretKeyList extends AbstractModel {

    /**
    * <p>密钥列表</p>
    */
    @SerializedName("SecretKeys")
    @Expose
    private CNAPIGwSecretKey [] SecretKeys;

    /**
    * <p>总数</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>当前可见且启用的、7 天内到期的消费者私有 API Key 数量；按基础筛选统计，不受分页及 ExpirationStatus 筛选影响。不适用时为 0。</p>
    */
    @SerializedName("ExpiringSoonCount")
    @Expose
    private Long ExpiringSoonCount;

    /**
     * Get <p>密钥列表</p> 
     * @return SecretKeys <p>密钥列表</p>
     */
    public CNAPIGwSecretKey [] getSecretKeys() {
        return this.SecretKeys;
    }

    /**
     * Set <p>密钥列表</p>
     * @param SecretKeys <p>密钥列表</p>
     */
    public void setSecretKeys(CNAPIGwSecretKey [] SecretKeys) {
        this.SecretKeys = SecretKeys;
    }

    /**
     * Get <p>总数</p> 
     * @return TotalCount <p>总数</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>总数</p>
     * @param TotalCount <p>总数</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>当前可见且启用的、7 天内到期的消费者私有 API Key 数量；按基础筛选统计，不受分页及 ExpirationStatus 筛选影响。不适用时为 0。</p> 
     * @return ExpiringSoonCount <p>当前可见且启用的、7 天内到期的消费者私有 API Key 数量；按基础筛选统计，不受分页及 ExpirationStatus 筛选影响。不适用时为 0。</p>
     */
    public Long getExpiringSoonCount() {
        return this.ExpiringSoonCount;
    }

    /**
     * Set <p>当前可见且启用的、7 天内到期的消费者私有 API Key 数量；按基础筛选统计，不受分页及 ExpirationStatus 筛选影响。不适用时为 0。</p>
     * @param ExpiringSoonCount <p>当前可见且启用的、7 天内到期的消费者私有 API Key 数量；按基础筛选统计，不受分页及 ExpirationStatus 筛选影响。不适用时为 0。</p>
     */
    public void setExpiringSoonCount(Long ExpiringSoonCount) {
        this.ExpiringSoonCount = ExpiringSoonCount;
    }

    public CNAPIGwSecretKeyList() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwSecretKeyList(CNAPIGwSecretKeyList source) {
        if (source.SecretKeys != null) {
            this.SecretKeys = new CNAPIGwSecretKey[source.SecretKeys.length];
            for (int i = 0; i < source.SecretKeys.length; i++) {
                this.SecretKeys[i] = new CNAPIGwSecretKey(source.SecretKeys[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ExpiringSoonCount != null) {
            this.ExpiringSoonCount = new Long(source.ExpiringSoonCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "SecretKeys.", this.SecretKeys);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "ExpiringSoonCount", this.ExpiringSoonCount);

    }
}

