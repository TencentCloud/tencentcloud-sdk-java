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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeBlobStatsResponse extends AbstractModel {

    /**
    * <p>请求与流量时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeSeries")
    @Expose
    private BlobTimeSeriesItem [] TimeSeries;

    /**
    * <p>存储容量快照曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Storage")
    @Expose
    private BlobStoragePoint [] Storage;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>请求与流量时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeSeries <p>请求与流量时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public BlobTimeSeriesItem [] getTimeSeries() {
        return this.TimeSeries;
    }

    /**
     * Set <p>请求与流量时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeSeries <p>请求与流量时序列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeSeries(BlobTimeSeriesItem [] TimeSeries) {
        this.TimeSeries = TimeSeries;
    }

    /**
     * Get <p>存储容量快照曲线</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Storage <p>存储容量快照曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public BlobStoragePoint [] getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>存储容量快照曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Storage <p>存储容量快照曲线</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorage(BlobStoragePoint [] Storage) {
        this.Storage = Storage;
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

    public DescribeBlobStatsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBlobStatsResponse(DescribeBlobStatsResponse source) {
        if (source.TimeSeries != null) {
            this.TimeSeries = new BlobTimeSeriesItem[source.TimeSeries.length];
            for (int i = 0; i < source.TimeSeries.length; i++) {
                this.TimeSeries[i] = new BlobTimeSeriesItem(source.TimeSeries[i]);
            }
        }
        if (source.Storage != null) {
            this.Storage = new BlobStoragePoint[source.Storage.length];
            for (int i = 0; i < source.Storage.length; i++) {
                this.Storage[i] = new BlobStoragePoint(source.Storage[i]);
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
        this.setParamArrayObj(map, prefix + "TimeSeries.", this.TimeSeries);
        this.setParamArrayObj(map, prefix + "Storage.", this.Storage);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

