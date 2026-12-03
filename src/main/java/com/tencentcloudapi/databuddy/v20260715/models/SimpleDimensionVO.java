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

public class SimpleDimensionVO extends AbstractModel {

    /**
    * <p>维度ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>维度标识</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>维度标签</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>维度类型: 0-普通维度 1-时间维度 2-字典维度</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>维度描述</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>维度字段名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * <p>维度参数JSON</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TypeParam")
    @Expose
    private DimensionTypeParamVO TypeParam;

    /**
    * <p>字典编码ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * <p>来源ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * <p>来源表信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Source")
    @Expose
    private SourceVO Source;

    /**
    * <p>负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerId")
    @Expose
    private String OwnerId;

    /**
    * <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Owner")
    @Expose
    private String Owner;

    /**
    * <p>更新时间（毫秒时间戳）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>逻辑视图ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
    * <p>逻辑视图名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewName")
    @Expose
    private String LogicalViewName;

    /**
    * <p>来源类型: 0-数据表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * <p>是否有该维度的查询权限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HasColumnPermission")
    @Expose
    private Boolean HasColumnPermission;

    /**
    * 维度关联的全部来源字段（指标详情/模型详情的维度展示用），物理表和逻辑视图均支持多个、可混合
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceList")
    @Expose
    private DimensionSourceVO [] SourceList;

    /**
    * 关联来源数量（= SourceList 长度，单来源维度为 1）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceCount")
    @Expose
    private Long SourceCount;

    /**
     * Get <p>维度ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id <p>维度ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>维度ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id <p>维度ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>维度标识</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>维度标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>维度标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>维度标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>维度标签</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Label <p>维度标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>维度标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Label <p>维度标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>维度类型: 0-普通维度 1-时间维度 2-字典维度</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type <p>维度类型: 0-普通维度 1-时间维度 2-字典维度</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>维度类型: 0-普通维度 1-时间维度 2-字典维度</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type <p>维度类型: 0-普通维度 1-时间维度 2-字典维度</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>维度描述</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description <p>维度描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>维度描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description <p>维度描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>维度字段名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColName <p>维度字段名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColName() {
        return this.ColName;
    }

    /**
     * Set <p>维度字段名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColName <p>维度字段名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColName(String ColName) {
        this.ColName = ColName;
    }

    /**
     * Get <p>维度参数JSON</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TypeParam <p>维度参数JSON</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DimensionTypeParamVO getTypeParam() {
        return this.TypeParam;
    }

    /**
     * Set <p>维度参数JSON</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TypeParam <p>维度参数JSON</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTypeParam(DimensionTypeParamVO TypeParam) {
        this.TypeParam = TypeParam;
    }

    /**
     * Get <p>字典编码ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DictCodeId <p>字典编码ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set <p>字典编码ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DictCodeId <p>字典编码ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get <p>来源ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceId <p>来源ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set <p>来源ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceId <p>来源ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get <p>来源表信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Source <p>来源表信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SourceVO getSource() {
        return this.Source;
    }

    /**
     * Set <p>来源表信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Source <p>来源表信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSource(SourceVO Source) {
        this.Source = Source;
    }

    /**
     * Get <p>负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerId <p>负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerId() {
        return this.OwnerId;
    }

    /**
     * Set <p>负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerId <p>负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerId(String OwnerId) {
        this.OwnerId = OwnerId;
    }

    /**
     * Get <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Owner <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwner() {
        return this.Owner;
    }

    /**
     * Set <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Owner <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwner(String Owner) {
        this.Owner = Owner;
    }

    /**
     * Get <p>更新时间（毫秒时间戳）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateTime <p>更新时间（毫秒时间戳）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间（毫秒时间戳）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateTime <p>更新时间（毫秒时间戳）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>逻辑视图ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewId <p>逻辑视图ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set <p>逻辑视图ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewId <p>逻辑视图ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    /**
     * Get <p>逻辑视图名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewName <p>逻辑视图名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLogicalViewName() {
        return this.LogicalViewName;
    }

    /**
     * Set <p>逻辑视图名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewName <p>逻辑视图名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewName(String LogicalViewName) {
        this.LogicalViewName = LogicalViewName;
    }

    /**
     * Get <p>来源类型: 0-数据表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceCategory <p>来源类型: 0-数据表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set <p>来源类型: 0-数据表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceCategory <p>来源类型: 0-数据表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get <p>是否有该维度的查询权限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HasColumnPermission <p>是否有该维度的查询权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHasColumnPermission() {
        return this.HasColumnPermission;
    }

    /**
     * Set <p>是否有该维度的查询权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HasColumnPermission <p>是否有该维度的查询权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHasColumnPermission(Boolean HasColumnPermission) {
        this.HasColumnPermission = HasColumnPermission;
    }

    /**
     * Get 维度关联的全部来源字段（指标详情/模型详情的维度展示用），物理表和逻辑视图均支持多个、可混合
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceList 维度关联的全部来源字段（指标详情/模型详情的维度展示用），物理表和逻辑视图均支持多个、可混合
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DimensionSourceVO [] getSourceList() {
        return this.SourceList;
    }

    /**
     * Set 维度关联的全部来源字段（指标详情/模型详情的维度展示用），物理表和逻辑视图均支持多个、可混合
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceList 维度关联的全部来源字段（指标详情/模型详情的维度展示用），物理表和逻辑视图均支持多个、可混合
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceList(DimensionSourceVO [] SourceList) {
        this.SourceList = SourceList;
    }

    /**
     * Get 关联来源数量（= SourceList 长度，单来源维度为 1）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceCount 关联来源数量（= SourceList 长度，单来源维度为 1）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSourceCount() {
        return this.SourceCount;
    }

    /**
     * Set 关联来源数量（= SourceList 长度，单来源维度为 1）
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceCount 关联来源数量（= SourceList 长度，单来源维度为 1）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceCount(Long SourceCount) {
        this.SourceCount = SourceCount;
    }

    public SimpleDimensionVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SimpleDimensionVO(SimpleDimensionVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.TypeParam != null) {
            this.TypeParam = new DimensionTypeParamVO(source.TypeParam);
        }
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.Source != null) {
            this.Source = new SourceVO(source.Source);
        }
        if (source.OwnerId != null) {
            this.OwnerId = new String(source.OwnerId);
        }
        if (source.Owner != null) {
            this.Owner = new String(source.Owner);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
        if (source.LogicalViewName != null) {
            this.LogicalViewName = new String(source.LogicalViewName);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.HasColumnPermission != null) {
            this.HasColumnPermission = new Boolean(source.HasColumnPermission);
        }
        if (source.SourceList != null) {
            this.SourceList = new DimensionSourceVO[source.SourceList.length];
            for (int i = 0; i < source.SourceList.length; i++) {
                this.SourceList[i] = new DimensionSourceVO(source.SourceList[i]);
            }
        }
        if (source.SourceCount != null) {
            this.SourceCount = new Long(source.SourceCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamObj(map, prefix + "TypeParam.", this.TypeParam);
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamObj(map, prefix + "Source.", this.Source);
        this.setParamSimple(map, prefix + "OwnerId", this.OwnerId);
        this.setParamSimple(map, prefix + "Owner", this.Owner);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);
        this.setParamSimple(map, prefix + "LogicalViewName", this.LogicalViewName);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamSimple(map, prefix + "HasColumnPermission", this.HasColumnPermission);
        this.setParamArrayObj(map, prefix + "SourceList.", this.SourceList);
        this.setParamSimple(map, prefix + "SourceCount", this.SourceCount);

    }
}

