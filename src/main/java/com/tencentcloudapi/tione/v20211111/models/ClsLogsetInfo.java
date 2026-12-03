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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ClsLogsetInfo extends AbstractModel {

    /**
    * 日志集 ID
    */
    @SerializedName("LogsetId")
    @Expose
    private String LogsetId;

    /**
    * 日志集名称
    */
    @SerializedName("LogsetName")
    @Expose
    private String LogsetName;

    /**
    * 创建时间，格式 YYYY-MM-DD HH:MM:SS
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 非空则表示创建该日志集的服务方 Uin
    */
    @SerializedName("AssumerUin")
    @Expose
    private Long AssumerUin;

    /**
    * 云产品标识
    */
    @SerializedName("AssumerName")
    @Expose
    private String AssumerName;

    /**
    * 日志集绑定的标签
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private ClsTag [] Tags;

    /**
    * 日志集下日志主题的数目
    */
    @SerializedName("TopicCount")
    @Expose
    private Long TopicCount;

    /**
    * 非空则表示创建该日志集的服务方角色
    */
    @SerializedName("RoleName")
    @Expose
    private String RoleName;

    /**
    * 日志集下指标主题的数目
    */
    @SerializedName("MetricTopicCount")
    @Expose
    private Long MetricTopicCount;

    /**
     * Get 日志集 ID 
     * @return LogsetId 日志集 ID
     */
    public String getLogsetId() {
        return this.LogsetId;
    }

    /**
     * Set 日志集 ID
     * @param LogsetId 日志集 ID
     */
    public void setLogsetId(String LogsetId) {
        this.LogsetId = LogsetId;
    }

    /**
     * Get 日志集名称 
     * @return LogsetName 日志集名称
     */
    public String getLogsetName() {
        return this.LogsetName;
    }

    /**
     * Set 日志集名称
     * @param LogsetName 日志集名称
     */
    public void setLogsetName(String LogsetName) {
        this.LogsetName = LogsetName;
    }

    /**
     * Get 创建时间，格式 YYYY-MM-DD HH:MM:SS 
     * @return CreateTime 创建时间，格式 YYYY-MM-DD HH:MM:SS
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间，格式 YYYY-MM-DD HH:MM:SS
     * @param CreateTime 创建时间，格式 YYYY-MM-DD HH:MM:SS
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 非空则表示创建该日志集的服务方 Uin 
     * @return AssumerUin 非空则表示创建该日志集的服务方 Uin
     */
    public Long getAssumerUin() {
        return this.AssumerUin;
    }

    /**
     * Set 非空则表示创建该日志集的服务方 Uin
     * @param AssumerUin 非空则表示创建该日志集的服务方 Uin
     */
    public void setAssumerUin(Long AssumerUin) {
        this.AssumerUin = AssumerUin;
    }

    /**
     * Get 云产品标识 
     * @return AssumerName 云产品标识
     */
    public String getAssumerName() {
        return this.AssumerName;
    }

    /**
     * Set 云产品标识
     * @param AssumerName 云产品标识
     */
    public void setAssumerName(String AssumerName) {
        this.AssumerName = AssumerName;
    }

    /**
     * Get 日志集绑定的标签
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags 日志集绑定的标签
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClsTag [] getTags() {
        return this.Tags;
    }

    /**
     * Set 日志集绑定的标签
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags 日志集绑定的标签
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(ClsTag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 日志集下日志主题的数目 
     * @return TopicCount 日志集下日志主题的数目
     */
    public Long getTopicCount() {
        return this.TopicCount;
    }

    /**
     * Set 日志集下日志主题的数目
     * @param TopicCount 日志集下日志主题的数目
     */
    public void setTopicCount(Long TopicCount) {
        this.TopicCount = TopicCount;
    }

    /**
     * Get 非空则表示创建该日志集的服务方角色 
     * @return RoleName 非空则表示创建该日志集的服务方角色
     */
    public String getRoleName() {
        return this.RoleName;
    }

    /**
     * Set 非空则表示创建该日志集的服务方角色
     * @param RoleName 非空则表示创建该日志集的服务方角色
     */
    public void setRoleName(String RoleName) {
        this.RoleName = RoleName;
    }

    /**
     * Get 日志集下指标主题的数目 
     * @return MetricTopicCount 日志集下指标主题的数目
     */
    public Long getMetricTopicCount() {
        return this.MetricTopicCount;
    }

    /**
     * Set 日志集下指标主题的数目
     * @param MetricTopicCount 日志集下指标主题的数目
     */
    public void setMetricTopicCount(Long MetricTopicCount) {
        this.MetricTopicCount = MetricTopicCount;
    }

    public ClsLogsetInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ClsLogsetInfo(ClsLogsetInfo source) {
        if (source.LogsetId != null) {
            this.LogsetId = new String(source.LogsetId);
        }
        if (source.LogsetName != null) {
            this.LogsetName = new String(source.LogsetName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.AssumerUin != null) {
            this.AssumerUin = new Long(source.AssumerUin);
        }
        if (source.AssumerName != null) {
            this.AssumerName = new String(source.AssumerName);
        }
        if (source.Tags != null) {
            this.Tags = new ClsTag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new ClsTag(source.Tags[i]);
            }
        }
        if (source.TopicCount != null) {
            this.TopicCount = new Long(source.TopicCount);
        }
        if (source.RoleName != null) {
            this.RoleName = new String(source.RoleName);
        }
        if (source.MetricTopicCount != null) {
            this.MetricTopicCount = new Long(source.MetricTopicCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogsetId", this.LogsetId);
        this.setParamSimple(map, prefix + "LogsetName", this.LogsetName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "AssumerUin", this.AssumerUin);
        this.setParamSimple(map, prefix + "AssumerName", this.AssumerName);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "TopicCount", this.TopicCount);
        this.setParamSimple(map, prefix + "RoleName", this.RoleName);
        this.setParamSimple(map, prefix + "MetricTopicCount", this.MetricTopicCount);

    }
}

