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

public class AIGWLLMModelPriceListResult extends AbstractModel {

    /**
    * <p>模型单价配置列表</p>
    */
    @SerializedName("DataList")
    @Expose
    private AIGWLLMModelPrice [] DataList;

    /**
    * <p>当前筛选条件下分页前的供应商列表，按供应商类型升序。</p>
    */
    @SerializedName("ProviderList")
    @Expose
    private AIGWLLMModelPriceProvider [] ProviderList;

    /**
    * <p>记录总数</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
     * Get <p>模型单价配置列表</p> 
     * @return DataList <p>模型单价配置列表</p>
     */
    public AIGWLLMModelPrice [] getDataList() {
        return this.DataList;
    }

    /**
     * Set <p>模型单价配置列表</p>
     * @param DataList <p>模型单价配置列表</p>
     */
    public void setDataList(AIGWLLMModelPrice [] DataList) {
        this.DataList = DataList;
    }

    /**
     * Get <p>当前筛选条件下分页前的供应商列表，按供应商类型升序。</p> 
     * @return ProviderList <p>当前筛选条件下分页前的供应商列表，按供应商类型升序。</p>
     */
    public AIGWLLMModelPriceProvider [] getProviderList() {
        return this.ProviderList;
    }

    /**
     * Set <p>当前筛选条件下分页前的供应商列表，按供应商类型升序。</p>
     * @param ProviderList <p>当前筛选条件下分页前的供应商列表，按供应商类型升序。</p>
     */
    public void setProviderList(AIGWLLMModelPriceProvider [] ProviderList) {
        this.ProviderList = ProviderList;
    }

    /**
     * Get <p>记录总数</p> 
     * @return TotalCount <p>记录总数</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>记录总数</p>
     * @param TotalCount <p>记录总数</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    public AIGWLLMModelPriceListResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPriceListResult(AIGWLLMModelPriceListResult source) {
        if (source.DataList != null) {
            this.DataList = new AIGWLLMModelPrice[source.DataList.length];
            for (int i = 0; i < source.DataList.length; i++) {
                this.DataList[i] = new AIGWLLMModelPrice(source.DataList[i]);
            }
        }
        if (source.ProviderList != null) {
            this.ProviderList = new AIGWLLMModelPriceProvider[source.ProviderList.length];
            for (int i = 0; i < source.ProviderList.length; i++) {
                this.ProviderList[i] = new AIGWLLMModelPriceProvider(source.ProviderList[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "DataList.", this.DataList);
        this.setParamArrayObj(map, prefix + "ProviderList.", this.ProviderList);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);

    }
}

