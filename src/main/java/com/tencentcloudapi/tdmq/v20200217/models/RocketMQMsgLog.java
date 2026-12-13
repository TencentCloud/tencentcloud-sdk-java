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

public class RocketMQMsgLog extends AbstractModel {

    /**
    * <p>消息id</p>
    */
    @SerializedName("MsgId")
    @Expose
    private String MsgId;

    /**
    * <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgTag")
    @Expose
    private String MsgTag;

    /**
    * <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgKey")
    @Expose
    private String MsgKey;

    /**
    * <p>客户端地址</p>
    */
    @SerializedName("ProducerAddr")
    @Expose
    private String ProducerAddr;

    /**
    * <p>消息发送时间</p>
    */
    @SerializedName("ProduceTime")
    @Expose
    private String ProduceTime;

    /**
    * <p>pulsar消息id</p>
    */
    @SerializedName("PulsarMsgId")
    @Expose
    private String PulsarMsgId;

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
    @SerializedName("ResendSuccessCount")
    @Expose
    private Long ResendSuccessCount;

    /**
    * <p>消息进入死信队列的时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EnterDeadLetterTime")
    @Expose
    private String EnterDeadLetterTime;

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
     * Get <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgTag <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMsgTag() {
        return this.MsgTag;
    }

    /**
     * Set <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgTag <p>消息tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgTag(String MsgTag) {
        this.MsgTag = MsgTag;
    }

    /**
     * Get <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgKey <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMsgKey() {
        return this.MsgKey;
    }

    /**
     * Set <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgKey <p>消息key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgKey(String MsgKey) {
        this.MsgKey = MsgKey;
    }

    /**
     * Get <p>客户端地址</p> 
     * @return ProducerAddr <p>客户端地址</p>
     */
    public String getProducerAddr() {
        return this.ProducerAddr;
    }

    /**
     * Set <p>客户端地址</p>
     * @param ProducerAddr <p>客户端地址</p>
     */
    public void setProducerAddr(String ProducerAddr) {
        this.ProducerAddr = ProducerAddr;
    }

    /**
     * Get <p>消息发送时间</p> 
     * @return ProduceTime <p>消息发送时间</p>
     */
    public String getProduceTime() {
        return this.ProduceTime;
    }

    /**
     * Set <p>消息发送时间</p>
     * @param ProduceTime <p>消息发送时间</p>
     */
    public void setProduceTime(String ProduceTime) {
        this.ProduceTime = ProduceTime;
    }

    /**
     * Get <p>pulsar消息id</p> 
     * @return PulsarMsgId <p>pulsar消息id</p>
     */
    public String getPulsarMsgId() {
        return this.PulsarMsgId;
    }

    /**
     * Set <p>pulsar消息id</p>
     * @param PulsarMsgId <p>pulsar消息id</p>
     */
    public void setPulsarMsgId(String PulsarMsgId) {
        this.PulsarMsgId = PulsarMsgId;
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
     * @return ResendSuccessCount <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getResendSuccessCount() {
        return this.ResendSuccessCount;
    }

    /**
     * Set <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResendSuccessCount <p>死信重发成功次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResendSuccessCount(Long ResendSuccessCount) {
        this.ResendSuccessCount = ResendSuccessCount;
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

    public RocketMQMsgLog() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RocketMQMsgLog(RocketMQMsgLog source) {
        if (source.MsgId != null) {
            this.MsgId = new String(source.MsgId);
        }
        if (source.MsgTag != null) {
            this.MsgTag = new String(source.MsgTag);
        }
        if (source.MsgKey != null) {
            this.MsgKey = new String(source.MsgKey);
        }
        if (source.ProducerAddr != null) {
            this.ProducerAddr = new String(source.ProducerAddr);
        }
        if (source.ProduceTime != null) {
            this.ProduceTime = new String(source.ProduceTime);
        }
        if (source.PulsarMsgId != null) {
            this.PulsarMsgId = new String(source.PulsarMsgId);
        }
        if (source.DeadLetterResendTimes != null) {
            this.DeadLetterResendTimes = new Long(source.DeadLetterResendTimes);
        }
        if (source.ResendSuccessCount != null) {
            this.ResendSuccessCount = new Long(source.ResendSuccessCount);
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
        this.setParamSimple(map, prefix + "MsgTag", this.MsgTag);
        this.setParamSimple(map, prefix + "MsgKey", this.MsgKey);
        this.setParamSimple(map, prefix + "ProducerAddr", this.ProducerAddr);
        this.setParamSimple(map, prefix + "ProduceTime", this.ProduceTime);
        this.setParamSimple(map, prefix + "PulsarMsgId", this.PulsarMsgId);
        this.setParamSimple(map, prefix + "DeadLetterResendTimes", this.DeadLetterResendTimes);
        this.setParamSimple(map, prefix + "ResendSuccessCount", this.ResendSuccessCount);
        this.setParamSimple(map, prefix + "EnterDeadLetterTime", this.EnterDeadLetterTime);

    }
}

