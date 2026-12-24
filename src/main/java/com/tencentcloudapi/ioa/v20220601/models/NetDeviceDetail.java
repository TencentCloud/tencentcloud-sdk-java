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
package com.tencentcloudapi.ioa.v20220601.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class NetDeviceDetail extends AbstractModel {

    /**
    * <p>设备ID</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>设备名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>IP地址</p>
    */
    @SerializedName("Ip")
    @Expose
    private String Ip;

    /**
    * <p>MAC地址</p>
    */
    @SerializedName("Mac")
    @Expose
    private String Mac;

    /**
    * <p>CoA端口</p>
    */
    @SerializedName("CoAPort")
    @Expose
    private Long CoAPort;

    /**
    * <p>开启能力类型（1:访客wifi, 2:员工wifi, 3:有线）</p>
    */
    @SerializedName("UseType")
    @Expose
    private Long [] UseType;

    /**
    * <p>共享密钥</p>
    */
    @SerializedName("Secret")
    @Expose
    private String Secret;

    /**
    * <p>认证地址</p>
    */
    @SerializedName("AuthAddress")
    @Expose
    private String AuthAddress;

    /**
    * <p>用户名字段</p>
    */
    @SerializedName("UsernameField")
    @Expose
    private String UsernameField;

    /**
    * <p>密码字段</p>
    */
    @SerializedName("PasswordField")
    @Expose
    private String PasswordField;

    /**
    * <p>品牌</p>
    */
    @SerializedName("Brand")
    @Expose
    private String Brand;

    /**
    * <p>自定义字段</p>
    */
    @SerializedName("CustomField")
    @Expose
    private String CustomField;

    /**
     * Get <p>设备ID</p> 
     * @return Id <p>设备ID</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>设备ID</p>
     * @param Id <p>设备ID</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>设备名称</p> 
     * @return Name <p>设备名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>设备名称</p>
     * @param Name <p>设备名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>IP地址</p> 
     * @return Ip <p>IP地址</p>
     */
    public String getIp() {
        return this.Ip;
    }

    /**
     * Set <p>IP地址</p>
     * @param Ip <p>IP地址</p>
     */
    public void setIp(String Ip) {
        this.Ip = Ip;
    }

    /**
     * Get <p>MAC地址</p> 
     * @return Mac <p>MAC地址</p>
     */
    public String getMac() {
        return this.Mac;
    }

    /**
     * Set <p>MAC地址</p>
     * @param Mac <p>MAC地址</p>
     */
    public void setMac(String Mac) {
        this.Mac = Mac;
    }

    /**
     * Get <p>CoA端口</p> 
     * @return CoAPort <p>CoA端口</p>
     */
    public Long getCoAPort() {
        return this.CoAPort;
    }

    /**
     * Set <p>CoA端口</p>
     * @param CoAPort <p>CoA端口</p>
     */
    public void setCoAPort(Long CoAPort) {
        this.CoAPort = CoAPort;
    }

    /**
     * Get <p>开启能力类型（1:访客wifi, 2:员工wifi, 3:有线）</p> 
     * @return UseType <p>开启能力类型（1:访客wifi, 2:员工wifi, 3:有线）</p>
     */
    public Long [] getUseType() {
        return this.UseType;
    }

    /**
     * Set <p>开启能力类型（1:访客wifi, 2:员工wifi, 3:有线）</p>
     * @param UseType <p>开启能力类型（1:访客wifi, 2:员工wifi, 3:有线）</p>
     */
    public void setUseType(Long [] UseType) {
        this.UseType = UseType;
    }

    /**
     * Get <p>共享密钥</p> 
     * @return Secret <p>共享密钥</p>
     */
    public String getSecret() {
        return this.Secret;
    }

    /**
     * Set <p>共享密钥</p>
     * @param Secret <p>共享密钥</p>
     */
    public void setSecret(String Secret) {
        this.Secret = Secret;
    }

    /**
     * Get <p>认证地址</p> 
     * @return AuthAddress <p>认证地址</p>
     */
    public String getAuthAddress() {
        return this.AuthAddress;
    }

    /**
     * Set <p>认证地址</p>
     * @param AuthAddress <p>认证地址</p>
     */
    public void setAuthAddress(String AuthAddress) {
        this.AuthAddress = AuthAddress;
    }

    /**
     * Get <p>用户名字段</p> 
     * @return UsernameField <p>用户名字段</p>
     */
    public String getUsernameField() {
        return this.UsernameField;
    }

    /**
     * Set <p>用户名字段</p>
     * @param UsernameField <p>用户名字段</p>
     */
    public void setUsernameField(String UsernameField) {
        this.UsernameField = UsernameField;
    }

    /**
     * Get <p>密码字段</p> 
     * @return PasswordField <p>密码字段</p>
     */
    public String getPasswordField() {
        return this.PasswordField;
    }

    /**
     * Set <p>密码字段</p>
     * @param PasswordField <p>密码字段</p>
     */
    public void setPasswordField(String PasswordField) {
        this.PasswordField = PasswordField;
    }

    /**
     * Get <p>品牌</p> 
     * @return Brand <p>品牌</p>
     */
    public String getBrand() {
        return this.Brand;
    }

    /**
     * Set <p>品牌</p>
     * @param Brand <p>品牌</p>
     */
    public void setBrand(String Brand) {
        this.Brand = Brand;
    }

    /**
     * Get <p>自定义字段</p> 
     * @return CustomField <p>自定义字段</p>
     */
    public String getCustomField() {
        return this.CustomField;
    }

    /**
     * Set <p>自定义字段</p>
     * @param CustomField <p>自定义字段</p>
     */
    public void setCustomField(String CustomField) {
        this.CustomField = CustomField;
    }

    public NetDeviceDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NetDeviceDetail(NetDeviceDetail source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Ip != null) {
            this.Ip = new String(source.Ip);
        }
        if (source.Mac != null) {
            this.Mac = new String(source.Mac);
        }
        if (source.CoAPort != null) {
            this.CoAPort = new Long(source.CoAPort);
        }
        if (source.UseType != null) {
            this.UseType = new Long[source.UseType.length];
            for (int i = 0; i < source.UseType.length; i++) {
                this.UseType[i] = new Long(source.UseType[i]);
            }
        }
        if (source.Secret != null) {
            this.Secret = new String(source.Secret);
        }
        if (source.AuthAddress != null) {
            this.AuthAddress = new String(source.AuthAddress);
        }
        if (source.UsernameField != null) {
            this.UsernameField = new String(source.UsernameField);
        }
        if (source.PasswordField != null) {
            this.PasswordField = new String(source.PasswordField);
        }
        if (source.Brand != null) {
            this.Brand = new String(source.Brand);
        }
        if (source.CustomField != null) {
            this.CustomField = new String(source.CustomField);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Ip", this.Ip);
        this.setParamSimple(map, prefix + "Mac", this.Mac);
        this.setParamSimple(map, prefix + "CoAPort", this.CoAPort);
        this.setParamArraySimple(map, prefix + "UseType.", this.UseType);
        this.setParamSimple(map, prefix + "Secret", this.Secret);
        this.setParamSimple(map, prefix + "AuthAddress", this.AuthAddress);
        this.setParamSimple(map, prefix + "UsernameField", this.UsernameField);
        this.setParamSimple(map, prefix + "PasswordField", this.PasswordField);
        this.setParamSimple(map, prefix + "Brand", this.Brand);
        this.setParamSimple(map, prefix + "CustomField", this.CustomField);

    }
}

