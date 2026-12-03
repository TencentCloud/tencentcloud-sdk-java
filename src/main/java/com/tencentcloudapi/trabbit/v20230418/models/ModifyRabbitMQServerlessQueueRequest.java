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
package com.tencentcloudapi.trabbit.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyRabbitMQServerlessQueueRequest extends AbstractModel {

    /**
    * <p>实例Id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Vhost参数</p>
    */
    @SerializedName("VirtualHost")
    @Expose
    private String VirtualHost;

    /**
    * <p>队列名称</p>
    */
    @SerializedName("QueueName")
    @Expose
    private String QueueName;

    /**
    * <p>新修改的备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>MessageTTL参数单位ms,classic类型专用</p>
    */
    @SerializedName("MessageTTL")
    @Expose
    private Long MessageTTL;

    /**
    * <p>DeadLetterExchange参数。可将过期或被拒绝的消息投往指定的死信 exchange。</p>
    */
    @SerializedName("DeadLetterExchange")
    @Expose
    private String DeadLetterExchange;

    /**
    * <p>DeadLetterRoutingKey参数。只能包含字母、数字、&quot;.&quot;、&quot;-&quot;，&quot;@&quot;，&quot;_&quot;</p>
    */
    @SerializedName("DeadLetterRoutingKey")
    @Expose
    private String DeadLetterRoutingKey;

    /**
    * <p>投递次数</p><p>取值范围：[1, 16]</p><p>默认值：16</p>
    */
    @SerializedName("DeliveryLimit")
    @Expose
    private Long DeliveryLimit;

    /**
    * <p>消费超时时间</p><p>取值范围：[30, 720]</p><p>单位：分</p>
    */
    @SerializedName("ConsumerTimeout")
    @Expose
    private Long ConsumerTimeout;

    /**
     * Get <p>实例Id</p> 
     * @return InstanceId <p>实例Id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例Id</p>
     * @param InstanceId <p>实例Id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Vhost参数</p> 
     * @return VirtualHost <p>Vhost参数</p>
     */
    public String getVirtualHost() {
        return this.VirtualHost;
    }

    /**
     * Set <p>Vhost参数</p>
     * @param VirtualHost <p>Vhost参数</p>
     */
    public void setVirtualHost(String VirtualHost) {
        this.VirtualHost = VirtualHost;
    }

    /**
     * Get <p>队列名称</p> 
     * @return QueueName <p>队列名称</p>
     */
    public String getQueueName() {
        return this.QueueName;
    }

    /**
     * Set <p>队列名称</p>
     * @param QueueName <p>队列名称</p>
     */
    public void setQueueName(String QueueName) {
        this.QueueName = QueueName;
    }

    /**
     * Get <p>新修改的备注</p> 
     * @return Remark <p>新修改的备注</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>新修改的备注</p>
     * @param Remark <p>新修改的备注</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>MessageTTL参数单位ms,classic类型专用</p> 
     * @return MessageTTL <p>MessageTTL参数单位ms,classic类型专用</p>
     */
    public Long getMessageTTL() {
        return this.MessageTTL;
    }

    /**
     * Set <p>MessageTTL参数单位ms,classic类型专用</p>
     * @param MessageTTL <p>MessageTTL参数单位ms,classic类型专用</p>
     */
    public void setMessageTTL(Long MessageTTL) {
        this.MessageTTL = MessageTTL;
    }

    /**
     * Get <p>DeadLetterExchange参数。可将过期或被拒绝的消息投往指定的死信 exchange。</p> 
     * @return DeadLetterExchange <p>DeadLetterExchange参数。可将过期或被拒绝的消息投往指定的死信 exchange。</p>
     */
    public String getDeadLetterExchange() {
        return this.DeadLetterExchange;
    }

    /**
     * Set <p>DeadLetterExchange参数。可将过期或被拒绝的消息投往指定的死信 exchange。</p>
     * @param DeadLetterExchange <p>DeadLetterExchange参数。可将过期或被拒绝的消息投往指定的死信 exchange。</p>
     */
    public void setDeadLetterExchange(String DeadLetterExchange) {
        this.DeadLetterExchange = DeadLetterExchange;
    }

    /**
     * Get <p>DeadLetterRoutingKey参数。只能包含字母、数字、&quot;.&quot;、&quot;-&quot;，&quot;@&quot;，&quot;_&quot;</p> 
     * @return DeadLetterRoutingKey <p>DeadLetterRoutingKey参数。只能包含字母、数字、&quot;.&quot;、&quot;-&quot;，&quot;@&quot;，&quot;_&quot;</p>
     */
    public String getDeadLetterRoutingKey() {
        return this.DeadLetterRoutingKey;
    }

    /**
     * Set <p>DeadLetterRoutingKey参数。只能包含字母、数字、&quot;.&quot;、&quot;-&quot;，&quot;@&quot;，&quot;_&quot;</p>
     * @param DeadLetterRoutingKey <p>DeadLetterRoutingKey参数。只能包含字母、数字、&quot;.&quot;、&quot;-&quot;，&quot;@&quot;，&quot;_&quot;</p>
     */
    public void setDeadLetterRoutingKey(String DeadLetterRoutingKey) {
        this.DeadLetterRoutingKey = DeadLetterRoutingKey;
    }

    /**
     * Get <p>投递次数</p><p>取值范围：[1, 16]</p><p>默认值：16</p> 
     * @return DeliveryLimit <p>投递次数</p><p>取值范围：[1, 16]</p><p>默认值：16</p>
     */
    public Long getDeliveryLimit() {
        return this.DeliveryLimit;
    }

    /**
     * Set <p>投递次数</p><p>取值范围：[1, 16]</p><p>默认值：16</p>
     * @param DeliveryLimit <p>投递次数</p><p>取值范围：[1, 16]</p><p>默认值：16</p>
     */
    public void setDeliveryLimit(Long DeliveryLimit) {
        this.DeliveryLimit = DeliveryLimit;
    }

    /**
     * Get <p>消费超时时间</p><p>取值范围：[30, 720]</p><p>单位：分</p> 
     * @return ConsumerTimeout <p>消费超时时间</p><p>取值范围：[30, 720]</p><p>单位：分</p>
     */
    public Long getConsumerTimeout() {
        return this.ConsumerTimeout;
    }

    /**
     * Set <p>消费超时时间</p><p>取值范围：[30, 720]</p><p>单位：分</p>
     * @param ConsumerTimeout <p>消费超时时间</p><p>取值范围：[30, 720]</p><p>单位：分</p>
     */
    public void setConsumerTimeout(Long ConsumerTimeout) {
        this.ConsumerTimeout = ConsumerTimeout;
    }

    public ModifyRabbitMQServerlessQueueRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyRabbitMQServerlessQueueRequest(ModifyRabbitMQServerlessQueueRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.VirtualHost != null) {
            this.VirtualHost = new String(source.VirtualHost);
        }
        if (source.QueueName != null) {
            this.QueueName = new String(source.QueueName);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.MessageTTL != null) {
            this.MessageTTL = new Long(source.MessageTTL);
        }
        if (source.DeadLetterExchange != null) {
            this.DeadLetterExchange = new String(source.DeadLetterExchange);
        }
        if (source.DeadLetterRoutingKey != null) {
            this.DeadLetterRoutingKey = new String(source.DeadLetterRoutingKey);
        }
        if (source.DeliveryLimit != null) {
            this.DeliveryLimit = new Long(source.DeliveryLimit);
        }
        if (source.ConsumerTimeout != null) {
            this.ConsumerTimeout = new Long(source.ConsumerTimeout);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "VirtualHost", this.VirtualHost);
        this.setParamSimple(map, prefix + "QueueName", this.QueueName);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "MessageTTL", this.MessageTTL);
        this.setParamSimple(map, prefix + "DeadLetterExchange", this.DeadLetterExchange);
        this.setParamSimple(map, prefix + "DeadLetterRoutingKey", this.DeadLetterRoutingKey);
        this.setParamSimple(map, prefix + "DeliveryLimit", this.DeliveryLimit);
        this.setParamSimple(map, prefix + "ConsumerTimeout", this.ConsumerTimeout);

    }
}

