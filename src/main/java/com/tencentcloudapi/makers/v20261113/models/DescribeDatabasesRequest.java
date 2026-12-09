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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeDatabasesRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>页码，从 1 起。不传 PageSize 时被忽略</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页条数，1~100。不传则返回全部</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>过滤条件。一个对象</p>
    */
    @SerializedName("Filters")
    @Expose
    private DatabaseFilter Filters;

    /**
     * Get <p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p> 
     * @return ZoneId <p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     * @param ZoneId <p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>页码，从 1 起。不传 PageSize 时被忽略</p> 
     * @return PageNumber <p>页码，从 1 起。不传 PageSize 时被忽略</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码，从 1 起。不传 PageSize 时被忽略</p>
     * @param PageNumber <p>页码，从 1 起。不传 PageSize 时被忽略</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页条数，1~100。不传则返回全部</p> 
     * @return PageSize <p>每页条数，1~100。不传则返回全部</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页条数，1~100。不传则返回全部</p>
     * @param PageSize <p>每页条数，1~100。不传则返回全部</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>过滤条件。一个对象</p> 
     * @return Filters <p>过滤条件。一个对象</p>
     */
    public DatabaseFilter getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件。一个对象</p>
     * @param Filters <p>过滤条件。一个对象</p>
     */
    public void setFilters(DatabaseFilter Filters) {
        this.Filters = Filters;
    }

    public DescribeDatabasesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDatabasesRequest(DescribeDatabasesRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Filters != null) {
            this.Filters = new DatabaseFilter(source.Filters);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamObj(map, prefix + "Filters.", this.Filters);

    }
}

