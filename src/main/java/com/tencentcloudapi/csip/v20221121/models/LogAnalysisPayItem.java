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

public class LogAnalysisPayItem extends AbstractModel {

    /**
    * 权益类型，枚举值：paid 付费订单、granted 赠送权益
    */
    @SerializedName("ItemType")
    @Expose
    private String ItemType;

    /**
    * 日志存储量(GB)
    */
    @SerializedName("LogStorage")
    @Expose
    private Long LogStorage;

    /**
    * 日志采集量(GB)
    */
    @SerializedName("LogIngestion")
    @Expose
    private Long LogIngestion;

    /**
    * 权益生效时间
    */
    @SerializedName("BeginTime")
    @Expose
    private String BeginTime;

    /**
    * 权益到期时间
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * 订单状态，枚举值：0 未购买、1 正常、2 隔离、3 销毁
    */
    @SerializedName("OrderStatus")
    @Expose
    private Long OrderStatus;

    /**
    * 支付模式，枚举值：0 后付费、1 预付费
    */
    @SerializedName("PayMode")
    @Expose
    private Long PayMode;

    /**
    * 自动续费标志，枚举值：0 未设置、1 自动续费、2 不自动续费（赠送权益恒为 0）
    */
    @SerializedName("AutoRenew")
    @Expose
    private Long AutoRenew;

    /**
    * 购买时长
    */
    @SerializedName("TimeSpan")
    @Expose
    private Long TimeSpan;

    /**
    * 时长单位
    */
    @SerializedName("TimeUnit")
    @Expose
    private String TimeUnit;

    /**
    * 资源ID
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get 权益类型，枚举值：paid 付费订单、granted 赠送权益 
     * @return ItemType 权益类型，枚举值：paid 付费订单、granted 赠送权益
     */
    public String getItemType() {
        return this.ItemType;
    }

    /**
     * Set 权益类型，枚举值：paid 付费订单、granted 赠送权益
     * @param ItemType 权益类型，枚举值：paid 付费订单、granted 赠送权益
     */
    public void setItemType(String ItemType) {
        this.ItemType = ItemType;
    }

    /**
     * Get 日志存储量(GB) 
     * @return LogStorage 日志存储量(GB)
     */
    public Long getLogStorage() {
        return this.LogStorage;
    }

    /**
     * Set 日志存储量(GB)
     * @param LogStorage 日志存储量(GB)
     */
    public void setLogStorage(Long LogStorage) {
        this.LogStorage = LogStorage;
    }

    /**
     * Get 日志采集量(GB) 
     * @return LogIngestion 日志采集量(GB)
     */
    public Long getLogIngestion() {
        return this.LogIngestion;
    }

    /**
     * Set 日志采集量(GB)
     * @param LogIngestion 日志采集量(GB)
     */
    public void setLogIngestion(Long LogIngestion) {
        this.LogIngestion = LogIngestion;
    }

    /**
     * Get 权益生效时间 
     * @return BeginTime 权益生效时间
     */
    public String getBeginTime() {
        return this.BeginTime;
    }

    /**
     * Set 权益生效时间
     * @param BeginTime 权益生效时间
     */
    public void setBeginTime(String BeginTime) {
        this.BeginTime = BeginTime;
    }

    /**
     * Get 权益到期时间 
     * @return EndTime 权益到期时间
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set 权益到期时间
     * @param EndTime 权益到期时间
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get 订单状态，枚举值：0 未购买、1 正常、2 隔离、3 销毁 
     * @return OrderStatus 订单状态，枚举值：0 未购买、1 正常、2 隔离、3 销毁
     */
    public Long getOrderStatus() {
        return this.OrderStatus;
    }

    /**
     * Set 订单状态，枚举值：0 未购买、1 正常、2 隔离、3 销毁
     * @param OrderStatus 订单状态，枚举值：0 未购买、1 正常、2 隔离、3 销毁
     */
    public void setOrderStatus(Long OrderStatus) {
        this.OrderStatus = OrderStatus;
    }

    /**
     * Get 支付模式，枚举值：0 后付费、1 预付费 
     * @return PayMode 支付模式，枚举值：0 后付费、1 预付费
     */
    public Long getPayMode() {
        return this.PayMode;
    }

    /**
     * Set 支付模式，枚举值：0 后付费、1 预付费
     * @param PayMode 支付模式，枚举值：0 后付费、1 预付费
     */
    public void setPayMode(Long PayMode) {
        this.PayMode = PayMode;
    }

    /**
     * Get 自动续费标志，枚举值：0 未设置、1 自动续费、2 不自动续费（赠送权益恒为 0） 
     * @return AutoRenew 自动续费标志，枚举值：0 未设置、1 自动续费、2 不自动续费（赠送权益恒为 0）
     */
    public Long getAutoRenew() {
        return this.AutoRenew;
    }

    /**
     * Set 自动续费标志，枚举值：0 未设置、1 自动续费、2 不自动续费（赠送权益恒为 0）
     * @param AutoRenew 自动续费标志，枚举值：0 未设置、1 自动续费、2 不自动续费（赠送权益恒为 0）
     */
    public void setAutoRenew(Long AutoRenew) {
        this.AutoRenew = AutoRenew;
    }

    /**
     * Get 购买时长 
     * @return TimeSpan 购买时长
     */
    public Long getTimeSpan() {
        return this.TimeSpan;
    }

    /**
     * Set 购买时长
     * @param TimeSpan 购买时长
     */
    public void setTimeSpan(Long TimeSpan) {
        this.TimeSpan = TimeSpan;
    }

    /**
     * Get 时长单位 
     * @return TimeUnit 时长单位
     */
    public String getTimeUnit() {
        return this.TimeUnit;
    }

    /**
     * Set 时长单位
     * @param TimeUnit 时长单位
     */
    public void setTimeUnit(String TimeUnit) {
        this.TimeUnit = TimeUnit;
    }

    /**
     * Get 资源ID 
     * @return ResourceId 资源ID
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set 资源ID
     * @param ResourceId 资源ID
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public LogAnalysisPayItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisPayItem(LogAnalysisPayItem source) {
        if (source.ItemType != null) {
            this.ItemType = new String(source.ItemType);
        }
        if (source.LogStorage != null) {
            this.LogStorage = new Long(source.LogStorage);
        }
        if (source.LogIngestion != null) {
            this.LogIngestion = new Long(source.LogIngestion);
        }
        if (source.BeginTime != null) {
            this.BeginTime = new String(source.BeginTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.OrderStatus != null) {
            this.OrderStatus = new Long(source.OrderStatus);
        }
        if (source.PayMode != null) {
            this.PayMode = new Long(source.PayMode);
        }
        if (source.AutoRenew != null) {
            this.AutoRenew = new Long(source.AutoRenew);
        }
        if (source.TimeSpan != null) {
            this.TimeSpan = new Long(source.TimeSpan);
        }
        if (source.TimeUnit != null) {
            this.TimeUnit = new String(source.TimeUnit);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemType", this.ItemType);
        this.setParamSimple(map, prefix + "LogStorage", this.LogStorage);
        this.setParamSimple(map, prefix + "LogIngestion", this.LogIngestion);
        this.setParamSimple(map, prefix + "BeginTime", this.BeginTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "OrderStatus", this.OrderStatus);
        this.setParamSimple(map, prefix + "PayMode", this.PayMode);
        this.setParamSimple(map, prefix + "AutoRenew", this.AutoRenew);
        this.setParamSimple(map, prefix + "TimeSpan", this.TimeSpan);
        this.setParamSimple(map, prefix + "TimeUnit", this.TimeUnit);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

