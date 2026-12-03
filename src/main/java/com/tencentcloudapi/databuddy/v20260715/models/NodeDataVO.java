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

public class NodeDataVO extends AbstractModel {

    /**
    * 数据源ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceId")
    @Expose
    private String DatasourceId;

    /**
    * 数据源名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceName")
    @Expose
    private String DatasourceName;

    /**
    * 数据目录名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * 库ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * 库名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseName")
    @Expose
    private String DatabaseName;

    /**
    * 表ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableId")
    @Expose
    private String TableId;

    /**
    * 表名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * 表中文名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableNameCn")
    @Expose
    private String TableNameCn;

    /**
    * 表描述
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableDesc")
    @Expose
    private String TableDesc;

    /**
    * 表类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableType")
    @Expose
    private String TableType;

    /**
    * 是否主表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MainNode")
    @Expose
    private Boolean MainNode;

    /**
    * 字段列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColList")
    @Expose
    private ColVO [] ColList;

    /**
    * 表达式列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExpressionList")
    @Expose
    private ExpressionVO [] ExpressionList;

    /**
    * 接入类型: 0-PLATFORM
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AccessType")
    @Expose
    private Long AccessType;

    /**
    * 来源类型: 0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * 逻辑视图ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
     * Get 数据源ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceId 数据源ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasourceId() {
        return this.DatasourceId;
    }

    /**
     * Set 数据源ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceId 数据源ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceId(String DatasourceId) {
        this.DatasourceId = DatasourceId;
    }

    /**
     * Get 数据源名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceName 数据源名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasourceName() {
        return this.DatasourceName;
    }

    /**
     * Set 数据源名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceName 数据源名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceName(String DatasourceName) {
        this.DatasourceName = DatasourceName;
    }

    /**
     * Get 数据目录名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CatalogName 数据目录名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set 数据目录名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param CatalogName 数据目录名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get 库ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseId 库ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set 库ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseId 库ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get 库名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseName 库名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseName() {
        return this.DatabaseName;
    }

    /**
     * Set 库名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseName 库名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseName(String DatabaseName) {
        this.DatabaseName = DatabaseName;
    }

    /**
     * Get 表ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableId 表ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableId() {
        return this.TableId;
    }

    /**
     * Set 表ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableId 表ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableId(String TableId) {
        this.TableId = TableId;
    }

    /**
     * Get 表名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableName 表名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set 表名
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableName 表名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get 表中文名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableNameCn 表中文名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableNameCn() {
        return this.TableNameCn;
    }

    /**
     * Set 表中文名
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableNameCn 表中文名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableNameCn(String TableNameCn) {
        this.TableNameCn = TableNameCn;
    }

    /**
     * Get 表描述
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableDesc 表描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableDesc() {
        return this.TableDesc;
    }

    /**
     * Set 表描述
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableDesc 表描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableDesc(String TableDesc) {
        this.TableDesc = TableDesc;
    }

    /**
     * Get 表类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableType 表类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableType() {
        return this.TableType;
    }

    /**
     * Set 表类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableType 表类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableType(String TableType) {
        this.TableType = TableType;
    }

    /**
     * Get 是否主表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MainNode 是否主表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getMainNode() {
        return this.MainNode;
    }

    /**
     * Set 是否主表
注意：此字段可能返回 null，表示取不到有效值。
     * @param MainNode 是否主表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMainNode(Boolean MainNode) {
        this.MainNode = MainNode;
    }

    /**
     * Get 字段列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColList 字段列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ColVO [] getColList() {
        return this.ColList;
    }

    /**
     * Set 字段列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColList 字段列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColList(ColVO [] ColList) {
        this.ColList = ColList;
    }

    /**
     * Get 表达式列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExpressionList 表达式列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ExpressionVO [] getExpressionList() {
        return this.ExpressionList;
    }

    /**
     * Set 表达式列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExpressionList 表达式列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExpressionList(ExpressionVO [] ExpressionList) {
        this.ExpressionList = ExpressionList;
    }

    /**
     * Get 接入类型: 0-PLATFORM
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AccessType 接入类型: 0-PLATFORM
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAccessType() {
        return this.AccessType;
    }

    /**
     * Set 接入类型: 0-PLATFORM
注意：此字段可能返回 null，表示取不到有效值。
     * @param AccessType 接入类型: 0-PLATFORM
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAccessType(Long AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get 来源类型: 0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceCategory 来源类型: 0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set 来源类型: 0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceCategory 来源类型: 0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get 逻辑视图ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewId 逻辑视图ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set 逻辑视图ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewId 逻辑视图ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    public NodeDataVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NodeDataVO(NodeDataVO source) {
        if (source.DatasourceId != null) {
            this.DatasourceId = new String(source.DatasourceId);
        }
        if (source.DatasourceName != null) {
            this.DatasourceName = new String(source.DatasourceName);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.DatabaseName != null) {
            this.DatabaseName = new String(source.DatabaseName);
        }
        if (source.TableId != null) {
            this.TableId = new String(source.TableId);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.TableNameCn != null) {
            this.TableNameCn = new String(source.TableNameCn);
        }
        if (source.TableDesc != null) {
            this.TableDesc = new String(source.TableDesc);
        }
        if (source.TableType != null) {
            this.TableType = new String(source.TableType);
        }
        if (source.MainNode != null) {
            this.MainNode = new Boolean(source.MainNode);
        }
        if (source.ColList != null) {
            this.ColList = new ColVO[source.ColList.length];
            for (int i = 0; i < source.ColList.length; i++) {
                this.ColList[i] = new ColVO(source.ColList[i]);
            }
        }
        if (source.ExpressionList != null) {
            this.ExpressionList = new ExpressionVO[source.ExpressionList.length];
            for (int i = 0; i < source.ExpressionList.length; i++) {
                this.ExpressionList[i] = new ExpressionVO(source.ExpressionList[i]);
            }
        }
        if (source.AccessType != null) {
            this.AccessType = new Long(source.AccessType);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasourceId", this.DatasourceId);
        this.setParamSimple(map, prefix + "DatasourceName", this.DatasourceName);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "DatabaseName", this.DatabaseName);
        this.setParamSimple(map, prefix + "TableId", this.TableId);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "TableNameCn", this.TableNameCn);
        this.setParamSimple(map, prefix + "TableDesc", this.TableDesc);
        this.setParamSimple(map, prefix + "TableType", this.TableType);
        this.setParamSimple(map, prefix + "MainNode", this.MainNode);
        this.setParamArrayObj(map, prefix + "ColList.", this.ColList);
        this.setParamArrayObj(map, prefix + "ExpressionList.", this.ExpressionList);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);

    }
}

