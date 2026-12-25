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
package com.tencentcloudapi.cdb.v20170320.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RoVipInfo extends AbstractModel {

    /**
    * <p>只读vip状态</p>
    */
    @SerializedName("RoVipStatus")
    @Expose
    private Long RoVipStatus;

    /**
    * <p>只读vip的子网</p>
    */
    @SerializedName("RoSubnetId")
    @Expose
    private Long RoSubnetId;

    /**
    * <p>只读vip的私有网络</p>
    */
    @SerializedName("RoVpcId")
    @Expose
    private Long RoVpcId;

    /**
    * <p>只读vip的端口号</p>
    */
    @SerializedName("RoVport")
    @Expose
    private Long RoVport;

    /**
    * <p>只读vip</p>
    */
    @SerializedName("RoVip")
    @Expose
    private String RoVip;

    /**
     * Get <p>只读vip状态</p> 
     * @return RoVipStatus <p>只读vip状态</p>
     */
    public Long getRoVipStatus() {
        return this.RoVipStatus;
    }

    /**
     * Set <p>只读vip状态</p>
     * @param RoVipStatus <p>只读vip状态</p>
     */
    public void setRoVipStatus(Long RoVipStatus) {
        this.RoVipStatus = RoVipStatus;
    }

    /**
     * Get <p>只读vip的子网</p> 
     * @return RoSubnetId <p>只读vip的子网</p>
     */
    public Long getRoSubnetId() {
        return this.RoSubnetId;
    }

    /**
     * Set <p>只读vip的子网</p>
     * @param RoSubnetId <p>只读vip的子网</p>
     */
    public void setRoSubnetId(Long RoSubnetId) {
        this.RoSubnetId = RoSubnetId;
    }

    /**
     * Get <p>只读vip的私有网络</p> 
     * @return RoVpcId <p>只读vip的私有网络</p>
     */
    public Long getRoVpcId() {
        return this.RoVpcId;
    }

    /**
     * Set <p>只读vip的私有网络</p>
     * @param RoVpcId <p>只读vip的私有网络</p>
     */
    public void setRoVpcId(Long RoVpcId) {
        this.RoVpcId = RoVpcId;
    }

    /**
     * Get <p>只读vip的端口号</p> 
     * @return RoVport <p>只读vip的端口号</p>
     */
    public Long getRoVport() {
        return this.RoVport;
    }

    /**
     * Set <p>只读vip的端口号</p>
     * @param RoVport <p>只读vip的端口号</p>
     */
    public void setRoVport(Long RoVport) {
        this.RoVport = RoVport;
    }

    /**
     * Get <p>只读vip</p> 
     * @return RoVip <p>只读vip</p>
     */
    public String getRoVip() {
        return this.RoVip;
    }

    /**
     * Set <p>只读vip</p>
     * @param RoVip <p>只读vip</p>
     */
    public void setRoVip(String RoVip) {
        this.RoVip = RoVip;
    }

    public RoVipInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RoVipInfo(RoVipInfo source) {
        if (source.RoVipStatus != null) {
            this.RoVipStatus = new Long(source.RoVipStatus);
        }
        if (source.RoSubnetId != null) {
            this.RoSubnetId = new Long(source.RoSubnetId);
        }
        if (source.RoVpcId != null) {
            this.RoVpcId = new Long(source.RoVpcId);
        }
        if (source.RoVport != null) {
            this.RoVport = new Long(source.RoVport);
        }
        if (source.RoVip != null) {
            this.RoVip = new String(source.RoVip);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RoVipStatus", this.RoVipStatus);
        this.setParamSimple(map, prefix + "RoSubnetId", this.RoSubnetId);
        this.setParamSimple(map, prefix + "RoVpcId", this.RoVpcId);
        this.setParamSimple(map, prefix + "RoVport", this.RoVport);
        this.setParamSimple(map, prefix + "RoVip", this.RoVip);

    }
}

