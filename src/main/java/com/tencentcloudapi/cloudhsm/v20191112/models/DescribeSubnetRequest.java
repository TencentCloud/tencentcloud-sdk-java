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
package com.tencentcloudapi.cloudhsm.v20191112.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSubnetRequest extends AbstractModel {

    /**
    * <p>返回数量。Limit需要在[1, 100]之间。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>偏移量。偏移量最小为0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>VpcId，可通过查询私有网络列表接口 DescribeVpc 获取或在vpc控制台查看。</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>过滤条件</p>
    */
    @SerializedName("SearchWord")
    @Expose
    private String SearchWord;

    /**
     * Get <p>返回数量。Limit需要在[1, 100]之间。</p> 
     * @return Limit <p>返回数量。Limit需要在[1, 100]之间。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数量。Limit需要在[1, 100]之间。</p>
     * @param Limit <p>返回数量。Limit需要在[1, 100]之间。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>偏移量。偏移量最小为0。</p> 
     * @return Offset <p>偏移量。偏移量最小为0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>偏移量。偏移量最小为0。</p>
     * @param Offset <p>偏移量。偏移量最小为0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>VpcId，可通过查询私有网络列表接口 DescribeVpc 获取或在vpc控制台查看。</p> 
     * @return VpcId <p>VpcId，可通过查询私有网络列表接口 DescribeVpc 获取或在vpc控制台查看。</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VpcId，可通过查询私有网络列表接口 DescribeVpc 获取或在vpc控制台查看。</p>
     * @param VpcId <p>VpcId，可通过查询私有网络列表接口 DescribeVpc 获取或在vpc控制台查看。</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>过滤条件</p> 
     * @return SearchWord <p>过滤条件</p>
     */
    public String getSearchWord() {
        return this.SearchWord;
    }

    /**
     * Set <p>过滤条件</p>
     * @param SearchWord <p>过滤条件</p>
     */
    public void setSearchWord(String SearchWord) {
        this.SearchWord = SearchWord;
    }

    public DescribeSubnetRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSubnetRequest(DescribeSubnetRequest source) {
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SearchWord != null) {
            this.SearchWord = new String(source.SearchWord);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SearchWord", this.SearchWord);

    }
}

