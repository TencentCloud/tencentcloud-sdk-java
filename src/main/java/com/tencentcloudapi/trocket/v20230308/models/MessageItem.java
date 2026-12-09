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
package com.tencentcloudapi.trocket.v20230308.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MessageItem extends AbstractModel {

    /**
    * <p>消息ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgId")
    @Expose
    private String MsgId;

    /**
    * <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private String Tags;

    /**
    * <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Keys")
    @Expose
    private String Keys;

    /**
    * <p>客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProducerAddr")
    @Expose
    private String ProducerAddr;

    /**
    * <p>消息发送时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProduceTime")
    @Expose
    private String ProduceTime;

    /**
    * <p>死信重发次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DeadLetterResendTimes")
    @Expose
    private Long DeadLetterResendTimes;

    /**
    * <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DeadLetterResendSuccessTimes")
    @Expose
    private Long DeadLetterResendSuccessTimes;

    /**
    * <p>消息进入死信队列的时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EnterDeadLetterTime")
    @Expose
    private String EnterDeadLetterTime;

    /**
     * Get <p>消息ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgId <p>消息ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMsgId() {
        return this.MsgId;
    }

    /**
     * Set <p>消息ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgId <p>消息ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgId(String MsgId) {
        this.MsgId = MsgId;
    }

    /**
     * Get <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTags() {
        return this.Tags;
    }

    /**
     * Set <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(String Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Keys <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKeys() {
        return this.Keys;
    }

    /**
     * Set <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Keys <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKeys(String Keys) {
        this.Keys = Keys;
    }

    /**
     * Get <p>客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProducerAddr <p>客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProducerAddr() {
        return this.ProducerAddr;
    }

    /**
     * Set <p>客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProducerAddr <p>客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProducerAddr(String ProducerAddr) {
        this.ProducerAddr = ProducerAddr;
    }

    /**
     * Get <p>消息发送时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProduceTime <p>消息发送时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProduceTime() {
        return this.ProduceTime;
    }

    /**
     * Set <p>消息发送时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProduceTime <p>消息发送时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProduceTime(String ProduceTime) {
        this.ProduceTime = ProduceTime;
    }

    /**
     * Get <p>死信重发次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DeadLetterResendTimes <p>死信重发次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getDeadLetterResendTimes() {
        return this.DeadLetterResendTimes;
    }

    /**
     * Set <p>死信重发次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DeadLetterResendTimes <p>死信重发次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDeadLetterResendTimes(Long DeadLetterResendTimes) {
        this.DeadLetterResendTimes = DeadLetterResendTimes;
    }

    /**
     * Get <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DeadLetterResendSuccessTimes <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getDeadLetterResendSuccessTimes() {
        return this.DeadLetterResendSuccessTimes;
    }

    /**
     * Set <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DeadLetterResendSuccessTimes <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDeadLetterResendSuccessTimes(Long DeadLetterResendSuccessTimes) {
        this.DeadLetterResendSuccessTimes = DeadLetterResendSuccessTimes;
    }

    /**
     * Get <p>消息进入死信队列的时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EnterDeadLetterTime <p>消息进入死信队列的时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEnterDeadLetterTime() {
        return this.EnterDeadLetterTime;
    }

    /**
     * Set <p>消息进入死信队列的时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EnterDeadLetterTime <p>消息进入死信队列的时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnterDeadLetterTime(String EnterDeadLetterTime) {
        this.EnterDeadLetterTime = EnterDeadLetterTime;
    }

    public MessageItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MessageItem(MessageItem source) {
        if (source.MsgId != null) {
            this.MsgId = new String(source.MsgId);
        }
        if (source.Tags != null) {
            this.Tags = new String(source.Tags);
        }
        if (source.Keys != null) {
            this.Keys = new String(source.Keys);
        }
        if (source.ProducerAddr != null) {
            this.ProducerAddr = new String(source.ProducerAddr);
        }
        if (source.ProduceTime != null) {
            this.ProduceTime = new String(source.ProduceTime);
        }
        if (source.DeadLetterResendTimes != null) {
            this.DeadLetterResendTimes = new Long(source.DeadLetterResendTimes);
        }
        if (source.DeadLetterResendSuccessTimes != null) {
            this.DeadLetterResendSuccessTimes = new Long(source.DeadLetterResendSuccessTimes);
        }
        if (source.EnterDeadLetterTime != null) {
            this.EnterDeadLetterTime = new String(source.EnterDeadLetterTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MsgId", this.MsgId);
        this.setParamSimple(map, prefix + "Tags", this.Tags);
        this.setParamSimple(map, prefix + "Keys", this.Keys);
        this.setParamSimple(map, prefix + "ProducerAddr", this.ProducerAddr);
        this.setParamSimple(map, prefix + "ProduceTime", this.ProduceTime);
        this.setParamSimple(map, prefix + "DeadLetterResendTimes", this.DeadLetterResendTimes);
        this.setParamSimple(map, prefix + "DeadLetterResendSuccessTimes", this.DeadLetterResendSuccessTimes);
        this.setParamSimple(map, prefix + "EnterDeadLetterTime", this.EnterDeadLetterTime);

    }
}

