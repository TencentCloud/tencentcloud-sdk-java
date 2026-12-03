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

public class DescribeVolumeListRequest extends AbstractModel {

    /**
    * <p>数据卷 ID 精确过滤列表。</p><p>参数格式：数据卷 ID 以 vol- 开头，请使用创建或查询接口返回的完整 ID。</p><p>入参限制：最多 100 个 ID，单个 ID 最长 64 个字符。</p><p>VolumeIds 非空时优先按 ID 查询，VolumeNames 不参与过滤；Filters 仍然生效。</p>
    */
    @SerializedName("VolumeIds")
    @Expose
    private String [] VolumeIds;

    /**
    * <p>数据卷名称精确过滤列表，名称在当前账号内解析。</p><p>入参限制：最多 100 个名称，单个名称最长 128 个字符。</p><p>仅在 VolumeIds 为空时按名称查询；Filters 仍然生效。</p>
    */
    @SerializedName("VolumeNames")
    @Expose
    private String [] VolumeNames;

    /**
    * <p>数据卷过滤条件。支持 volume-name（数据卷名称）、status（状态）、volume-template-id（来源存储模板 ID）、tag-key（标签键）、tag-value（标签值）及 tag:标签键（指定标签键的值）。</p><p>入参限制：最多 10 个过滤条件；每个条件的 Name 最长 64 个字符，Values 为 1～10 项，单项最长 256 个字符。status 支持 CREATING、ACTIVE、DELETING、DELETED、FAILED。</p><p>不同过滤名称之间为 AND；同名过滤条件的 Values 合并去重，值之间为 OR。标签过滤对独立数据卷使用自身标签，对模板派生数据卷使用模板标签。</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>分页偏移量，从 0 开始。</p><p>默认值：0</p><p>取值须为非负整数。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>单次返回的数据卷数量上限。</p><p>取值范围：[1, 100]</p><p>默认值：20</p><p>未传入或传入 0 时按默认值 20 处理。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>数据卷 ID 精确过滤列表。</p><p>参数格式：数据卷 ID 以 vol- 开头，请使用创建或查询接口返回的完整 ID。</p><p>入参限制：最多 100 个 ID，单个 ID 最长 64 个字符。</p><p>VolumeIds 非空时优先按 ID 查询，VolumeNames 不参与过滤；Filters 仍然生效。</p> 
     * @return VolumeIds <p>数据卷 ID 精确过滤列表。</p><p>参数格式：数据卷 ID 以 vol- 开头，请使用创建或查询接口返回的完整 ID。</p><p>入参限制：最多 100 个 ID，单个 ID 最长 64 个字符。</p><p>VolumeIds 非空时优先按 ID 查询，VolumeNames 不参与过滤；Filters 仍然生效。</p>
     */
    public String [] getVolumeIds() {
        return this.VolumeIds;
    }

    /**
     * Set <p>数据卷 ID 精确过滤列表。</p><p>参数格式：数据卷 ID 以 vol- 开头，请使用创建或查询接口返回的完整 ID。</p><p>入参限制：最多 100 个 ID，单个 ID 最长 64 个字符。</p><p>VolumeIds 非空时优先按 ID 查询，VolumeNames 不参与过滤；Filters 仍然生效。</p>
     * @param VolumeIds <p>数据卷 ID 精确过滤列表。</p><p>参数格式：数据卷 ID 以 vol- 开头，请使用创建或查询接口返回的完整 ID。</p><p>入参限制：最多 100 个 ID，单个 ID 最长 64 个字符。</p><p>VolumeIds 非空时优先按 ID 查询，VolumeNames 不参与过滤；Filters 仍然生效。</p>
     */
    public void setVolumeIds(String [] VolumeIds) {
        this.VolumeIds = VolumeIds;
    }

    /**
     * Get <p>数据卷名称精确过滤列表，名称在当前账号内解析。</p><p>入参限制：最多 100 个名称，单个名称最长 128 个字符。</p><p>仅在 VolumeIds 为空时按名称查询；Filters 仍然生效。</p> 
     * @return VolumeNames <p>数据卷名称精确过滤列表，名称在当前账号内解析。</p><p>入参限制：最多 100 个名称，单个名称最长 128 个字符。</p><p>仅在 VolumeIds 为空时按名称查询；Filters 仍然生效。</p>
     */
    public String [] getVolumeNames() {
        return this.VolumeNames;
    }

    /**
     * Set <p>数据卷名称精确过滤列表，名称在当前账号内解析。</p><p>入参限制：最多 100 个名称，单个名称最长 128 个字符。</p><p>仅在 VolumeIds 为空时按名称查询；Filters 仍然生效。</p>
     * @param VolumeNames <p>数据卷名称精确过滤列表，名称在当前账号内解析。</p><p>入参限制：最多 100 个名称，单个名称最长 128 个字符。</p><p>仅在 VolumeIds 为空时按名称查询；Filters 仍然生效。</p>
     */
    public void setVolumeNames(String [] VolumeNames) {
        this.VolumeNames = VolumeNames;
    }

    /**
     * Get <p>数据卷过滤条件。支持 volume-name（数据卷名称）、status（状态）、volume-template-id（来源存储模板 ID）、tag-key（标签键）、tag-value（标签值）及 tag:标签键（指定标签键的值）。</p><p>入参限制：最多 10 个过滤条件；每个条件的 Name 最长 64 个字符，Values 为 1～10 项，单项最长 256 个字符。status 支持 CREATING、ACTIVE、DELETING、DELETED、FAILED。</p><p>不同过滤名称之间为 AND；同名过滤条件的 Values 合并去重，值之间为 OR。标签过滤对独立数据卷使用自身标签，对模板派生数据卷使用模板标签。</p> 
     * @return Filters <p>数据卷过滤条件。支持 volume-name（数据卷名称）、status（状态）、volume-template-id（来源存储模板 ID）、tag-key（标签键）、tag-value（标签值）及 tag:标签键（指定标签键的值）。</p><p>入参限制：最多 10 个过滤条件；每个条件的 Name 最长 64 个字符，Values 为 1～10 项，单项最长 256 个字符。status 支持 CREATING、ACTIVE、DELETING、DELETED、FAILED。</p><p>不同过滤名称之间为 AND；同名过滤条件的 Values 合并去重，值之间为 OR。标签过滤对独立数据卷使用自身标签，对模板派生数据卷使用模板标签。</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>数据卷过滤条件。支持 volume-name（数据卷名称）、status（状态）、volume-template-id（来源存储模板 ID）、tag-key（标签键）、tag-value（标签值）及 tag:标签键（指定标签键的值）。</p><p>入参限制：最多 10 个过滤条件；每个条件的 Name 最长 64 个字符，Values 为 1～10 项，单项最长 256 个字符。status 支持 CREATING、ACTIVE、DELETING、DELETED、FAILED。</p><p>不同过滤名称之间为 AND；同名过滤条件的 Values 合并去重，值之间为 OR。标签过滤对独立数据卷使用自身标签，对模板派生数据卷使用模板标签。</p>
     * @param Filters <p>数据卷过滤条件。支持 volume-name（数据卷名称）、status（状态）、volume-template-id（来源存储模板 ID）、tag-key（标签键）、tag-value（标签值）及 tag:标签键（指定标签键的值）。</p><p>入参限制：最多 10 个过滤条件；每个条件的 Name 最长 64 个字符，Values 为 1～10 项，单项最长 256 个字符。status 支持 CREATING、ACTIVE、DELETING、DELETED、FAILED。</p><p>不同过滤名称之间为 AND；同名过滤条件的 Values 合并去重，值之间为 OR。标签过滤对独立数据卷使用自身标签，对模板派生数据卷使用模板标签。</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>分页偏移量，从 0 开始。</p><p>默认值：0</p><p>取值须为非负整数。</p> 
     * @return Offset <p>分页偏移量，从 0 开始。</p><p>默认值：0</p><p>取值须为非负整数。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，从 0 开始。</p><p>默认值：0</p><p>取值须为非负整数。</p>
     * @param Offset <p>分页偏移量，从 0 开始。</p><p>默认值：0</p><p>取值须为非负整数。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>单次返回的数据卷数量上限。</p><p>取值范围：[1, 100]</p><p>默认值：20</p><p>未传入或传入 0 时按默认值 20 处理。</p> 
     * @return Limit <p>单次返回的数据卷数量上限。</p><p>取值范围：[1, 100]</p><p>默认值：20</p><p>未传入或传入 0 时按默认值 20 处理。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>单次返回的数据卷数量上限。</p><p>取值范围：[1, 100]</p><p>默认值：20</p><p>未传入或传入 0 时按默认值 20 处理。</p>
     * @param Limit <p>单次返回的数据卷数量上限。</p><p>取值范围：[1, 100]</p><p>默认值：20</p><p>未传入或传入 0 时按默认值 20 处理。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeVolumeListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVolumeListRequest(DescribeVolumeListRequest source) {
        if (source.VolumeIds != null) {
            this.VolumeIds = new String[source.VolumeIds.length];
            for (int i = 0; i < source.VolumeIds.length; i++) {
                this.VolumeIds[i] = new String(source.VolumeIds[i]);
            }
        }
        if (source.VolumeNames != null) {
            this.VolumeNames = new String[source.VolumeNames.length];
            for (int i = 0; i < source.VolumeNames.length; i++) {
                this.VolumeNames[i] = new String(source.VolumeNames[i]);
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
        this.setParamArraySimple(map, prefix + "VolumeIds.", this.VolumeIds);
        this.setParamArraySimple(map, prefix + "VolumeNames.", this.VolumeNames);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

