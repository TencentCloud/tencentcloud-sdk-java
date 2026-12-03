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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeNodeDataDisksRequest extends AbstractModel {

    /**
    * <p>EMR集群实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>节点CVM实例Id列表</p>
    */
    @SerializedName("CvmInstanceIds")
    @Expose
    private String [] CvmInstanceIds;

    /**
    * <p>查询云盘的过滤条件</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filters [] Filters;

    /**
    * <p>模糊搜索</p>
    */
    @SerializedName("InnerSearch")
    @Expose
    private String InnerSearch;

    /**
    * <p>每页返回数量，默认值为100，最大值为100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>数据偏移值</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>场景值：<br>ModifyDiskExtraPerformance ：调整数据盘额外性能</p>
    */
    @SerializedName("Scene")
    @Expose
    private String Scene;

    /**
     * Get <p>EMR集群实例ID</p> 
     * @return InstanceId <p>EMR集群实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>EMR集群实例ID</p>
     * @param InstanceId <p>EMR集群实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>节点CVM实例Id列表</p> 
     * @return CvmInstanceIds <p>节点CVM实例Id列表</p>
     */
    public String [] getCvmInstanceIds() {
        return this.CvmInstanceIds;
    }

    /**
     * Set <p>节点CVM实例Id列表</p>
     * @param CvmInstanceIds <p>节点CVM实例Id列表</p>
     */
    public void setCvmInstanceIds(String [] CvmInstanceIds) {
        this.CvmInstanceIds = CvmInstanceIds;
    }

    /**
     * Get <p>查询云盘的过滤条件</p> 
     * @return Filters <p>查询云盘的过滤条件</p>
     */
    public Filters [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>查询云盘的过滤条件</p>
     * @param Filters <p>查询云盘的过滤条件</p>
     */
    public void setFilters(Filters [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>模糊搜索</p> 
     * @return InnerSearch <p>模糊搜索</p>
     */
    public String getInnerSearch() {
        return this.InnerSearch;
    }

    /**
     * Set <p>模糊搜索</p>
     * @param InnerSearch <p>模糊搜索</p>
     */
    public void setInnerSearch(String InnerSearch) {
        this.InnerSearch = InnerSearch;
    }

    /**
     * Get <p>每页返回数量，默认值为100，最大值为100。</p> 
     * @return Limit <p>每页返回数量，默认值为100，最大值为100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页返回数量，默认值为100，最大值为100。</p>
     * @param Limit <p>每页返回数量，默认值为100，最大值为100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>数据偏移值</p> 
     * @return Offset <p>数据偏移值</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>数据偏移值</p>
     * @param Offset <p>数据偏移值</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>场景值：<br>ModifyDiskExtraPerformance ：调整数据盘额外性能</p> 
     * @return Scene <p>场景值：<br>ModifyDiskExtraPerformance ：调整数据盘额外性能</p>
     */
    public String getScene() {
        return this.Scene;
    }

    /**
     * Set <p>场景值：<br>ModifyDiskExtraPerformance ：调整数据盘额外性能</p>
     * @param Scene <p>场景值：<br>ModifyDiskExtraPerformance ：调整数据盘额外性能</p>
     */
    public void setScene(String Scene) {
        this.Scene = Scene;
    }

    public DescribeNodeDataDisksRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeNodeDataDisksRequest(DescribeNodeDataDisksRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.CvmInstanceIds != null) {
            this.CvmInstanceIds = new String[source.CvmInstanceIds.length];
            for (int i = 0; i < source.CvmInstanceIds.length; i++) {
                this.CvmInstanceIds[i] = new String(source.CvmInstanceIds[i]);
            }
        }
        if (source.Filters != null) {
            this.Filters = new Filters[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filters(source.Filters[i]);
            }
        }
        if (source.InnerSearch != null) {
            this.InnerSearch = new String(source.InnerSearch);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Scene != null) {
            this.Scene = new String(source.Scene);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArraySimple(map, prefix + "CvmInstanceIds.", this.CvmInstanceIds);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "InnerSearch", this.InnerSearch);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Scene", this.Scene);

    }
}

