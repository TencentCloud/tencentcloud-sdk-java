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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeVulFixRecommendListResponse extends AbstractModel {

    /**
    * <p>漏洞列表。首项固定为当前漏洞（IsCurrent=true），其余为推荐合并修复的漏洞</p>
    */
    @SerializedName("Data")
    @Expose
    private VulFixRecommendItem [] Data;

    /**
    * <p>总数量，含当前漏洞</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>推荐漏洞数量，不含当前漏洞</p>
    */
    @SerializedName("RecommendCount")
    @Expose
    private Long RecommendCount;

    /**
    * <p>当前漏洞在所选资产上命中的组件名称列表，用于前端展示「相同资产+相同组件」提示</p>
    */
    @SerializedName("BaseComponents")
    @Expose
    private String [] BaseComponents;

    /**
    * <p>全量漏洞ID列表（含当前漏洞）。用于前端跨页全选后提交修复任务，避免分页导致漏选</p>
    */
    @SerializedName("AllVulIds")
    @Expose
    private Long [] AllVulIds;

    /**
    * <p>推荐结果是否被截断。<br>true 表示所选资产数超过 500，或推荐漏洞数超过 50，本次未返回完整推荐</p>
    */
    @SerializedName("Truncated")
    @Expose
    private Boolean Truncated;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>漏洞列表。首项固定为当前漏洞（IsCurrent=true），其余为推荐合并修复的漏洞</p> 
     * @return Data <p>漏洞列表。首项固定为当前漏洞（IsCurrent=true），其余为推荐合并修复的漏洞</p>
     */
    public VulFixRecommendItem [] getData() {
        return this.Data;
    }

    /**
     * Set <p>漏洞列表。首项固定为当前漏洞（IsCurrent=true），其余为推荐合并修复的漏洞</p>
     * @param Data <p>漏洞列表。首项固定为当前漏洞（IsCurrent=true），其余为推荐合并修复的漏洞</p>
     */
    public void setData(VulFixRecommendItem [] Data) {
        this.Data = Data;
    }

    /**
     * Get <p>总数量，含当前漏洞</p> 
     * @return TotalCount <p>总数量，含当前漏洞</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>总数量，含当前漏洞</p>
     * @param TotalCount <p>总数量，含当前漏洞</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>推荐漏洞数量，不含当前漏洞</p> 
     * @return RecommendCount <p>推荐漏洞数量，不含当前漏洞</p>
     */
    public Long getRecommendCount() {
        return this.RecommendCount;
    }

    /**
     * Set <p>推荐漏洞数量，不含当前漏洞</p>
     * @param RecommendCount <p>推荐漏洞数量，不含当前漏洞</p>
     */
    public void setRecommendCount(Long RecommendCount) {
        this.RecommendCount = RecommendCount;
    }

    /**
     * Get <p>当前漏洞在所选资产上命中的组件名称列表，用于前端展示「相同资产+相同组件」提示</p> 
     * @return BaseComponents <p>当前漏洞在所选资产上命中的组件名称列表，用于前端展示「相同资产+相同组件」提示</p>
     */
    public String [] getBaseComponents() {
        return this.BaseComponents;
    }

    /**
     * Set <p>当前漏洞在所选资产上命中的组件名称列表，用于前端展示「相同资产+相同组件」提示</p>
     * @param BaseComponents <p>当前漏洞在所选资产上命中的组件名称列表，用于前端展示「相同资产+相同组件」提示</p>
     */
    public void setBaseComponents(String [] BaseComponents) {
        this.BaseComponents = BaseComponents;
    }

    /**
     * Get <p>全量漏洞ID列表（含当前漏洞）。用于前端跨页全选后提交修复任务，避免分页导致漏选</p> 
     * @return AllVulIds <p>全量漏洞ID列表（含当前漏洞）。用于前端跨页全选后提交修复任务，避免分页导致漏选</p>
     */
    public Long [] getAllVulIds() {
        return this.AllVulIds;
    }

    /**
     * Set <p>全量漏洞ID列表（含当前漏洞）。用于前端跨页全选后提交修复任务，避免分页导致漏选</p>
     * @param AllVulIds <p>全量漏洞ID列表（含当前漏洞）。用于前端跨页全选后提交修复任务，避免分页导致漏选</p>
     */
    public void setAllVulIds(Long [] AllVulIds) {
        this.AllVulIds = AllVulIds;
    }

    /**
     * Get <p>推荐结果是否被截断。<br>true 表示所选资产数超过 500，或推荐漏洞数超过 50，本次未返回完整推荐</p> 
     * @return Truncated <p>推荐结果是否被截断。<br>true 表示所选资产数超过 500，或推荐漏洞数超过 50，本次未返回完整推荐</p>
     */
    public Boolean getTruncated() {
        return this.Truncated;
    }

    /**
     * Set <p>推荐结果是否被截断。<br>true 表示所选资产数超过 500，或推荐漏洞数超过 50，本次未返回完整推荐</p>
     * @param Truncated <p>推荐结果是否被截断。<br>true 表示所选资产数超过 500，或推荐漏洞数超过 50，本次未返回完整推荐</p>
     */
    public void setTruncated(Boolean Truncated) {
        this.Truncated = Truncated;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeVulFixRecommendListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVulFixRecommendListResponse(DescribeVulFixRecommendListResponse source) {
        if (source.Data != null) {
            this.Data = new VulFixRecommendItem[source.Data.length];
            for (int i = 0; i < source.Data.length; i++) {
                this.Data[i] = new VulFixRecommendItem(source.Data[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.RecommendCount != null) {
            this.RecommendCount = new Long(source.RecommendCount);
        }
        if (source.BaseComponents != null) {
            this.BaseComponents = new String[source.BaseComponents.length];
            for (int i = 0; i < source.BaseComponents.length; i++) {
                this.BaseComponents[i] = new String(source.BaseComponents[i]);
            }
        }
        if (source.AllVulIds != null) {
            this.AllVulIds = new Long[source.AllVulIds.length];
            for (int i = 0; i < source.AllVulIds.length; i++) {
                this.AllVulIds[i] = new Long(source.AllVulIds[i]);
            }
        }
        if (source.Truncated != null) {
            this.Truncated = new Boolean(source.Truncated);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Data.", this.Data);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "RecommendCount", this.RecommendCount);
        this.setParamArraySimple(map, prefix + "BaseComponents.", this.BaseComponents);
        this.setParamArraySimple(map, prefix + "AllVulIds.", this.AllVulIds);
        this.setParamSimple(map, prefix + "Truncated", this.Truncated);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

