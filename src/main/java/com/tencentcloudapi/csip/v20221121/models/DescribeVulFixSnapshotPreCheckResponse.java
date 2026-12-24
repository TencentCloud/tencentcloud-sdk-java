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

public class DescribeVulFixSnapshotPreCheckResponse extends AbstractModel {

    /**
    * <p>所选主机总数，按实例ID去重</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>所选LH主机数量</p>
    */
    @SerializedName("LighthouseCount")
    @Expose
    private Long LighthouseCount;

    /**
    * <p>命中近期可复用快照的LH主机数量</p>
    */
    @SerializedName("ReusableSnapshotCount")
    @Expose
    private Long ReusableSnapshotCount;

    /**
    * <p>无法新建或无法确认快照可用性的LH主机数量</p>
    */
    @SerializedName("SnapshotUnavailableCount")
    @Expose
    private Long SnapshotUnavailableCount;

    /**
    * <p>快照异常主机明细，无异常时返回空数组</p>
    */
    @SerializedName("Data")
    @Expose
    private VulFixSnapshotPreCheckItem [] Data;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>所选主机总数，按实例ID去重</p> 
     * @return TotalCount <p>所选主机总数，按实例ID去重</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>所选主机总数，按实例ID去重</p>
     * @param TotalCount <p>所选主机总数，按实例ID去重</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>所选LH主机数量</p> 
     * @return LighthouseCount <p>所选LH主机数量</p>
     */
    public Long getLighthouseCount() {
        return this.LighthouseCount;
    }

    /**
     * Set <p>所选LH主机数量</p>
     * @param LighthouseCount <p>所选LH主机数量</p>
     */
    public void setLighthouseCount(Long LighthouseCount) {
        this.LighthouseCount = LighthouseCount;
    }

    /**
     * Get <p>命中近期可复用快照的LH主机数量</p> 
     * @return ReusableSnapshotCount <p>命中近期可复用快照的LH主机数量</p>
     */
    public Long getReusableSnapshotCount() {
        return this.ReusableSnapshotCount;
    }

    /**
     * Set <p>命中近期可复用快照的LH主机数量</p>
     * @param ReusableSnapshotCount <p>命中近期可复用快照的LH主机数量</p>
     */
    public void setReusableSnapshotCount(Long ReusableSnapshotCount) {
        this.ReusableSnapshotCount = ReusableSnapshotCount;
    }

    /**
     * Get <p>无法新建或无法确认快照可用性的LH主机数量</p> 
     * @return SnapshotUnavailableCount <p>无法新建或无法确认快照可用性的LH主机数量</p>
     */
    public Long getSnapshotUnavailableCount() {
        return this.SnapshotUnavailableCount;
    }

    /**
     * Set <p>无法新建或无法确认快照可用性的LH主机数量</p>
     * @param SnapshotUnavailableCount <p>无法新建或无法确认快照可用性的LH主机数量</p>
     */
    public void setSnapshotUnavailableCount(Long SnapshotUnavailableCount) {
        this.SnapshotUnavailableCount = SnapshotUnavailableCount;
    }

    /**
     * Get <p>快照异常主机明细，无异常时返回空数组</p> 
     * @return Data <p>快照异常主机明细，无异常时返回空数组</p>
     */
    public VulFixSnapshotPreCheckItem [] getData() {
        return this.Data;
    }

    /**
     * Set <p>快照异常主机明细，无异常时返回空数组</p>
     * @param Data <p>快照异常主机明细，无异常时返回空数组</p>
     */
    public void setData(VulFixSnapshotPreCheckItem [] Data) {
        this.Data = Data;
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

    public DescribeVulFixSnapshotPreCheckResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVulFixSnapshotPreCheckResponse(DescribeVulFixSnapshotPreCheckResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.LighthouseCount != null) {
            this.LighthouseCount = new Long(source.LighthouseCount);
        }
        if (source.ReusableSnapshotCount != null) {
            this.ReusableSnapshotCount = new Long(source.ReusableSnapshotCount);
        }
        if (source.SnapshotUnavailableCount != null) {
            this.SnapshotUnavailableCount = new Long(source.SnapshotUnavailableCount);
        }
        if (source.Data != null) {
            this.Data = new VulFixSnapshotPreCheckItem[source.Data.length];
            for (int i = 0; i < source.Data.length; i++) {
                this.Data[i] = new VulFixSnapshotPreCheckItem(source.Data[i]);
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
        this.setParamSimple(map, prefix + "LighthouseCount", this.LighthouseCount);
        this.setParamSimple(map, prefix + "ReusableSnapshotCount", this.ReusableSnapshotCount);
        this.setParamSimple(map, prefix + "SnapshotUnavailableCount", this.SnapshotUnavailableCount);
        this.setParamArrayObj(map, prefix + "Data.", this.Data);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

