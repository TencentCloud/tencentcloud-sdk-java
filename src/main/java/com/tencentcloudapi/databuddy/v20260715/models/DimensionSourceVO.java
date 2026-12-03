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

public class DimensionSourceVO extends AbstractModel {

    /**
    * 绑定记录 ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 来源类型：0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * 来源表信息（SourceCategory=0 时有值），含库名/表名/catalog
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Source")
    @Expose
    private SourceVO Source;

    /**
    * 逻辑视图 ID（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
    * 逻辑视图名称（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewName")
    @Expose
    private String LogicalViewName;

    /**
    * 该来源下的维度字段名（各来源的列名可以不同）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * 该来源下的字段类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColType")
    @Expose
    private String ColType;

    /**
    * 该来源下的字段描述
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColDesc")
    @Expose
    private String ColDesc;

    /**
    * 该来源下的虚拟字段表达式；非空即虚拟字段；多来源限定同一目录，数据源/目录来源见顶层 DimensionVO 对应字段
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Expression")
    @Expose
    private String Expression;

    /**
    * 该来源下是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PartitionCol")
    @Expose
    private Boolean PartitionCol;

    /**
    * 是否主绑定：字典取值来源、旧协议单值字段（ColName、Source）的取值来源；SourceList 中恰有一条为 true
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PrimaryBinding")
    @Expose
    private Boolean PrimaryBinding;

    /**
     * Get 绑定记录 ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id 绑定记录 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 绑定记录 ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id 绑定记录 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 来源类型：0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceCategory 来源类型：0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set 来源类型：0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceCategory 来源类型：0-数据表 1-逻辑视图
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get 来源表信息（SourceCategory=0 时有值），含库名/表名/catalog
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Source 来源表信息（SourceCategory=0 时有值），含库名/表名/catalog
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SourceVO getSource() {
        return this.Source;
    }

    /**
     * Set 来源表信息（SourceCategory=0 时有值），含库名/表名/catalog
注意：此字段可能返回 null，表示取不到有效值。
     * @param Source 来源表信息（SourceCategory=0 时有值），含库名/表名/catalog
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSource(SourceVO Source) {
        this.Source = Source;
    }

    /**
     * Get 逻辑视图 ID（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewId 逻辑视图 ID（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set 逻辑视图 ID（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewId 逻辑视图 ID（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    /**
     * Get 逻辑视图名称（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewName 逻辑视图名称（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLogicalViewName() {
        return this.LogicalViewName;
    }

    /**
     * Set 逻辑视图名称（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewName 逻辑视图名称（SourceCategory=1 时有值）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewName(String LogicalViewName) {
        this.LogicalViewName = LogicalViewName;
    }

    /**
     * Get 该来源下的维度字段名（各来源的列名可以不同）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColName 该来源下的维度字段名（各来源的列名可以不同）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColName() {
        return this.ColName;
    }

    /**
     * Set 该来源下的维度字段名（各来源的列名可以不同）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColName 该来源下的维度字段名（各来源的列名可以不同）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColName(String ColName) {
        this.ColName = ColName;
    }

    /**
     * Get 该来源下的字段类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColType 该来源下的字段类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColType() {
        return this.ColType;
    }

    /**
     * Set 该来源下的字段类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColType 该来源下的字段类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColType(String ColType) {
        this.ColType = ColType;
    }

    /**
     * Get 该来源下的字段描述
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColDesc 该来源下的字段描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColDesc() {
        return this.ColDesc;
    }

    /**
     * Set 该来源下的字段描述
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColDesc 该来源下的字段描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColDesc(String ColDesc) {
        this.ColDesc = ColDesc;
    }

    /**
     * Get 该来源下的虚拟字段表达式；非空即虚拟字段；多来源限定同一目录，数据源/目录来源见顶层 DimensionVO 对应字段
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Expression 该来源下的虚拟字段表达式；非空即虚拟字段；多来源限定同一目录，数据源/目录来源见顶层 DimensionVO 对应字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExpression() {
        return this.Expression;
    }

    /**
     * Set 该来源下的虚拟字段表达式；非空即虚拟字段；多来源限定同一目录，数据源/目录来源见顶层 DimensionVO 对应字段
注意：此字段可能返回 null，表示取不到有效值。
     * @param Expression 该来源下的虚拟字段表达式；非空即虚拟字段；多来源限定同一目录，数据源/目录来源见顶层 DimensionVO 对应字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExpression(String Expression) {
        this.Expression = Expression;
    }

    /**
     * Get 该来源下是否分区字段
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PartitionCol 该来源下是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getPartitionCol() {
        return this.PartitionCol;
    }

    /**
     * Set 该来源下是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
     * @param PartitionCol 该来源下是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartitionCol(Boolean PartitionCol) {
        this.PartitionCol = PartitionCol;
    }

    /**
     * Get 是否主绑定：字典取值来源、旧协议单值字段（ColName、Source）的取值来源；SourceList 中恰有一条为 true
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PrimaryBinding 是否主绑定：字典取值来源、旧协议单值字段（ColName、Source）的取值来源；SourceList 中恰有一条为 true
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getPrimaryBinding() {
        return this.PrimaryBinding;
    }

    /**
     * Set 是否主绑定：字典取值来源、旧协议单值字段（ColName、Source）的取值来源；SourceList 中恰有一条为 true
注意：此字段可能返回 null，表示取不到有效值。
     * @param PrimaryBinding 是否主绑定：字典取值来源、旧协议单值字段（ColName、Source）的取值来源；SourceList 中恰有一条为 true
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPrimaryBinding(Boolean PrimaryBinding) {
        this.PrimaryBinding = PrimaryBinding;
    }

    public DimensionSourceVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DimensionSourceVO(DimensionSourceVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.Source != null) {
            this.Source = new SourceVO(source.Source);
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
        if (source.LogicalViewName != null) {
            this.LogicalViewName = new String(source.LogicalViewName);
        }
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.ColType != null) {
            this.ColType = new String(source.ColType);
        }
        if (source.ColDesc != null) {
            this.ColDesc = new String(source.ColDesc);
        }
        if (source.Expression != null) {
            this.Expression = new String(source.Expression);
        }
        if (source.PartitionCol != null) {
            this.PartitionCol = new Boolean(source.PartitionCol);
        }
        if (source.PrimaryBinding != null) {
            this.PrimaryBinding = new Boolean(source.PrimaryBinding);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamObj(map, prefix + "Source.", this.Source);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);
        this.setParamSimple(map, prefix + "LogicalViewName", this.LogicalViewName);
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamSimple(map, prefix + "ColType", this.ColType);
        this.setParamSimple(map, prefix + "ColDesc", this.ColDesc);
        this.setParamSimple(map, prefix + "Expression", this.Expression);
        this.setParamSimple(map, prefix + "PartitionCol", this.PartitionCol);
        this.setParamSimple(map, prefix + "PrimaryBinding", this.PrimaryBinding);

    }
}

