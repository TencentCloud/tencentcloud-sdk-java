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

public class AIGWMCPToolDBConfig extends AbstractModel {

    /**
    * <p>参数化 SQL 模板</p>
    */
    @SerializedName("SqlTemplate")
    @Expose
    private String SqlTemplate;

    /**
    * <p>执行器参数定义</p>
    */
    @SerializedName("Params")
    @Expose
    private AIGWMCPToolDBParam [] Params;

    /**
    * <p>从模板反解出的库名</p>
    */
    @SerializedName("Database")
    @Expose
    private String Database;

    /**
    * <p>从模板反解出的表名</p>
    */
    @SerializedName("Table")
    @Expose
    private String Table;

    /**
     * Get <p>参数化 SQL 模板</p> 
     * @return SqlTemplate <p>参数化 SQL 模板</p>
     */
    public String getSqlTemplate() {
        return this.SqlTemplate;
    }

    /**
     * Set <p>参数化 SQL 模板</p>
     * @param SqlTemplate <p>参数化 SQL 模板</p>
     */
    public void setSqlTemplate(String SqlTemplate) {
        this.SqlTemplate = SqlTemplate;
    }

    /**
     * Get <p>执行器参数定义</p> 
     * @return Params <p>执行器参数定义</p>
     */
    public AIGWMCPToolDBParam [] getParams() {
        return this.Params;
    }

    /**
     * Set <p>执行器参数定义</p>
     * @param Params <p>执行器参数定义</p>
     */
    public void setParams(AIGWMCPToolDBParam [] Params) {
        this.Params = Params;
    }

    /**
     * Get <p>从模板反解出的库名</p> 
     * @return Database <p>从模板反解出的库名</p>
     */
    public String getDatabase() {
        return this.Database;
    }

    /**
     * Set <p>从模板反解出的库名</p>
     * @param Database <p>从模板反解出的库名</p>
     */
    public void setDatabase(String Database) {
        this.Database = Database;
    }

    /**
     * Get <p>从模板反解出的表名</p> 
     * @return Table <p>从模板反解出的表名</p>
     */
    public String getTable() {
        return this.Table;
    }

    /**
     * Set <p>从模板反解出的表名</p>
     * @param Table <p>从模板反解出的表名</p>
     */
    public void setTable(String Table) {
        this.Table = Table;
    }

    public AIGWMCPToolDBConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPToolDBConfig(AIGWMCPToolDBConfig source) {
        if (source.SqlTemplate != null) {
            this.SqlTemplate = new String(source.SqlTemplate);
        }
        if (source.Params != null) {
            this.Params = new AIGWMCPToolDBParam[source.Params.length];
            for (int i = 0; i < source.Params.length; i++) {
                this.Params[i] = new AIGWMCPToolDBParam(source.Params[i]);
            }
        }
        if (source.Database != null) {
            this.Database = new String(source.Database);
        }
        if (source.Table != null) {
            this.Table = new String(source.Table);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SqlTemplate", this.SqlTemplate);
        this.setParamArrayObj(map, prefix + "Params.", this.Params);
        this.setParamSimple(map, prefix + "Database", this.Database);
        this.setParamSimple(map, prefix + "Table", this.Table);

    }
}

