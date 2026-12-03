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

public class ListReleasedQueriesRsp extends AbstractModel {

    /**
    * 已发布SQL脚本列表
    */
    @SerializedName("Items")
    @Expose
    private ReleasedQuery [] Items;

    /**
    * 分页页码
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * 分页大小
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * 总个数
    */
    @SerializedName("TotalCount")
    @Expose
    private String TotalCount;

    /**
    * 总分页页码
    */
    @SerializedName("TotalPageNumber")
    @Expose
    private String TotalPageNumber;

    /**
     * Get 已发布SQL脚本列表 
     * @return Items 已发布SQL脚本列表
     */
    public ReleasedQuery [] getItems() {
        return this.Items;
    }

    /**
     * Set 已发布SQL脚本列表
     * @param Items 已发布SQL脚本列表
     */
    public void setItems(ReleasedQuery [] Items) {
        this.Items = Items;
    }

    /**
     * Get 分页页码 
     * @return PageNumber 分页页码
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set 分页页码
     * @param PageNumber 分页页码
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get 分页大小 
     * @return PageSize 分页大小
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set 分页大小
     * @param PageSize 分页大小
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get 总个数 
     * @return TotalCount 总个数
     */
    public String getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 总个数
     * @param TotalCount 总个数
     */
    public void setTotalCount(String TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 总分页页码 
     * @return TotalPageNumber 总分页页码
     */
    public String getTotalPageNumber() {
        return this.TotalPageNumber;
    }

    /**
     * Set 总分页页码
     * @param TotalPageNumber 总分页页码
     */
    public void setTotalPageNumber(String TotalPageNumber) {
        this.TotalPageNumber = TotalPageNumber;
    }

    public ListReleasedQueriesRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListReleasedQueriesRsp(ListReleasedQueriesRsp source) {
        if (source.Items != null) {
            this.Items = new ReleasedQuery[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new ReleasedQuery(source.Items[i]);
            }
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new String(source.TotalCount);
        }
        if (source.TotalPageNumber != null) {
            this.TotalPageNumber = new String(source.TotalPageNumber);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "TotalPageNumber", this.TotalPageNumber);

    }
}

