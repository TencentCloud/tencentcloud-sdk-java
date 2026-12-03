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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetL3ConnListResponse extends AbstractModel {

    /**
    * <p>互通规则列表</p>
    */
    @SerializedName("L3ConnList")
    @Expose
    private L3ConnInfo [] L3ConnList;

    /**
    * <p>互通规则总条数</p>
    */
    @SerializedName("Length")
    @Expose
    private Long Length;

    /**
    * <p>总页数</p>
    */
    @SerializedName("TotalPage")
    @Expose
    private Long TotalPage;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>互通规则列表</p> 
     * @return L3ConnList <p>互通规则列表</p>
     */
    public L3ConnInfo [] getL3ConnList() {
        return this.L3ConnList;
    }

    /**
     * Set <p>互通规则列表</p>
     * @param L3ConnList <p>互通规则列表</p>
     */
    public void setL3ConnList(L3ConnInfo [] L3ConnList) {
        this.L3ConnList = L3ConnList;
    }

    /**
     * Get <p>互通规则总条数</p> 
     * @return Length <p>互通规则总条数</p>
     */
    public Long getLength() {
        return this.Length;
    }

    /**
     * Set <p>互通规则总条数</p>
     * @param Length <p>互通规则总条数</p>
     */
    public void setLength(Long Length) {
        this.Length = Length;
    }

    /**
     * Get <p>总页数</p> 
     * @return TotalPage <p>总页数</p>
     */
    public Long getTotalPage() {
        return this.TotalPage;
    }

    /**
     * Set <p>总页数</p>
     * @param TotalPage <p>总页数</p>
     */
    public void setTotalPage(Long TotalPage) {
        this.TotalPage = TotalPage;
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

    public GetL3ConnListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetL3ConnListResponse(GetL3ConnListResponse source) {
        if (source.L3ConnList != null) {
            this.L3ConnList = new L3ConnInfo[source.L3ConnList.length];
            for (int i = 0; i < source.L3ConnList.length; i++) {
                this.L3ConnList[i] = new L3ConnInfo(source.L3ConnList[i]);
            }
        }
        if (source.Length != null) {
            this.Length = new Long(source.Length);
        }
        if (source.TotalPage != null) {
            this.TotalPage = new Long(source.TotalPage);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "L3ConnList.", this.L3ConnList);
        this.setParamSimple(map, prefix + "Length", this.Length);
        this.setParamSimple(map, prefix + "TotalPage", this.TotalPage);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

