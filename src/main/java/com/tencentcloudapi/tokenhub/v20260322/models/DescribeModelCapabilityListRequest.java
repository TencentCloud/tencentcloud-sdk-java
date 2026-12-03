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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeModelCapabilityListRequest extends AbstractModel {

    /**
    * <p>API 来源。取值：Model（模型广场）、ApiKey（推理服务）。默认值为 Model。</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>模型 ID，不传则查询所有能力，传入则查询指定模型的能力。可通过 DescribeModelList 接口获取。</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>返回数量，默认为 20，最大值为 100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>偏移量，默认为 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>过滤条件列表。支持的过滤字段：CapabilityName。</p>
    */
    @SerializedName("Filters")
    @Expose
    private RequestFilter [] Filters;

    /**
    * <p>排序条件列表。</p>
    */
    @SerializedName("Sorts")
    @Expose
    private RequestSort [] Sorts;

    /**
     * Get <p>API 来源。取值：Model（模型广场）、ApiKey（推理服务）。默认值为 Model。</p> 
     * @return Source <p>API 来源。取值：Model（模型广场）、ApiKey（推理服务）。默认值为 Model。</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>API 来源。取值：Model（模型广场）、ApiKey（推理服务）。默认值为 Model。</p>
     * @param Source <p>API 来源。取值：Model（模型广场）、ApiKey（推理服务）。默认值为 Model。</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>模型 ID，不传则查询所有能力，传入则查询指定模型的能力。可通过 DescribeModelList 接口获取。</p> 
     * @return ModelId <p>模型 ID，不传则查询所有能力，传入则查询指定模型的能力。可通过 DescribeModelList 接口获取。</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>模型 ID，不传则查询所有能力，传入则查询指定模型的能力。可通过 DescribeModelList 接口获取。</p>
     * @param ModelId <p>模型 ID，不传则查询所有能力，传入则查询指定模型的能力。可通过 DescribeModelList 接口获取。</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>返回数量，默认为 20，最大值为 100。</p> 
     * @return Limit <p>返回数量，默认为 20，最大值为 100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数量，默认为 20，最大值为 100。</p>
     * @param Limit <p>返回数量，默认为 20，最大值为 100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>偏移量，默认为 0。</p> 
     * @return Offset <p>偏移量，默认为 0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>偏移量，默认为 0。</p>
     * @param Offset <p>偏移量，默认为 0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>过滤条件列表。支持的过滤字段：CapabilityName。</p> 
     * @return Filters <p>过滤条件列表。支持的过滤字段：CapabilityName。</p>
     */
    public RequestFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件列表。支持的过滤字段：CapabilityName。</p>
     * @param Filters <p>过滤条件列表。支持的过滤字段：CapabilityName。</p>
     */
    public void setFilters(RequestFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>排序条件列表。</p> 
     * @return Sorts <p>排序条件列表。</p>
     */
    public RequestSort [] getSorts() {
        return this.Sorts;
    }

    /**
     * Set <p>排序条件列表。</p>
     * @param Sorts <p>排序条件列表。</p>
     */
    public void setSorts(RequestSort [] Sorts) {
        this.Sorts = Sorts;
    }

    public DescribeModelCapabilityListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeModelCapabilityListRequest(DescribeModelCapabilityListRequest source) {
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Filters != null) {
            this.Filters = new RequestFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new RequestFilter(source.Filters[i]);
            }
        }
        if (source.Sorts != null) {
            this.Sorts = new RequestSort[source.Sorts.length];
            for (int i = 0; i < source.Sorts.length; i++) {
                this.Sorts[i] = new RequestSort(source.Sorts[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArrayObj(map, prefix + "Sorts.", this.Sorts);

    }
}

