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
package com.tencentcloudapi.es.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateServerlessSpaceUserRequest extends AbstractModel {

    /**
    * <p>空间的ID</p>
    */
    @SerializedName("SpaceId")
    @Expose
    private String SpaceId;

    /**
    * <p>创建索引的用户名</p>
    */
    @SerializedName("Username")
    @Expose
    private String Username;

    /**
    * <p>创建索引的密码</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>索引权限</p>
    */
    @SerializedName("PrivilegeType")
    @Expose
    private Long PrivilegeType;

    /**
    * <p>子用户角色类型</p><p>枚举值：</p><ul><li>0： 指定索引 / 部分索引（用户设置）</li><li>1： 所有索引（当前及未来创建的，用户设置）</li></ul>
    */
    @SerializedName("RoleType")
    @Expose
    private Long RoleType;

    /**
    * <p>索引名称数组</p>
    */
    @SerializedName("IndicesScope")
    @Expose
    private String [] IndicesScope;

    /**
     * Get <p>空间的ID</p> 
     * @return SpaceId <p>空间的ID</p>
     */
    public String getSpaceId() {
        return this.SpaceId;
    }

    /**
     * Set <p>空间的ID</p>
     * @param SpaceId <p>空间的ID</p>
     */
    public void setSpaceId(String SpaceId) {
        this.SpaceId = SpaceId;
    }

    /**
     * Get <p>创建索引的用户名</p> 
     * @return Username <p>创建索引的用户名</p>
     */
    public String getUsername() {
        return this.Username;
    }

    /**
     * Set <p>创建索引的用户名</p>
     * @param Username <p>创建索引的用户名</p>
     */
    public void setUsername(String Username) {
        this.Username = Username;
    }

    /**
     * Get <p>创建索引的密码</p> 
     * @return Password <p>创建索引的密码</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>创建索引的密码</p>
     * @param Password <p>创建索引的密码</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>索引权限</p> 
     * @return PrivilegeType <p>索引权限</p>
     */
    public Long getPrivilegeType() {
        return this.PrivilegeType;
    }

    /**
     * Set <p>索引权限</p>
     * @param PrivilegeType <p>索引权限</p>
     */
    public void setPrivilegeType(Long PrivilegeType) {
        this.PrivilegeType = PrivilegeType;
    }

    /**
     * Get <p>子用户角色类型</p><p>枚举值：</p><ul><li>0： 指定索引 / 部分索引（用户设置）</li><li>1： 所有索引（当前及未来创建的，用户设置）</li></ul> 
     * @return RoleType <p>子用户角色类型</p><p>枚举值：</p><ul><li>0： 指定索引 / 部分索引（用户设置）</li><li>1： 所有索引（当前及未来创建的，用户设置）</li></ul>
     */
    public Long getRoleType() {
        return this.RoleType;
    }

    /**
     * Set <p>子用户角色类型</p><p>枚举值：</p><ul><li>0： 指定索引 / 部分索引（用户设置）</li><li>1： 所有索引（当前及未来创建的，用户设置）</li></ul>
     * @param RoleType <p>子用户角色类型</p><p>枚举值：</p><ul><li>0： 指定索引 / 部分索引（用户设置）</li><li>1： 所有索引（当前及未来创建的，用户设置）</li></ul>
     */
    public void setRoleType(Long RoleType) {
        this.RoleType = RoleType;
    }

    /**
     * Get <p>索引名称数组</p> 
     * @return IndicesScope <p>索引名称数组</p>
     */
    public String [] getIndicesScope() {
        return this.IndicesScope;
    }

    /**
     * Set <p>索引名称数组</p>
     * @param IndicesScope <p>索引名称数组</p>
     */
    public void setIndicesScope(String [] IndicesScope) {
        this.IndicesScope = IndicesScope;
    }

    public CreateServerlessSpaceUserRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateServerlessSpaceUserRequest(CreateServerlessSpaceUserRequest source) {
        if (source.SpaceId != null) {
            this.SpaceId = new String(source.SpaceId);
        }
        if (source.Username != null) {
            this.Username = new String(source.Username);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.PrivilegeType != null) {
            this.PrivilegeType = new Long(source.PrivilegeType);
        }
        if (source.RoleType != null) {
            this.RoleType = new Long(source.RoleType);
        }
        if (source.IndicesScope != null) {
            this.IndicesScope = new String[source.IndicesScope.length];
            for (int i = 0; i < source.IndicesScope.length; i++) {
                this.IndicesScope[i] = new String(source.IndicesScope[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SpaceId", this.SpaceId);
        this.setParamSimple(map, prefix + "Username", this.Username);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "PrivilegeType", this.PrivilegeType);
        this.setParamSimple(map, prefix + "RoleType", this.RoleType);
        this.setParamArraySimple(map, prefix + "IndicesScope.", this.IndicesScope);

    }
}

