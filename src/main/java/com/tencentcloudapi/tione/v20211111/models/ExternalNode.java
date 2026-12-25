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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExternalNode extends AbstractModel {

    /**
    * <p>节点ip</p>
    */
    @SerializedName("Ip")
    @Expose
    private String Ip;

    /**
    * <p>ssh登录端口号</p>
    */
    @SerializedName("Port")
    @Expose
    private String Port;

    /**
    * <p>ssh登录用户名</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>ssh登录用户密码</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>kms加密秘钥ID</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>节点名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>异构加速器类型，可选值NVIDIA、AMD、DCU、XPU、ZIXIAO等</p>
    */
    @SerializedName("AcceleratorType")
    @Expose
    private String AcceleratorType;

    /**
    * <p>节点是否开启大页(目前仅服务内网版)</p><p>默认值：false</p>
    */
    @SerializedName("EnableHugePages")
    @Expose
    private Boolean EnableHugePages;

    /**
     * Get <p>节点ip</p> 
     * @return Ip <p>节点ip</p>
     */
    public String getIp() {
        return this.Ip;
    }

    /**
     * Set <p>节点ip</p>
     * @param Ip <p>节点ip</p>
     */
    public void setIp(String Ip) {
        this.Ip = Ip;
    }

    /**
     * Get <p>ssh登录端口号</p> 
     * @return Port <p>ssh登录端口号</p>
     */
    public String getPort() {
        return this.Port;
    }

    /**
     * Set <p>ssh登录端口号</p>
     * @param Port <p>ssh登录端口号</p>
     */
    public void setPort(String Port) {
        this.Port = Port;
    }

    /**
     * Get <p>ssh登录用户名</p> 
     * @return User <p>ssh登录用户名</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>ssh登录用户名</p>
     * @param User <p>ssh登录用户名</p>
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>ssh登录用户密码</p> 
     * @return Password <p>ssh登录用户密码</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>ssh登录用户密码</p>
     * @param Password <p>ssh登录用户密码</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>kms加密秘钥ID</p> 
     * @return KeyId <p>kms加密秘钥ID</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>kms加密秘钥ID</p>
     * @param KeyId <p>kms加密秘钥ID</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>节点名称</p> 
     * @return Name <p>节点名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>节点名称</p>
     * @param Name <p>节点名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>异构加速器类型，可选值NVIDIA、AMD、DCU、XPU、ZIXIAO等</p> 
     * @return AcceleratorType <p>异构加速器类型，可选值NVIDIA、AMD、DCU、XPU、ZIXIAO等</p>
     */
    public String getAcceleratorType() {
        return this.AcceleratorType;
    }

    /**
     * Set <p>异构加速器类型，可选值NVIDIA、AMD、DCU、XPU、ZIXIAO等</p>
     * @param AcceleratorType <p>异构加速器类型，可选值NVIDIA、AMD、DCU、XPU、ZIXIAO等</p>
     */
    public void setAcceleratorType(String AcceleratorType) {
        this.AcceleratorType = AcceleratorType;
    }

    /**
     * Get <p>节点是否开启大页(目前仅服务内网版)</p><p>默认值：false</p> 
     * @return EnableHugePages <p>节点是否开启大页(目前仅服务内网版)</p><p>默认值：false</p>
     */
    public Boolean getEnableHugePages() {
        return this.EnableHugePages;
    }

    /**
     * Set <p>节点是否开启大页(目前仅服务内网版)</p><p>默认值：false</p>
     * @param EnableHugePages <p>节点是否开启大页(目前仅服务内网版)</p><p>默认值：false</p>
     */
    public void setEnableHugePages(Boolean EnableHugePages) {
        this.EnableHugePages = EnableHugePages;
    }

    public ExternalNode() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExternalNode(ExternalNode source) {
        if (source.Ip != null) {
            this.Ip = new String(source.Ip);
        }
        if (source.Port != null) {
            this.Port = new String(source.Port);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.AcceleratorType != null) {
            this.AcceleratorType = new String(source.AcceleratorType);
        }
        if (source.EnableHugePages != null) {
            this.EnableHugePages = new Boolean(source.EnableHugePages);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ip", this.Ip);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "AcceleratorType", this.AcceleratorType);
        this.setParamSimple(map, prefix + "EnableHugePages", this.EnableHugePages);

    }
}

