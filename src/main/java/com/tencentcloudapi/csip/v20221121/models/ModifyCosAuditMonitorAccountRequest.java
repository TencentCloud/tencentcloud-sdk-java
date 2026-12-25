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

public class ModifyCosAuditMonitorAccountRequest extends AbstractModel {

    /**
    * <p>资源id</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>需要监测的appid信息</p>
    */
    @SerializedName("MonitorAppIdSet")
    @Expose
    private Long [] MonitorAppIdSet;

    /**
    * <p>选择存储桶映射关系</p>
    */
    @SerializedName("BindBucket")
    @Expose
    private CosBucketId [] BindBucket;

    /**
     * Get <p>资源id</p> 
     * @return ResourceId <p>资源id</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源id</p>
     * @param ResourceId <p>资源id</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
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

    /**
     * Get <p>需要监测的appid信息</p> 
     * @return MonitorAppIdSet <p>需要监测的appid信息</p>
     */
    public Long [] getMonitorAppIdSet() {
        return this.MonitorAppIdSet;
    }

    /**
     * Set <p>需要监测的appid信息</p>
     * @param MonitorAppIdSet <p>需要监测的appid信息</p>
     */
    public void setMonitorAppIdSet(Long [] MonitorAppIdSet) {
        this.MonitorAppIdSet = MonitorAppIdSet;
    }

    /**
     * Get <p>选择存储桶映射关系</p> 
     * @return BindBucket <p>选择存储桶映射关系</p>
     */
    public CosBucketId [] getBindBucket() {
        return this.BindBucket;
    }

    /**
     * Set <p>选择存储桶映射关系</p>
     * @param BindBucket <p>选择存储桶映射关系</p>
     */
    public void setBindBucket(CosBucketId [] BindBucket) {
        this.BindBucket = BindBucket;
    }

    public ModifyCosAuditMonitorAccountRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCosAuditMonitorAccountRequest(ModifyCosAuditMonitorAccountRequest source) {
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.MonitorAppIdSet != null) {
            this.MonitorAppIdSet = new Long[source.MonitorAppIdSet.length];
            for (int i = 0; i < source.MonitorAppIdSet.length; i++) {
                this.MonitorAppIdSet[i] = new Long(source.MonitorAppIdSet[i]);
            }
        }
        if (source.BindBucket != null) {
            this.BindBucket = new CosBucketId[source.BindBucket.length];
            for (int i = 0; i < source.BindBucket.length; i++) {
                this.BindBucket[i] = new CosBucketId(source.BindBucket[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "MonitorAppIdSet.", this.MonitorAppIdSet);
        this.setParamArrayObj(map, prefix + "BindBucket.", this.BindBucket);

    }
}

