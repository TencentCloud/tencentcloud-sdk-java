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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AddConsoleUsersRequest extends AbstractModel {

    /**
    * <p>角色 ID 列表，可通过 ListConsoleRoles 接口获取</p><p>枚举值：</p><ul><li>2001： 控制台管理员</li><li>2002： 控制台成员</li></ul>
    */
    @SerializedName("RoleIds")
    @Expose
    private String [] RoleIds;

    /**
    * <p>用户 UIN 列表，单次最多100个，与 UserNames 二选一必传，同时传入或均不传入将返回错误。仅支持添加 CAM 中已存在的账号。</p>
    */
    @SerializedName("UserUins")
    @Expose
    private String [] UserUins;

    /**
    * <p>要创建的角色SSO账号名列表，与 UserUins 二选一必传，同时传入或均不传入将返回错误</p><p>入参限制：字母、数字以及 +=,.@-_ 字符，最长 64 个字符</p>
    */
    @SerializedName("UserNames")
    @Expose
    private String [] UserNames;

    /**
    * <p>Cam角色ID</p><p>身份提供商类型为SAML，且支持控制台登录的角色ID，您可以调用GetRole接口获取Role id：https://cloud.tencent.com/document/product/598/36221</p>
    */
    @SerializedName("CamRoleId")
    @Expose
    private String CamRoleId;

    /**
     * Get <p>角色 ID 列表，可通过 ListConsoleRoles 接口获取</p><p>枚举值：</p><ul><li>2001： 控制台管理员</li><li>2002： 控制台成员</li></ul> 
     * @return RoleIds <p>角色 ID 列表，可通过 ListConsoleRoles 接口获取</p><p>枚举值：</p><ul><li>2001： 控制台管理员</li><li>2002： 控制台成员</li></ul>
     */
    public String [] getRoleIds() {
        return this.RoleIds;
    }

    /**
     * Set <p>角色 ID 列表，可通过 ListConsoleRoles 接口获取</p><p>枚举值：</p><ul><li>2001： 控制台管理员</li><li>2002： 控制台成员</li></ul>
     * @param RoleIds <p>角色 ID 列表，可通过 ListConsoleRoles 接口获取</p><p>枚举值：</p><ul><li>2001： 控制台管理员</li><li>2002： 控制台成员</li></ul>
     */
    public void setRoleIds(String [] RoleIds) {
        this.RoleIds = RoleIds;
    }

    /**
     * Get <p>用户 UIN 列表，单次最多100个，与 UserNames 二选一必传，同时传入或均不传入将返回错误。仅支持添加 CAM 中已存在的账号。</p> 
     * @return UserUins <p>用户 UIN 列表，单次最多100个，与 UserNames 二选一必传，同时传入或均不传入将返回错误。仅支持添加 CAM 中已存在的账号。</p>
     */
    public String [] getUserUins() {
        return this.UserUins;
    }

    /**
     * Set <p>用户 UIN 列表，单次最多100个，与 UserNames 二选一必传，同时传入或均不传入将返回错误。仅支持添加 CAM 中已存在的账号。</p>
     * @param UserUins <p>用户 UIN 列表，单次最多100个，与 UserNames 二选一必传，同时传入或均不传入将返回错误。仅支持添加 CAM 中已存在的账号。</p>
     */
    public void setUserUins(String [] UserUins) {
        this.UserUins = UserUins;
    }

    /**
     * Get <p>要创建的角色SSO账号名列表，与 UserUins 二选一必传，同时传入或均不传入将返回错误</p><p>入参限制：字母、数字以及 +=,.@-_ 字符，最长 64 个字符</p> 
     * @return UserNames <p>要创建的角色SSO账号名列表，与 UserUins 二选一必传，同时传入或均不传入将返回错误</p><p>入参限制：字母、数字以及 +=,.@-_ 字符，最长 64 个字符</p>
     */
    public String [] getUserNames() {
        return this.UserNames;
    }

    /**
     * Set <p>要创建的角色SSO账号名列表，与 UserUins 二选一必传，同时传入或均不传入将返回错误</p><p>入参限制：字母、数字以及 +=,.@-_ 字符，最长 64 个字符</p>
     * @param UserNames <p>要创建的角色SSO账号名列表，与 UserUins 二选一必传，同时传入或均不传入将返回错误</p><p>入参限制：字母、数字以及 +=,.@-_ 字符，最长 64 个字符</p>
     */
    public void setUserNames(String [] UserNames) {
        this.UserNames = UserNames;
    }

    /**
     * Get <p>Cam角色ID</p><p>身份提供商类型为SAML，且支持控制台登录的角色ID，您可以调用GetRole接口获取Role id：https://cloud.tencent.com/document/product/598/36221</p> 
     * @return CamRoleId <p>Cam角色ID</p><p>身份提供商类型为SAML，且支持控制台登录的角色ID，您可以调用GetRole接口获取Role id：https://cloud.tencent.com/document/product/598/36221</p>
     */
    public String getCamRoleId() {
        return this.CamRoleId;
    }

    /**
     * Set <p>Cam角色ID</p><p>身份提供商类型为SAML，且支持控制台登录的角色ID，您可以调用GetRole接口获取Role id：https://cloud.tencent.com/document/product/598/36221</p>
     * @param CamRoleId <p>Cam角色ID</p><p>身份提供商类型为SAML，且支持控制台登录的角色ID，您可以调用GetRole接口获取Role id：https://cloud.tencent.com/document/product/598/36221</p>
     */
    public void setCamRoleId(String CamRoleId) {
        this.CamRoleId = CamRoleId;
    }

    public AddConsoleUsersRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddConsoleUsersRequest(AddConsoleUsersRequest source) {
        if (source.RoleIds != null) {
            this.RoleIds = new String[source.RoleIds.length];
            for (int i = 0; i < source.RoleIds.length; i++) {
                this.RoleIds[i] = new String(source.RoleIds[i]);
            }
        }
        if (source.UserUins != null) {
            this.UserUins = new String[source.UserUins.length];
            for (int i = 0; i < source.UserUins.length; i++) {
                this.UserUins[i] = new String(source.UserUins[i]);
            }
        }
        if (source.UserNames != null) {
            this.UserNames = new String[source.UserNames.length];
            for (int i = 0; i < source.UserNames.length; i++) {
                this.UserNames[i] = new String(source.UserNames[i]);
            }
        }
        if (source.CamRoleId != null) {
            this.CamRoleId = new String(source.CamRoleId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "RoleIds.", this.RoleIds);
        this.setParamArraySimple(map, prefix + "UserUins.", this.UserUins);
        this.setParamArraySimple(map, prefix + "UserNames.", this.UserNames);
        this.setParamSimple(map, prefix + "CamRoleId", this.CamRoleId);

    }
}

