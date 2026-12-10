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

public class ModifyLogAnalysisStoreRegionRequest extends AbstractModel {

    /**
    * <p>存储地域</p>
    */
    @SerializedName("StoreRegion")
    @Expose
    private String StoreRegion;

    /**
    * <p>是否清理历史数据</p>
    */
    @SerializedName("CleanHistoryLog")
    @Expose
    private Boolean CleanHistoryLog;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>存储地域</p> 
     * @return StoreRegion <p>存储地域</p>
     */
    public String getStoreRegion() {
        return this.StoreRegion;
    }

    /**
     * Set <p>存储地域</p>
     * @param StoreRegion <p>存储地域</p>
     */
    public void setStoreRegion(String StoreRegion) {
        this.StoreRegion = StoreRegion;
    }

    /**
     * Get <p>是否清理历史数据</p> 
     * @return CleanHistoryLog <p>是否清理历史数据</p>
     */
    public Boolean getCleanHistoryLog() {
        return this.CleanHistoryLog;
    }

    /**
     * Set <p>是否清理历史数据</p>
     * @param CleanHistoryLog <p>是否清理历史数据</p>
     */
    public void setCleanHistoryLog(Boolean CleanHistoryLog) {
        this.CleanHistoryLog = CleanHistoryLog;
    }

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

    public ModifyLogAnalysisStoreRegionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisStoreRegionRequest(ModifyLogAnalysisStoreRegionRequest source) {
        if (source.StoreRegion != null) {
            this.StoreRegion = new String(source.StoreRegion);
        }
        if (source.CleanHistoryLog != null) {
            this.CleanHistoryLog = new Boolean(source.CleanHistoryLog);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StoreRegion", this.StoreRegion);
        this.setParamSimple(map, prefix + "CleanHistoryLog", this.CleanHistoryLog);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

