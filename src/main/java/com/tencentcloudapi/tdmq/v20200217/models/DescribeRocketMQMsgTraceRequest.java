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
package com.tencentcloudapi.tdmq.v20200217.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRocketMQMsgTraceRequest extends AbstractModel {

    /**
    * <p>集群id</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>命名空间，4.x 通用集群命名空间固定为: tdmq_default</p>
    */
    @SerializedName("EnvironmentId")
    @Expose
    private String EnvironmentId;

    /**
    * <p>主题，rocketmq查询死信时值为groupId</p>
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * <p>消息id</p>
    */
    @SerializedName("MsgId")
    @Expose
    private String MsgId;

    /**
    * <p>消费组、订阅</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * <p>查询死信时该值为true</p>
    */
    @SerializedName("QueryDLQMsg")
    @Expose
    private Boolean QueryDLQMsg;

    /**
    * <p>查询死信时该值为true</p>
    */
    @SerializedName("QueryDeadLetterMessage")
    @Expose
    private String QueryDeadLetterMessage;

    /**
    * <p>是否在查询延迟消息的轨迹</p><p>枚举值：</p><ul><li>true： 查询延迟消息轨迹</li><li>false： 查询非延迟消息轨迹</li></ul>
    */
    @SerializedName("QueryDelayMessage")
    @Expose
    private Boolean QueryDelayMessage;

    /**
    * <p>是否为重试消息</p>
    */
    @SerializedName("QueryRetryMessage")
    @Expose
    private Boolean QueryRetryMessage;

    /**
     * Get <p>集群id</p> 
     * @return ClusterId <p>集群id</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群id</p>
     * @param ClusterId <p>集群id</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>命名空间，4.x 通用集群命名空间固定为: tdmq_default</p> 
     * @return EnvironmentId <p>命名空间，4.x 通用集群命名空间固定为: tdmq_default</p>
     */
    public String getEnvironmentId() {
        return this.EnvironmentId;
    }

    /**
     * Set <p>命名空间，4.x 通用集群命名空间固定为: tdmq_default</p>
     * @param EnvironmentId <p>命名空间，4.x 通用集群命名空间固定为: tdmq_default</p>
     */
    public void setEnvironmentId(String EnvironmentId) {
        this.EnvironmentId = EnvironmentId;
    }

    /**
     * Get <p>主题，rocketmq查询死信时值为groupId</p> 
     * @return TopicName <p>主题，rocketmq查询死信时值为groupId</p>
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set <p>主题，rocketmq查询死信时值为groupId</p>
     * @param TopicName <p>主题，rocketmq查询死信时值为groupId</p>
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get <p>消息id</p> 
     * @return MsgId <p>消息id</p>
     */
    public String getMsgId() {
        return this.MsgId;
    }

    /**
     * Set <p>消息id</p>
     * @param MsgId <p>消息id</p>
     */
    public void setMsgId(String MsgId) {
        this.MsgId = MsgId;
    }

    /**
     * Get <p>消费组、订阅</p> 
     * @return GroupName <p>消费组、订阅</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>消费组、订阅</p>
     * @param GroupName <p>消费组、订阅</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get <p>查询死信时该值为true</p> 
     * @return QueryDLQMsg <p>查询死信时该值为true</p>
     * @deprecated
     */
    @Deprecated
    public Boolean getQueryDLQMsg() {
        return this.QueryDLQMsg;
    }

    /**
     * Set <p>查询死信时该值为true</p>
     * @param QueryDLQMsg <p>查询死信时该值为true</p>
     * @deprecated
     */
    @Deprecated
    public void setQueryDLQMsg(Boolean QueryDLQMsg) {
        this.QueryDLQMsg = QueryDLQMsg;
    }

    /**
     * Get <p>查询死信时该值为true</p> 
     * @return QueryDeadLetterMessage <p>查询死信时该值为true</p>
     */
    public String getQueryDeadLetterMessage() {
        return this.QueryDeadLetterMessage;
    }

    /**
     * Set <p>查询死信时该值为true</p>
     * @param QueryDeadLetterMessage <p>查询死信时该值为true</p>
     */
    public void setQueryDeadLetterMessage(String QueryDeadLetterMessage) {
        this.QueryDeadLetterMessage = QueryDeadLetterMessage;
    }

    /**
     * Get <p>是否在查询延迟消息的轨迹</p><p>枚举值：</p><ul><li>true： 查询延迟消息轨迹</li><li>false： 查询非延迟消息轨迹</li></ul> 
     * @return QueryDelayMessage <p>是否在查询延迟消息的轨迹</p><p>枚举值：</p><ul><li>true： 查询延迟消息轨迹</li><li>false： 查询非延迟消息轨迹</li></ul>
     */
    public Boolean getQueryDelayMessage() {
        return this.QueryDelayMessage;
    }

    /**
     * Set <p>是否在查询延迟消息的轨迹</p><p>枚举值：</p><ul><li>true： 查询延迟消息轨迹</li><li>false： 查询非延迟消息轨迹</li></ul>
     * @param QueryDelayMessage <p>是否在查询延迟消息的轨迹</p><p>枚举值：</p><ul><li>true： 查询延迟消息轨迹</li><li>false： 查询非延迟消息轨迹</li></ul>
     */
    public void setQueryDelayMessage(Boolean QueryDelayMessage) {
        this.QueryDelayMessage = QueryDelayMessage;
    }

    /**
     * Get <p>是否为重试消息</p> 
     * @return QueryRetryMessage <p>是否为重试消息</p>
     */
    public Boolean getQueryRetryMessage() {
        return this.QueryRetryMessage;
    }

    /**
     * Set <p>是否为重试消息</p>
     * @param QueryRetryMessage <p>是否为重试消息</p>
     */
    public void setQueryRetryMessage(Boolean QueryRetryMessage) {
        this.QueryRetryMessage = QueryRetryMessage;
    }

    public DescribeRocketMQMsgTraceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRocketMQMsgTraceRequest(DescribeRocketMQMsgTraceRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.EnvironmentId != null) {
            this.EnvironmentId = new String(source.EnvironmentId);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.MsgId != null) {
            this.MsgId = new String(source.MsgId);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.QueryDLQMsg != null) {
            this.QueryDLQMsg = new Boolean(source.QueryDLQMsg);
        }
        if (source.QueryDeadLetterMessage != null) {
            this.QueryDeadLetterMessage = new String(source.QueryDeadLetterMessage);
        }
        if (source.QueryDelayMessage != null) {
            this.QueryDelayMessage = new Boolean(source.QueryDelayMessage);
        }
        if (source.QueryRetryMessage != null) {
            this.QueryRetryMessage = new Boolean(source.QueryRetryMessage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "EnvironmentId", this.EnvironmentId);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "MsgId", this.MsgId);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "QueryDLQMsg", this.QueryDLQMsg);
        this.setParamSimple(map, prefix + "QueryDeadLetterMessage", this.QueryDeadLetterMessage);
        this.setParamSimple(map, prefix + "QueryDelayMessage", this.QueryDelayMessage);
        this.setParamSimple(map, prefix + "QueryRetryMessage", this.QueryRetryMessage);

    }
}

