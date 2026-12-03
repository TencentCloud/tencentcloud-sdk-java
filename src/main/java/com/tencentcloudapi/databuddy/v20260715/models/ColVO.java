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

public class ColVO extends AbstractModel {

    /**
    * 字段名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * 字段属性类型: 0-DIMENSION 1-MEASURE
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColAttributeType")
    @Expose
    private Long ColAttributeType;

    /**
    * 字段类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColType")
    @Expose
    private String ColType;

    /**
    * 字段描述
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColDesc")
    @Expose
    private String ColDesc;

    /**
    * 是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PartitionCol")
    @Expose
    private Boolean PartitionCol;

    /**
    * 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * 字典表中文名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DictCodeName")
    @Expose
    private String DictCodeName;

    /**
    * 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimePrecision")
    @Expose
    private Long TimePrecision;

    /**
    * 关联维度标识
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DimensionName")
    @Expose
    private String DimensionName;

    /**
    * 关联维度名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DimensionLabel")
    @Expose
    private String DimensionLabel;

    /**
    * 是否选中
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Selected")
    @Expose
    private Boolean Selected;

    /**
    * 是否表达式字段
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsExpression")
    @Expose
    private Boolean IsExpression;

    /**
    * 表达式
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Expression")
    @Expose
    private String Expression;

    /**
    * 表达式字段ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExpressionId")
    @Expose
    private String ExpressionId;

    /**
     * Get 字段名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColName 字段名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColName() {
        return this.ColName;
    }

    /**
     * Set 字段名
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColName 字段名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColName(String ColName) {
        this.ColName = ColName;
    }

    /**
     * Get 字段属性类型: 0-DIMENSION 1-MEASURE
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColAttributeType 字段属性类型: 0-DIMENSION 1-MEASURE
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getColAttributeType() {
        return this.ColAttributeType;
    }

    /**
     * Set 字段属性类型: 0-DIMENSION 1-MEASURE
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColAttributeType 字段属性类型: 0-DIMENSION 1-MEASURE
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColAttributeType(Long ColAttributeType) {
        this.ColAttributeType = ColAttributeType;
    }

    /**
     * Get 字段类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColType 字段类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColType() {
        return this.ColType;
    }

    /**
     * Set 字段类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColType 字段类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColType(String ColType) {
        this.ColType = ColType;
    }

    /**
     * Get 字段描述
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColDesc 字段描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColDesc() {
        return this.ColDesc;
    }

    /**
     * Set 字段描述
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColDesc 字段描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColDesc(String ColDesc) {
        this.ColDesc = ColDesc;
    }

    /**
     * Get 是否分区字段
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PartitionCol 是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getPartitionCol() {
        return this.PartitionCol;
    }

    /**
     * Set 是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
     * @param PartitionCol 是否分区字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartitionCol(Boolean PartitionCol) {
        this.PartitionCol = PartitionCol;
    }

    /**
     * Get 字典表ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DictCodeId 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param DictCodeId 字典表ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get 字典表中文名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DictCodeName 字典表中文名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDictCodeName() {
        return this.DictCodeName;
    }

    /**
     * Set 字典表中文名
注意：此字段可能返回 null，表示取不到有效值。
     * @param DictCodeName 字典表中文名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDictCodeName(String DictCodeName) {
        this.DictCodeName = DictCodeName;
    }

    /**
     * Get 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimePrecision 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimePrecision() {
        return this.TimePrecision;
    }

    /**
     * Set 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimePrecision 时间精度: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimePrecision(Long TimePrecision) {
        this.TimePrecision = TimePrecision;
    }

    /**
     * Get 关联维度标识
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DimensionName 关联维度标识
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDimensionName() {
        return this.DimensionName;
    }

    /**
     * Set 关联维度标识
注意：此字段可能返回 null，表示取不到有效值。
     * @param DimensionName 关联维度标识
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDimensionName(String DimensionName) {
        this.DimensionName = DimensionName;
    }

    /**
     * Get 关联维度名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DimensionLabel 关联维度名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDimensionLabel() {
        return this.DimensionLabel;
    }

    /**
     * Set 关联维度名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param DimensionLabel 关联维度名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDimensionLabel(String DimensionLabel) {
        this.DimensionLabel = DimensionLabel;
    }

    /**
     * Get 是否选中
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Selected 是否选中
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getSelected() {
        return this.Selected;
    }

    /**
     * Set 是否选中
注意：此字段可能返回 null，表示取不到有效值。
     * @param Selected 是否选中
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSelected(Boolean Selected) {
        this.Selected = Selected;
    }

    /**
     * Get 是否表达式字段
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsExpression 是否表达式字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsExpression() {
        return this.IsExpression;
    }

    /**
     * Set 是否表达式字段
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsExpression 是否表达式字段
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsExpression(Boolean IsExpression) {
        this.IsExpression = IsExpression;
    }

    /**
     * Get 表达式
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Expression 表达式
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExpression() {
        return this.Expression;
    }

    /**
     * Set 表达式
注意：此字段可能返回 null，表示取不到有效值。
     * @param Expression 表达式
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExpression(String Expression) {
        this.Expression = Expression;
    }

    /**
     * Get 表达式字段ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExpressionId 表达式字段ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExpressionId() {
        return this.ExpressionId;
    }

    /**
     * Set 表达式字段ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExpressionId 表达式字段ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExpressionId(String ExpressionId) {
        this.ExpressionId = ExpressionId;
    }

    public ColVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ColVO(ColVO source) {
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.ColAttributeType != null) {
            this.ColAttributeType = new Long(source.ColAttributeType);
        }
        if (source.ColType != null) {
            this.ColType = new String(source.ColType);
        }
        if (source.ColDesc != null) {
            this.ColDesc = new String(source.ColDesc);
        }
        if (source.PartitionCol != null) {
            this.PartitionCol = new Boolean(source.PartitionCol);
        }
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.DictCodeName != null) {
            this.DictCodeName = new String(source.DictCodeName);
        }
        if (source.TimePrecision != null) {
            this.TimePrecision = new Long(source.TimePrecision);
        }
        if (source.DimensionName != null) {
            this.DimensionName = new String(source.DimensionName);
        }
        if (source.DimensionLabel != null) {
            this.DimensionLabel = new String(source.DimensionLabel);
        }
        if (source.Selected != null) {
            this.Selected = new Boolean(source.Selected);
        }
        if (source.IsExpression != null) {
            this.IsExpression = new Boolean(source.IsExpression);
        }
        if (source.Expression != null) {
            this.Expression = new String(source.Expression);
        }
        if (source.ExpressionId != null) {
            this.ExpressionId = new String(source.ExpressionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamSimple(map, prefix + "ColAttributeType", this.ColAttributeType);
        this.setParamSimple(map, prefix + "ColType", this.ColType);
        this.setParamSimple(map, prefix + "ColDesc", this.ColDesc);
        this.setParamSimple(map, prefix + "PartitionCol", this.PartitionCol);
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamSimple(map, prefix + "DictCodeName", this.DictCodeName);
        this.setParamSimple(map, prefix + "TimePrecision", this.TimePrecision);
        this.setParamSimple(map, prefix + "DimensionName", this.DimensionName);
        this.setParamSimple(map, prefix + "DimensionLabel", this.DimensionLabel);
        this.setParamSimple(map, prefix + "Selected", this.Selected);
        this.setParamSimple(map, prefix + "IsExpression", this.IsExpression);
        this.setParamSimple(map, prefix + "Expression", this.Expression);
        this.setParamSimple(map, prefix + "ExpressionId", this.ExpressionId);

    }
}

