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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ObjectiveMetric extends AbstractModel {

    /**
    * 数据集文件路径
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasetFilepath")
    @Expose
    private String DatasetFilepath;

    /**
    * 指标名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 指标值
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
    * 客观评测集
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSuite")
    @Expose
    private String EvaluationSuite;

    /**
    * 指标单位
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
     * Get 数据集文件路径
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasetFilepath 数据集文件路径
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasetFilepath() {
        return this.DatasetFilepath;
    }

    /**
     * Set 数据集文件路径
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasetFilepath 数据集文件路径
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasetFilepath(String DatasetFilepath) {
        this.DatasetFilepath = DatasetFilepath;
    }

    /**
     * Get 指标名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name 指标名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 指标名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name 指标名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 指标值
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Value 指标值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set 指标值
注意：此字段可能返回 null，表示取不到有效值。
     * @param Value 指标值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    /**
     * Get 客观评测集
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSuite 客观评测集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEvaluationSuite() {
        return this.EvaluationSuite;
    }

    /**
     * Set 客观评测集
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSuite 客观评测集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSuite(String EvaluationSuite) {
        this.EvaluationSuite = EvaluationSuite;
    }

    /**
     * Get 指标单位
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Unit 指标单位
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set 指标单位
注意：此字段可能返回 null，表示取不到有效值。
     * @param Unit 指标单位
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    public ObjectiveMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObjectiveMetric(ObjectiveMetric source) {
        if (source.DatasetFilepath != null) {
            this.DatasetFilepath = new String(source.DatasetFilepath);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
        if (source.EvaluationSuite != null) {
            this.EvaluationSuite = new String(source.EvaluationSuite);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasetFilepath", this.DatasetFilepath);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "EvaluationSuite", this.EvaluationSuite);
        this.setParamSimple(map, prefix + "Unit", this.Unit);

    }
}

