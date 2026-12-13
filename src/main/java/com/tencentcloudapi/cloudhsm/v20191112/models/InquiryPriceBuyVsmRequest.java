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
package com.tencentcloudapi.cloudhsm.v20191112.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InquiryPriceBuyVsmRequest extends AbstractModel {

    /**
    * <p>需购买实例的数量</p>
    */
    @SerializedName("GoodsNum")
    @Expose
    private Long GoodsNum;

    /**
    * <p>付费模式：0表示按需计费/后付费，1表示预付费</p>
    */
    @SerializedName("PayMode")
    @Expose
    private Long PayMode;

    /**
    * <p>商品的时间大小，整型参数，举例：当TimeSpan为1，TimeUnit为m时，表示询价购买时长为1个月时的价格</p>
    */
    @SerializedName("TimeSpan")
    @Expose
    private String TimeSpan;

    /**
    * <p>商品的时间单位，m表示月，y表示年</p>
    */
    @SerializedName("TimeUnit")
    @Expose
    private String TimeUnit;

    /**
    * <p>默认为CREATE，可选RENEW</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Hsm服务类型，可选值virtualization、physical、GHSM、EHSM、SHSM</p>
    */
    @SerializedName("HsmType")
    @Expose
    private String HsmType;

    /**
    * <p>货币类型，默认为CNY</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
     * Get <p>需购买实例的数量</p> 
     * @return GoodsNum <p>需购买实例的数量</p>
     */
    public Long getGoodsNum() {
        return this.GoodsNum;
    }

    /**
     * Set <p>需购买实例的数量</p>
     * @param GoodsNum <p>需购买实例的数量</p>
     */
    public void setGoodsNum(Long GoodsNum) {
        this.GoodsNum = GoodsNum;
    }

    /**
     * Get <p>付费模式：0表示按需计费/后付费，1表示预付费</p> 
     * @return PayMode <p>付费模式：0表示按需计费/后付费，1表示预付费</p>
     */
    public Long getPayMode() {
        return this.PayMode;
    }

    /**
     * Set <p>付费模式：0表示按需计费/后付费，1表示预付费</p>
     * @param PayMode <p>付费模式：0表示按需计费/后付费，1表示预付费</p>
     */
    public void setPayMode(Long PayMode) {
        this.PayMode = PayMode;
    }

    /**
     * Get <p>商品的时间大小，整型参数，举例：当TimeSpan为1，TimeUnit为m时，表示询价购买时长为1个月时的价格</p> 
     * @return TimeSpan <p>商品的时间大小，整型参数，举例：当TimeSpan为1，TimeUnit为m时，表示询价购买时长为1个月时的价格</p>
     */
    public String getTimeSpan() {
        return this.TimeSpan;
    }

    /**
     * Set <p>商品的时间大小，整型参数，举例：当TimeSpan为1，TimeUnit为m时，表示询价购买时长为1个月时的价格</p>
     * @param TimeSpan <p>商品的时间大小，整型参数，举例：当TimeSpan为1，TimeUnit为m时，表示询价购买时长为1个月时的价格</p>
     */
    public void setTimeSpan(String TimeSpan) {
        this.TimeSpan = TimeSpan;
    }

    /**
     * Get <p>商品的时间单位，m表示月，y表示年</p> 
     * @return TimeUnit <p>商品的时间单位，m表示月，y表示年</p>
     */
    public String getTimeUnit() {
        return this.TimeUnit;
    }

    /**
     * Set <p>商品的时间单位，m表示月，y表示年</p>
     * @param TimeUnit <p>商品的时间单位，m表示月，y表示年</p>
     */
    public void setTimeUnit(String TimeUnit) {
        this.TimeUnit = TimeUnit;
    }

    /**
     * Get <p>默认为CREATE，可选RENEW</p> 
     * @return Type <p>默认为CREATE，可选RENEW</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>默认为CREATE，可选RENEW</p>
     * @param Type <p>默认为CREATE，可选RENEW</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Hsm服务类型，可选值virtualization、physical、GHSM、EHSM、SHSM</p> 
     * @return HsmType <p>Hsm服务类型，可选值virtualization、physical、GHSM、EHSM、SHSM</p>
     */
    public String getHsmType() {
        return this.HsmType;
    }

    /**
     * Set <p>Hsm服务类型，可选值virtualization、physical、GHSM、EHSM、SHSM</p>
     * @param HsmType <p>Hsm服务类型，可选值virtualization、physical、GHSM、EHSM、SHSM</p>
     */
    public void setHsmType(String HsmType) {
        this.HsmType = HsmType;
    }

    /**
     * Get <p>货币类型，默认为CNY</p> 
     * @return Currency <p>货币类型，默认为CNY</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>货币类型，默认为CNY</p>
     * @param Currency <p>货币类型，默认为CNY</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

    public InquiryPriceBuyVsmRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InquiryPriceBuyVsmRequest(InquiryPriceBuyVsmRequest source) {
        if (source.GoodsNum != null) {
            this.GoodsNum = new Long(source.GoodsNum);
        }
        if (source.PayMode != null) {
            this.PayMode = new Long(source.PayMode);
        }
        if (source.TimeSpan != null) {
            this.TimeSpan = new String(source.TimeSpan);
        }
        if (source.TimeUnit != null) {
            this.TimeUnit = new String(source.TimeUnit);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.HsmType != null) {
            this.HsmType = new String(source.HsmType);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GoodsNum", this.GoodsNum);
        this.setParamSimple(map, prefix + "PayMode", this.PayMode);
        this.setParamSimple(map, prefix + "TimeSpan", this.TimeSpan);
        this.setParamSimple(map, prefix + "TimeUnit", this.TimeUnit);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "HsmType", this.HsmType);
        this.setParamSimple(map, prefix + "Currency", this.Currency);

    }
}

