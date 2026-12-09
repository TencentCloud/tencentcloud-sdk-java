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

public class LogAnalysisDeliveryRuleGroup extends AbstractModel {

    /**
    * <p>该组投递的日志子分类</p>
    */
    @SerializedName("LogSubCategory")
    @Expose
    private String [] LogSubCategory;

    /**
    * <p>是否投递该分类下全部子分类 0否 1是</p>
    */
    @SerializedName("IsAllSubCategory")
    @Expose
    private Long IsAllSubCategory;

    /**
    * <p>目标地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>日志集ID</p>
    */
    @SerializedName("LogsetId")
    @Expose
    private String LogsetId;

    /**
    * <p>日志集名称</p>
    */
    @SerializedName("LogsetName")
    @Expose
    private String LogsetName;

    /**
    * <p>Kafka TopicId / CLS TopicId</p>
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * <p>Kafka TopicName</p>
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * <p>CLS投递任务ID，只读字段，写入时忽略</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>本规则组的投递状态，只读字段，写入时忽略</p>
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private Long DeliveryStatus;

    /**
    * <p>本规则组的错误信息，只读字段，写入时忽略</p>
    */
    @SerializedName("ErrorInfo")
    @Expose
    private String ErrorInfo;

    /**
    * <p>最近更新时间，只读字段，写入时忽略</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>该组投递的日志子分类</p> 
     * @return LogSubCategory <p>该组投递的日志子分类</p>
     */
    public String [] getLogSubCategory() {
        return this.LogSubCategory;
    }

    /**
     * Set <p>该组投递的日志子分类</p>
     * @param LogSubCategory <p>该组投递的日志子分类</p>
     */
    public void setLogSubCategory(String [] LogSubCategory) {
        this.LogSubCategory = LogSubCategory;
    }

    /**
     * Get <p>是否投递该分类下全部子分类 0否 1是</p> 
     * @return IsAllSubCategory <p>是否投递该分类下全部子分类 0否 1是</p>
     */
    public Long getIsAllSubCategory() {
        return this.IsAllSubCategory;
    }

    /**
     * Set <p>是否投递该分类下全部子分类 0否 1是</p>
     * @param IsAllSubCategory <p>是否投递该分类下全部子分类 0否 1是</p>
     */
    public void setIsAllSubCategory(Long IsAllSubCategory) {
        this.IsAllSubCategory = IsAllSubCategory;
    }

    /**
     * Get <p>目标地域</p> 
     * @return Region <p>目标地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>目标地域</p>
     * @param Region <p>目标地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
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
     * Get <p>日志集名称</p> 
     * @return LogsetName <p>日志集名称</p>
     */
    public String getLogsetName() {
        return this.LogsetName;
    }

    /**
     * Set <p>日志集名称</p>
     * @param LogsetName <p>日志集名称</p>
     */
    public void setLogsetName(String LogsetName) {
        this.LogsetName = LogsetName;
    }

    /**
     * Get <p>Kafka TopicId / CLS TopicId</p> 
     * @return TopicId <p>Kafka TopicId / CLS TopicId</p>
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set <p>Kafka TopicId / CLS TopicId</p>
     * @param TopicId <p>Kafka TopicId / CLS TopicId</p>
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get <p>Kafka TopicName</p> 
     * @return TopicName <p>Kafka TopicName</p>
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set <p>Kafka TopicName</p>
     * @param TopicName <p>Kafka TopicName</p>
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get <p>CLS投递任务ID，只读字段，写入时忽略</p> 
     * @return InstanceId <p>CLS投递任务ID，只读字段，写入时忽略</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>CLS投递任务ID，只读字段，写入时忽略</p>
     * @param InstanceId <p>CLS投递任务ID，只读字段，写入时忽略</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>本规则组的投递状态，只读字段，写入时忽略</p> 
     * @return DeliveryStatus <p>本规则组的投递状态，只读字段，写入时忽略</p>
     */
    public Long getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>本规则组的投递状态，只读字段，写入时忽略</p>
     * @param DeliveryStatus <p>本规则组的投递状态，只读字段，写入时忽略</p>
     */
    public void setDeliveryStatus(Long DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>本规则组的错误信息，只读字段，写入时忽略</p> 
     * @return ErrorInfo <p>本规则组的错误信息，只读字段，写入时忽略</p>
     */
    public String getErrorInfo() {
        return this.ErrorInfo;
    }

    /**
     * Set <p>本规则组的错误信息，只读字段，写入时忽略</p>
     * @param ErrorInfo <p>本规则组的错误信息，只读字段，写入时忽略</p>
     */
    public void setErrorInfo(String ErrorInfo) {
        this.ErrorInfo = ErrorInfo;
    }

    /**
     * Get <p>最近更新时间，只读字段，写入时忽略</p> 
     * @return UpdateTime <p>最近更新时间，只读字段，写入时忽略</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>最近更新时间，只读字段，写入时忽略</p>
     * @param UpdateTime <p>最近更新时间，只读字段，写入时忽略</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public LogAnalysisDeliveryRuleGroup() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisDeliveryRuleGroup(LogAnalysisDeliveryRuleGroup source) {
        if (source.LogSubCategory != null) {
            this.LogSubCategory = new String[source.LogSubCategory.length];
            for (int i = 0; i < source.LogSubCategory.length; i++) {
                this.LogSubCategory[i] = new String(source.LogSubCategory[i]);
            }
        }
        if (source.IsAllSubCategory != null) {
            this.IsAllSubCategory = new Long(source.IsAllSubCategory);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.LogsetId != null) {
            this.LogsetId = new String(source.LogsetId);
        }
        if (source.LogsetName != null) {
            this.LogsetName = new String(source.LogsetName);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "LogSubCategory.", this.LogSubCategory);
        this.setParamSimple(map, prefix + "IsAllSubCategory", this.IsAllSubCategory);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "LogsetId", this.LogsetId);
        this.setParamSimple(map, prefix + "LogsetName", this.LogsetName);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamSimple(map, prefix + "ErrorInfo", this.ErrorInfo);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

