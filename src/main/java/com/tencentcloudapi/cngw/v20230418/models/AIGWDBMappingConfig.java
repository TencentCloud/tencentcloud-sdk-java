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

public class AIGWDBMappingConfig extends AbstractModel {

    /**
    * <p>映射模式</p><p>枚举值：</p><ul><li>table： 表级</li><li>database： 库级</li></ul>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>数据库服务来源 ID</p>
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * <p>绑定的库名</p>
    */
    @SerializedName("Database")
    @Expose
    private String Database;

    /**
    * <p>来源显示名</p>
    */
    @SerializedName("SourceName")
    @Expose
    private String SourceName;

    /**
     * Get <p>映射模式</p><p>枚举值：</p><ul><li>table： 表级</li><li>database： 库级</li></ul> 
     * @return Mode <p>映射模式</p><p>枚举值：</p><ul><li>table： 表级</li><li>database： 库级</li></ul>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>映射模式</p><p>枚举值：</p><ul><li>table： 表级</li><li>database： 库级</li></ul>
     * @param Mode <p>映射模式</p><p>枚举值：</p><ul><li>table： 表级</li><li>database： 库级</li></ul>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>数据库服务来源 ID</p> 
     * @return SourceId <p>数据库服务来源 ID</p>
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set <p>数据库服务来源 ID</p>
     * @param SourceId <p>数据库服务来源 ID</p>
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get <p>绑定的库名</p> 
     * @return Database <p>绑定的库名</p>
     */
    public String getDatabase() {
        return this.Database;
    }

    /**
     * Set <p>绑定的库名</p>
     * @param Database <p>绑定的库名</p>
     */
    public void setDatabase(String Database) {
        this.Database = Database;
    }

    /**
     * Get <p>来源显示名</p> 
     * @return SourceName <p>来源显示名</p>
     */
    public String getSourceName() {
        return this.SourceName;
    }

    /**
     * Set <p>来源显示名</p>
     * @param SourceName <p>来源显示名</p>
     */
    public void setSourceName(String SourceName) {
        this.SourceName = SourceName;
    }

    public AIGWDBMappingConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWDBMappingConfig(AIGWDBMappingConfig source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.Database != null) {
            this.Database = new String(source.Database);
        }
        if (source.SourceName != null) {
            this.SourceName = new String(source.SourceName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamSimple(map, prefix + "Database", this.Database);
        this.setParamSimple(map, prefix + "SourceName", this.SourceName);

    }
}

