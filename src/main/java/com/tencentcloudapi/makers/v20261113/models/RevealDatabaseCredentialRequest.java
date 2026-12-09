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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RevealDatabaseCredentialRequest extends AbstractModel {

    /**
    * <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。库必须 READY</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>凭据范围，仅接受 authenticator；缺省也是 authenticator。</p><p>只接受 authenticator。不传等同 authenticator</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
     * Get <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p> 
     * @return ZoneId <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     * @param ZoneId <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。库必须 READY</p> 
     * @return DatabaseId <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。库必须 READY</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。库必须 READY</p>
     * @param DatabaseId <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。库必须 READY</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>凭据范围，仅接受 authenticator；缺省也是 authenticator。</p><p>只接受 authenticator。不传等同 authenticator</p> 
     * @return Scope <p>凭据范围，仅接受 authenticator；缺省也是 authenticator。</p><p>只接受 authenticator。不传等同 authenticator</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>凭据范围，仅接受 authenticator；缺省也是 authenticator。</p><p>只接受 authenticator。不传等同 authenticator</p>
     * @param Scope <p>凭据范围，仅接受 authenticator；缺省也是 authenticator。</p><p>只接受 authenticator。不传等同 authenticator</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    public RevealDatabaseCredentialRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RevealDatabaseCredentialRequest(RevealDatabaseCredentialRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);

    }
}

