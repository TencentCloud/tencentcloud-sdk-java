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
package com.tencentcloudapi.dlc.v20210125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TableResponseInfo extends AbstractModel {

    /**
    * <p>数据表基本信息。</p>
    */
    @SerializedName("TableBaseInfo")
    @Expose
    private TableBaseInfo TableBaseInfo;

    /**
    * <p>数据表列信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Columns")
    @Expose
    private Column [] Columns;

    /**
    * <p>数据表分块信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Partitions")
    @Expose
    private Partition [] Partitions;

    /**
    * <p>数据存储路径。</p>
    */
    @SerializedName("Location")
    @Expose
    private String Location;

    /**
    * <p>数据表属性信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Properties")
    @Expose
    private Property [] Properties;

    /**
    * <p>数据表更新时间, 单位: ms。</p>
    */
    @SerializedName("ModifiedTime")
    @Expose
    private String ModifiedTime;

    /**
    * <p>数据表创建时间,单位: ms。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>数据格式。</p>
    */
    @SerializedName("InputFormat")
    @Expose
    private String InputFormat;

    /**
    * <p>数据表存储大小（单位：Byte）</p>
    */
    @SerializedName("StorageSize")
    @Expose
    private Long StorageSize;

    /**
    * <p>数据表行数</p>
    */
    @SerializedName("RecordCount")
    @Expose
    private Long RecordCount;

    /**
    * <p>xxxx</p>
    */
    @SerializedName("MapMaterializedViewName")
    @Expose
    private String MapMaterializedViewName;

    /**
    * <p>访问热点</p>
    */
    @SerializedName("HeatValue")
    @Expose
    private Long HeatValue;

    /**
    * <p>InputFormat的缩写</p>
    */
    @SerializedName("InputFormatShort")
    @Expose
    private String InputFormatShort;

    /**
     * Get <p>数据表基本信息。</p> 
     * @return TableBaseInfo <p>数据表基本信息。</p>
     */
    public TableBaseInfo getTableBaseInfo() {
        return this.TableBaseInfo;
    }

    /**
     * Set <p>数据表基本信息。</p>
     * @param TableBaseInfo <p>数据表基本信息。</p>
     */
    public void setTableBaseInfo(TableBaseInfo TableBaseInfo) {
        this.TableBaseInfo = TableBaseInfo;
    }

    /**
     * Get <p>数据表列信息。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Columns <p>数据表列信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Column [] getColumns() {
        return this.Columns;
    }

    /**
     * Set <p>数据表列信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Columns <p>数据表列信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColumns(Column [] Columns) {
        this.Columns = Columns;
    }

    /**
     * Get <p>数据表分块信息。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Partitions <p>数据表分块信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Partition [] getPartitions() {
        return this.Partitions;
    }

    /**
     * Set <p>数据表分块信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Partitions <p>数据表分块信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartitions(Partition [] Partitions) {
        this.Partitions = Partitions;
    }

    /**
     * Get <p>数据存储路径。</p> 
     * @return Location <p>数据存储路径。</p>
     */
    public String getLocation() {
        return this.Location;
    }

    /**
     * Set <p>数据存储路径。</p>
     * @param Location <p>数据存储路径。</p>
     */
    public void setLocation(String Location) {
        this.Location = Location;
    }

    /**
     * Get <p>数据表属性信息。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Properties <p>数据表属性信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Property [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>数据表属性信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Properties <p>数据表属性信息。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProperties(Property [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>数据表更新时间, 单位: ms。</p> 
     * @return ModifiedTime <p>数据表更新时间, 单位: ms。</p>
     */
    public String getModifiedTime() {
        return this.ModifiedTime;
    }

    /**
     * Set <p>数据表更新时间, 单位: ms。</p>
     * @param ModifiedTime <p>数据表更新时间, 单位: ms。</p>
     */
    public void setModifiedTime(String ModifiedTime) {
        this.ModifiedTime = ModifiedTime;
    }

    /**
     * Get <p>数据表创建时间,单位: ms。</p> 
     * @return CreateTime <p>数据表创建时间,单位: ms。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>数据表创建时间,单位: ms。</p>
     * @param CreateTime <p>数据表创建时间,单位: ms。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>数据格式。</p> 
     * @return InputFormat <p>数据格式。</p>
     */
    public String getInputFormat() {
        return this.InputFormat;
    }

    /**
     * Set <p>数据格式。</p>
     * @param InputFormat <p>数据格式。</p>
     */
    public void setInputFormat(String InputFormat) {
        this.InputFormat = InputFormat;
    }

    /**
     * Get <p>数据表存储大小（单位：Byte）</p> 
     * @return StorageSize <p>数据表存储大小（单位：Byte）</p>
     */
    public Long getStorageSize() {
        return this.StorageSize;
    }

    /**
     * Set <p>数据表存储大小（单位：Byte）</p>
     * @param StorageSize <p>数据表存储大小（单位：Byte）</p>
     */
    public void setStorageSize(Long StorageSize) {
        this.StorageSize = StorageSize;
    }

    /**
     * Get <p>数据表行数</p> 
     * @return RecordCount <p>数据表行数</p>
     */
    public Long getRecordCount() {
        return this.RecordCount;
    }

    /**
     * Set <p>数据表行数</p>
     * @param RecordCount <p>数据表行数</p>
     */
    public void setRecordCount(Long RecordCount) {
        this.RecordCount = RecordCount;
    }

    /**
     * Get <p>xxxx</p> 
     * @return MapMaterializedViewName <p>xxxx</p>
     */
    public String getMapMaterializedViewName() {
        return this.MapMaterializedViewName;
    }

    /**
     * Set <p>xxxx</p>
     * @param MapMaterializedViewName <p>xxxx</p>
     */
    public void setMapMaterializedViewName(String MapMaterializedViewName) {
        this.MapMaterializedViewName = MapMaterializedViewName;
    }

    /**
     * Get <p>访问热点</p> 
     * @return HeatValue <p>访问热点</p>
     */
    public Long getHeatValue() {
        return this.HeatValue;
    }

    /**
     * Set <p>访问热点</p>
     * @param HeatValue <p>访问热点</p>
     */
    public void setHeatValue(Long HeatValue) {
        this.HeatValue = HeatValue;
    }

    /**
     * Get <p>InputFormat的缩写</p> 
     * @return InputFormatShort <p>InputFormat的缩写</p>
     */
    public String getInputFormatShort() {
        return this.InputFormatShort;
    }

    /**
     * Set <p>InputFormat的缩写</p>
     * @param InputFormatShort <p>InputFormat的缩写</p>
     */
    public void setInputFormatShort(String InputFormatShort) {
        this.InputFormatShort = InputFormatShort;
    }

    public TableResponseInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TableResponseInfo(TableResponseInfo source) {
        if (source.TableBaseInfo != null) {
            this.TableBaseInfo = new TableBaseInfo(source.TableBaseInfo);
        }
        if (source.Columns != null) {
            this.Columns = new Column[source.Columns.length];
            for (int i = 0; i < source.Columns.length; i++) {
                this.Columns[i] = new Column(source.Columns[i]);
            }
        }
        if (source.Partitions != null) {
            this.Partitions = new Partition[source.Partitions.length];
            for (int i = 0; i < source.Partitions.length; i++) {
                this.Partitions[i] = new Partition(source.Partitions[i]);
            }
        }
        if (source.Location != null) {
            this.Location = new String(source.Location);
        }
        if (source.Properties != null) {
            this.Properties = new Property[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new Property(source.Properties[i]);
            }
        }
        if (source.ModifiedTime != null) {
            this.ModifiedTime = new String(source.ModifiedTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.InputFormat != null) {
            this.InputFormat = new String(source.InputFormat);
        }
        if (source.StorageSize != null) {
            this.StorageSize = new Long(source.StorageSize);
        }
        if (source.RecordCount != null) {
            this.RecordCount = new Long(source.RecordCount);
        }
        if (source.MapMaterializedViewName != null) {
            this.MapMaterializedViewName = new String(source.MapMaterializedViewName);
        }
        if (source.HeatValue != null) {
            this.HeatValue = new Long(source.HeatValue);
        }
        if (source.InputFormatShort != null) {
            this.InputFormatShort = new String(source.InputFormatShort);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "TableBaseInfo.", this.TableBaseInfo);
        this.setParamArrayObj(map, prefix + "Columns.", this.Columns);
        this.setParamArrayObj(map, prefix + "Partitions.", this.Partitions);
        this.setParamSimple(map, prefix + "Location", this.Location);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamSimple(map, prefix + "ModifiedTime", this.ModifiedTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "InputFormat", this.InputFormat);
        this.setParamSimple(map, prefix + "StorageSize", this.StorageSize);
        this.setParamSimple(map, prefix + "RecordCount", this.RecordCount);
        this.setParamSimple(map, prefix + "MapMaterializedViewName", this.MapMaterializedViewName);
        this.setParamSimple(map, prefix + "HeatValue", this.HeatValue);
        this.setParamSimple(map, prefix + "InputFormatShort", this.InputFormatShort);

    }
}

