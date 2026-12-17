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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateInstanceAccountRequest extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>账号名，长度 1-32 个字符。同一实例下同名同可登录主机的账号不允许重复创建，重复时返回 InvalidParameterValue.AccountExists</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>账号密码，长度 8-64 个字符。复杂度不做前置校验，由引擎的密码策略决定，不合规时返回 FailedOperation.DownstreamError</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>可登录主机，默认 %（不限制来源）。传具体主机时仅该主机可登录</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>账号名，长度 1-32 个字符。同一实例下同名同可登录主机的账号不允许重复创建，重复时返回 InvalidParameterValue.AccountExists</p> 
     * @return Name <p>账号名，长度 1-32 个字符。同一实例下同名同可登录主机的账号不允许重复创建，重复时返回 InvalidParameterValue.AccountExists</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>账号名，长度 1-32 个字符。同一实例下同名同可登录主机的账号不允许重复创建，重复时返回 InvalidParameterValue.AccountExists</p>
     * @param Name <p>账号名，长度 1-32 个字符。同一实例下同名同可登录主机的账号不允许重复创建，重复时返回 InvalidParameterValue.AccountExists</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>账号密码，长度 8-64 个字符。复杂度不做前置校验，由引擎的密码策略决定，不合规时返回 FailedOperation.DownstreamError</p> 
     * @return Password <p>账号密码，长度 8-64 个字符。复杂度不做前置校验，由引擎的密码策略决定，不合规时返回 FailedOperation.DownstreamError</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>账号密码，长度 8-64 个字符。复杂度不做前置校验，由引擎的密码策略决定，不合规时返回 FailedOperation.DownstreamError</p>
     * @param Password <p>账号密码，长度 8-64 个字符。复杂度不做前置校验，由引擎的密码策略决定，不合规时返回 FailedOperation.DownstreamError</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>可登录主机，默认 %（不限制来源）。传具体主机时仅该主机可登录</p> 
     * @return Host <p>可登录主机，默认 %（不限制来源）。传具体主机时仅该主机可登录</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>可登录主机，默认 %（不限制来源）。传具体主机时仅该主机可登录</p>
     * @param Host <p>可登录主机，默认 %（不限制来源）。传具体主机时仅该主机可登录</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    public CreateInstanceAccountRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateInstanceAccountRequest(CreateInstanceAccountRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "Host", this.Host);

    }
}

