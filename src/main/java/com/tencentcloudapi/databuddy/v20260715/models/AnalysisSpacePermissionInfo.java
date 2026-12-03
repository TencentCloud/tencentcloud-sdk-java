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

public class AnalysisSpacePermissionInfo extends AbstractModel {

    /**
    * 粗粒度权限，取值：USE=使用权限，EDIT=编辑权限，MANAGE=管理权限
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * 细粒度权限点列表（当前通常为空数组）
    */
    @SerializedName("AuthList")
    @Expose
    private String [] AuthList;

    /**
     * Get 粗粒度权限，取值：USE=使用权限，EDIT=编辑权限，MANAGE=管理权限 
     * @return Permission 粗粒度权限，取值：USE=使用权限，EDIT=编辑权限，MANAGE=管理权限
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set 粗粒度权限，取值：USE=使用权限，EDIT=编辑权限，MANAGE=管理权限
     * @param Permission 粗粒度权限，取值：USE=使用权限，EDIT=编辑权限，MANAGE=管理权限
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get 细粒度权限点列表（当前通常为空数组） 
     * @return AuthList 细粒度权限点列表（当前通常为空数组）
     */
    public String [] getAuthList() {
        return this.AuthList;
    }

    /**
     * Set 细粒度权限点列表（当前通常为空数组）
     * @param AuthList 细粒度权限点列表（当前通常为空数组）
     */
    public void setAuthList(String [] AuthList) {
        this.AuthList = AuthList;
    }

    public AnalysisSpacePermissionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisSpacePermissionInfo(AnalysisSpacePermissionInfo source) {
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.AuthList != null) {
            this.AuthList = new String[source.AuthList.length];
            for (int i = 0; i < source.AuthList.length; i++) {
                this.AuthList[i] = new String(source.AuthList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamArraySimple(map, prefix + "AuthList.", this.AuthList);

    }
}

