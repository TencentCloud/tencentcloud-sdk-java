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

public class SqlServerSpaceObjectItem extends AbstractModel {

    /**
    * 数据库名。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableSchema")
    @Expose
    private String TableSchema;

    /**
    * 表名（Level=TABLE 时返回），库内限定名 schema.table。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * 存储引擎标识（Level=TABLE 时返回），固定为 SqlServer。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Engine")
    @Expose
    private String Engine;

    /**
    * 表状态（仅单表查询返回；取值：-1 库表最新一次采集不到或实例超限不拉取，0 正在拉取，1 拉取完成；该字段仅针对实例级别）。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableStatus")
    @Expose
    private Long TableStatus;

    /**
    * 行数。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableRows")
    @Expose
    private Long TableRows;

    /**
    * 总使用空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TotalLength")
    @Expose
    private Float TotalLength;

    /**
    * 数据空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataLength")
    @Expose
    private Float DataLength;

    /**
    * 索引空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IndexLength")
    @Expose
    private Float IndexLength;

    /**
    * 日志空间（MB），SQL Server 库级查询独有指标；恒等式：DataLength + LogLength = TotalLength。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogLength")
    @Expose
    private Float LogLength;

    /**
    * 碎片空间（MB），对应保留空洞 reserved-used。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataFree")
    @Expose
    private Float DataFree;

    /**
     * Get 数据库名。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableSchema 数据库名。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableSchema() {
        return this.TableSchema;
    }

    /**
     * Set 数据库名。
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableSchema 数据库名。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableSchema(String TableSchema) {
        this.TableSchema = TableSchema;
    }

    /**
     * Get 表名（Level=TABLE 时返回），库内限定名 schema.table。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableName 表名（Level=TABLE 时返回），库内限定名 schema.table。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set 表名（Level=TABLE 时返回），库内限定名 schema.table。
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableName 表名（Level=TABLE 时返回），库内限定名 schema.table。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get 存储引擎标识（Level=TABLE 时返回），固定为 SqlServer。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Engine 存储引擎标识（Level=TABLE 时返回），固定为 SqlServer。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngine() {
        return this.Engine;
    }

    /**
     * Set 存储引擎标识（Level=TABLE 时返回），固定为 SqlServer。
注意：此字段可能返回 null，表示取不到有效值。
     * @param Engine 存储引擎标识（Level=TABLE 时返回），固定为 SqlServer。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngine(String Engine) {
        this.Engine = Engine;
    }

    /**
     * Get 表状态（仅单表查询返回；取值：-1 库表最新一次采集不到或实例超限不拉取，0 正在拉取，1 拉取完成；该字段仅针对实例级别）。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableStatus 表状态（仅单表查询返回；取值：-1 库表最新一次采集不到或实例超限不拉取，0 正在拉取，1 拉取完成；该字段仅针对实例级别）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTableStatus() {
        return this.TableStatus;
    }

    /**
     * Set 表状态（仅单表查询返回；取值：-1 库表最新一次采集不到或实例超限不拉取，0 正在拉取，1 拉取完成；该字段仅针对实例级别）。
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableStatus 表状态（仅单表查询返回；取值：-1 库表最新一次采集不到或实例超限不拉取，0 正在拉取，1 拉取完成；该字段仅针对实例级别）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableStatus(Long TableStatus) {
        this.TableStatus = TableStatus;
    }

    /**
     * Get 行数。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableRows 行数。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTableRows() {
        return this.TableRows;
    }

    /**
     * Set 行数。
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableRows 行数。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableRows(Long TableRows) {
        this.TableRows = TableRows;
    }

    /**
     * Get 总使用空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TotalLength 总使用空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getTotalLength() {
        return this.TotalLength;
    }

    /**
     * Set 总使用空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     * @param TotalLength 总使用空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotalLength(Float TotalLength) {
        this.TotalLength = TotalLength;
    }

    /**
     * Get 数据空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataLength 数据空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getDataLength() {
        return this.DataLength;
    }

    /**
     * Set 数据空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataLength 数据空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataLength(Float DataLength) {
        this.DataLength = DataLength;
    }

    /**
     * Get 索引空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IndexLength 索引空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getIndexLength() {
        return this.IndexLength;
    }

    /**
     * Set 索引空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     * @param IndexLength 索引空间（MB）。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIndexLength(Float IndexLength) {
        this.IndexLength = IndexLength;
    }

    /**
     * Get 日志空间（MB），SQL Server 库级查询独有指标；恒等式：DataLength + LogLength = TotalLength。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogLength 日志空间（MB），SQL Server 库级查询独有指标；恒等式：DataLength + LogLength = TotalLength。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getLogLength() {
        return this.LogLength;
    }

    /**
     * Set 日志空间（MB），SQL Server 库级查询独有指标；恒等式：DataLength + LogLength = TotalLength。
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogLength 日志空间（MB），SQL Server 库级查询独有指标；恒等式：DataLength + LogLength = TotalLength。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogLength(Float LogLength) {
        this.LogLength = LogLength;
    }

    /**
     * Get 碎片空间（MB），对应保留空洞 reserved-used。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataFree 碎片空间（MB），对应保留空洞 reserved-used。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getDataFree() {
        return this.DataFree;
    }

    /**
     * Set 碎片空间（MB），对应保留空洞 reserved-used。
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataFree 碎片空间（MB），对应保留空洞 reserved-used。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataFree(Float DataFree) {
        this.DataFree = DataFree;
    }

    public SqlServerSpaceObjectItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SqlServerSpaceObjectItem(SqlServerSpaceObjectItem source) {
        if (source.TableSchema != null) {
            this.TableSchema = new String(source.TableSchema);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.Engine != null) {
            this.Engine = new String(source.Engine);
        }
        if (source.TableStatus != null) {
            this.TableStatus = new Long(source.TableStatus);
        }
        if (source.TableRows != null) {
            this.TableRows = new Long(source.TableRows);
        }
        if (source.TotalLength != null) {
            this.TotalLength = new Float(source.TotalLength);
        }
        if (source.DataLength != null) {
            this.DataLength = new Float(source.DataLength);
        }
        if (source.IndexLength != null) {
            this.IndexLength = new Float(source.IndexLength);
        }
        if (source.LogLength != null) {
            this.LogLength = new Float(source.LogLength);
        }
        if (source.DataFree != null) {
            this.DataFree = new Float(source.DataFree);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TableSchema", this.TableSchema);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "Engine", this.Engine);
        this.setParamSimple(map, prefix + "TableStatus", this.TableStatus);
        this.setParamSimple(map, prefix + "TableRows", this.TableRows);
        this.setParamSimple(map, prefix + "TotalLength", this.TotalLength);
        this.setParamSimple(map, prefix + "DataLength", this.DataLength);
        this.setParamSimple(map, prefix + "IndexLength", this.IndexLength);
        this.setParamSimple(map, prefix + "LogLength", this.LogLength);
        this.setParamSimple(map, prefix + "DataFree", this.DataFree);

    }
}

