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

public class ModifyCosAuditBucketMonitorStatusRequest extends AbstractModel {

    /**
    * <p>存储桶集合</p>
    */
    @SerializedName("BucketNameSet")
    @Expose
    private String [] BucketNameSet;

    /**
    * <p>0 关闭 1 开启</p>
    */
    @SerializedName("MonitorStatus")
    @Expose
    private Long MonitorStatus;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>存储桶集合</p> 
     * @return BucketNameSet <p>存储桶集合</p>
     */
    public String [] getBucketNameSet() {
        return this.BucketNameSet;
    }

    /**
     * Set <p>存储桶集合</p>
     * @param BucketNameSet <p>存储桶集合</p>
     */
    public void setBucketNameSet(String [] BucketNameSet) {
        this.BucketNameSet = BucketNameSet;
    }

    /**
     * Get <p>0 关闭 1 开启</p> 
     * @return MonitorStatus <p>0 关闭 1 开启</p>
     */
    public Long getMonitorStatus() {
        return this.MonitorStatus;
    }

    /**
     * Set <p>0 关闭 1 开启</p>
     * @param MonitorStatus <p>0 关闭 1 开启</p>
     */
    public void setMonitorStatus(Long MonitorStatus) {
        this.MonitorStatus = MonitorStatus;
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

    public ModifyCosAuditBucketMonitorStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCosAuditBucketMonitorStatusRequest(ModifyCosAuditBucketMonitorStatusRequest source) {
        if (source.BucketNameSet != null) {
            this.BucketNameSet = new String[source.BucketNameSet.length];
            for (int i = 0; i < source.BucketNameSet.length; i++) {
                this.BucketNameSet[i] = new String(source.BucketNameSet[i]);
            }
        }
        if (source.MonitorStatus != null) {
            this.MonitorStatus = new Long(source.MonitorStatus);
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
        this.setParamArraySimple(map, prefix + "BucketNameSet.", this.BucketNameSet);
        this.setParamSimple(map, prefix + "MonitorStatus", this.MonitorStatus);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

