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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeVolumeTemplateListRequest extends AbstractModel {

    /**
    * <p>VolumeTemplate ID 精确过滤列表，单次最多 100 个，格式为 volt-xxxxxxxx</p>
    */
    @SerializedName("VolumeTemplateIds")
    @Expose
    private String [] VolumeTemplateIds;

    /**
    * <p>VolumeTemplate 名称精确过滤列表</p>
    */
    @SerializedName("VolumeTemplateNames")
    @Expose
    private String [] VolumeTemplateNames;

    /**
    * <p>通用过滤条件；不同 Filter 之间为 AND，同一 Filter 的 Values 之间为 OR</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>分页偏移量，从 0 开始，默认值为 0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>单次返回数量，默认值为 20，最大值为 100</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>VolumeTemplate ID 精确过滤列表，单次最多 100 个，格式为 volt-xxxxxxxx</p> 
     * @return VolumeTemplateIds <p>VolumeTemplate ID 精确过滤列表，单次最多 100 个，格式为 volt-xxxxxxxx</p>
     */
    public String [] getVolumeTemplateIds() {
        return this.VolumeTemplateIds;
    }

    /**
     * Set <p>VolumeTemplate ID 精确过滤列表，单次最多 100 个，格式为 volt-xxxxxxxx</p>
     * @param VolumeTemplateIds <p>VolumeTemplate ID 精确过滤列表，单次最多 100 个，格式为 volt-xxxxxxxx</p>
     */
    public void setVolumeTemplateIds(String [] VolumeTemplateIds) {
        this.VolumeTemplateIds = VolumeTemplateIds;
    }

    /**
     * Get <p>VolumeTemplate 名称精确过滤列表</p> 
     * @return VolumeTemplateNames <p>VolumeTemplate 名称精确过滤列表</p>
     */
    public String [] getVolumeTemplateNames() {
        return this.VolumeTemplateNames;
    }

    /**
     * Set <p>VolumeTemplate 名称精确过滤列表</p>
     * @param VolumeTemplateNames <p>VolumeTemplate 名称精确过滤列表</p>
     */
    public void setVolumeTemplateNames(String [] VolumeTemplateNames) {
        this.VolumeTemplateNames = VolumeTemplateNames;
    }

    /**
     * Get <p>通用过滤条件；不同 Filter 之间为 AND，同一 Filter 的 Values 之间为 OR</p> 
     * @return Filters <p>通用过滤条件；不同 Filter 之间为 AND，同一 Filter 的 Values 之间为 OR</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>通用过滤条件；不同 Filter 之间为 AND，同一 Filter 的 Values 之间为 OR</p>
     * @param Filters <p>通用过滤条件；不同 Filter 之间为 AND，同一 Filter 的 Values 之间为 OR</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>分页偏移量，从 0 开始，默认值为 0</p> 
     * @return Offset <p>分页偏移量，从 0 开始，默认值为 0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，从 0 开始，默认值为 0</p>
     * @param Offset <p>分页偏移量，从 0 开始，默认值为 0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>单次返回数量，默认值为 20，最大值为 100</p> 
     * @return Limit <p>单次返回数量，默认值为 20，最大值为 100</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>单次返回数量，默认值为 20，最大值为 100</p>
     * @param Limit <p>单次返回数量，默认值为 20，最大值为 100</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeVolumeTemplateListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVolumeTemplateListRequest(DescribeVolumeTemplateListRequest source) {
        if (source.VolumeTemplateIds != null) {
            this.VolumeTemplateIds = new String[source.VolumeTemplateIds.length];
            for (int i = 0; i < source.VolumeTemplateIds.length; i++) {
                this.VolumeTemplateIds[i] = new String(source.VolumeTemplateIds[i]);
            }
        }
        if (source.VolumeTemplateNames != null) {
            this.VolumeTemplateNames = new String[source.VolumeTemplateNames.length];
            for (int i = 0; i < source.VolumeTemplateNames.length; i++) {
                this.VolumeTemplateNames[i] = new String(source.VolumeTemplateNames[i]);
            }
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
        this.setParamArraySimple(map, prefix + "VolumeTemplateIds.", this.VolumeTemplateIds);
        this.setParamArraySimple(map, prefix + "VolumeTemplateNames.", this.VolumeTemplateNames);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

