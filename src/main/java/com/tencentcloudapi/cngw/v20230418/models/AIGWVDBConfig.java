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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWVDBConfig extends AbstractModel {

    /**
    * <p>请求地址</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>API key</p>
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * <p>vdb 数据库</p>
    */
    @SerializedName("Database")
    @Expose
    private String Database;

    /**
    * <p>vdb 账号</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
    * <p>向量数据库类型</p><p>枚举值：</p><ul><li>ExternalVDB： 固定为外部VDB集群</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>VDB 引用ID</p>
    */
    @SerializedName("VDBConfigId")
    @Expose
    private String VDBConfigId;

    /**
    * <p>VDB 引用配置名称</p>
    */
    @SerializedName("VDBConfigName")
    @Expose
    private String VDBConfigName;

    /**
     * Get <p>请求地址</p> 
     * @return Host <p>请求地址</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>请求地址</p>
     * @param Host <p>请求地址</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>API key</p> 
     * @return ApiKey <p>API key</p>
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set <p>API key</p>
     * @param ApiKey <p>API key</p>
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get <p>vdb 数据库</p> 
     * @return Database <p>vdb 数据库</p>
     */
    public String getDatabase() {
        return this.Database;
    }

    /**
     * Set <p>vdb 数据库</p>
     * @param Database <p>vdb 数据库</p>
     */
    public void setDatabase(String Database) {
        this.Database = Database;
    }

    /**
     * Get <p>vdb 账号</p> 
     * @return Account <p>vdb 账号</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>vdb 账号</p>
     * @param Account <p>vdb 账号</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
    }

    /**
     * Get <p>向量数据库类型</p><p>枚举值：</p><ul><li>ExternalVDB： 固定为外部VDB集群</li></ul> 
     * @return Type <p>向量数据库类型</p><p>枚举值：</p><ul><li>ExternalVDB： 固定为外部VDB集群</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>向量数据库类型</p><p>枚举值：</p><ul><li>ExternalVDB： 固定为外部VDB集群</li></ul>
     * @param Type <p>向量数据库类型</p><p>枚举值：</p><ul><li>ExternalVDB： 固定为外部VDB集群</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>VDB 引用ID</p> 
     * @return VDBConfigId <p>VDB 引用ID</p>
     */
    public String getVDBConfigId() {
        return this.VDBConfigId;
    }

    /**
     * Set <p>VDB 引用ID</p>
     * @param VDBConfigId <p>VDB 引用ID</p>
     */
    public void setVDBConfigId(String VDBConfigId) {
        this.VDBConfigId = VDBConfigId;
    }

    /**
     * Get <p>VDB 引用配置名称</p> 
     * @return VDBConfigName <p>VDB 引用配置名称</p>
     */
    public String getVDBConfigName() {
        return this.VDBConfigName;
    }

    /**
     * Set <p>VDB 引用配置名称</p>
     * @param VDBConfigName <p>VDB 引用配置名称</p>
     */
    public void setVDBConfigName(String VDBConfigName) {
        this.VDBConfigName = VDBConfigName;
    }

    public AIGWVDBConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWVDBConfig(AIGWVDBConfig source) {
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.Database != null) {
            this.Database = new String(source.Database);
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.VDBConfigId != null) {
            this.VDBConfigId = new String(source.VDBConfigId);
        }
        if (source.VDBConfigName != null) {
            this.VDBConfigName = new String(source.VDBConfigName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "Database", this.Database);
        this.setParamSimple(map, prefix + "Account", this.Account);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "VDBConfigId", this.VDBConfigId);
        this.setParamSimple(map, prefix + "VDBConfigName", this.VDBConfigName);

    }
}

