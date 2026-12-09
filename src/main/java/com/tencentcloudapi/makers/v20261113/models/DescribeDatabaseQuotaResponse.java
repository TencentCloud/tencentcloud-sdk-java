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

public class DescribeDatabaseQuotaResponse extends AbstractModel {

    /**
    * <p>回显入参套餐。缺省 plan-free</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Plan")
    @Expose
    private String Plan;

    /**
    * <p>该套餐的库数上限。白名单 AppId 为 9007199254740991，表示不封顶</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>该 AppId 下未删除的库数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Used")
    @Expose
    private Long Used;

    /**
    * <p>套餐单库存储上限（MB）</p><p>默认值：100</p><p>Free 100、Pro 8192、Business 153600。</p>
    */
    @SerializedName("StorageQuotaMb")
    @Expose
    private Long StorageQuotaMb;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>回显入参套餐。缺省 plan-free</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Plan <p>回显入参套餐。缺省 plan-free</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPlan() {
        return this.Plan;
    }

    /**
     * Set <p>回显入参套餐。缺省 plan-free</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Plan <p>回显入参套餐。缺省 plan-free</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPlan(String Plan) {
        this.Plan = Plan;
    }

    /**
     * Get <p>该套餐的库数上限。白名单 AppId 为 9007199254740991，表示不封顶</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Limit <p>该套餐的库数上限。白名单 AppId 为 9007199254740991，表示不封顶</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>该套餐的库数上限。白名单 AppId 为 9007199254740991，表示不封顶</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Limit <p>该套餐的库数上限。白名单 AppId 为 9007199254740991，表示不封顶</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>该 AppId 下未删除的库数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Used <p>该 AppId 下未删除的库数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUsed() {
        return this.Used;
    }

    /**
     * Set <p>该 AppId 下未删除的库数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Used <p>该 AppId 下未删除的库数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUsed(Long Used) {
        this.Used = Used;
    }

    /**
     * Get <p>套餐单库存储上限（MB）</p><p>默认值：100</p><p>Free 100、Pro 8192、Business 153600。</p> 
     * @return StorageQuotaMb <p>套餐单库存储上限（MB）</p><p>默认值：100</p><p>Free 100、Pro 8192、Business 153600。</p>
     */
    public Long getStorageQuotaMb() {
        return this.StorageQuotaMb;
    }

    /**
     * Set <p>套餐单库存储上限（MB）</p><p>默认值：100</p><p>Free 100、Pro 8192、Business 153600。</p>
     * @param StorageQuotaMb <p>套餐单库存储上限（MB）</p><p>默认值：100</p><p>Free 100、Pro 8192、Business 153600。</p>
     */
    public void setStorageQuotaMb(Long StorageQuotaMb) {
        this.StorageQuotaMb = StorageQuotaMb;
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

    public DescribeDatabaseQuotaResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDatabaseQuotaResponse(DescribeDatabaseQuotaResponse source) {
        if (source.Plan != null) {
            this.Plan = new String(source.Plan);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Used != null) {
            this.Used = new Long(source.Used);
        }
        if (source.StorageQuotaMb != null) {
            this.StorageQuotaMb = new Long(source.StorageQuotaMb);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Plan", this.Plan);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Used", this.Used);
        this.setParamSimple(map, prefix + "StorageQuotaMb", this.StorageQuotaMb);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

