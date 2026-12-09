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
package com.tencentcloudapi.hai.v20230812.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ServiceRefundDetail extends AbstractModel {

    /**
    * <p>服务ID</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>退款金额（元）</p>
    */
    @SerializedName("Refunds")
    @Expose
    private Float Refunds;

    /**
    * <p>价格计算详情（计费公式）</p>
    */
    @SerializedName("PriceDetail")
    @Expose
    private String PriceDetail;

    /**
     * Get <p>服务ID</p> 
     * @return ServiceId <p>服务ID</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>服务ID</p>
     * @param ServiceId <p>服务ID</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>退款金额（元）</p> 
     * @return Refunds <p>退款金额（元）</p>
     */
    public Float getRefunds() {
        return this.Refunds;
    }

    /**
     * Set <p>退款金额（元）</p>
     * @param Refunds <p>退款金额（元）</p>
     */
    public void setRefunds(Float Refunds) {
        this.Refunds = Refunds;
    }

    /**
     * Get <p>价格计算详情（计费公式）</p> 
     * @return PriceDetail <p>价格计算详情（计费公式）</p>
     */
    public String getPriceDetail() {
        return this.PriceDetail;
    }

    /**
     * Set <p>价格计算详情（计费公式）</p>
     * @param PriceDetail <p>价格计算详情（计费公式）</p>
     */
    public void setPriceDetail(String PriceDetail) {
        this.PriceDetail = PriceDetail;
    }

    public ServiceRefundDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ServiceRefundDetail(ServiceRefundDetail source) {
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.Refunds != null) {
            this.Refunds = new Float(source.Refunds);
        }
        if (source.PriceDetail != null) {
            this.PriceDetail = new String(source.PriceDetail);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "Refunds", this.Refunds);
        this.setParamSimple(map, prefix + "PriceDetail", this.PriceDetail);

    }
}

