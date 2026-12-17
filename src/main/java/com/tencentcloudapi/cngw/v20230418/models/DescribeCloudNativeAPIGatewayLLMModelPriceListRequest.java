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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCloudNativeAPIGatewayLLMModelPriceListRequest extends AbstractModel {

    /**
    * <p>网关实例Id</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * 过滤条件，Name支持Provider、PriceType、PriceUnit、CustomProviderName、CustomProviderId、SceneType；SceneType仅作分类，不改变价格唯一身份。
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>模型服务/模型供应商 关键字模糊查询</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>分页查询限制</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>分页查询偏移量</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 是否仅返回可应用官方价的单价。可选且不设置默认值；显式传入优先于旧拼写OnlyAppliableOfficialPrice，包括false。
    */
    @SerializedName("OnlyApplicableOfficialPrice")
    @Expose
    private Boolean OnlyApplicableOfficialPrice;

    /**
     * Get <p>网关实例Id</p> 
     * @return GatewayId <p>网关实例Id</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例Id</p>
     * @param GatewayId <p>网关实例Id</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get 过滤条件，Name支持Provider、PriceType、PriceUnit、CustomProviderName、CustomProviderId、SceneType；SceneType仅作分类，不改变价格唯一身份。 
     * @return Filters 过滤条件，Name支持Provider、PriceType、PriceUnit、CustomProviderName、CustomProviderId、SceneType；SceneType仅作分类，不改变价格唯一身份。
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set 过滤条件，Name支持Provider、PriceType、PriceUnit、CustomProviderName、CustomProviderId、SceneType；SceneType仅作分类，不改变价格唯一身份。
     * @param Filters 过滤条件，Name支持Provider、PriceType、PriceUnit、CustomProviderName、CustomProviderId、SceneType；SceneType仅作分类，不改变价格唯一身份。
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>模型服务/模型供应商 关键字模糊查询</p> 
     * @return Keyword <p>模型服务/模型供应商 关键字模糊查询</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>模型服务/模型供应商 关键字模糊查询</p>
     * @param Keyword <p>模型服务/模型供应商 关键字模糊查询</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>分页查询限制</p> 
     * @return Limit <p>分页查询限制</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页查询限制</p>
     * @param Limit <p>分页查询限制</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>分页查询偏移量</p> 
     * @return Offset <p>分页查询偏移量</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页查询偏移量</p>
     * @param Offset <p>分页查询偏移量</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 是否仅返回可应用官方价的单价。可选且不设置默认值；显式传入优先于旧拼写OnlyAppliableOfficialPrice，包括false。 
     * @return OnlyApplicableOfficialPrice 是否仅返回可应用官方价的单价。可选且不设置默认值；显式传入优先于旧拼写OnlyAppliableOfficialPrice，包括false。
     */
    public Boolean getOnlyApplicableOfficialPrice() {
        return this.OnlyApplicableOfficialPrice;
    }

    /**
     * Set 是否仅返回可应用官方价的单价。可选且不设置默认值；显式传入优先于旧拼写OnlyAppliableOfficialPrice，包括false。
     * @param OnlyApplicableOfficialPrice 是否仅返回可应用官方价的单价。可选且不设置默认值；显式传入优先于旧拼写OnlyAppliableOfficialPrice，包括false。
     */
    public void setOnlyApplicableOfficialPrice(Boolean OnlyApplicableOfficialPrice) {
        this.OnlyApplicableOfficialPrice = OnlyApplicableOfficialPrice;
    }

    public DescribeCloudNativeAPIGatewayLLMModelPriceListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayLLMModelPriceListRequest(DescribeCloudNativeAPIGatewayLLMModelPriceListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.OnlyApplicableOfficialPrice != null) {
            this.OnlyApplicableOfficialPrice = new Boolean(source.OnlyApplicableOfficialPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "OnlyApplicableOfficialPrice", this.OnlyApplicableOfficialPrice);

    }
}

