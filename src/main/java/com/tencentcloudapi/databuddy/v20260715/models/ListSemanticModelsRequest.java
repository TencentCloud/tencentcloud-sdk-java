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

public class ListSemanticModelsRequest extends AbstractModel {

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>模型ID列表，通过ListSemanticModels接口获取</p>
    */
    @SerializedName("IdList")
    @Expose
    private String [] IdList;

    /**
    * <p>【已废弃，请改用 Keyword】为兼容存量调用方保留，与 Keyword 同时传时以 Keyword 为准</p><p>关键词</p>
    */
    @SerializedName("KeyWord")
    @Expose
    private String KeyWord;

    /**
    * <p>关键词</p><p>规范拼写，替代 KeyWord；与 KeyWord 同时传时以本字段为准</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>负责人列表</p>
    */
    @SerializedName("OwnerList")
    @Expose
    private String [] OwnerList;

    /**
    * <p>更新人列表</p>
    */
    @SerializedName("UpdateUserList")
    @Expose
    private String [] UpdateUserList;

    /**
    * <p>开始更新时间</p>
    */
    @SerializedName("StartUpdateTime")
    @Expose
    private String StartUpdateTime;

    /**
    * <p>结束更新时间</p>
    */
    @SerializedName("EndUpdateTime")
    @Expose
    private String EndUpdateTime;

    /**
    * <p>元数据状态列表</p>
    */
    @SerializedName("MetadataStatusList")
    @Expose
    private Long [] MetadataStatusList;

    /**
    * <p>排序方式</p>
    */
    @SerializedName("OrderByUpdateTime")
    @Expose
    private String OrderByUpdateTime;

    /**
    * <p>页码</p><p>页码，从 1 开始</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页大小</p><p>每页返回条数，取值范围 [10, 200]，默认 10</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>数据源 ID 筛选，关联 t_source.datasource_id（不传=不参与筛选），可通过ListConnections接口获取</p>
    */
    @SerializedName("DatasourceId")
    @Expose
    private String DatasourceId;

    /**
    * <p>筛选未关联任何数据源的语义模型（DatasourceId 为空且 FilterNullDatasource=true 时生效）</p>
    */
    @SerializedName("FilterNullDatasource")
    @Expose
    private Boolean FilterNullDatasource;

    /**
    * <p>目录来源筛选，可选，取值: METALAKE / SETATS（非法取值报 InvalidParameterValue）。按语义模型主表（main_source_id 对应 t_source 行）的 table_type 过滤，与 SemanticModelVO.CatalogSource 归一规则一致：SETATS 仅匹配主表非直连且 table_type = 'SETATS' 的模型；METALAKE 匹配主表非直连且 table_type 非 'SETATS'（含存量空/脏 table_type 兜底）的模型；直连主表 / 无主表（含主表为逻辑视图）的模型不匹配任何 CatalogSource 筛选值。不传或空串表示不参与筛选</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * <p>仅筛选未关联任何业务域的语义模型，默认 false。模型标签未命中任何存活业务域标签。true 时忽略 DomainIdList（两者互斥）</p>
    */
    @SerializedName("OrphanOnly")
    @Expose
    private Boolean OrphanOnly;

    /**
    * <p>业务域 ID 列表，按业务域筛选。传入后通过业务域关联的标签反查命中的语义模型 ID 集合，与入参的 IdList 取并集进行查询。业务域 ID 可通过 wedata 云 API 的 ListOntologyDomains 接口获取</p>
    */
    @SerializedName("DomainIdList")
    @Expose
    private Long [] DomainIdList;

    /**
    * <p>多字段排序参数列表，数组顺序即排序优先级，同一个 Name 不得重复。Name 当前仅支持 UpdateTime-按更新时间排序；Direction 取值：Asc-升序，Desc-降序。与 OrderByUpdateTime 同时传入时以 OrderBys 为准</p>
    */
    @SerializedName("OrderBys")
    @Expose
    private OrderBy [] OrderBys;

    /**
     * Get <p>工作空间ID</p> 
     * @return WorkspaceId <p>工作空间ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID</p>
     * @param WorkspaceId <p>工作空间ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>模型ID列表，通过ListSemanticModels接口获取</p> 
     * @return IdList <p>模型ID列表，通过ListSemanticModels接口获取</p>
     */
    public String [] getIdList() {
        return this.IdList;
    }

    /**
     * Set <p>模型ID列表，通过ListSemanticModels接口获取</p>
     * @param IdList <p>模型ID列表，通过ListSemanticModels接口获取</p>
     */
    public void setIdList(String [] IdList) {
        this.IdList = IdList;
    }

    /**
     * Get <p>【已废弃，请改用 Keyword】为兼容存量调用方保留，与 Keyword 同时传时以 Keyword 为准</p><p>关键词</p> 
     * @return KeyWord <p>【已废弃，请改用 Keyword】为兼容存量调用方保留，与 Keyword 同时传时以 Keyword 为准</p><p>关键词</p>
     * @deprecated
     */
    @Deprecated
    public String getKeyWord() {
        return this.KeyWord;
    }

    /**
     * Set <p>【已废弃，请改用 Keyword】为兼容存量调用方保留，与 Keyword 同时传时以 Keyword 为准</p><p>关键词</p>
     * @param KeyWord <p>【已废弃，请改用 Keyword】为兼容存量调用方保留，与 Keyword 同时传时以 Keyword 为准</p><p>关键词</p>
     * @deprecated
     */
    @Deprecated
    public void setKeyWord(String KeyWord) {
        this.KeyWord = KeyWord;
    }

    /**
     * Get <p>关键词</p><p>规范拼写，替代 KeyWord；与 KeyWord 同时传时以本字段为准</p> 
     * @return Keyword <p>关键词</p><p>规范拼写，替代 KeyWord；与 KeyWord 同时传时以本字段为准</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>关键词</p><p>规范拼写，替代 KeyWord；与 KeyWord 同时传时以本字段为准</p>
     * @param Keyword <p>关键词</p><p>规范拼写，替代 KeyWord；与 KeyWord 同时传时以本字段为准</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>负责人列表</p> 
     * @return OwnerList <p>负责人列表</p>
     */
    public String [] getOwnerList() {
        return this.OwnerList;
    }

    /**
     * Set <p>负责人列表</p>
     * @param OwnerList <p>负责人列表</p>
     */
    public void setOwnerList(String [] OwnerList) {
        this.OwnerList = OwnerList;
    }

    /**
     * Get <p>更新人列表</p> 
     * @return UpdateUserList <p>更新人列表</p>
     */
    public String [] getUpdateUserList() {
        return this.UpdateUserList;
    }

    /**
     * Set <p>更新人列表</p>
     * @param UpdateUserList <p>更新人列表</p>
     */
    public void setUpdateUserList(String [] UpdateUserList) {
        this.UpdateUserList = UpdateUserList;
    }

    /**
     * Get <p>开始更新时间</p> 
     * @return StartUpdateTime <p>开始更新时间</p>
     */
    public String getStartUpdateTime() {
        return this.StartUpdateTime;
    }

    /**
     * Set <p>开始更新时间</p>
     * @param StartUpdateTime <p>开始更新时间</p>
     */
    public void setStartUpdateTime(String StartUpdateTime) {
        this.StartUpdateTime = StartUpdateTime;
    }

    /**
     * Get <p>结束更新时间</p> 
     * @return EndUpdateTime <p>结束更新时间</p>
     */
    public String getEndUpdateTime() {
        return this.EndUpdateTime;
    }

    /**
     * Set <p>结束更新时间</p>
     * @param EndUpdateTime <p>结束更新时间</p>
     */
    public void setEndUpdateTime(String EndUpdateTime) {
        this.EndUpdateTime = EndUpdateTime;
    }

    /**
     * Get <p>元数据状态列表</p> 
     * @return MetadataStatusList <p>元数据状态列表</p>
     */
    public Long [] getMetadataStatusList() {
        return this.MetadataStatusList;
    }

    /**
     * Set <p>元数据状态列表</p>
     * @param MetadataStatusList <p>元数据状态列表</p>
     */
    public void setMetadataStatusList(Long [] MetadataStatusList) {
        this.MetadataStatusList = MetadataStatusList;
    }

    /**
     * Get <p>排序方式</p> 
     * @return OrderByUpdateTime <p>排序方式</p>
     */
    public String getOrderByUpdateTime() {
        return this.OrderByUpdateTime;
    }

    /**
     * Set <p>排序方式</p>
     * @param OrderByUpdateTime <p>排序方式</p>
     */
    public void setOrderByUpdateTime(String OrderByUpdateTime) {
        this.OrderByUpdateTime = OrderByUpdateTime;
    }

    /**
     * Get <p>页码</p><p>页码，从 1 开始</p> 
     * @return PageNumber <p>页码</p><p>页码，从 1 开始</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码</p><p>页码，从 1 开始</p>
     * @param PageNumber <p>页码</p><p>页码，从 1 开始</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页大小</p><p>每页返回条数，取值范围 [10, 200]，默认 10</p> 
     * @return PageSize <p>每页大小</p><p>每页返回条数，取值范围 [10, 200]，默认 10</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页大小</p><p>每页返回条数，取值范围 [10, 200]，默认 10</p>
     * @param PageSize <p>每页大小</p><p>每页返回条数，取值范围 [10, 200]，默认 10</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>数据源 ID 筛选，关联 t_source.datasource_id（不传=不参与筛选），可通过ListConnections接口获取</p> 
     * @return DatasourceId <p>数据源 ID 筛选，关联 t_source.datasource_id（不传=不参与筛选），可通过ListConnections接口获取</p>
     */
    public String getDatasourceId() {
        return this.DatasourceId;
    }

    /**
     * Set <p>数据源 ID 筛选，关联 t_source.datasource_id（不传=不参与筛选），可通过ListConnections接口获取</p>
     * @param DatasourceId <p>数据源 ID 筛选，关联 t_source.datasource_id（不传=不参与筛选），可通过ListConnections接口获取</p>
     */
    public void setDatasourceId(String DatasourceId) {
        this.DatasourceId = DatasourceId;
    }

    /**
     * Get <p>筛选未关联任何数据源的语义模型（DatasourceId 为空且 FilterNullDatasource=true 时生效）</p> 
     * @return FilterNullDatasource <p>筛选未关联任何数据源的语义模型（DatasourceId 为空且 FilterNullDatasource=true 时生效）</p>
     */
    public Boolean getFilterNullDatasource() {
        return this.FilterNullDatasource;
    }

    /**
     * Set <p>筛选未关联任何数据源的语义模型（DatasourceId 为空且 FilterNullDatasource=true 时生效）</p>
     * @param FilterNullDatasource <p>筛选未关联任何数据源的语义模型（DatasourceId 为空且 FilterNullDatasource=true 时生效）</p>
     */
    public void setFilterNullDatasource(Boolean FilterNullDatasource) {
        this.FilterNullDatasource = FilterNullDatasource;
    }

    /**
     * Get <p>目录来源筛选，可选，取值: METALAKE / SETATS（非法取值报 InvalidParameterValue）。按语义模型主表（main_source_id 对应 t_source 行）的 table_type 过滤，与 SemanticModelVO.CatalogSource 归一规则一致：SETATS 仅匹配主表非直连且 table_type = 'SETATS' 的模型；METALAKE 匹配主表非直连且 table_type 非 'SETATS'（含存量空/脏 table_type 兜底）的模型；直连主表 / 无主表（含主表为逻辑视图）的模型不匹配任何 CatalogSource 筛选值。不传或空串表示不参与筛选</p> 
     * @return CatalogSource <p>目录来源筛选，可选，取值: METALAKE / SETATS（非法取值报 InvalidParameterValue）。按语义模型主表（main_source_id 对应 t_source 行）的 table_type 过滤，与 SemanticModelVO.CatalogSource 归一规则一致：SETATS 仅匹配主表非直连且 table_type = 'SETATS' 的模型；METALAKE 匹配主表非直连且 table_type 非 'SETATS'（含存量空/脏 table_type 兜底）的模型；直连主表 / 无主表（含主表为逻辑视图）的模型不匹配任何 CatalogSource 筛选值。不传或空串表示不参与筛选</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>目录来源筛选，可选，取值: METALAKE / SETATS（非法取值报 InvalidParameterValue）。按语义模型主表（main_source_id 对应 t_source 行）的 table_type 过滤，与 SemanticModelVO.CatalogSource 归一规则一致：SETATS 仅匹配主表非直连且 table_type = 'SETATS' 的模型；METALAKE 匹配主表非直连且 table_type 非 'SETATS'（含存量空/脏 table_type 兜底）的模型；直连主表 / 无主表（含主表为逻辑视图）的模型不匹配任何 CatalogSource 筛选值。不传或空串表示不参与筛选</p>
     * @param CatalogSource <p>目录来源筛选，可选，取值: METALAKE / SETATS（非法取值报 InvalidParameterValue）。按语义模型主表（main_source_id 对应 t_source 行）的 table_type 过滤，与 SemanticModelVO.CatalogSource 归一规则一致：SETATS 仅匹配主表非直连且 table_type = 'SETATS' 的模型；METALAKE 匹配主表非直连且 table_type 非 'SETATS'（含存量空/脏 table_type 兜底）的模型；直连主表 / 无主表（含主表为逻辑视图）的模型不匹配任何 CatalogSource 筛选值。不传或空串表示不参与筛选</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get <p>仅筛选未关联任何业务域的语义模型，默认 false。模型标签未命中任何存活业务域标签。true 时忽略 DomainIdList（两者互斥）</p> 
     * @return OrphanOnly <p>仅筛选未关联任何业务域的语义模型，默认 false。模型标签未命中任何存活业务域标签。true 时忽略 DomainIdList（两者互斥）</p>
     */
    public Boolean getOrphanOnly() {
        return this.OrphanOnly;
    }

    /**
     * Set <p>仅筛选未关联任何业务域的语义模型，默认 false。模型标签未命中任何存活业务域标签。true 时忽略 DomainIdList（两者互斥）</p>
     * @param OrphanOnly <p>仅筛选未关联任何业务域的语义模型，默认 false。模型标签未命中任何存活业务域标签。true 时忽略 DomainIdList（两者互斥）</p>
     */
    public void setOrphanOnly(Boolean OrphanOnly) {
        this.OrphanOnly = OrphanOnly;
    }

    /**
     * Get <p>业务域 ID 列表，按业务域筛选。传入后通过业务域关联的标签反查命中的语义模型 ID 集合，与入参的 IdList 取并集进行查询。业务域 ID 可通过 wedata 云 API 的 ListOntologyDomains 接口获取</p> 
     * @return DomainIdList <p>业务域 ID 列表，按业务域筛选。传入后通过业务域关联的标签反查命中的语义模型 ID 集合，与入参的 IdList 取并集进行查询。业务域 ID 可通过 wedata 云 API 的 ListOntologyDomains 接口获取</p>
     */
    public Long [] getDomainIdList() {
        return this.DomainIdList;
    }

    /**
     * Set <p>业务域 ID 列表，按业务域筛选。传入后通过业务域关联的标签反查命中的语义模型 ID 集合，与入参的 IdList 取并集进行查询。业务域 ID 可通过 wedata 云 API 的 ListOntologyDomains 接口获取</p>
     * @param DomainIdList <p>业务域 ID 列表，按业务域筛选。传入后通过业务域关联的标签反查命中的语义模型 ID 集合，与入参的 IdList 取并集进行查询。业务域 ID 可通过 wedata 云 API 的 ListOntologyDomains 接口获取</p>
     */
    public void setDomainIdList(Long [] DomainIdList) {
        this.DomainIdList = DomainIdList;
    }

    /**
     * Get <p>多字段排序参数列表，数组顺序即排序优先级，同一个 Name 不得重复。Name 当前仅支持 UpdateTime-按更新时间排序；Direction 取值：Asc-升序，Desc-降序。与 OrderByUpdateTime 同时传入时以 OrderBys 为准</p> 
     * @return OrderBys <p>多字段排序参数列表，数组顺序即排序优先级，同一个 Name 不得重复。Name 当前仅支持 UpdateTime-按更新时间排序；Direction 取值：Asc-升序，Desc-降序。与 OrderByUpdateTime 同时传入时以 OrderBys 为准</p>
     */
    public OrderBy [] getOrderBys() {
        return this.OrderBys;
    }

    /**
     * Set <p>多字段排序参数列表，数组顺序即排序优先级，同一个 Name 不得重复。Name 当前仅支持 UpdateTime-按更新时间排序；Direction 取值：Asc-升序，Desc-降序。与 OrderByUpdateTime 同时传入时以 OrderBys 为准</p>
     * @param OrderBys <p>多字段排序参数列表，数组顺序即排序优先级，同一个 Name 不得重复。Name 当前仅支持 UpdateTime-按更新时间排序；Direction 取值：Asc-升序，Desc-降序。与 OrderByUpdateTime 同时传入时以 OrderBys 为准</p>
     */
    public void setOrderBys(OrderBy [] OrderBys) {
        this.OrderBys = OrderBys;
    }

    public ListSemanticModelsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListSemanticModelsRequest(ListSemanticModelsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.IdList != null) {
            this.IdList = new String[source.IdList.length];
            for (int i = 0; i < source.IdList.length; i++) {
                this.IdList[i] = new String(source.IdList[i]);
            }
        }
        if (source.KeyWord != null) {
            this.KeyWord = new String(source.KeyWord);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.OwnerList != null) {
            this.OwnerList = new String[source.OwnerList.length];
            for (int i = 0; i < source.OwnerList.length; i++) {
                this.OwnerList[i] = new String(source.OwnerList[i]);
            }
        }
        if (source.UpdateUserList != null) {
            this.UpdateUserList = new String[source.UpdateUserList.length];
            for (int i = 0; i < source.UpdateUserList.length; i++) {
                this.UpdateUserList[i] = new String(source.UpdateUserList[i]);
            }
        }
        if (source.StartUpdateTime != null) {
            this.StartUpdateTime = new String(source.StartUpdateTime);
        }
        if (source.EndUpdateTime != null) {
            this.EndUpdateTime = new String(source.EndUpdateTime);
        }
        if (source.MetadataStatusList != null) {
            this.MetadataStatusList = new Long[source.MetadataStatusList.length];
            for (int i = 0; i < source.MetadataStatusList.length; i++) {
                this.MetadataStatusList[i] = new Long(source.MetadataStatusList[i]);
            }
        }
        if (source.OrderByUpdateTime != null) {
            this.OrderByUpdateTime = new String(source.OrderByUpdateTime);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.DatasourceId != null) {
            this.DatasourceId = new String(source.DatasourceId);
        }
        if (source.FilterNullDatasource != null) {
            this.FilterNullDatasource = new Boolean(source.FilterNullDatasource);
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.OrphanOnly != null) {
            this.OrphanOnly = new Boolean(source.OrphanOnly);
        }
        if (source.DomainIdList != null) {
            this.DomainIdList = new Long[source.DomainIdList.length];
            for (int i = 0; i < source.DomainIdList.length; i++) {
                this.DomainIdList[i] = new Long(source.DomainIdList[i]);
            }
        }
        if (source.OrderBys != null) {
            this.OrderBys = new OrderBy[source.OrderBys.length];
            for (int i = 0; i < source.OrderBys.length; i++) {
                this.OrderBys[i] = new OrderBy(source.OrderBys[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "IdList.", this.IdList);
        this.setParamSimple(map, prefix + "KeyWord", this.KeyWord);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArraySimple(map, prefix + "OwnerList.", this.OwnerList);
        this.setParamArraySimple(map, prefix + "UpdateUserList.", this.UpdateUserList);
        this.setParamSimple(map, prefix + "StartUpdateTime", this.StartUpdateTime);
        this.setParamSimple(map, prefix + "EndUpdateTime", this.EndUpdateTime);
        this.setParamArraySimple(map, prefix + "MetadataStatusList.", this.MetadataStatusList);
        this.setParamSimple(map, prefix + "OrderByUpdateTime", this.OrderByUpdateTime);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "DatasourceId", this.DatasourceId);
        this.setParamSimple(map, prefix + "FilterNullDatasource", this.FilterNullDatasource);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "OrphanOnly", this.OrphanOnly);
        this.setParamArraySimple(map, prefix + "DomainIdList.", this.DomainIdList);
        this.setParamArrayObj(map, prefix + "OrderBys.", this.OrderBys);

    }
}

