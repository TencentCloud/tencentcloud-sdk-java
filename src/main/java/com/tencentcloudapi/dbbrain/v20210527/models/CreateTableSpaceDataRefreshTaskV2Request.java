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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateTableSpaceDataRefreshTaskV2Request extends AbstractModel {

    /**
    * <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>数据库名（SchemaName）。与 TableName 同时传入时执行单库刷新（仅刷新指定表）。</p>
    */
    @SerializedName("TableSchema")
    @Expose
    private String TableSchema;

    /**
    * <p>表名（TableName）。与 TableSchema 同时传入时执行单库刷新；支持逗号分隔多个表名，</p>
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>InstanceId（字段详细说明待补充）</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
     * Get <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p> 
     * @return Product <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
     * @param Product <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>数据库名（SchemaName）。与 TableName 同时传入时执行单库刷新（仅刷新指定表）。</p> 
     * @return TableSchema <p>数据库名（SchemaName）。与 TableName 同时传入时执行单库刷新（仅刷新指定表）。</p>
     */
    public String getTableSchema() {
        return this.TableSchema;
    }

    /**
     * Set <p>数据库名（SchemaName）。与 TableName 同时传入时执行单库刷新（仅刷新指定表）。</p>
     * @param TableSchema <p>数据库名（SchemaName）。与 TableName 同时传入时执行单库刷新（仅刷新指定表）。</p>
     */
    public void setTableSchema(String TableSchema) {
        this.TableSchema = TableSchema;
    }

    /**
     * Get <p>表名（TableName）。与 TableSchema 同时传入时执行单库刷新；支持逗号分隔多个表名，</p> 
     * @return TableName <p>表名（TableName）。与 TableSchema 同时传入时执行单库刷新；支持逗号分隔多个表名，</p>
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set <p>表名（TableName）。与 TableSchema 同时传入时执行单库刷新；支持逗号分隔多个表名，</p>
     * @param TableName <p>表名（TableName）。与 TableSchema 同时传入时执行单库刷新；支持逗号分隔多个表名，</p>
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p> 
     * @return ClusterId <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
     * @param ClusterId <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>InstanceId（字段详细说明待补充）</p> 
     * @return InstanceId <p>InstanceId（字段详细说明待补充）</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>InstanceId（字段详细说明待补充）</p>
     * @param InstanceId <p>InstanceId（字段详细说明待补充）</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    public CreateTableSpaceDataRefreshTaskV2Request() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTableSpaceDataRefreshTaskV2Request(CreateTableSpaceDataRefreshTaskV2Request source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.TableSchema != null) {
            this.TableSchema = new String(source.TableSchema);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "TableSchema", this.TableSchema);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);

    }
}

