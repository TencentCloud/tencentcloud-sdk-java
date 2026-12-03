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

public class SourceVO extends AbstractModel {

    /**
    * <p>ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>目录名</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>库名</p>
    */
    @SerializedName("DatabaseName")
    @Expose
    private String DatabaseName;

    /**
    * <p>表名</p>
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * <p>数据源 ID</p>
    */
    @SerializedName("DatasourceId")
    @Expose
    private String DatasourceId;

    /**
    * <p>表类型。直连（AccessType=1）：数据源 ConnectionType（MYSQL / DORIS / ...）；非直连（AccessType=2）：TCC / SETATS</p>
    */
    @SerializedName("TableType")
    @Expose
    private String TableType;

    /**
    * <p>接入类型：1=DIRECT（直连数据源）2=PLATFORM（非直连 / 平台接入）</p>
    */
    @SerializedName("AccessType")
    @Expose
    private Long AccessType;

    /**
    * <p>数据源名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceName")
    @Expose
    private String DatasourceName;

    /**
     * Get <p>ID</p> 
     * @return Id <p>ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>ID</p>
     * @param Id <p>ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>目录名</p> 
     * @return CatalogName <p>目录名</p>
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set <p>目录名</p>
     * @param CatalogName <p>目录名</p>
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get <p>库名</p> 
     * @return DatabaseName <p>库名</p>
     */
    public String getDatabaseName() {
        return this.DatabaseName;
    }

    /**
     * Set <p>库名</p>
     * @param DatabaseName <p>库名</p>
     */
    public void setDatabaseName(String DatabaseName) {
        this.DatabaseName = DatabaseName;
    }

    /**
     * Get <p>表名</p> 
     * @return TableName <p>表名</p>
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set <p>表名</p>
     * @param TableName <p>表名</p>
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get <p>数据源 ID</p> 
     * @return DatasourceId <p>数据源 ID</p>
     */
    public String getDatasourceId() {
        return this.DatasourceId;
    }

    /**
     * Set <p>数据源 ID</p>
     * @param DatasourceId <p>数据源 ID</p>
     */
    public void setDatasourceId(String DatasourceId) {
        this.DatasourceId = DatasourceId;
    }

    /**
     * Get <p>表类型。直连（AccessType=1）：数据源 ConnectionType（MYSQL / DORIS / ...）；非直连（AccessType=2）：TCC / SETATS</p> 
     * @return TableType <p>表类型。直连（AccessType=1）：数据源 ConnectionType（MYSQL / DORIS / ...）；非直连（AccessType=2）：TCC / SETATS</p>
     */
    public String getTableType() {
        return this.TableType;
    }

    /**
     * Set <p>表类型。直连（AccessType=1）：数据源 ConnectionType（MYSQL / DORIS / ...）；非直连（AccessType=2）：TCC / SETATS</p>
     * @param TableType <p>表类型。直连（AccessType=1）：数据源 ConnectionType（MYSQL / DORIS / ...）；非直连（AccessType=2）：TCC / SETATS</p>
     */
    public void setTableType(String TableType) {
        this.TableType = TableType;
    }

    /**
     * Get <p>接入类型：1=DIRECT（直连数据源）2=PLATFORM（非直连 / 平台接入）</p> 
     * @return AccessType <p>接入类型：1=DIRECT（直连数据源）2=PLATFORM（非直连 / 平台接入）</p>
     */
    public Long getAccessType() {
        return this.AccessType;
    }

    /**
     * Set <p>接入类型：1=DIRECT（直连数据源）2=PLATFORM（非直连 / 平台接入）</p>
     * @param AccessType <p>接入类型：1=DIRECT（直连数据源）2=PLATFORM（非直连 / 平台接入）</p>
     */
    public void setAccessType(Long AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get <p>数据源名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceName <p>数据源名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasourceName() {
        return this.DatasourceName;
    }

    /**
     * Set <p>数据源名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceName <p>数据源名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceName(String DatasourceName) {
        this.DatasourceName = DatasourceName;
    }

    public SourceVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SourceVO(SourceVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.DatabaseName != null) {
            this.DatabaseName = new String(source.DatabaseName);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.DatasourceId != null) {
            this.DatasourceId = new String(source.DatasourceId);
        }
        if (source.TableType != null) {
            this.TableType = new String(source.TableType);
        }
        if (source.AccessType != null) {
            this.AccessType = new Long(source.AccessType);
        }
        if (source.DatasourceName != null) {
            this.DatasourceName = new String(source.DatasourceName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "DatabaseName", this.DatabaseName);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "DatasourceId", this.DatasourceId);
        this.setParamSimple(map, prefix + "TableType", this.TableType);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamSimple(map, prefix + "DatasourceName", this.DatasourceName);

    }
}

