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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeBaselineListResponse extends AbstractModel {

    /**
    * <p>总量</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>基线标准列表</p>
    */
    @SerializedName("BaselineList")
    @Expose
    private Baseline [] BaselineList;

    /**
    * <p>供应商列表</p>
    */
    @SerializedName("SupplierList")
    @Expose
    private String [] SupplierList;

    /**
    * <p>模型名称列表</p>
    */
    @SerializedName("ModelNameList")
    @Expose
    private String [] ModelNameList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>总量</p> 
     * @return TotalCount <p>总量</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>总量</p>
     * @param TotalCount <p>总量</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>基线标准列表</p> 
     * @return BaselineList <p>基线标准列表</p>
     */
    public Baseline [] getBaselineList() {
        return this.BaselineList;
    }

    /**
     * Set <p>基线标准列表</p>
     * @param BaselineList <p>基线标准列表</p>
     */
    public void setBaselineList(Baseline [] BaselineList) {
        this.BaselineList = BaselineList;
    }

    /**
     * Get <p>供应商列表</p> 
     * @return SupplierList <p>供应商列表</p>
     */
    public String [] getSupplierList() {
        return this.SupplierList;
    }

    /**
     * Set <p>供应商列表</p>
     * @param SupplierList <p>供应商列表</p>
     */
    public void setSupplierList(String [] SupplierList) {
        this.SupplierList = SupplierList;
    }

    /**
     * Get <p>模型名称列表</p> 
     * @return ModelNameList <p>模型名称列表</p>
     */
    public String [] getModelNameList() {
        return this.ModelNameList;
    }

    /**
     * Set <p>模型名称列表</p>
     * @param ModelNameList <p>模型名称列表</p>
     */
    public void setModelNameList(String [] ModelNameList) {
        this.ModelNameList = ModelNameList;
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

    public DescribeBaselineListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBaselineListResponse(DescribeBaselineListResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.BaselineList != null) {
            this.BaselineList = new Baseline[source.BaselineList.length];
            for (int i = 0; i < source.BaselineList.length; i++) {
                this.BaselineList[i] = new Baseline(source.BaselineList[i]);
            }
        }
        if (source.SupplierList != null) {
            this.SupplierList = new String[source.SupplierList.length];
            for (int i = 0; i < source.SupplierList.length; i++) {
                this.SupplierList[i] = new String(source.SupplierList[i]);
            }
        }
        if (source.ModelNameList != null) {
            this.ModelNameList = new String[source.ModelNameList.length];
            for (int i = 0; i < source.ModelNameList.length; i++) {
                this.ModelNameList[i] = new String(source.ModelNameList[i]);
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
        this.setParamArrayObj(map, prefix + "BaselineList.", this.BaselineList);
        this.setParamArraySimple(map, prefix + "SupplierList.", this.SupplierList);
        this.setParamArraySimple(map, prefix + "ModelNameList.", this.ModelNameList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

