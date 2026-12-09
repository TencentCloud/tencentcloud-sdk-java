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

public class ExecuteDatabaseStatementRequest extends AbstractModel {

    /**
    * <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>仅支持 ADMIN，兼容历史小写 admin。</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>待执行 SQL，最长 10000 字符；控制台代执行，每条 15 秒、最多返回 200 行。</p>
    */
    @SerializedName("SQL")
    @Expose
    private String SQL;

    /**
    * <p>绑定参数，JSON 数组字符串。使用时仅允许一条 SQL。</p>
    */
    @SerializedName("Parameters")
    @Expose
    private String Parameters;

    /**
    * <p>工作空间 ID，必须属于当前账号。</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
     * Get <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p> 
     * @return DatabaseId <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p>
     * @param DatabaseId <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>仅支持 ADMIN，兼容历史小写 admin。</p> 
     * @return Scope <p>仅支持 ADMIN，兼容历史小写 admin。</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>仅支持 ADMIN，兼容历史小写 admin。</p>
     * @param Scope <p>仅支持 ADMIN，兼容历史小写 admin。</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>待执行 SQL，最长 10000 字符；控制台代执行，每条 15 秒、最多返回 200 行。</p> 
     * @return SQL <p>待执行 SQL，最长 10000 字符；控制台代执行，每条 15 秒、最多返回 200 行。</p>
     */
    public String getSQL() {
        return this.SQL;
    }

    /**
     * Set <p>待执行 SQL，最长 10000 字符；控制台代执行，每条 15 秒、最多返回 200 行。</p>
     * @param SQL <p>待执行 SQL，最长 10000 字符；控制台代执行，每条 15 秒、最多返回 200 行。</p>
     */
    public void setSQL(String SQL) {
        this.SQL = SQL;
    }

    /**
     * Get <p>绑定参数，JSON 数组字符串。使用时仅允许一条 SQL。</p> 
     * @return Parameters <p>绑定参数，JSON 数组字符串。使用时仅允许一条 SQL。</p>
     */
    public String getParameters() {
        return this.Parameters;
    }

    /**
     * Set <p>绑定参数，JSON 数组字符串。使用时仅允许一条 SQL。</p>
     * @param Parameters <p>绑定参数，JSON 数组字符串。使用时仅允许一条 SQL。</p>
     */
    public void setParameters(String Parameters) {
        this.Parameters = Parameters;
    }

    /**
     * Get <p>工作空间 ID，必须属于当前账号。</p> 
     * @return ZoneId <p>工作空间 ID，必须属于当前账号。</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>工作空间 ID，必须属于当前账号。</p>
     * @param ZoneId <p>工作空间 ID，必须属于当前账号。</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    public ExecuteDatabaseStatementRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExecuteDatabaseStatementRequest(ExecuteDatabaseStatementRequest source) {
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.SQL != null) {
            this.SQL = new String(source.SQL);
        }
        if (source.Parameters != null) {
            this.Parameters = new String(source.Parameters);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "SQL", this.SQL);
        this.setParamSimple(map, prefix + "Parameters", this.Parameters);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);

    }
}

