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

public class PermissionGrant extends AbstractModel {

    /**
    * 用户UIN或用户组ID
    */
    @SerializedName("PrincipalUin")
    @Expose
    private String PrincipalUin;

    /**
    * 参考 web_standard_enum.proto -> PrincipalType（User / Group / Owner）
    */
    @SerializedName("PrincipalType")
    @Expose
    private String PrincipalType;

    /**
    * 用户名或用户组名
    */
    @SerializedName("PrincipalName")
    @Expose
    private String PrincipalName;

    /**
    * 参考 web_standard_enum.proto -> PermissionType（MANAGE / EDIT / RUN / VIEW / USE）
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * 是否继承自父级
    */
    @SerializedName("IsInherit")
    @Expose
    private Boolean IsInherit;

    /**
    * 是否是实体拥有者
    */
    @SerializedName("IsOwner")
    @Expose
    private Boolean IsOwner;

    /**
    * 是否是系统管理员
    */
    @SerializedName("IsAdmin")
    @Expose
    private Boolean IsAdmin;

    /**
     * Get 用户UIN或用户组ID 
     * @return PrincipalUin 用户UIN或用户组ID
     */
    public String getPrincipalUin() {
        return this.PrincipalUin;
    }

    /**
     * Set 用户UIN或用户组ID
     * @param PrincipalUin 用户UIN或用户组ID
     */
    public void setPrincipalUin(String PrincipalUin) {
        this.PrincipalUin = PrincipalUin;
    }

    /**
     * Get 参考 web_standard_enum.proto -> PrincipalType（User / Group / Owner） 
     * @return PrincipalType 参考 web_standard_enum.proto -> PrincipalType（User / Group / Owner）
     */
    public String getPrincipalType() {
        return this.PrincipalType;
    }

    /**
     * Set 参考 web_standard_enum.proto -> PrincipalType（User / Group / Owner）
     * @param PrincipalType 参考 web_standard_enum.proto -> PrincipalType（User / Group / Owner）
     */
    public void setPrincipalType(String PrincipalType) {
        this.PrincipalType = PrincipalType;
    }

    /**
     * Get 用户名或用户组名 
     * @return PrincipalName 用户名或用户组名
     */
    public String getPrincipalName() {
        return this.PrincipalName;
    }

    /**
     * Set 用户名或用户组名
     * @param PrincipalName 用户名或用户组名
     */
    public void setPrincipalName(String PrincipalName) {
        this.PrincipalName = PrincipalName;
    }

    /**
     * Get 参考 web_standard_enum.proto -> PermissionType（MANAGE / EDIT / RUN / VIEW / USE） 
     * @return Permission 参考 web_standard_enum.proto -> PermissionType（MANAGE / EDIT / RUN / VIEW / USE）
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set 参考 web_standard_enum.proto -> PermissionType（MANAGE / EDIT / RUN / VIEW / USE）
     * @param Permission 参考 web_standard_enum.proto -> PermissionType（MANAGE / EDIT / RUN / VIEW / USE）
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get 是否继承自父级 
     * @return IsInherit 是否继承自父级
     */
    public Boolean getIsInherit() {
        return this.IsInherit;
    }

    /**
     * Set 是否继承自父级
     * @param IsInherit 是否继承自父级
     */
    public void setIsInherit(Boolean IsInherit) {
        this.IsInherit = IsInherit;
    }

    /**
     * Get 是否是实体拥有者 
     * @return IsOwner 是否是实体拥有者
     */
    public Boolean getIsOwner() {
        return this.IsOwner;
    }

    /**
     * Set 是否是实体拥有者
     * @param IsOwner 是否是实体拥有者
     */
    public void setIsOwner(Boolean IsOwner) {
        this.IsOwner = IsOwner;
    }

    /**
     * Get 是否是系统管理员 
     * @return IsAdmin 是否是系统管理员
     */
    public Boolean getIsAdmin() {
        return this.IsAdmin;
    }

    /**
     * Set 是否是系统管理员
     * @param IsAdmin 是否是系统管理员
     */
    public void setIsAdmin(Boolean IsAdmin) {
        this.IsAdmin = IsAdmin;
    }

    public PermissionGrant() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PermissionGrant(PermissionGrant source) {
        if (source.PrincipalUin != null) {
            this.PrincipalUin = new String(source.PrincipalUin);
        }
        if (source.PrincipalType != null) {
            this.PrincipalType = new String(source.PrincipalType);
        }
        if (source.PrincipalName != null) {
            this.PrincipalName = new String(source.PrincipalName);
        }
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.IsInherit != null) {
            this.IsInherit = new Boolean(source.IsInherit);
        }
        if (source.IsOwner != null) {
            this.IsOwner = new Boolean(source.IsOwner);
        }
        if (source.IsAdmin != null) {
            this.IsAdmin = new Boolean(source.IsAdmin);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrincipalUin", this.PrincipalUin);
        this.setParamSimple(map, prefix + "PrincipalType", this.PrincipalType);
        this.setParamSimple(map, prefix + "PrincipalName", this.PrincipalName);
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamSimple(map, prefix + "IsInherit", this.IsInherit);
        this.setParamSimple(map, prefix + "IsOwner", this.IsOwner);
        this.setParamSimple(map, prefix + "IsAdmin", this.IsAdmin);

    }
}

