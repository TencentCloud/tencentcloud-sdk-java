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

public class SimpleMetricVO extends AbstractModel {

    /**
    * 指标ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 指标英文名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 指标标签
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * 指标业务口径
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 指标技术口径
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CalculateDescription")
    @Expose
    private String CalculateDescription;

    /**
    * 指标备注
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Note")
    @Expose
    private String Note;

    /**
    * 指标等级: 0-未定义 1-T1 2-T2 3-T3
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetricLevel")
    @Expose
    private Long MetricLevel;

    /**
    * 指标类型: 0-简单指标 1-派生指标 2-转化指标 3-比例指标 4-累积指标等
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * 技术负责人ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DevelopOwnerId")
    @Expose
    private String DevelopOwnerId;

    /**
    * 技术负责人名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DevelopOwnerName")
    @Expose
    private String DevelopOwnerName;

    /**
    * 业务负责人ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BusinessOwnerId")
    @Expose
    private String BusinessOwnerId;

    /**
    * 业务负责人名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BusinessOwnerName")
    @Expose
    private String BusinessOwnerName;

    /**
    * 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetadataStatus")
    @Expose
    private Long MetadataStatus;

    /**
    * 指标首字母索引
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Index")
    @Expose
    private String Index;

    /**
    * 偏移窗口
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OffsetWindow")
    @Expose
    private OffsetWindowVO OffsetWindow;

    /**
    * 指标过滤条件
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Filter")
    @Expose
    private String Filter;

    /**
    * 来源ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * 依赖指标SourceId列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RelatedSourceIdList")
    @Expose
    private String [] RelatedSourceIdList;

    /**
    * <p>逻辑视图 ID（与 SourceId 二选一，SourceCategory=1 时有值）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
    * <p>来源类型：0-数据源表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * <p>依赖的简单指标的 LogicalViewId 列表（仅衍生指标有值，与 RelatedSourceIdList 互补：衍生指标可同时依赖数据表指标和逻辑视图指标，前端需两个列表都读取才能拿到完整的依赖来源集合）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RelatedLogicalViewIdList")
    @Expose
    private String [] RelatedLogicalViewIdList;

    /**
     * Get 指标ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id 指标ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 指标ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id 指标ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 指标英文名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name 指标英文名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 指标英文名
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name 指标英文名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 指标标签
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Label 指标标签
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set 指标标签
注意：此字段可能返回 null，表示取不到有效值。
     * @param Label 指标标签
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get 指标业务口径
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description 指标业务口径
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 指标业务口径
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description 指标业务口径
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 指标技术口径
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CalculateDescription 指标技术口径
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCalculateDescription() {
        return this.CalculateDescription;
    }

    /**
     * Set 指标技术口径
注意：此字段可能返回 null，表示取不到有效值。
     * @param CalculateDescription 指标技术口径
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCalculateDescription(String CalculateDescription) {
        this.CalculateDescription = CalculateDescription;
    }

    /**
     * Get 指标备注
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Note 指标备注
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNote() {
        return this.Note;
    }

    /**
     * Set 指标备注
注意：此字段可能返回 null，表示取不到有效值。
     * @param Note 指标备注
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNote(String Note) {
        this.Note = Note;
    }

    /**
     * Get 指标等级: 0-未定义 1-T1 2-T2 3-T3
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetricLevel 指标等级: 0-未定义 1-T1 2-T2 3-T3
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMetricLevel() {
        return this.MetricLevel;
    }

    /**
     * Set 指标等级: 0-未定义 1-T1 2-T2 3-T3
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetricLevel 指标等级: 0-未定义 1-T1 2-T2 3-T3
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetricLevel(Long MetricLevel) {
        this.MetricLevel = MetricLevel;
    }

    /**
     * Get 指标类型: 0-简单指标 1-派生指标 2-转化指标 3-比例指标 4-累积指标等
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type 指标类型: 0-简单指标 1-派生指标 2-转化指标 3-比例指标 4-累积指标等
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set 指标类型: 0-简单指标 1-派生指标 2-转化指标 3-比例指标 4-累积指标等
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type 指标类型: 0-简单指标 1-派生指标 2-转化指标 3-比例指标 4-累积指标等
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get 技术负责人ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DevelopOwnerId 技术负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDevelopOwnerId() {
        return this.DevelopOwnerId;
    }

    /**
     * Set 技术负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param DevelopOwnerId 技术负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDevelopOwnerId(String DevelopOwnerId) {
        this.DevelopOwnerId = DevelopOwnerId;
    }

    /**
     * Get 技术负责人名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DevelopOwnerName 技术负责人名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDevelopOwnerName() {
        return this.DevelopOwnerName;
    }

    /**
     * Set 技术负责人名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param DevelopOwnerName 技术负责人名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDevelopOwnerName(String DevelopOwnerName) {
        this.DevelopOwnerName = DevelopOwnerName;
    }

    /**
     * Get 业务负责人ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BusinessOwnerId 业务负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBusinessOwnerId() {
        return this.BusinessOwnerId;
    }

    /**
     * Set 业务负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param BusinessOwnerId 业务负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBusinessOwnerId(String BusinessOwnerId) {
        this.BusinessOwnerId = BusinessOwnerId;
    }

    /**
     * Get 业务负责人名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BusinessOwnerName 业务负责人名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBusinessOwnerName() {
        return this.BusinessOwnerName;
    }

    /**
     * Set 业务负责人名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param BusinessOwnerName 业务负责人名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBusinessOwnerName(String BusinessOwnerName) {
        this.BusinessOwnerName = BusinessOwnerName;
    }

    /**
     * Get 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetadataStatus 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMetadataStatus() {
        return this.MetadataStatus;
    }

    /**
     * Set 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetadataStatus 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetadataStatus(Long MetadataStatus) {
        this.MetadataStatus = MetadataStatus;
    }

    /**
     * Get 指标首字母索引
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Index 指标首字母索引
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIndex() {
        return this.Index;
    }

    /**
     * Set 指标首字母索引
注意：此字段可能返回 null，表示取不到有效值。
     * @param Index 指标首字母索引
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIndex(String Index) {
        this.Index = Index;
    }

    /**
     * Get 偏移窗口
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OffsetWindow 偏移窗口
注意：此字段可能返回 null，表示取不到有效值。
     */
    public OffsetWindowVO getOffsetWindow() {
        return this.OffsetWindow;
    }

    /**
     * Set 偏移窗口
注意：此字段可能返回 null，表示取不到有效值。
     * @param OffsetWindow 偏移窗口
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOffsetWindow(OffsetWindowVO OffsetWindow) {
        this.OffsetWindow = OffsetWindow;
    }

    /**
     * Get 指标过滤条件
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Filter 指标过滤条件
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFilter() {
        return this.Filter;
    }

    /**
     * Set 指标过滤条件
注意：此字段可能返回 null，表示取不到有效值。
     * @param Filter 指标过滤条件
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFilter(String Filter) {
        this.Filter = Filter;
    }

    /**
     * Get 来源ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceId 来源ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set 来源ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceId 来源ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get 依赖指标SourceId列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RelatedSourceIdList 依赖指标SourceId列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getRelatedSourceIdList() {
        return this.RelatedSourceIdList;
    }

    /**
     * Set 依赖指标SourceId列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param RelatedSourceIdList 依赖指标SourceId列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRelatedSourceIdList(String [] RelatedSourceIdList) {
        this.RelatedSourceIdList = RelatedSourceIdList;
    }

    /**
     * Get <p>逻辑视图 ID（与 SourceId 二选一，SourceCategory=1 时有值）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewId <p>逻辑视图 ID（与 SourceId 二选一，SourceCategory=1 时有值）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set <p>逻辑视图 ID（与 SourceId 二选一，SourceCategory=1 时有值）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewId <p>逻辑视图 ID（与 SourceId 二选一，SourceCategory=1 时有值）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    /**
     * Get <p>来源类型：0-数据源表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceCategory <p>来源类型：0-数据源表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set <p>来源类型：0-数据源表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceCategory <p>来源类型：0-数据源表 1-逻辑视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get <p>依赖的简单指标的 LogicalViewId 列表（仅衍生指标有值，与 RelatedSourceIdList 互补：衍生指标可同时依赖数据表指标和逻辑视图指标，前端需两个列表都读取才能拿到完整的依赖来源集合）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RelatedLogicalViewIdList <p>依赖的简单指标的 LogicalViewId 列表（仅衍生指标有值，与 RelatedSourceIdList 互补：衍生指标可同时依赖数据表指标和逻辑视图指标，前端需两个列表都读取才能拿到完整的依赖来源集合）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getRelatedLogicalViewIdList() {
        return this.RelatedLogicalViewIdList;
    }

    /**
     * Set <p>依赖的简单指标的 LogicalViewId 列表（仅衍生指标有值，与 RelatedSourceIdList 互补：衍生指标可同时依赖数据表指标和逻辑视图指标，前端需两个列表都读取才能拿到完整的依赖来源集合）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RelatedLogicalViewIdList <p>依赖的简单指标的 LogicalViewId 列表（仅衍生指标有值，与 RelatedSourceIdList 互补：衍生指标可同时依赖数据表指标和逻辑视图指标，前端需两个列表都读取才能拿到完整的依赖来源集合）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRelatedLogicalViewIdList(String [] RelatedLogicalViewIdList) {
        this.RelatedLogicalViewIdList = RelatedLogicalViewIdList;
    }

    public SimpleMetricVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SimpleMetricVO(SimpleMetricVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CalculateDescription != null) {
            this.CalculateDescription = new String(source.CalculateDescription);
        }
        if (source.Note != null) {
            this.Note = new String(source.Note);
        }
        if (source.MetricLevel != null) {
            this.MetricLevel = new Long(source.MetricLevel);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.DevelopOwnerId != null) {
            this.DevelopOwnerId = new String(source.DevelopOwnerId);
        }
        if (source.DevelopOwnerName != null) {
            this.DevelopOwnerName = new String(source.DevelopOwnerName);
        }
        if (source.BusinessOwnerId != null) {
            this.BusinessOwnerId = new String(source.BusinessOwnerId);
        }
        if (source.BusinessOwnerName != null) {
            this.BusinessOwnerName = new String(source.BusinessOwnerName);
        }
        if (source.MetadataStatus != null) {
            this.MetadataStatus = new Long(source.MetadataStatus);
        }
        if (source.Index != null) {
            this.Index = new String(source.Index);
        }
        if (source.OffsetWindow != null) {
            this.OffsetWindow = new OffsetWindowVO(source.OffsetWindow);
        }
        if (source.Filter != null) {
            this.Filter = new String(source.Filter);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.RelatedSourceIdList != null) {
            this.RelatedSourceIdList = new String[source.RelatedSourceIdList.length];
            for (int i = 0; i < source.RelatedSourceIdList.length; i++) {
                this.RelatedSourceIdList[i] = new String(source.RelatedSourceIdList[i]);
            }
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.RelatedLogicalViewIdList != null) {
            this.RelatedLogicalViewIdList = new String[source.RelatedLogicalViewIdList.length];
            for (int i = 0; i < source.RelatedLogicalViewIdList.length; i++) {
                this.RelatedLogicalViewIdList[i] = new String(source.RelatedLogicalViewIdList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CalculateDescription", this.CalculateDescription);
        this.setParamSimple(map, prefix + "Note", this.Note);
        this.setParamSimple(map, prefix + "MetricLevel", this.MetricLevel);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "DevelopOwnerId", this.DevelopOwnerId);
        this.setParamSimple(map, prefix + "DevelopOwnerName", this.DevelopOwnerName);
        this.setParamSimple(map, prefix + "BusinessOwnerId", this.BusinessOwnerId);
        this.setParamSimple(map, prefix + "BusinessOwnerName", this.BusinessOwnerName);
        this.setParamSimple(map, prefix + "MetadataStatus", this.MetadataStatus);
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamObj(map, prefix + "OffsetWindow.", this.OffsetWindow);
        this.setParamSimple(map, prefix + "Filter", this.Filter);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamArraySimple(map, prefix + "RelatedSourceIdList.", this.RelatedSourceIdList);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamArraySimple(map, prefix + "RelatedLogicalViewIdList.", this.RelatedLogicalViewIdList);

    }
}

