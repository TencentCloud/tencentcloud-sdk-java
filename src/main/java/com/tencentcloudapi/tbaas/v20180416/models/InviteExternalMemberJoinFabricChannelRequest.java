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
package com.tencentcloudapi.tbaas.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InviteExternalMemberJoinFabricChannelRequest extends AbstractModel {

    /**
    * <p>网络ID</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>通道ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private Long ChannelId;

    /**
    * <p>外部BaaS Id</p>
    */
    @SerializedName("ExternalBaaSId")
    @Expose
    private Long ExternalBaaSId;

    /**
    * <p>外部成员AppId</p>
    */
    @SerializedName("ExternalMemberAppId")
    @Expose
    private String ExternalMemberAppId;

    /**
    * <p>限制共识节点（Orderer）数量</p>
    */
    @SerializedName("LimitOrdererCount")
    @Expose
    private Long LimitOrdererCount;

    /**
     * Get <p>网络ID</p> 
     * @return ClusterId <p>网络ID</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>网络ID</p>
     * @param ClusterId <p>网络ID</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>通道ID</p> 
     * @return ChannelId <p>通道ID</p>
     */
    public Long getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID</p>
     * @param ChannelId <p>通道ID</p>
     */
    public void setChannelId(Long ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>外部BaaS Id</p> 
     * @return ExternalBaaSId <p>外部BaaS Id</p>
     */
    public Long getExternalBaaSId() {
        return this.ExternalBaaSId;
    }

    /**
     * Set <p>外部BaaS Id</p>
     * @param ExternalBaaSId <p>外部BaaS Id</p>
     */
    public void setExternalBaaSId(Long ExternalBaaSId) {
        this.ExternalBaaSId = ExternalBaaSId;
    }

    /**
     * Get <p>外部成员AppId</p> 
     * @return ExternalMemberAppId <p>外部成员AppId</p>
     */
    public String getExternalMemberAppId() {
        return this.ExternalMemberAppId;
    }

    /**
     * Set <p>外部成员AppId</p>
     * @param ExternalMemberAppId <p>外部成员AppId</p>
     */
    public void setExternalMemberAppId(String ExternalMemberAppId) {
        this.ExternalMemberAppId = ExternalMemberAppId;
    }

    /**
     * Get <p>限制共识节点（Orderer）数量</p> 
     * @return LimitOrdererCount <p>限制共识节点（Orderer）数量</p>
     */
    public Long getLimitOrdererCount() {
        return this.LimitOrdererCount;
    }

    /**
     * Set <p>限制共识节点（Orderer）数量</p>
     * @param LimitOrdererCount <p>限制共识节点（Orderer）数量</p>
     */
    public void setLimitOrdererCount(Long LimitOrdererCount) {
        this.LimitOrdererCount = LimitOrdererCount;
    }

    public InviteExternalMemberJoinFabricChannelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InviteExternalMemberJoinFabricChannelRequest(InviteExternalMemberJoinFabricChannelRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.ChannelId != null) {
            this.ChannelId = new Long(source.ChannelId);
        }
        if (source.ExternalBaaSId != null) {
            this.ExternalBaaSId = new Long(source.ExternalBaaSId);
        }
        if (source.ExternalMemberAppId != null) {
            this.ExternalMemberAppId = new String(source.ExternalMemberAppId);
        }
        if (source.LimitOrdererCount != null) {
            this.LimitOrdererCount = new Long(source.LimitOrdererCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "ExternalBaaSId", this.ExternalBaaSId);
        this.setParamSimple(map, prefix + "ExternalMemberAppId", this.ExternalMemberAppId);
        this.setParamSimple(map, prefix + "LimitOrdererCount", this.LimitOrdererCount);

    }
}

