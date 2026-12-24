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
package com.tencentcloudapi.vpc.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreatePrivateNatGatewayRequest extends AbstractModel {

    /**
    * <p>私网网关名称，限制60个字符</p>
    */
    @SerializedName("NatGatewayName")
    @Expose
    private String NatGatewayName;

    /**
    * <p>私有网络实例ID。当创建VPC类型私网NAT网关或者专线网关类型私网NAT网关时，此参数必填。</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>跨域参数。仅当取值为True时，才会支持跨域绑定VPC。</p>
    */
    @SerializedName("CrossDomain")
    @Expose
    private Boolean CrossDomain;

    /**
    * <p>实例标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>VPC类型私网NAT网关。仅当取值为True时，才会创建VPC类型私网NAT网关。</p>
    */
    @SerializedName("VpcType")
    @Expose
    private Boolean VpcType;

    /**
    * <p>云联网类型私网NAT网关需要绑定的云联网实例ID。</p>
    */
    @SerializedName("CcnId")
    @Expose
    private String CcnId;

    /**
    * <p>私网NAT实例是否开启删除保护</p>
    */
    @SerializedName("DeletionProtectionEnabled")
    @Expose
    private Boolean DeletionProtectionEnabled;

    /**
    * <p>客户端创建请求的幂等标识，相同账号下使用相同ClientToken和相同请求参数重复请求时，仅创建一个私网NAT实例。</p><p>入参限制：限制64个字符</p>
    */
    @SerializedName("ClientToken")
    @Expose
    private String ClientToken;

    /**
     * Get <p>私网网关名称，限制60个字符</p> 
     * @return NatGatewayName <p>私网网关名称，限制60个字符</p>
     */
    public String getNatGatewayName() {
        return this.NatGatewayName;
    }

    /**
     * Set <p>私网网关名称，限制60个字符</p>
     * @param NatGatewayName <p>私网网关名称，限制60个字符</p>
     */
    public void setNatGatewayName(String NatGatewayName) {
        this.NatGatewayName = NatGatewayName;
    }

    /**
     * Get <p>私有网络实例ID。当创建VPC类型私网NAT网关或者专线网关类型私网NAT网关时，此参数必填。</p> 
     * @return VpcId <p>私有网络实例ID。当创建VPC类型私网NAT网关或者专线网关类型私网NAT网关时，此参数必填。</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>私有网络实例ID。当创建VPC类型私网NAT网关或者专线网关类型私网NAT网关时，此参数必填。</p>
     * @param VpcId <p>私有网络实例ID。当创建VPC类型私网NAT网关或者专线网关类型私网NAT网关时，此参数必填。</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>跨域参数。仅当取值为True时，才会支持跨域绑定VPC。</p> 
     * @return CrossDomain <p>跨域参数。仅当取值为True时，才会支持跨域绑定VPC。</p>
     */
    public Boolean getCrossDomain() {
        return this.CrossDomain;
    }

    /**
     * Set <p>跨域参数。仅当取值为True时，才会支持跨域绑定VPC。</p>
     * @param CrossDomain <p>跨域参数。仅当取值为True时，才会支持跨域绑定VPC。</p>
     */
    public void setCrossDomain(Boolean CrossDomain) {
        this.CrossDomain = CrossDomain;
    }

    /**
     * Get <p>实例标签</p> 
     * @return Tags <p>实例标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>实例标签</p>
     * @param Tags <p>实例标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>VPC类型私网NAT网关。仅当取值为True时，才会创建VPC类型私网NAT网关。</p> 
     * @return VpcType <p>VPC类型私网NAT网关。仅当取值为True时，才会创建VPC类型私网NAT网关。</p>
     */
    public Boolean getVpcType() {
        return this.VpcType;
    }

    /**
     * Set <p>VPC类型私网NAT网关。仅当取值为True时，才会创建VPC类型私网NAT网关。</p>
     * @param VpcType <p>VPC类型私网NAT网关。仅当取值为True时，才会创建VPC类型私网NAT网关。</p>
     */
    public void setVpcType(Boolean VpcType) {
        this.VpcType = VpcType;
    }

    /**
     * Get <p>云联网类型私网NAT网关需要绑定的云联网实例ID。</p> 
     * @return CcnId <p>云联网类型私网NAT网关需要绑定的云联网实例ID。</p>
     */
    public String getCcnId() {
        return this.CcnId;
    }

    /**
     * Set <p>云联网类型私网NAT网关需要绑定的云联网实例ID。</p>
     * @param CcnId <p>云联网类型私网NAT网关需要绑定的云联网实例ID。</p>
     */
    public void setCcnId(String CcnId) {
        this.CcnId = CcnId;
    }

    /**
     * Get <p>私网NAT实例是否开启删除保护</p> 
     * @return DeletionProtectionEnabled <p>私网NAT实例是否开启删除保护</p>
     */
    public Boolean getDeletionProtectionEnabled() {
        return this.DeletionProtectionEnabled;
    }

    /**
     * Set <p>私网NAT实例是否开启删除保护</p>
     * @param DeletionProtectionEnabled <p>私网NAT实例是否开启删除保护</p>
     */
    public void setDeletionProtectionEnabled(Boolean DeletionProtectionEnabled) {
        this.DeletionProtectionEnabled = DeletionProtectionEnabled;
    }

    /**
     * Get <p>客户端创建请求的幂等标识，相同账号下使用相同ClientToken和相同请求参数重复请求时，仅创建一个私网NAT实例。</p><p>入参限制：限制64个字符</p> 
     * @return ClientToken <p>客户端创建请求的幂等标识，相同账号下使用相同ClientToken和相同请求参数重复请求时，仅创建一个私网NAT实例。</p><p>入参限制：限制64个字符</p>
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set <p>客户端创建请求的幂等标识，相同账号下使用相同ClientToken和相同请求参数重复请求时，仅创建一个私网NAT实例。</p><p>入参限制：限制64个字符</p>
     * @param ClientToken <p>客户端创建请求的幂等标识，相同账号下使用相同ClientToken和相同请求参数重复请求时，仅创建一个私网NAT实例。</p><p>入参限制：限制64个字符</p>
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    public CreatePrivateNatGatewayRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreatePrivateNatGatewayRequest(CreatePrivateNatGatewayRequest source) {
        if (source.NatGatewayName != null) {
            this.NatGatewayName = new String(source.NatGatewayName);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.CrossDomain != null) {
            this.CrossDomain = new Boolean(source.CrossDomain);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.VpcType != null) {
            this.VpcType = new Boolean(source.VpcType);
        }
        if (source.CcnId != null) {
            this.CcnId = new String(source.CcnId);
        }
        if (source.DeletionProtectionEnabled != null) {
            this.DeletionProtectionEnabled = new Boolean(source.DeletionProtectionEnabled);
        }
        if (source.ClientToken != null) {
            this.ClientToken = new String(source.ClientToken);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NatGatewayName", this.NatGatewayName);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "CrossDomain", this.CrossDomain);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "VpcType", this.VpcType);
        this.setParamSimple(map, prefix + "CcnId", this.CcnId);
        this.setParamSimple(map, prefix + "DeletionProtectionEnabled", this.DeletionProtectionEnabled);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);

    }
}

