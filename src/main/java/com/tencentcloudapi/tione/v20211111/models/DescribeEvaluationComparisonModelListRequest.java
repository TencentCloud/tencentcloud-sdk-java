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

public class DescribeEvaluationComparisonModelListRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测、BOTH 为两类都要
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * Filter.Name 支持 ModelName、EvaluationTemplateId；筛选在服务端聚合与分页之前生效， TotalCount 同样是筛选后的总数
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * 偏移量，作用于聚合后的模型身份
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 返回数量，作用于聚合后的模型身份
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
     * Get 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测、BOTH 为两类都要 
     * @return Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测、BOTH 为两类都要
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测、BOTH 为两类都要
     * @param Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测、BOTH 为两类都要
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get Filter.Name 支持 ModelName、EvaluationTemplateId；筛选在服务端聚合与分页之前生效， TotalCount 同样是筛选后的总数 
     * @return Filters Filter.Name 支持 ModelName、EvaluationTemplateId；筛选在服务端聚合与分页之前生效， TotalCount 同样是筛选后的总数
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set Filter.Name 支持 ModelName、EvaluationTemplateId；筛选在服务端聚合与分页之前生效， TotalCount 同样是筛选后的总数
     * @param Filters Filter.Name 支持 ModelName、EvaluationTemplateId；筛选在服务端聚合与分页之前生效， TotalCount 同样是筛选后的总数
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get 偏移量，作用于聚合后的模型身份 
     * @return Offset 偏移量，作用于聚合后的模型身份
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 偏移量，作用于聚合后的模型身份
     * @param Offset 偏移量，作用于聚合后的模型身份
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 返回数量，作用于聚合后的模型身份 
     * @return Limit 返回数量，作用于聚合后的模型身份
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 返回数量，作用于聚合后的模型身份
     * @param Limit 返回数量，作用于聚合后的模型身份
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeEvaluationComparisonModelListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationComparisonModelListRequest(DescribeEvaluationComparisonModelListRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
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
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

