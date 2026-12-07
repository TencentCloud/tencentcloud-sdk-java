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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSyncCompareDiffItemsResponse extends AbstractModel {

    /**
    * <p>查询结果的数量</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>查询结果详情</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Items")
    @Expose
    private DiffChunkItem [] Items;

    /**
    * <p>完整不一致详情下载URL，仅前端下载使用。</p>
    */
    @SerializedName("DownloadUrl")
    @Expose
    private String DownloadUrl;

    /**
    * <p>完整不一致行数</p>
    */
    @SerializedName("FullCount")
    @Expose
    private Long FullCount;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>查询结果的数量</p> 
     * @return TotalCount <p>查询结果的数量</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>查询结果的数量</p>
     * @param TotalCount <p>查询结果的数量</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>查询结果详情</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Items <p>查询结果详情</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DiffChunkItem [] getItems() {
        return this.Items;
    }

    /**
     * Set <p>查询结果详情</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Items <p>查询结果详情</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setItems(DiffChunkItem [] Items) {
        this.Items = Items;
    }

    /**
     * Get <p>完整不一致详情下载URL，仅前端下载使用。</p> 
     * @return DownloadUrl <p>完整不一致详情下载URL，仅前端下载使用。</p>
     */
    public String getDownloadUrl() {
        return this.DownloadUrl;
    }

    /**
     * Set <p>完整不一致详情下载URL，仅前端下载使用。</p>
     * @param DownloadUrl <p>完整不一致详情下载URL，仅前端下载使用。</p>
     */
    public void setDownloadUrl(String DownloadUrl) {
        this.DownloadUrl = DownloadUrl;
    }

    /**
     * Get <p>完整不一致行数</p> 
     * @return FullCount <p>完整不一致行数</p>
     */
    public Long getFullCount() {
        return this.FullCount;
    }

    /**
     * Set <p>完整不一致行数</p>
     * @param FullCount <p>完整不一致行数</p>
     */
    public void setFullCount(Long FullCount) {
        this.FullCount = FullCount;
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

    public DescribeSyncCompareDiffItemsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSyncCompareDiffItemsResponse(DescribeSyncCompareDiffItemsResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.Items != null) {
            this.Items = new DiffChunkItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new DiffChunkItem(source.Items[i]);
            }
        }
        if (source.DownloadUrl != null) {
            this.DownloadUrl = new String(source.DownloadUrl);
        }
        if (source.FullCount != null) {
            this.FullCount = new Long(source.FullCount);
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
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "DownloadUrl", this.DownloadUrl);
        this.setParamSimple(map, prefix + "FullCount", this.FullCount);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

