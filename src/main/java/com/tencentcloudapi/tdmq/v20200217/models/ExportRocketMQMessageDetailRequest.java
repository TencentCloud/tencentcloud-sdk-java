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

public class ExportRocketMQMessageDetailRequest extends AbstractModel {

    /**
    * <p>集群id</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>应用命名空间</p>
    */
    @SerializedName("EnvironmentId")
    @Expose
    private String EnvironmentId;

    /**
    * <p>Topic名称<br>如果是死信消息 isDlqMsg=true</p>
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
    * <p>是否包含消息体</p>
    */
    @SerializedName("IncludeMsgBody")
    @Expose
    private Boolean IncludeMsgBody;

    /**
    * <p>是否死信消息</p>
    */
    @SerializedName("DeadLetterMsg")
    @Expose
    private Boolean DeadLetterMsg;

    /**
    * <p>是否为重试消息</p>
    */
    @SerializedName("QueryRetryMessage")
    @Expose
    private Boolean QueryRetryMessage;

    /**
    * <p>导出重试消息时，对应的消费组名称</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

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
     * Get <p>应用命名空间</p> 
     * @return EnvironmentId <p>应用命名空间</p>
     */
    public String getEnvironmentId() {
        return this.EnvironmentId;
    }

    /**
     * Set <p>应用命名空间</p>
     * @param EnvironmentId <p>应用命名空间</p>
     */
    public void setEnvironmentId(String EnvironmentId) {
        this.EnvironmentId = EnvironmentId;
    }

    /**
     * Get <p>Topic名称<br>如果是死信消息 isDlqMsg=true</p> 
     * @return TopicName <p>Topic名称<br>如果是死信消息 isDlqMsg=true</p>
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set <p>Topic名称<br>如果是死信消息 isDlqMsg=true</p>
     * @param TopicName <p>Topic名称<br>如果是死信消息 isDlqMsg=true</p>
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
     * Get <p>是否包含消息体</p> 
     * @return IncludeMsgBody <p>是否包含消息体</p>
     */
    public Boolean getIncludeMsgBody() {
        return this.IncludeMsgBody;
    }

    /**
     * Set <p>是否包含消息体</p>
     * @param IncludeMsgBody <p>是否包含消息体</p>
     */
    public void setIncludeMsgBody(Boolean IncludeMsgBody) {
        this.IncludeMsgBody = IncludeMsgBody;
    }

    /**
     * Get <p>是否死信消息</p> 
     * @return DeadLetterMsg <p>是否死信消息</p>
     */
    public Boolean getDeadLetterMsg() {
        return this.DeadLetterMsg;
    }

    /**
     * Set <p>是否死信消息</p>
     * @param DeadLetterMsg <p>是否死信消息</p>
     */
    public void setDeadLetterMsg(Boolean DeadLetterMsg) {
        this.DeadLetterMsg = DeadLetterMsg;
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

    /**
     * Get <p>导出重试消息时，对应的消费组名称</p> 
     * @return GroupId <p>导出重试消息时，对应的消费组名称</p>
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>导出重试消息时，对应的消费组名称</p>
     * @param GroupId <p>导出重试消息时，对应的消费组名称</p>
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    public ExportRocketMQMessageDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportRocketMQMessageDetailRequest(ExportRocketMQMessageDetailRequest source) {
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
        if (source.IncludeMsgBody != null) {
            this.IncludeMsgBody = new Boolean(source.IncludeMsgBody);
        }
        if (source.DeadLetterMsg != null) {
            this.DeadLetterMsg = new Boolean(source.DeadLetterMsg);
        }
        if (source.QueryRetryMessage != null) {
            this.QueryRetryMessage = new Boolean(source.QueryRetryMessage);
        }
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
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
        this.setParamSimple(map, prefix + "IncludeMsgBody", this.IncludeMsgBody);
        this.setParamSimple(map, prefix + "DeadLetterMsg", this.DeadLetterMsg);
        this.setParamSimple(map, prefix + "QueryRetryMessage", this.QueryRetryMessage);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);

    }
}

