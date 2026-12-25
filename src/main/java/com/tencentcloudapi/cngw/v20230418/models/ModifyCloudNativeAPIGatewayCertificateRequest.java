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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyCloudNativeAPIGatewayCertificateRequest extends AbstractModel {

    /**
    * 网关实例ID，格式如 gateway-xxxxxxxx。可通过DescribeCloudNativeAPIGateways接口获取。
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * 证书ID，用于唯一标识一个证书。可通过DescribeCloudNativeAPIGatewayCertificates接口获取。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * SSL平台证书ID，当CertSource为ssl时必填。可在SSL证书管理控制台获取证书ID。
    */
    @SerializedName("CertId")
    @Expose
    private String CertId;

    /**
    * 证书来源类型：
- ssl：SSL平台证书（默认值），需同时提供CertId
- native：自定义证书，需同时提供Key和Crt
    */
    @SerializedName("CertSource")
    @Expose
    private String CertSource;

    /**
    * 证书PEM格式的公钥内容，当CertSource为native时必填。需包含完整的证书链（含BEGIN CERTIFICATE和END CERTIFICATE标记）。
    */
    @SerializedName("Crt")
    @Expose
    private String Crt;

    /**
    * 证书私钥内容，当CertSource为native时必填。需包含完整的私钥内容（含BEGIN PRIVATE KEY/END PRIVATE KEY或BEGIN RSA PRIVATE KEY/END RSA PRIVATE KEY标记）。
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * 绑定的域名列表（已废弃）。如需修改证书的绑定域名，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
    */
    @SerializedName("BindDomains")
    @Expose
    private String [] BindDomains;

    /**
    * 证书名称（已废弃）。如需修改证书名称，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
     * Get 网关实例ID，格式如 gateway-xxxxxxxx。可通过DescribeCloudNativeAPIGateways接口获取。 
     * @return GatewayId 网关实例ID，格式如 gateway-xxxxxxxx。可通过DescribeCloudNativeAPIGateways接口获取。
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set 网关实例ID，格式如 gateway-xxxxxxxx。可通过DescribeCloudNativeAPIGateways接口获取。
     * @param GatewayId 网关实例ID，格式如 gateway-xxxxxxxx。可通过DescribeCloudNativeAPIGateways接口获取。
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get 证书ID，用于唯一标识一个证书。可通过DescribeCloudNativeAPIGatewayCertificates接口获取。 
     * @return Id 证书ID，用于唯一标识一个证书。可通过DescribeCloudNativeAPIGatewayCertificates接口获取。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 证书ID，用于唯一标识一个证书。可通过DescribeCloudNativeAPIGatewayCertificates接口获取。
     * @param Id 证书ID，用于唯一标识一个证书。可通过DescribeCloudNativeAPIGatewayCertificates接口获取。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get SSL平台证书ID，当CertSource为ssl时必填。可在SSL证书管理控制台获取证书ID。 
     * @return CertId SSL平台证书ID，当CertSource为ssl时必填。可在SSL证书管理控制台获取证书ID。
     */
    public String getCertId() {
        return this.CertId;
    }

    /**
     * Set SSL平台证书ID，当CertSource为ssl时必填。可在SSL证书管理控制台获取证书ID。
     * @param CertId SSL平台证书ID，当CertSource为ssl时必填。可在SSL证书管理控制台获取证书ID。
     */
    public void setCertId(String CertId) {
        this.CertId = CertId;
    }

    /**
     * Get 证书来源类型：
- ssl：SSL平台证书（默认值），需同时提供CertId
- native：自定义证书，需同时提供Key和Crt 
     * @return CertSource 证书来源类型：
- ssl：SSL平台证书（默认值），需同时提供CertId
- native：自定义证书，需同时提供Key和Crt
     */
    public String getCertSource() {
        return this.CertSource;
    }

    /**
     * Set 证书来源类型：
- ssl：SSL平台证书（默认值），需同时提供CertId
- native：自定义证书，需同时提供Key和Crt
     * @param CertSource 证书来源类型：
- ssl：SSL平台证书（默认值），需同时提供CertId
- native：自定义证书，需同时提供Key和Crt
     */
    public void setCertSource(String CertSource) {
        this.CertSource = CertSource;
    }

    /**
     * Get 证书PEM格式的公钥内容，当CertSource为native时必填。需包含完整的证书链（含BEGIN CERTIFICATE和END CERTIFICATE标记）。 
     * @return Crt 证书PEM格式的公钥内容，当CertSource为native时必填。需包含完整的证书链（含BEGIN CERTIFICATE和END CERTIFICATE标记）。
     */
    public String getCrt() {
        return this.Crt;
    }

    /**
     * Set 证书PEM格式的公钥内容，当CertSource为native时必填。需包含完整的证书链（含BEGIN CERTIFICATE和END CERTIFICATE标记）。
     * @param Crt 证书PEM格式的公钥内容，当CertSource为native时必填。需包含完整的证书链（含BEGIN CERTIFICATE和END CERTIFICATE标记）。
     */
    public void setCrt(String Crt) {
        this.Crt = Crt;
    }

    /**
     * Get 证书私钥内容，当CertSource为native时必填。需包含完整的私钥内容（含BEGIN PRIVATE KEY/END PRIVATE KEY或BEGIN RSA PRIVATE KEY/END RSA PRIVATE KEY标记）。 
     * @return Key 证书私钥内容，当CertSource为native时必填。需包含完整的私钥内容（含BEGIN PRIVATE KEY/END PRIVATE KEY或BEGIN RSA PRIVATE KEY/END RSA PRIVATE KEY标记）。
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set 证书私钥内容，当CertSource为native时必填。需包含完整的私钥内容（含BEGIN PRIVATE KEY/END PRIVATE KEY或BEGIN RSA PRIVATE KEY/END RSA PRIVATE KEY标记）。
     * @param Key 证书私钥内容，当CertSource为native时必填。需包含完整的私钥内容（含BEGIN PRIVATE KEY/END PRIVATE KEY或BEGIN RSA PRIVATE KEY/END RSA PRIVATE KEY标记）。
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get 绑定的域名列表（已废弃）。如需修改证书的绑定域名，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。 
     * @return BindDomains 绑定的域名列表（已废弃）。如需修改证书的绑定域名，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @deprecated
     */
    @Deprecated
    public String [] getBindDomains() {
        return this.BindDomains;
    }

    /**
     * Set 绑定的域名列表（已废弃）。如需修改证书的绑定域名，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @param BindDomains 绑定的域名列表（已废弃）。如需修改证书的绑定域名，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @deprecated
     */
    @Deprecated
    public void setBindDomains(String [] BindDomains) {
        this.BindDomains = BindDomains;
    }

    /**
     * Get 证书名称（已废弃）。如需修改证书名称，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。 
     * @return Name 证书名称（已废弃）。如需修改证书名称，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @deprecated
     */
    @Deprecated
    public String getName() {
        return this.Name;
    }

    /**
     * Set 证书名称（已废弃）。如需修改证书名称，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @param Name 证书名称（已废弃）。如需修改证书名称，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @deprecated
     */
    @Deprecated
    public void setName(String Name) {
        this.Name = Name;
    }

    public ModifyCloudNativeAPIGatewayCertificateRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayCertificateRequest(ModifyCloudNativeAPIGatewayCertificateRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.CertId != null) {
            this.CertId = new String(source.CertId);
        }
        if (source.CertSource != null) {
            this.CertSource = new String(source.CertSource);
        }
        if (source.Crt != null) {
            this.Crt = new String(source.Crt);
        }
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.BindDomains != null) {
            this.BindDomains = new String[source.BindDomains.length];
            for (int i = 0; i < source.BindDomains.length; i++) {
                this.BindDomains[i] = new String(source.BindDomains[i]);
            }
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "CertId", this.CertId);
        this.setParamSimple(map, prefix + "CertSource", this.CertSource);
        this.setParamSimple(map, prefix + "Crt", this.Crt);
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamArraySimple(map, prefix + "BindDomains.", this.BindDomains);
        this.setParamSimple(map, prefix + "Name", this.Name);

    }
}

