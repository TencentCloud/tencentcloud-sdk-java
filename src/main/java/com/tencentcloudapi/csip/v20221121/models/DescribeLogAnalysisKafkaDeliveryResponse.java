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

public class DescribeLogAnalysisKafkaDeliveryResponse extends AbstractModel {

    /**
    * <p>多账号场景下数据来源成员AppId列表</p>
    */
    @SerializedName("SourceAppIds")
    @Expose
    private Long [] SourceAppIds;

    /**
    * <p>kafka接入配置</p>
    */
    @SerializedName("KafkaConfig")
    @Expose
    private KafkaConfigDetailV2 KafkaConfig;

    /**
    * <p>按日志分类聚合的投递配置</p>
    */
    @SerializedName("DeliveryCategories")
    @Expose
    private LogAnalysisDeliveryCategory [] DeliveryCategories;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>多账号场景下数据来源成员AppId列表</p> 
     * @return SourceAppIds <p>多账号场景下数据来源成员AppId列表</p>
     */
    public Long [] getSourceAppIds() {
        return this.SourceAppIds;
    }

    /**
     * Set <p>多账号场景下数据来源成员AppId列表</p>
     * @param SourceAppIds <p>多账号场景下数据来源成员AppId列表</p>
     */
    public void setSourceAppIds(Long [] SourceAppIds) {
        this.SourceAppIds = SourceAppIds;
    }

    /**
     * Get <p>kafka接入配置</p> 
     * @return KafkaConfig <p>kafka接入配置</p>
     */
    public KafkaConfigDetailV2 getKafkaConfig() {
        return this.KafkaConfig;
    }

    /**
     * Set <p>kafka接入配置</p>
     * @param KafkaConfig <p>kafka接入配置</p>
     */
    public void setKafkaConfig(KafkaConfigDetailV2 KafkaConfig) {
        this.KafkaConfig = KafkaConfig;
    }

    /**
     * Get <p>按日志分类聚合的投递配置</p> 
     * @return DeliveryCategories <p>按日志分类聚合的投递配置</p>
     */
    public LogAnalysisDeliveryCategory [] getDeliveryCategories() {
        return this.DeliveryCategories;
    }

    /**
     * Set <p>按日志分类聚合的投递配置</p>
     * @param DeliveryCategories <p>按日志分类聚合的投递配置</p>
     */
    public void setDeliveryCategories(LogAnalysisDeliveryCategory [] DeliveryCategories) {
        this.DeliveryCategories = DeliveryCategories;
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

    public DescribeLogAnalysisKafkaDeliveryResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogAnalysisKafkaDeliveryResponse(DescribeLogAnalysisKafkaDeliveryResponse source) {
        if (source.SourceAppIds != null) {
            this.SourceAppIds = new Long[source.SourceAppIds.length];
            for (int i = 0; i < source.SourceAppIds.length; i++) {
                this.SourceAppIds[i] = new Long(source.SourceAppIds[i]);
            }
        }
        if (source.KafkaConfig != null) {
            this.KafkaConfig = new KafkaConfigDetailV2(source.KafkaConfig);
        }
        if (source.DeliveryCategories != null) {
            this.DeliveryCategories = new LogAnalysisDeliveryCategory[source.DeliveryCategories.length];
            for (int i = 0; i < source.DeliveryCategories.length; i++) {
                this.DeliveryCategories[i] = new LogAnalysisDeliveryCategory(source.DeliveryCategories[i]);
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
        this.setParamArraySimple(map, prefix + "SourceAppIds.", this.SourceAppIds);
        this.setParamObj(map, prefix + "KafkaConfig.", this.KafkaConfig);
        this.setParamArrayObj(map, prefix + "DeliveryCategories.", this.DeliveryCategories);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

