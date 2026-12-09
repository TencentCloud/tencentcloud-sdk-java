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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAuthUsersRequest extends AbstractModel {

    /**
    * <p>环境id</p>
    */
    @SerializedName("EnvId")
    @Expose
    private String EnvId;

    /**
    * <p>页码，从 1 开始。不传默认为 1，最小值为 1。</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页条数。不传默认为 50，取值范围 1~1000。</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>模糊匹配串，命中邮箱(email LIKE '%Filter%')或用户资料中的全名(user_metadata.full_name ILIKE '%Filter%')。不传则不过滤。</p>
    */
    @SerializedName("Filter")
    @Expose
    private String Filter;

    /**
     * Get <p>环境id</p> 
     * @return EnvId <p>环境id</p>
     */
    public String getEnvId() {
        return this.EnvId;
    }

    /**
     * Set <p>环境id</p>
     * @param EnvId <p>环境id</p>
     */
    public void setEnvId(String EnvId) {
        this.EnvId = EnvId;
    }

    /**
     * Get <p>页码，从 1 开始。不传默认为 1，最小值为 1。</p> 
     * @return PageNumber <p>页码，从 1 开始。不传默认为 1，最小值为 1。</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码，从 1 开始。不传默认为 1，最小值为 1。</p>
     * @param PageNumber <p>页码，从 1 开始。不传默认为 1，最小值为 1。</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页条数。不传默认为 50，取值范围 1~1000。</p> 
     * @return PageSize <p>每页条数。不传默认为 50，取值范围 1~1000。</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页条数。不传默认为 50，取值范围 1~1000。</p>
     * @param PageSize <p>每页条数。不传默认为 50，取值范围 1~1000。</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>模糊匹配串，命中邮箱(email LIKE '%Filter%')或用户资料中的全名(user_metadata.full_name ILIKE '%Filter%')。不传则不过滤。</p> 
     * @return Filter <p>模糊匹配串，命中邮箱(email LIKE '%Filter%')或用户资料中的全名(user_metadata.full_name ILIKE '%Filter%')。不传则不过滤。</p>
     */
    public String getFilter() {
        return this.Filter;
    }

    /**
     * Set <p>模糊匹配串，命中邮箱(email LIKE '%Filter%')或用户资料中的全名(user_metadata.full_name ILIKE '%Filter%')。不传则不过滤。</p>
     * @param Filter <p>模糊匹配串，命中邮箱(email LIKE '%Filter%')或用户资料中的全名(user_metadata.full_name ILIKE '%Filter%')。不传则不过滤。</p>
     */
    public void setFilter(String Filter) {
        this.Filter = Filter;
    }

    public DescribeAuthUsersRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAuthUsersRequest(DescribeAuthUsersRequest source) {
        if (source.EnvId != null) {
            this.EnvId = new String(source.EnvId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Filter != null) {
            this.Filter = new String(source.Filter);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnvId", this.EnvId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "Filter", this.Filter);

    }
}

