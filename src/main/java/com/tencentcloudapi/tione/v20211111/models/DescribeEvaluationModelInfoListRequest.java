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

public class DescribeEvaluationModelInfoListRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 查询视图：BY_SUPPLIER 按供应商聚合，BY_MODEL 按模型记录平铺
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * Filter.Name: - Supplier 供应商名称 - ModelName 模型名称 - SupplierId 供应商ID - ModelInfoId 模型ID
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * 分页偏移量，默认 0
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 分页大小，取值范围 (0, 1000]
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 查询视图：BY_SUPPLIER 按供应商聚合，BY_MODEL 按模型记录平铺 
     * @return Mode 查询视图：BY_SUPPLIER 按供应商聚合，BY_MODEL 按模型记录平铺
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set 查询视图：BY_SUPPLIER 按供应商聚合，BY_MODEL 按模型记录平铺
     * @param Mode 查询视图：BY_SUPPLIER 按供应商聚合，BY_MODEL 按模型记录平铺
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get Filter.Name: - Supplier 供应商名称 - ModelName 模型名称 - SupplierId 供应商ID - ModelInfoId 模型ID 
     * @return Filters Filter.Name: - Supplier 供应商名称 - ModelName 模型名称 - SupplierId 供应商ID - ModelInfoId 模型ID
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set Filter.Name: - Supplier 供应商名称 - ModelName 模型名称 - SupplierId 供应商ID - ModelInfoId 模型ID
     * @param Filters Filter.Name: - Supplier 供应商名称 - ModelName 模型名称 - SupplierId 供应商ID - ModelInfoId 模型ID
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get 分页偏移量，默认 0 
     * @return Offset 分页偏移量，默认 0
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 分页偏移量，默认 0
     * @param Offset 分页偏移量，默认 0
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 分页大小，取值范围 (0, 1000] 
     * @return Limit 分页大小，取值范围 (0, 1000]
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 分页大小，取值范围 (0, 1000]
     * @param Limit 分页大小，取值范围 (0, 1000]
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeEvaluationModelInfoListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationModelInfoListRequest(DescribeEvaluationModelInfoListRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

