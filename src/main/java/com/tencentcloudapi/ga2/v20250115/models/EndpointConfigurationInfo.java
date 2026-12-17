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
package com.tencentcloudapi.ga2.v20250115.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EndpointConfigurationInfo extends AbstractModel {

    /**
    * <p>终端节点服务类型。</p><p>枚举值：</p><ul><li>CustomDomain： 自定义域名。</li><li>CustomPublicIp： 自定义公网IP。</li><li>VpcPrivateIp： 自定义私网IP。</li><li>CVM： 云服务器。</li><li>ENI： 弹性网卡。</li><li>CLB： 负载均衡。</li><li>COS： 对象存储。</li></ul>
    */
    @SerializedName("EndpointType")
    @Expose
    private String EndpointType;

    /**
    * <p>域名。</p>
    */
    @SerializedName("EndpointService")
    @Expose
    private String EndpointService;

    /**
    * <p>权重。</p>
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
    * <p>内网IP地址/域名</p>
    */
    @SerializedName("EndpointPrivateAddress")
    @Expose
    private String EndpointPrivateAddress;

    /**
    * <p>VPC实例ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>VPC子网ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
     * Get <p>终端节点服务类型。</p><p>枚举值：</p><ul><li>CustomDomain： 自定义域名。</li><li>CustomPublicIp： 自定义公网IP。</li><li>VpcPrivateIp： 自定义私网IP。</li><li>CVM： 云服务器。</li><li>ENI： 弹性网卡。</li><li>CLB： 负载均衡。</li><li>COS： 对象存储。</li></ul> 
     * @return EndpointType <p>终端节点服务类型。</p><p>枚举值：</p><ul><li>CustomDomain： 自定义域名。</li><li>CustomPublicIp： 自定义公网IP。</li><li>VpcPrivateIp： 自定义私网IP。</li><li>CVM： 云服务器。</li><li>ENI： 弹性网卡。</li><li>CLB： 负载均衡。</li><li>COS： 对象存储。</li></ul>
     */
    public String getEndpointType() {
        return this.EndpointType;
    }

    /**
     * Set <p>终端节点服务类型。</p><p>枚举值：</p><ul><li>CustomDomain： 自定义域名。</li><li>CustomPublicIp： 自定义公网IP。</li><li>VpcPrivateIp： 自定义私网IP。</li><li>CVM： 云服务器。</li><li>ENI： 弹性网卡。</li><li>CLB： 负载均衡。</li><li>COS： 对象存储。</li></ul>
     * @param EndpointType <p>终端节点服务类型。</p><p>枚举值：</p><ul><li>CustomDomain： 自定义域名。</li><li>CustomPublicIp： 自定义公网IP。</li><li>VpcPrivateIp： 自定义私网IP。</li><li>CVM： 云服务器。</li><li>ENI： 弹性网卡。</li><li>CLB： 负载均衡。</li><li>COS： 对象存储。</li></ul>
     */
    public void setEndpointType(String EndpointType) {
        this.EndpointType = EndpointType;
    }

    /**
     * Get <p>域名。</p> 
     * @return EndpointService <p>域名。</p>
     */
    public String getEndpointService() {
        return this.EndpointService;
    }

    /**
     * Set <p>域名。</p>
     * @param EndpointService <p>域名。</p>
     */
    public void setEndpointService(String EndpointService) {
        this.EndpointService = EndpointService;
    }

    /**
     * Get <p>权重。</p> 
     * @return Weight <p>权重。</p>
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set <p>权重。</p>
     * @param Weight <p>权重。</p>
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    /**
     * Get <p>内网IP地址/域名</p> 
     * @return EndpointPrivateAddress <p>内网IP地址/域名</p>
     */
    public String getEndpointPrivateAddress() {
        return this.EndpointPrivateAddress;
    }

    /**
     * Set <p>内网IP地址/域名</p>
     * @param EndpointPrivateAddress <p>内网IP地址/域名</p>
     */
    public void setEndpointPrivateAddress(String EndpointPrivateAddress) {
        this.EndpointPrivateAddress = EndpointPrivateAddress;
    }

    /**
     * Get <p>VPC实例ID</p> 
     * @return VpcId <p>VPC实例ID</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC实例ID</p>
     * @param VpcId <p>VPC实例ID</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>VPC子网ID</p> 
     * @return SubnetId <p>VPC子网ID</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>VPC子网ID</p>
     * @param SubnetId <p>VPC子网ID</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    public EndpointConfigurationInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EndpointConfigurationInfo(EndpointConfigurationInfo source) {
        if (source.EndpointType != null) {
            this.EndpointType = new String(source.EndpointType);
        }
        if (source.EndpointService != null) {
            this.EndpointService = new String(source.EndpointService);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
        if (source.EndpointPrivateAddress != null) {
            this.EndpointPrivateAddress = new String(source.EndpointPrivateAddress);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EndpointType", this.EndpointType);
        this.setParamSimple(map, prefix + "EndpointService", this.EndpointService);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamSimple(map, prefix + "EndpointPrivateAddress", this.EndpointPrivateAddress);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);

    }
}

