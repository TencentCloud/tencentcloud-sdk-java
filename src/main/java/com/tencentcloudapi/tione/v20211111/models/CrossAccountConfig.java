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

public class CrossAccountConfig extends AbstractModel {

    /**
    * 跨账号拉取时，被拉取日志所属账号的主账号 Uin
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * 跨账号拉取时使用的角色名称
    */
    @SerializedName("RoleName")
    @Expose
    private String RoleName;

    /**
    * 角色 ARN
    */
    @SerializedName("RoleArn")
    @Expose
    private String RoleArn;

    /**
    * 外部 ID
    */
    @SerializedName("ExternalId")
    @Expose
    private String ExternalId;

    /**
     * Get 跨账号拉取时，被拉取日志所属账号的主账号 Uin 
     * @return Uin 跨账号拉取时，被拉取日志所属账号的主账号 Uin
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set 跨账号拉取时，被拉取日志所属账号的主账号 Uin
     * @param Uin 跨账号拉取时，被拉取日志所属账号的主账号 Uin
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get 跨账号拉取时使用的角色名称 
     * @return RoleName 跨账号拉取时使用的角色名称
     */
    public String getRoleName() {
        return this.RoleName;
    }

    /**
     * Set 跨账号拉取时使用的角色名称
     * @param RoleName 跨账号拉取时使用的角色名称
     */
    public void setRoleName(String RoleName) {
        this.RoleName = RoleName;
    }

    /**
     * Get 角色 ARN 
     * @return RoleArn 角色 ARN
     */
    public String getRoleArn() {
        return this.RoleArn;
    }

    /**
     * Set 角色 ARN
     * @param RoleArn 角色 ARN
     */
    public void setRoleArn(String RoleArn) {
        this.RoleArn = RoleArn;
    }

    /**
     * Get 外部 ID 
     * @return ExternalId 外部 ID
     */
    public String getExternalId() {
        return this.ExternalId;
    }

    /**
     * Set 外部 ID
     * @param ExternalId 外部 ID
     */
    public void setExternalId(String ExternalId) {
        this.ExternalId = ExternalId;
    }

    public CrossAccountConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CrossAccountConfig(CrossAccountConfig source) {
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.RoleName != null) {
            this.RoleName = new String(source.RoleName);
        }
        if (source.RoleArn != null) {
            this.RoleArn = new String(source.RoleArn);
        }
        if (source.ExternalId != null) {
            this.ExternalId = new String(source.ExternalId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "RoleName", this.RoleName);
        this.setParamSimple(map, prefix + "RoleArn", this.RoleArn);
        this.setParamSimple(map, prefix + "ExternalId", this.ExternalId);

    }
}

