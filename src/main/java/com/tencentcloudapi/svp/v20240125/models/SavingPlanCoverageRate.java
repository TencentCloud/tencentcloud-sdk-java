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
package com.tencentcloudapi.svp.v20240125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SavingPlanCoverageRate extends AbstractModel {

    /**
    * <p>聚合时间维度，按天聚合格式为yyyy-MM-dd，按月聚合格式为yyyy-MM</p>
    */
    @SerializedName("DatePoint")
    @Expose
    private String DatePoint;

    /**
    * <p>覆盖率结果，取值[0, 100]</p>
    */
    @SerializedName("Rate")
    @Expose
    private Float Rate;

    /**
    * <p>节省计划覆盖金额（即节省计划支付金额）</p>
    */
    @SerializedName("SpCoveredAmount")
    @Expose
    private Float SpCoveredAmount;

    /**
    * <p>节省计划未覆盖金额（即优惠后总价）</p>
    */
    @SerializedName("SpUncoveredAmount")
    @Expose
    private Float SpUncoveredAmount;

    /**
     * Get <p>聚合时间维度，按天聚合格式为yyyy-MM-dd，按月聚合格式为yyyy-MM</p> 
     * @return DatePoint <p>聚合时间维度，按天聚合格式为yyyy-MM-dd，按月聚合格式为yyyy-MM</p>
     */
    public String getDatePoint() {
        return this.DatePoint;
    }

    /**
     * Set <p>聚合时间维度，按天聚合格式为yyyy-MM-dd，按月聚合格式为yyyy-MM</p>
     * @param DatePoint <p>聚合时间维度，按天聚合格式为yyyy-MM-dd，按月聚合格式为yyyy-MM</p>
     */
    public void setDatePoint(String DatePoint) {
        this.DatePoint = DatePoint;
    }

    /**
     * Get <p>覆盖率结果，取值[0, 100]</p> 
     * @return Rate <p>覆盖率结果，取值[0, 100]</p>
     */
    public Float getRate() {
        return this.Rate;
    }

    /**
     * Set <p>覆盖率结果，取值[0, 100]</p>
     * @param Rate <p>覆盖率结果，取值[0, 100]</p>
     */
    public void setRate(Float Rate) {
        this.Rate = Rate;
    }

    /**
     * Get <p>节省计划覆盖金额（即节省计划支付金额）</p> 
     * @return SpCoveredAmount <p>节省计划覆盖金额（即节省计划支付金额）</p>
     */
    public Float getSpCoveredAmount() {
        return this.SpCoveredAmount;
    }

    /**
     * Set <p>节省计划覆盖金额（即节省计划支付金额）</p>
     * @param SpCoveredAmount <p>节省计划覆盖金额（即节省计划支付金额）</p>
     */
    public void setSpCoveredAmount(Float SpCoveredAmount) {
        this.SpCoveredAmount = SpCoveredAmount;
    }

    /**
     * Get <p>节省计划未覆盖金额（即优惠后总价）</p> 
     * @return SpUncoveredAmount <p>节省计划未覆盖金额（即优惠后总价）</p>
     */
    public Float getSpUncoveredAmount() {
        return this.SpUncoveredAmount;
    }

    /**
     * Set <p>节省计划未覆盖金额（即优惠后总价）</p>
     * @param SpUncoveredAmount <p>节省计划未覆盖金额（即优惠后总价）</p>
     */
    public void setSpUncoveredAmount(Float SpUncoveredAmount) {
        this.SpUncoveredAmount = SpUncoveredAmount;
    }

    public SavingPlanCoverageRate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SavingPlanCoverageRate(SavingPlanCoverageRate source) {
        if (source.DatePoint != null) {
            this.DatePoint = new String(source.DatePoint);
        }
        if (source.Rate != null) {
            this.Rate = new Float(source.Rate);
        }
        if (source.SpCoveredAmount != null) {
            this.SpCoveredAmount = new Float(source.SpCoveredAmount);
        }
        if (source.SpUncoveredAmount != null) {
            this.SpUncoveredAmount = new Float(source.SpUncoveredAmount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatePoint", this.DatePoint);
        this.setParamSimple(map, prefix + "Rate", this.Rate);
        this.setParamSimple(map, prefix + "SpCoveredAmount", this.SpCoveredAmount);
        this.setParamSimple(map, prefix + "SpUncoveredAmount", this.SpUncoveredAmount);

    }
}

