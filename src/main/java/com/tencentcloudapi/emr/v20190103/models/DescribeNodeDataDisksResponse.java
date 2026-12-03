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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeNodeDataDisksResponse extends AbstractModel {

    /**
    * <p>总数量</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>云盘列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CBSList")
    @Expose
    private CBSInstance [] CBSList;

    /**
    * <p>云盘最大容量</p>
    */
    @SerializedName("MaxSize")
    @Expose
    private Long MaxSize;

    /**
    * <p>云硬盘最大额外性能值</p>
    */
    @SerializedName("MaxThroughputPerformance")
    @Expose
    private Long MaxThroughputPerformance;

    /**
    * <p>云硬盘可调整额外性能的范围</p>
    */
    @SerializedName("ExtraPerformanceRange")
    @Expose
    private Long [] ExtraPerformanceRange;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>总数量</p> 
     * @return TotalCount <p>总数量</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>总数量</p>
     * @param TotalCount <p>总数量</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>云盘列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CBSList <p>云盘列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CBSInstance [] getCBSList() {
        return this.CBSList;
    }

    /**
     * Set <p>云盘列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CBSList <p>云盘列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCBSList(CBSInstance [] CBSList) {
        this.CBSList = CBSList;
    }

    /**
     * Get <p>云盘最大容量</p> 
     * @return MaxSize <p>云盘最大容量</p>
     */
    public Long getMaxSize() {
        return this.MaxSize;
    }

    /**
     * Set <p>云盘最大容量</p>
     * @param MaxSize <p>云盘最大容量</p>
     */
    public void setMaxSize(Long MaxSize) {
        this.MaxSize = MaxSize;
    }

    /**
     * Get <p>云硬盘最大额外性能值</p> 
     * @return MaxThroughputPerformance <p>云硬盘最大额外性能值</p>
     */
    public Long getMaxThroughputPerformance() {
        return this.MaxThroughputPerformance;
    }

    /**
     * Set <p>云硬盘最大额外性能值</p>
     * @param MaxThroughputPerformance <p>云硬盘最大额外性能值</p>
     */
    public void setMaxThroughputPerformance(Long MaxThroughputPerformance) {
        this.MaxThroughputPerformance = MaxThroughputPerformance;
    }

    /**
     * Get <p>云硬盘可调整额外性能的范围</p> 
     * @return ExtraPerformanceRange <p>云硬盘可调整额外性能的范围</p>
     */
    public Long [] getExtraPerformanceRange() {
        return this.ExtraPerformanceRange;
    }

    /**
     * Set <p>云硬盘可调整额外性能的范围</p>
     * @param ExtraPerformanceRange <p>云硬盘可调整额外性能的范围</p>
     */
    public void setExtraPerformanceRange(Long [] ExtraPerformanceRange) {
        this.ExtraPerformanceRange = ExtraPerformanceRange;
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

    public DescribeNodeDataDisksResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeNodeDataDisksResponse(DescribeNodeDataDisksResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.CBSList != null) {
            this.CBSList = new CBSInstance[source.CBSList.length];
            for (int i = 0; i < source.CBSList.length; i++) {
                this.CBSList[i] = new CBSInstance(source.CBSList[i]);
            }
        }
        if (source.MaxSize != null) {
            this.MaxSize = new Long(source.MaxSize);
        }
        if (source.MaxThroughputPerformance != null) {
            this.MaxThroughputPerformance = new Long(source.MaxThroughputPerformance);
        }
        if (source.ExtraPerformanceRange != null) {
            this.ExtraPerformanceRange = new Long[source.ExtraPerformanceRange.length];
            for (int i = 0; i < source.ExtraPerformanceRange.length; i++) {
                this.ExtraPerformanceRange[i] = new Long(source.ExtraPerformanceRange[i]);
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
        this.setParamArrayObj(map, prefix + "CBSList.", this.CBSList);
        this.setParamSimple(map, prefix + "MaxSize", this.MaxSize);
        this.setParamSimple(map, prefix + "MaxThroughputPerformance", this.MaxThroughputPerformance);
        this.setParamArraySimple(map, prefix + "ExtraPerformanceRange.", this.ExtraPerformanceRange);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

