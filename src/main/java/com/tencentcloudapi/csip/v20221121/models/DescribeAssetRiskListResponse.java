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

public class DescribeAssetRiskListResponse extends AbstractModel {

    /**
    * <p>资产视角下风险数量</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>资产视角下风险列表</p>
    */
    @SerializedName("AssetRiskList")
    @Expose
    private AssetRiskItem [] AssetRiskList;

    /**
    * <p>等保规范名称集合</p>
    */
    @SerializedName("StandardNameList")
    @Expose
    private StandardItem [] StandardNameList;

    /**
    * <p>资产类型集合</p>
    */
    @SerializedName("AssetTypeList")
    @Expose
    private AttributeOptionSet [] AssetTypeList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>资产视角下风险数量</p> 
     * @return TotalCount <p>资产视角下风险数量</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>资产视角下风险数量</p>
     * @param TotalCount <p>资产视角下风险数量</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>资产视角下风险列表</p> 
     * @return AssetRiskList <p>资产视角下风险列表</p>
     */
    public AssetRiskItem [] getAssetRiskList() {
        return this.AssetRiskList;
    }

    /**
     * Set <p>资产视角下风险列表</p>
     * @param AssetRiskList <p>资产视角下风险列表</p>
     */
    public void setAssetRiskList(AssetRiskItem [] AssetRiskList) {
        this.AssetRiskList = AssetRiskList;
    }

    /**
     * Get <p>等保规范名称集合</p> 
     * @return StandardNameList <p>等保规范名称集合</p>
     */
    public StandardItem [] getStandardNameList() {
        return this.StandardNameList;
    }

    /**
     * Set <p>等保规范名称集合</p>
     * @param StandardNameList <p>等保规范名称集合</p>
     */
    public void setStandardNameList(StandardItem [] StandardNameList) {
        this.StandardNameList = StandardNameList;
    }

    /**
     * Get <p>资产类型集合</p> 
     * @return AssetTypeList <p>资产类型集合</p>
     */
    public AttributeOptionSet [] getAssetTypeList() {
        return this.AssetTypeList;
    }

    /**
     * Set <p>资产类型集合</p>
     * @param AssetTypeList <p>资产类型集合</p>
     */
    public void setAssetTypeList(AttributeOptionSet [] AssetTypeList) {
        this.AssetTypeList = AssetTypeList;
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

    public DescribeAssetRiskListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAssetRiskListResponse(DescribeAssetRiskListResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.AssetRiskList != null) {
            this.AssetRiskList = new AssetRiskItem[source.AssetRiskList.length];
            for (int i = 0; i < source.AssetRiskList.length; i++) {
                this.AssetRiskList[i] = new AssetRiskItem(source.AssetRiskList[i]);
            }
        }
        if (source.StandardNameList != null) {
            this.StandardNameList = new StandardItem[source.StandardNameList.length];
            for (int i = 0; i < source.StandardNameList.length; i++) {
                this.StandardNameList[i] = new StandardItem(source.StandardNameList[i]);
            }
        }
        if (source.AssetTypeList != null) {
            this.AssetTypeList = new AttributeOptionSet[source.AssetTypeList.length];
            for (int i = 0; i < source.AssetTypeList.length; i++) {
                this.AssetTypeList[i] = new AttributeOptionSet(source.AssetTypeList[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "AssetRiskList.", this.AssetRiskList);
        this.setParamArrayObj(map, prefix + "StandardNameList.", this.StandardNameList);
        this.setParamArrayObj(map, prefix + "AssetTypeList.", this.AssetTypeList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

