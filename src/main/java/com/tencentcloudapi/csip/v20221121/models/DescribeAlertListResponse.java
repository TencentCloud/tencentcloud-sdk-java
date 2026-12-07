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

public class DescribeAlertListResponse extends AbstractModel {

    /**
    * <p>全量告警列表</p>
    */
    @SerializedName("AlertList")
    @Expose
    private AlertInfo [] AlertList;

    /**
    * <p>告警大类数量</p>
    */
    @SerializedName("AlertTypeCount")
    @Expose
    private TagCount [] AlertTypeCount;

    /**
    * <p>告警总数</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>0：succeed 1：timeout</p>
    */
    @SerializedName("ReturnCode")
    @Expose
    private Long ReturnCode;

    /**
    * <p>返回状态信息</p>
    */
    @SerializedName("ReturnMsg")
    @Expose
    private String ReturnMsg;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>全量告警列表</p> 
     * @return AlertList <p>全量告警列表</p>
     */
    public AlertInfo [] getAlertList() {
        return this.AlertList;
    }

    /**
     * Set <p>全量告警列表</p>
     * @param AlertList <p>全量告警列表</p>
     */
    public void setAlertList(AlertInfo [] AlertList) {
        this.AlertList = AlertList;
    }

    /**
     * Get <p>告警大类数量</p> 
     * @return AlertTypeCount <p>告警大类数量</p>
     */
    public TagCount [] getAlertTypeCount() {
        return this.AlertTypeCount;
    }

    /**
     * Set <p>告警大类数量</p>
     * @param AlertTypeCount <p>告警大类数量</p>
     */
    public void setAlertTypeCount(TagCount [] AlertTypeCount) {
        this.AlertTypeCount = AlertTypeCount;
    }

    /**
     * Get <p>告警总数</p> 
     * @return TotalCount <p>告警总数</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>告警总数</p>
     * @param TotalCount <p>告警总数</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>0：succeed 1：timeout</p> 
     * @return ReturnCode <p>0：succeed 1：timeout</p>
     */
    public Long getReturnCode() {
        return this.ReturnCode;
    }

    /**
     * Set <p>0：succeed 1：timeout</p>
     * @param ReturnCode <p>0：succeed 1：timeout</p>
     */
    public void setReturnCode(Long ReturnCode) {
        this.ReturnCode = ReturnCode;
    }

    /**
     * Get <p>返回状态信息</p> 
     * @return ReturnMsg <p>返回状态信息</p>
     */
    public String getReturnMsg() {
        return this.ReturnMsg;
    }

    /**
     * Set <p>返回状态信息</p>
     * @param ReturnMsg <p>返回状态信息</p>
     */
    public void setReturnMsg(String ReturnMsg) {
        this.ReturnMsg = ReturnMsg;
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

    public DescribeAlertListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAlertListResponse(DescribeAlertListResponse source) {
        if (source.AlertList != null) {
            this.AlertList = new AlertInfo[source.AlertList.length];
            for (int i = 0; i < source.AlertList.length; i++) {
                this.AlertList[i] = new AlertInfo(source.AlertList[i]);
            }
        }
        if (source.AlertTypeCount != null) {
            this.AlertTypeCount = new TagCount[source.AlertTypeCount.length];
            for (int i = 0; i < source.AlertTypeCount.length; i++) {
                this.AlertTypeCount[i] = new TagCount(source.AlertTypeCount[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ReturnCode != null) {
            this.ReturnCode = new Long(source.ReturnCode);
        }
        if (source.ReturnMsg != null) {
            this.ReturnMsg = new String(source.ReturnMsg);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "AlertList.", this.AlertList);
        this.setParamArrayObj(map, prefix + "AlertTypeCount.", this.AlertTypeCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "ReturnCode", this.ReturnCode);
        this.setParamSimple(map, prefix + "ReturnMsg", this.ReturnMsg);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

