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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class YamlSummary extends AbstractModel {

    /**
    * 总数
    */
    @SerializedName("TotalItems")
    @Expose
    private Long TotalItems;

    /**
    * 成功
    */
    @SerializedName("SuccessCount")
    @Expose
    private Long SuccessCount;

    /**
    * 失败
    */
    @SerializedName("FailedCount")
    @Expose
    private Long FailedCount;

    /**
    * 操作类型
    */
    @SerializedName("OperationType")
    @Expose
    private String OperationType;

    /**
     * Get 总数 
     * @return TotalItems 总数
     */
    public Long getTotalItems() {
        return this.TotalItems;
    }

    /**
     * Set 总数
     * @param TotalItems 总数
     */
    public void setTotalItems(Long TotalItems) {
        this.TotalItems = TotalItems;
    }

    /**
     * Get 成功 
     * @return SuccessCount 成功
     */
    public Long getSuccessCount() {
        return this.SuccessCount;
    }

    /**
     * Set 成功
     * @param SuccessCount 成功
     */
    public void setSuccessCount(Long SuccessCount) {
        this.SuccessCount = SuccessCount;
    }

    /**
     * Get 失败 
     * @return FailedCount 失败
     */
    public Long getFailedCount() {
        return this.FailedCount;
    }

    /**
     * Set 失败
     * @param FailedCount 失败
     */
    public void setFailedCount(Long FailedCount) {
        this.FailedCount = FailedCount;
    }

    /**
     * Get 操作类型 
     * @return OperationType 操作类型
     */
    public String getOperationType() {
        return this.OperationType;
    }

    /**
     * Set 操作类型
     * @param OperationType 操作类型
     */
    public void setOperationType(String OperationType) {
        this.OperationType = OperationType;
    }

    public YamlSummary() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public YamlSummary(YamlSummary source) {
        if (source.TotalItems != null) {
            this.TotalItems = new Long(source.TotalItems);
        }
        if (source.SuccessCount != null) {
            this.SuccessCount = new Long(source.SuccessCount);
        }
        if (source.FailedCount != null) {
            this.FailedCount = new Long(source.FailedCount);
        }
        if (source.OperationType != null) {
            this.OperationType = new String(source.OperationType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalItems", this.TotalItems);
        this.setParamSimple(map, prefix + "SuccessCount", this.SuccessCount);
        this.setParamSimple(map, prefix + "FailedCount", this.FailedCount);
        this.setParamSimple(map, prefix + "OperationType", this.OperationType);

    }
}

