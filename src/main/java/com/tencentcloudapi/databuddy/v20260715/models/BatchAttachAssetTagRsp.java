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

public class BatchAttachAssetTagRsp extends AbstractModel {

    /**
    * 打标成功的资产数量
    */
    @SerializedName("SuccessCount")
    @Expose
    private Long SuccessCount;

    /**
    * 打标失败的资产数量
    */
    @SerializedName("FailureCount")
    @Expose
    private Long FailureCount;

    /**
    * 各资产打标详细结果，与入参 Items 顺序一一对应
    */
    @SerializedName("Results")
    @Expose
    private AttachAssetTagResult [] Results;

    /**
     * Get 打标成功的资产数量 
     * @return SuccessCount 打标成功的资产数量
     */
    public Long getSuccessCount() {
        return this.SuccessCount;
    }

    /**
     * Set 打标成功的资产数量
     * @param SuccessCount 打标成功的资产数量
     */
    public void setSuccessCount(Long SuccessCount) {
        this.SuccessCount = SuccessCount;
    }

    /**
     * Get 打标失败的资产数量 
     * @return FailureCount 打标失败的资产数量
     */
    public Long getFailureCount() {
        return this.FailureCount;
    }

    /**
     * Set 打标失败的资产数量
     * @param FailureCount 打标失败的资产数量
     */
    public void setFailureCount(Long FailureCount) {
        this.FailureCount = FailureCount;
    }

    /**
     * Get 各资产打标详细结果，与入参 Items 顺序一一对应 
     * @return Results 各资产打标详细结果，与入参 Items 顺序一一对应
     */
    public AttachAssetTagResult [] getResults() {
        return this.Results;
    }

    /**
     * Set 各资产打标详细结果，与入参 Items 顺序一一对应
     * @param Results 各资产打标详细结果，与入参 Items 顺序一一对应
     */
    public void setResults(AttachAssetTagResult [] Results) {
        this.Results = Results;
    }

    public BatchAttachAssetTagRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BatchAttachAssetTagRsp(BatchAttachAssetTagRsp source) {
        if (source.SuccessCount != null) {
            this.SuccessCount = new Long(source.SuccessCount);
        }
        if (source.FailureCount != null) {
            this.FailureCount = new Long(source.FailureCount);
        }
        if (source.Results != null) {
            this.Results = new AttachAssetTagResult[source.Results.length];
            for (int i = 0; i < source.Results.length; i++) {
                this.Results[i] = new AttachAssetTagResult(source.Results[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SuccessCount", this.SuccessCount);
        this.setParamSimple(map, prefix + "FailureCount", this.FailureCount);
        this.setParamArrayObj(map, prefix + "Results.", this.Results);

    }
}

