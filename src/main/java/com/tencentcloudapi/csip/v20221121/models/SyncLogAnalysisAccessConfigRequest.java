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

public class SyncLogAnalysisAccessConfigRequest extends AbstractModel {

    /**
    * <p>同步模式</p>
    */
    @SerializedName("SyncMode")
    @Expose
    private Long SyncMode;

    /**
    * <p>目标appID</p>
    */
    @SerializedName("TargetAppIds")
    @Expose
    private Long [] TargetAppIds;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>同步模式</p> 
     * @return SyncMode <p>同步模式</p>
     */
    public Long getSyncMode() {
        return this.SyncMode;
    }

    /**
     * Set <p>同步模式</p>
     * @param SyncMode <p>同步模式</p>
     */
    public void setSyncMode(Long SyncMode) {
        this.SyncMode = SyncMode;
    }

    /**
     * Get <p>目标appID</p> 
     * @return TargetAppIds <p>目标appID</p>
     */
    public Long [] getTargetAppIds() {
        return this.TargetAppIds;
    }

    /**
     * Set <p>目标appID</p>
     * @param TargetAppIds <p>目标appID</p>
     */
    public void setTargetAppIds(Long [] TargetAppIds) {
        this.TargetAppIds = TargetAppIds;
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

    public SyncLogAnalysisAccessConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SyncLogAnalysisAccessConfigRequest(SyncLogAnalysisAccessConfigRequest source) {
        if (source.SyncMode != null) {
            this.SyncMode = new Long(source.SyncMode);
        }
        if (source.TargetAppIds != null) {
            this.TargetAppIds = new Long[source.TargetAppIds.length];
            for (int i = 0; i < source.TargetAppIds.length; i++) {
                this.TargetAppIds[i] = new Long(source.TargetAppIds[i]);
            }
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
        this.setParamSimple(map, prefix + "SyncMode", this.SyncMode);
        this.setParamArraySimple(map, prefix + "TargetAppIds.", this.TargetAppIds);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

