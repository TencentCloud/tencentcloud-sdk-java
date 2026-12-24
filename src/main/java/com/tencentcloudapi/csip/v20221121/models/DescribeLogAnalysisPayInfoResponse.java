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

public class DescribeLogAnalysisPayInfoResponse extends AbstractModel {

    /**
    * <p>订单所属租户 AppID</p>
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * <p>账号ID</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>账号昵称</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>可用日志采集量(GB)</p>
    */
    @SerializedName("LogIngestion")
    @Expose
    private Long LogIngestion;

    /**
    * <p>可用日志存储量(GB)，付费与赠送合并口径</p>
    */
    @SerializedName("LogStorage")
    @Expose
    private Long LogStorage;

    /**
    * <p>已使用量(GB)</p>
    */
    @SerializedName("UsedLogStorage")
    @Expose
    private Float UsedLogStorage;

    /**
    * <p>服务生效时间</p>
    */
    @SerializedName("BeginTime")
    @Expose
    private String BeginTime;

    /**
    * <p>服务可用至，付费与赠送取到期更晚的一侧</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>服务器当前时间</p>
    */
    @SerializedName("TimeNow")
    @Expose
    private String TimeNow;

    /**
    * <p>是否有付费订单，枚举值：1 自购、2 非自购、3 其他自购</p>
    */
    @SerializedName("IsSelfBuy")
    @Expose
    private Long IsSelfBuy;

    /**
    * <p>是否共享给其它账号，枚举值：1 共享、2 非共享、3 其他共享</p>
    */
    @SerializedName("IsShareToOther")
    @Expose
    private Long IsShareToOther;

    /**
    * <p>公测结束时间</p>
    */
    @SerializedName("BetaEndTime")
    @Expose
    private String BetaEndTime;

    /**
    * <p>权益明细，付费与赠送各一条</p>
    */
    @SerializedName("Items")
    @Expose
    private LogAnalysisPayItem [] Items;

    /**
    * <p>订单状态</p><p>枚举值：</p><ul><li>2： 隔离</li><li>1： 正常</li><li>3： 销毁</li></ul>
    */
    @SerializedName("OrderStatus")
    @Expose
    private Long OrderStatus;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>订单所属租户 AppID</p> 
     * @return AppID <p>订单所属租户 AppID</p>
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set <p>订单所属租户 AppID</p>
     * @param AppID <p>订单所属租户 AppID</p>
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get <p>账号ID</p> 
     * @return Uin <p>账号ID</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>账号ID</p>
     * @param Uin <p>账号ID</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>账号昵称</p> 
     * @return NickName <p>账号昵称</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>账号昵称</p>
     * @param NickName <p>账号昵称</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>可用日志采集量(GB)</p> 
     * @return LogIngestion <p>可用日志采集量(GB)</p>
     */
    public Long getLogIngestion() {
        return this.LogIngestion;
    }

    /**
     * Set <p>可用日志采集量(GB)</p>
     * @param LogIngestion <p>可用日志采集量(GB)</p>
     */
    public void setLogIngestion(Long LogIngestion) {
        this.LogIngestion = LogIngestion;
    }

    /**
     * Get <p>可用日志存储量(GB)，付费与赠送合并口径</p> 
     * @return LogStorage <p>可用日志存储量(GB)，付费与赠送合并口径</p>
     */
    public Long getLogStorage() {
        return this.LogStorage;
    }

    /**
     * Set <p>可用日志存储量(GB)，付费与赠送合并口径</p>
     * @param LogStorage <p>可用日志存储量(GB)，付费与赠送合并口径</p>
     */
    public void setLogStorage(Long LogStorage) {
        this.LogStorage = LogStorage;
    }

    /**
     * Get <p>已使用量(GB)</p> 
     * @return UsedLogStorage <p>已使用量(GB)</p>
     */
    public Float getUsedLogStorage() {
        return this.UsedLogStorage;
    }

    /**
     * Set <p>已使用量(GB)</p>
     * @param UsedLogStorage <p>已使用量(GB)</p>
     */
    public void setUsedLogStorage(Float UsedLogStorage) {
        this.UsedLogStorage = UsedLogStorage;
    }

    /**
     * Get <p>服务生效时间</p> 
     * @return BeginTime <p>服务生效时间</p>
     */
    public String getBeginTime() {
        return this.BeginTime;
    }

    /**
     * Set <p>服务生效时间</p>
     * @param BeginTime <p>服务生效时间</p>
     */
    public void setBeginTime(String BeginTime) {
        this.BeginTime = BeginTime;
    }

    /**
     * Get <p>服务可用至，付费与赠送取到期更晚的一侧</p> 
     * @return EndTime <p>服务可用至，付费与赠送取到期更晚的一侧</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>服务可用至，付费与赠送取到期更晚的一侧</p>
     * @param EndTime <p>服务可用至，付费与赠送取到期更晚的一侧</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>服务器当前时间</p> 
     * @return TimeNow <p>服务器当前时间</p>
     */
    public String getTimeNow() {
        return this.TimeNow;
    }

    /**
     * Set <p>服务器当前时间</p>
     * @param TimeNow <p>服务器当前时间</p>
     */
    public void setTimeNow(String TimeNow) {
        this.TimeNow = TimeNow;
    }

    /**
     * Get <p>是否有付费订单，枚举值：1 自购、2 非自购、3 其他自购</p> 
     * @return IsSelfBuy <p>是否有付费订单，枚举值：1 自购、2 非自购、3 其他自购</p>
     */
    public Long getIsSelfBuy() {
        return this.IsSelfBuy;
    }

    /**
     * Set <p>是否有付费订单，枚举值：1 自购、2 非自购、3 其他自购</p>
     * @param IsSelfBuy <p>是否有付费订单，枚举值：1 自购、2 非自购、3 其他自购</p>
     */
    public void setIsSelfBuy(Long IsSelfBuy) {
        this.IsSelfBuy = IsSelfBuy;
    }

    /**
     * Get <p>是否共享给其它账号，枚举值：1 共享、2 非共享、3 其他共享</p> 
     * @return IsShareToOther <p>是否共享给其它账号，枚举值：1 共享、2 非共享、3 其他共享</p>
     */
    public Long getIsShareToOther() {
        return this.IsShareToOther;
    }

    /**
     * Set <p>是否共享给其它账号，枚举值：1 共享、2 非共享、3 其他共享</p>
     * @param IsShareToOther <p>是否共享给其它账号，枚举值：1 共享、2 非共享、3 其他共享</p>
     */
    public void setIsShareToOther(Long IsShareToOther) {
        this.IsShareToOther = IsShareToOther;
    }

    /**
     * Get <p>公测结束时间</p> 
     * @return BetaEndTime <p>公测结束时间</p>
     */
    public String getBetaEndTime() {
        return this.BetaEndTime;
    }

    /**
     * Set <p>公测结束时间</p>
     * @param BetaEndTime <p>公测结束时间</p>
     */
    public void setBetaEndTime(String BetaEndTime) {
        this.BetaEndTime = BetaEndTime;
    }

    /**
     * Get <p>权益明细，付费与赠送各一条</p> 
     * @return Items <p>权益明细，付费与赠送各一条</p>
     */
    public LogAnalysisPayItem [] getItems() {
        return this.Items;
    }

    /**
     * Set <p>权益明细，付费与赠送各一条</p>
     * @param Items <p>权益明细，付费与赠送各一条</p>
     */
    public void setItems(LogAnalysisPayItem [] Items) {
        this.Items = Items;
    }

    /**
     * Get <p>订单状态</p><p>枚举值：</p><ul><li>2： 隔离</li><li>1： 正常</li><li>3： 销毁</li></ul> 
     * @return OrderStatus <p>订单状态</p><p>枚举值：</p><ul><li>2： 隔离</li><li>1： 正常</li><li>3： 销毁</li></ul>
     */
    public Long getOrderStatus() {
        return this.OrderStatus;
    }

    /**
     * Set <p>订单状态</p><p>枚举值：</p><ul><li>2： 隔离</li><li>1： 正常</li><li>3： 销毁</li></ul>
     * @param OrderStatus <p>订单状态</p><p>枚举值：</p><ul><li>2： 隔离</li><li>1： 正常</li><li>3： 销毁</li></ul>
     */
    public void setOrderStatus(Long OrderStatus) {
        this.OrderStatus = OrderStatus;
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

    public DescribeLogAnalysisPayInfoResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogAnalysisPayInfoResponse(DescribeLogAnalysisPayInfoResponse source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.LogIngestion != null) {
            this.LogIngestion = new Long(source.LogIngestion);
        }
        if (source.LogStorage != null) {
            this.LogStorage = new Long(source.LogStorage);
        }
        if (source.UsedLogStorage != null) {
            this.UsedLogStorage = new Float(source.UsedLogStorage);
        }
        if (source.BeginTime != null) {
            this.BeginTime = new String(source.BeginTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.TimeNow != null) {
            this.TimeNow = new String(source.TimeNow);
        }
        if (source.IsSelfBuy != null) {
            this.IsSelfBuy = new Long(source.IsSelfBuy);
        }
        if (source.IsShareToOther != null) {
            this.IsShareToOther = new Long(source.IsShareToOther);
        }
        if (source.BetaEndTime != null) {
            this.BetaEndTime = new String(source.BetaEndTime);
        }
        if (source.Items != null) {
            this.Items = new LogAnalysisPayItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new LogAnalysisPayItem(source.Items[i]);
            }
        }
        if (source.OrderStatus != null) {
            this.OrderStatus = new Long(source.OrderStatus);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "LogIngestion", this.LogIngestion);
        this.setParamSimple(map, prefix + "LogStorage", this.LogStorage);
        this.setParamSimple(map, prefix + "UsedLogStorage", this.UsedLogStorage);
        this.setParamSimple(map, prefix + "BeginTime", this.BeginTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "TimeNow", this.TimeNow);
        this.setParamSimple(map, prefix + "IsSelfBuy", this.IsSelfBuy);
        this.setParamSimple(map, prefix + "IsShareToOther", this.IsShareToOther);
        this.setParamSimple(map, prefix + "BetaEndTime", this.BetaEndTime);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "OrderStatus", this.OrderStatus);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

