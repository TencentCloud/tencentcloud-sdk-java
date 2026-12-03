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

public class ListTagsRsp extends AbstractModel {

    /**
    * 响应消息
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * 标签列表
    */
    @SerializedName("Items")
    @Expose
    private TagItem [] Items;

    /**
    * 满足查询条件的数据总条数
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 当前请求的数据页数
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * 当前请求的数据页条数
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * 满足查询条件的数据总页数
    */
    @SerializedName("TotalPageNumber")
    @Expose
    private Long TotalPageNumber;

    /**
     * Get 响应消息 
     * @return Message 响应消息
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set 响应消息
     * @param Message 响应消息
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get 标签列表 
     * @return Items 标签列表
     */
    public TagItem [] getItems() {
        return this.Items;
    }

    /**
     * Set 标签列表
     * @param Items 标签列表
     */
    public void setItems(TagItem [] Items) {
        this.Items = Items;
    }

    /**
     * Get 满足查询条件的数据总条数 
     * @return TotalCount 满足查询条件的数据总条数
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 满足查询条件的数据总条数
     * @param TotalCount 满足查询条件的数据总条数
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 当前请求的数据页数 
     * @return PageNumber 当前请求的数据页数
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set 当前请求的数据页数
     * @param PageNumber 当前请求的数据页数
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get 当前请求的数据页条数 
     * @return PageSize 当前请求的数据页条数
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set 当前请求的数据页条数
     * @param PageSize 当前请求的数据页条数
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get 满足查询条件的数据总页数 
     * @return TotalPageNumber 满足查询条件的数据总页数
     */
    public Long getTotalPageNumber() {
        return this.TotalPageNumber;
    }

    /**
     * Set 满足查询条件的数据总页数
     * @param TotalPageNumber 满足查询条件的数据总页数
     */
    public void setTotalPageNumber(Long TotalPageNumber) {
        this.TotalPageNumber = TotalPageNumber;
    }

    public ListTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListTagsRsp(ListTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Items != null) {
            this.Items = new TagItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new TagItem(source.Items[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.TotalPageNumber != null) {
            this.TotalPageNumber = new Long(source.TotalPageNumber);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "TotalPageNumber", this.TotalPageNumber);

    }
}

