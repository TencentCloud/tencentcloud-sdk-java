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

public class AddressInfo extends AbstractModel {

    /**
    * <p>地址的资源id标识。</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>地址所在的vpc。</p>
    */
    @SerializedName("UniqVpcId")
    @Expose
    private String UniqVpcId;

    /**
    * <p>地址所在的子网。</p>
    */
    @SerializedName("UniqSubnetId")
    @Expose
    private String UniqSubnetId;

    /**
    * <p>地址的vip。</p>
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * <p>地址的端口。</p>
    */
    @SerializedName("VPort")
    @Expose
    private Long VPort;

    /**
    * <p>外网地址域名。</p>
    */
    @SerializedName("WanDomain")
    @Expose
    private String WanDomain;

    /**
    * <p>外网地址端口。</p>
    */
    @SerializedName("WanPort")
    @Expose
    private Long WanPort;

    /**
     * Get <p>地址的资源id标识。</p> 
     * @return ResourceId <p>地址的资源id标识。</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>地址的资源id标识。</p>
     * @param ResourceId <p>地址的资源id标识。</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>地址所在的vpc。</p> 
     * @return UniqVpcId <p>地址所在的vpc。</p>
     */
    public String getUniqVpcId() {
        return this.UniqVpcId;
    }

    /**
     * Set <p>地址所在的vpc。</p>
     * @param UniqVpcId <p>地址所在的vpc。</p>
     */
    public void setUniqVpcId(String UniqVpcId) {
        this.UniqVpcId = UniqVpcId;
    }

    /**
     * Get <p>地址所在的子网。</p> 
     * @return UniqSubnetId <p>地址所在的子网。</p>
     */
    public String getUniqSubnetId() {
        return this.UniqSubnetId;
    }

    /**
     * Set <p>地址所在的子网。</p>
     * @param UniqSubnetId <p>地址所在的子网。</p>
     */
    public void setUniqSubnetId(String UniqSubnetId) {
        this.UniqSubnetId = UniqSubnetId;
    }

    /**
     * Get <p>地址的vip。</p> 
     * @return Vip <p>地址的vip。</p>
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set <p>地址的vip。</p>
     * @param Vip <p>地址的vip。</p>
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get <p>地址的端口。</p> 
     * @return VPort <p>地址的端口。</p>
     */
    public Long getVPort() {
        return this.VPort;
    }

    /**
     * Set <p>地址的端口。</p>
     * @param VPort <p>地址的端口。</p>
     */
    public void setVPort(Long VPort) {
        this.VPort = VPort;
    }

    /**
     * Get <p>外网地址域名。</p> 
     * @return WanDomain <p>外网地址域名。</p>
     */
    public String getWanDomain() {
        return this.WanDomain;
    }

    /**
     * Set <p>外网地址域名。</p>
     * @param WanDomain <p>外网地址域名。</p>
     */
    public void setWanDomain(String WanDomain) {
        this.WanDomain = WanDomain;
    }

    /**
     * Get <p>外网地址端口。</p> 
     * @return WanPort <p>外网地址端口。</p>
     */
    public Long getWanPort() {
        return this.WanPort;
    }

    /**
     * Set <p>外网地址端口。</p>
     * @param WanPort <p>外网地址端口。</p>
     */
    public void setWanPort(Long WanPort) {
        this.WanPort = WanPort;
    }

    public AddressInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddressInfo(AddressInfo source) {
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.UniqVpcId != null) {
            this.UniqVpcId = new String(source.UniqVpcId);
        }
        if (source.UniqSubnetId != null) {
            this.UniqSubnetId = new String(source.UniqSubnetId);
        }
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.VPort != null) {
            this.VPort = new Long(source.VPort);
        }
        if (source.WanDomain != null) {
            this.WanDomain = new String(source.WanDomain);
        }
        if (source.WanPort != null) {
            this.WanPort = new Long(source.WanPort);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "UniqVpcId", this.UniqVpcId);
        this.setParamSimple(map, prefix + "UniqSubnetId", this.UniqSubnetId);
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "VPort", this.VPort);
        this.setParamSimple(map, prefix + "WanDomain", this.WanDomain);
        this.setParamSimple(map, prefix + "WanPort", this.WanPort);

    }
}

