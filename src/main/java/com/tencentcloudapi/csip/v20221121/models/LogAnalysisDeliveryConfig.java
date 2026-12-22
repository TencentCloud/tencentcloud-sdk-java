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

public class LogAnalysisDeliveryConfig extends AbstractModel {

    /**
    * <p>产品名</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>日志分类</p>
    */
    @SerializedName("LogCategory")
    @Expose
    private String LogCategory;

    /**
    * <p>投递开关 1:开启 0:关闭</p>
    */
    @SerializedName("Switch")
    @Expose
    private Long Switch;

    /**
    * <p>topic名称</p>
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>日志子分类</p>
    */
    @SerializedName("LogSubCategory")
    @Expose
    private String [] LogSubCategory;

    /**
    * <p>是否全部分类</p>
    */
    @SerializedName("IsAllSubCategory")
    @Expose
    private Long IsAllSubCategory;

    /**
    * <p>日志主题 ID</p>
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * <p>地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>日志名称</p>
    */
    @SerializedName("LogsetName")
    @Expose
    private String LogsetName;

    /**
    * <p>日志集ID</p>
    */
    @SerializedName("LogsetId")
    @Expose
    private String LogsetId;

    /**
    * <p>来源账号 Uin 列表</p>
    */
    @SerializedName("Uin")
    @Expose
    private String [] Uin;

    /**
    * <p>投递配置对应的memberIDs</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>投递状态:1:正常 2:存在错误 3:失败</p>
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private Long DeliveryStatus;

    /**
    * <p>错误信息</p>
    */
    @SerializedName("ErrorInfo")
    @Expose
    private String ErrorInfo;

    /**
    * <p>最近更新时间（只读字段）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>来源账号 AppId 列表</p>
    */
    @SerializedName("AppId")
    @Expose
    private String [] AppId;

    /**
     * Get <p>产品名</p> 
     * @return Product <p>产品名</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品名</p>
     * @param Product <p>产品名</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>日志分类</p> 
     * @return LogCategory <p>日志分类</p>
     */
    public String getLogCategory() {
        return this.LogCategory;
    }

    /**
     * Set <p>日志分类</p>
     * @param LogCategory <p>日志分类</p>
     */
    public void setLogCategory(String LogCategory) {
        this.LogCategory = LogCategory;
    }

    /**
     * Get <p>投递开关 1:开启 0:关闭</p> 
     * @return Switch <p>投递开关 1:开启 0:关闭</p>
     */
    public Long getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>投递开关 1:开启 0:关闭</p>
     * @param Switch <p>投递开关 1:开启 0:关闭</p>
     */
    public void setSwitch(Long Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>topic名称</p> 
     * @return TopicName <p>topic名称</p>
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set <p>topic名称</p>
     * @param TopicName <p>topic名称</p>
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>日志子分类</p> 
     * @return LogSubCategory <p>日志子分类</p>
     */
    public String [] getLogSubCategory() {
        return this.LogSubCategory;
    }

    /**
     * Set <p>日志子分类</p>
     * @param LogSubCategory <p>日志子分类</p>
     */
    public void setLogSubCategory(String [] LogSubCategory) {
        this.LogSubCategory = LogSubCategory;
    }

    /**
     * Get <p>是否全部分类</p> 
     * @return IsAllSubCategory <p>是否全部分类</p>
     */
    public Long getIsAllSubCategory() {
        return this.IsAllSubCategory;
    }

    /**
     * Set <p>是否全部分类</p>
     * @param IsAllSubCategory <p>是否全部分类</p>
     */
    public void setIsAllSubCategory(Long IsAllSubCategory) {
        this.IsAllSubCategory = IsAllSubCategory;
    }

    /**
     * Get <p>日志主题 ID</p> 
     * @return TopicId <p>日志主题 ID</p>
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set <p>日志主题 ID</p>
     * @param TopicId <p>日志主题 ID</p>
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get <p>地域</p> 
     * @return Region <p>地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域</p>
     * @param Region <p>地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>日志名称</p> 
     * @return LogsetName <p>日志名称</p>
     */
    public String getLogsetName() {
        return this.LogsetName;
    }

    /**
     * Set <p>日志名称</p>
     * @param LogsetName <p>日志名称</p>
     */
    public void setLogsetName(String LogsetName) {
        this.LogsetName = LogsetName;
    }

    /**
     * Get <p>日志集ID</p> 
     * @return LogsetId <p>日志集ID</p>
     */
    public String getLogsetId() {
        return this.LogsetId;
    }

    /**
     * Set <p>日志集ID</p>
     * @param LogsetId <p>日志集ID</p>
     */
    public void setLogsetId(String LogsetId) {
        this.LogsetId = LogsetId;
    }

    /**
     * Get <p>来源账号 Uin 列表</p> 
     * @return Uin <p>来源账号 Uin 列表</p>
     */
    public String [] getUin() {
        return this.Uin;
    }

    /**
     * Set <p>来源账号 Uin 列表</p>
     * @param Uin <p>来源账号 Uin 列表</p>
     */
    public void setUin(String [] Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>投递配置对应的memberIDs</p> 
     * @return MemberId <p>投递配置对应的memberIDs</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>投递配置对应的memberIDs</p>
     * @param MemberId <p>投递配置对应的memberIDs</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>投递状态:1:正常 2:存在错误 3:失败</p> 
     * @return DeliveryStatus <p>投递状态:1:正常 2:存在错误 3:失败</p>
     */
    public Long getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>投递状态:1:正常 2:存在错误 3:失败</p>
     * @param DeliveryStatus <p>投递状态:1:正常 2:存在错误 3:失败</p>
     */
    public void setDeliveryStatus(Long DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>错误信息</p> 
     * @return ErrorInfo <p>错误信息</p>
     */
    public String getErrorInfo() {
        return this.ErrorInfo;
    }

    /**
     * Set <p>错误信息</p>
     * @param ErrorInfo <p>错误信息</p>
     */
    public void setErrorInfo(String ErrorInfo) {
        this.ErrorInfo = ErrorInfo;
    }

    /**
     * Get <p>最近更新时间（只读字段）</p> 
     * @return UpdateTime <p>最近更新时间（只读字段）</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>最近更新时间（只读字段）</p>
     * @param UpdateTime <p>最近更新时间（只读字段）</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>来源账号 AppId 列表</p> 
     * @return AppId <p>来源账号 AppId 列表</p>
     */
    public String [] getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>来源账号 AppId 列表</p>
     * @param AppId <p>来源账号 AppId 列表</p>
     */
    public void setAppId(String [] AppId) {
        this.AppId = AppId;
    }

    public LogAnalysisDeliveryConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisDeliveryConfig(LogAnalysisDeliveryConfig source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.LogCategory != null) {
            this.LogCategory = new String(source.LogCategory);
        }
        if (source.Switch != null) {
            this.Switch = new Long(source.Switch);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.LogSubCategory != null) {
            this.LogSubCategory = new String[source.LogSubCategory.length];
            for (int i = 0; i < source.LogSubCategory.length; i++) {
                this.LogSubCategory[i] = new String(source.LogSubCategory[i]);
            }
        }
        if (source.IsAllSubCategory != null) {
            this.IsAllSubCategory = new Long(source.IsAllSubCategory);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.LogsetName != null) {
            this.LogsetName = new String(source.LogsetName);
        }
        if (source.LogsetId != null) {
            this.LogsetId = new String(source.LogsetId);
        }
        if (source.Uin != null) {
            this.Uin = new String[source.Uin.length];
            for (int i = 0; i < source.Uin.length; i++) {
                this.Uin[i] = new String(source.Uin[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.DeliveryStatus != null) {
            this.DeliveryStatus = new Long(source.DeliveryStatus);
        }
        if (source.ErrorInfo != null) {
            this.ErrorInfo = new String(source.ErrorInfo);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.AppId != null) {
            this.AppId = new String[source.AppId.length];
            for (int i = 0; i < source.AppId.length; i++) {
                this.AppId[i] = new String(source.AppId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "LogCategory", this.LogCategory);
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArraySimple(map, prefix + "LogSubCategory.", this.LogSubCategory);
        this.setParamSimple(map, prefix + "IsAllSubCategory", this.IsAllSubCategory);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "LogsetName", this.LogsetName);
        this.setParamSimple(map, prefix + "LogsetId", this.LogsetId);
        this.setParamArraySimple(map, prefix + "Uin.", this.Uin);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamSimple(map, prefix + "ErrorInfo", this.ErrorInfo);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArraySimple(map, prefix + "AppId.", this.AppId);

    }
}

