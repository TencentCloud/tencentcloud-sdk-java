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

public class DescribeSavingPlanCoverageRequest extends AbstractModel {

    /**
    * <p>费用起始日期，格式yyyy-MM-dd</p>
    */
    @SerializedName("StartDate")
    @Expose
    private String StartDate;

    /**
    * <p>费用结束日期，格式yyyy-MM-dd</p>
    */
    @SerializedName("EndDate")
    @Expose
    private String EndDate;

    /**
    * <p>分页偏移量，Offset=0表示第一页，如果Limit=100，则Offset=100表示第二页，Offset=200表示第三页，以此类推</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>数量，最大值为200</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>取值包括1（缺省值）和2，1表示按天统计覆盖率，2表示按月统计覆盖率，此参数仅影响返回的RateSet聚合粒度，不影响返回的DetailSet</p>
    */
    @SerializedName("PeriodType")
    @Expose
    private Long PeriodType;

    /**
    * <p>产品编码</p>
    */
    @SerializedName("ProductCode")
    @Expose
    private String ProductCode;

    /**
    * <p>子产品编码</p>
    */
    @SerializedName("SubProductCode")
    @Expose
    private String SubProductCode;

    /**
    * <p>地域id</p>
    */
    @SerializedName("RegionId")
    @Expose
    private Long RegionId;

    /**
    * <p>交易类型编码</p><p>枚举值：</p><ul><li>postpay_deduct_h： 小时结</li><li>postpay_deduct_d： 日结</li><li>postpay_deduct_m： 月结</li></ul>
    */
    @SerializedName("ActionType")
    @Expose
    private String ActionType;

    /**
     * Get <p>费用起始日期，格式yyyy-MM-dd</p> 
     * @return StartDate <p>费用起始日期，格式yyyy-MM-dd</p>
     */
    public String getStartDate() {
        return this.StartDate;
    }

    /**
     * Set <p>费用起始日期，格式yyyy-MM-dd</p>
     * @param StartDate <p>费用起始日期，格式yyyy-MM-dd</p>
     */
    public void setStartDate(String StartDate) {
        this.StartDate = StartDate;
    }

    /**
     * Get <p>费用结束日期，格式yyyy-MM-dd</p> 
     * @return EndDate <p>费用结束日期，格式yyyy-MM-dd</p>
     */
    public String getEndDate() {
        return this.EndDate;
    }

    /**
     * Set <p>费用结束日期，格式yyyy-MM-dd</p>
     * @param EndDate <p>费用结束日期，格式yyyy-MM-dd</p>
     */
    public void setEndDate(String EndDate) {
        this.EndDate = EndDate;
    }

    /**
     * Get <p>分页偏移量，Offset=0表示第一页，如果Limit=100，则Offset=100表示第二页，Offset=200表示第三页，以此类推</p> 
     * @return Offset <p>分页偏移量，Offset=0表示第一页，如果Limit=100，则Offset=100表示第二页，Offset=200表示第三页，以此类推</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，Offset=0表示第一页，如果Limit=100，则Offset=100表示第二页，Offset=200表示第三页，以此类推</p>
     * @param Offset <p>分页偏移量，Offset=0表示第一页，如果Limit=100，则Offset=100表示第二页，Offset=200表示第三页，以此类推</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>数量，最大值为200</p> 
     * @return Limit <p>数量，最大值为200</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>数量，最大值为200</p>
     * @param Limit <p>数量，最大值为200</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>取值包括1（缺省值）和2，1表示按天统计覆盖率，2表示按月统计覆盖率，此参数仅影响返回的RateSet聚合粒度，不影响返回的DetailSet</p> 
     * @return PeriodType <p>取值包括1（缺省值）和2，1表示按天统计覆盖率，2表示按月统计覆盖率，此参数仅影响返回的RateSet聚合粒度，不影响返回的DetailSet</p>
     */
    public Long getPeriodType() {
        return this.PeriodType;
    }

    /**
     * Set <p>取值包括1（缺省值）和2，1表示按天统计覆盖率，2表示按月统计覆盖率，此参数仅影响返回的RateSet聚合粒度，不影响返回的DetailSet</p>
     * @param PeriodType <p>取值包括1（缺省值）和2，1表示按天统计覆盖率，2表示按月统计覆盖率，此参数仅影响返回的RateSet聚合粒度，不影响返回的DetailSet</p>
     */
    public void setPeriodType(Long PeriodType) {
        this.PeriodType = PeriodType;
    }

    /**
     * Get <p>产品编码</p> 
     * @return ProductCode <p>产品编码</p>
     */
    public String getProductCode() {
        return this.ProductCode;
    }

    /**
     * Set <p>产品编码</p>
     * @param ProductCode <p>产品编码</p>
     */
    public void setProductCode(String ProductCode) {
        this.ProductCode = ProductCode;
    }

    /**
     * Get <p>子产品编码</p> 
     * @return SubProductCode <p>子产品编码</p>
     */
    public String getSubProductCode() {
        return this.SubProductCode;
    }

    /**
     * Set <p>子产品编码</p>
     * @param SubProductCode <p>子产品编码</p>
     */
    public void setSubProductCode(String SubProductCode) {
        this.SubProductCode = SubProductCode;
    }

    /**
     * Get <p>地域id</p> 
     * @return RegionId <p>地域id</p>
     */
    public Long getRegionId() {
        return this.RegionId;
    }

    /**
     * Set <p>地域id</p>
     * @param RegionId <p>地域id</p>
     */
    public void setRegionId(Long RegionId) {
        this.RegionId = RegionId;
    }

    /**
     * Get <p>交易类型编码</p><p>枚举值：</p><ul><li>postpay_deduct_h： 小时结</li><li>postpay_deduct_d： 日结</li><li>postpay_deduct_m： 月结</li></ul> 
     * @return ActionType <p>交易类型编码</p><p>枚举值：</p><ul><li>postpay_deduct_h： 小时结</li><li>postpay_deduct_d： 日结</li><li>postpay_deduct_m： 月结</li></ul>
     */
    public String getActionType() {
        return this.ActionType;
    }

    /**
     * Set <p>交易类型编码</p><p>枚举值：</p><ul><li>postpay_deduct_h： 小时结</li><li>postpay_deduct_d： 日结</li><li>postpay_deduct_m： 月结</li></ul>
     * @param ActionType <p>交易类型编码</p><p>枚举值：</p><ul><li>postpay_deduct_h： 小时结</li><li>postpay_deduct_d： 日结</li><li>postpay_deduct_m： 月结</li></ul>
     */
    public void setActionType(String ActionType) {
        this.ActionType = ActionType;
    }

    public DescribeSavingPlanCoverageRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSavingPlanCoverageRequest(DescribeSavingPlanCoverageRequest source) {
        if (source.StartDate != null) {
            this.StartDate = new String(source.StartDate);
        }
        if (source.EndDate != null) {
            this.EndDate = new String(source.EndDate);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.PeriodType != null) {
            this.PeriodType = new Long(source.PeriodType);
        }
        if (source.ProductCode != null) {
            this.ProductCode = new String(source.ProductCode);
        }
        if (source.SubProductCode != null) {
            this.SubProductCode = new String(source.SubProductCode);
        }
        if (source.RegionId != null) {
            this.RegionId = new Long(source.RegionId);
        }
        if (source.ActionType != null) {
            this.ActionType = new String(source.ActionType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StartDate", this.StartDate);
        this.setParamSimple(map, prefix + "EndDate", this.EndDate);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "PeriodType", this.PeriodType);
        this.setParamSimple(map, prefix + "ProductCode", this.ProductCode);
        this.setParamSimple(map, prefix + "SubProductCode", this.SubProductCode);
        this.setParamSimple(map, prefix + "RegionId", this.RegionId);
        this.setParamSimple(map, prefix + "ActionType", this.ActionType);

    }
}

