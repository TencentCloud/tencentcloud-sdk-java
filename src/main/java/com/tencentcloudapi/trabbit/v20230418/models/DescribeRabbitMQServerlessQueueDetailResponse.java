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

public class DescribeRabbitMQServerlessQueueDetailResponse extends AbstractModel {

    /**
    * <p>实例id</p>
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
    * <p>队列类型,取值classic或quorum</p>
    */
    @SerializedName("QueueType")
    @Expose
    private String QueueType;

    /**
    * <p>在线消费者数量</p>
    */
    @SerializedName("Consumers")
    @Expose
    private Long Consumers;

    /**
    * <p>持久标记</p>
    */
    @SerializedName("Durable")
    @Expose
    private Boolean Durable;

    /**
    * <p>自动清除</p>
    */
    @SerializedName("AutoDelete")
    @Expose
    private Boolean AutoDelete;

    /**
    * <p>备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>MessageTTL参数,classic类型专用</p>
    */
    @SerializedName("MessageTTL")
    @Expose
    private Long MessageTTL;

    /**
    * <p>AutoExpire参数</p>
    */
    @SerializedName("AutoExpire")
    @Expose
    private Long AutoExpire;

    /**
    * <p>MaxLength参数</p>
    */
    @SerializedName("MaxLength")
    @Expose
    private Long MaxLength;

    /**
    * <p>MaxLengthBytes参数</p>
    */
    @SerializedName("MaxLengthBytes")
    @Expose
    private Long MaxLengthBytes;

    /**
    * <p>DeliveryLimit参数,quorum类型专用</p>
    */
    @SerializedName("DeliveryLimit")
    @Expose
    private Long DeliveryLimit;

    /**
    * <p>OverflowBehaviour参数,取值为drop-head, reject-publish或reject-publish-dlx</p>
    */
    @SerializedName("OverflowBehaviour")
    @Expose
    private String OverflowBehaviour;

    /**
    * <p>DeadLetterExchange参数</p>
    */
    @SerializedName("DeadLetterExchange")
    @Expose
    private String DeadLetterExchange;

    /**
    * <p>DeadLetterRoutingKey参数</p>
    */
    @SerializedName("DeadLetterRoutingKey")
    @Expose
    private String DeadLetterRoutingKey;

    /**
    * <p>SingleActiveConsumer参数</p>
    */
    @SerializedName("SingleActiveConsumer")
    @Expose
    private Boolean SingleActiveConsumer;

    /**
    * <p>MaximumPriority参数,classic类型专用</p>
    */
    @SerializedName("MaximumPriority")
    @Expose
    private Long MaximumPriority;

    /**
    * <p>LazyMode参数,classic类型专用</p>
    */
    @SerializedName("LazyMode")
    @Expose
    private Boolean LazyMode;

    /**
    * <p>MasterLocator参数,classic类型专用</p>
    */
    @SerializedName("MasterLocator")
    @Expose
    private String MasterLocator;

    /**
    * <p>MaxInMemoryLength参数,quorum类型专用</p>
    */
    @SerializedName("MaxInMemoryLength")
    @Expose
    private Long MaxInMemoryLength;

    /**
    * <p>MaxInMemoryBytes参数,quorum类型专用</p>
    */
    @SerializedName("MaxInMemoryBytes")
    @Expose
    private Long MaxInMemoryBytes;

    /**
    * <p>创建时间戳,单位秒</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private Long CreateTime;

    /**
    * <p>节点</p>
    */
    @SerializedName("Node")
    @Expose
    private String Node;

    /**
    * <p>仲裁队列死信一致性策略</p>
    */
    @SerializedName("DeadLetterStrategy")
    @Expose
    private String DeadLetterStrategy;

    /**
    * <p>仲裁队列的领导者选举策略</p>
    */
    @SerializedName("QueueLeaderLocator")
    @Expose
    private String QueueLeaderLocator;

    /**
    * <p>仲裁队列的初始副本组大小</p>
    */
    @SerializedName("QuorumInitialGroupSize")
    @Expose
    private Long QuorumInitialGroupSize;

    /**
    * <p>是否为独占队列</p>
    */
    @SerializedName("Exclusive")
    @Expose
    private Boolean Exclusive;

    /**
    * <p>生效的策略名</p>
    */
    @SerializedName("Policy")
    @Expose
    private String Policy;

    /**
    * <p>扩展参数 key-value</p>
    */
    @SerializedName("Arguments")
    @Expose
    private String Arguments;

    /**
    * <p>消费超时时间</p><p>单位：分</p><p>默认值：30</p>
    */
    @SerializedName("ConsumerTimeout")
    @Expose
    private Long ConsumerTimeout;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>实例id</p> 
     * @return InstanceId <p>实例id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例id</p>
     * @param InstanceId <p>实例id</p>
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
     * Get <p>队列类型,取值classic或quorum</p> 
     * @return QueueType <p>队列类型,取值classic或quorum</p>
     */
    public String getQueueType() {
        return this.QueueType;
    }

    /**
     * Set <p>队列类型,取值classic或quorum</p>
     * @param QueueType <p>队列类型,取值classic或quorum</p>
     */
    public void setQueueType(String QueueType) {
        this.QueueType = QueueType;
    }

    /**
     * Get <p>在线消费者数量</p> 
     * @return Consumers <p>在线消费者数量</p>
     */
    public Long getConsumers() {
        return this.Consumers;
    }

    /**
     * Set <p>在线消费者数量</p>
     * @param Consumers <p>在线消费者数量</p>
     */
    public void setConsumers(Long Consumers) {
        this.Consumers = Consumers;
    }

    /**
     * Get <p>持久标记</p> 
     * @return Durable <p>持久标记</p>
     */
    public Boolean getDurable() {
        return this.Durable;
    }

    /**
     * Set <p>持久标记</p>
     * @param Durable <p>持久标记</p>
     */
    public void setDurable(Boolean Durable) {
        this.Durable = Durable;
    }

    /**
     * Get <p>自动清除</p> 
     * @return AutoDelete <p>自动清除</p>
     */
    public Boolean getAutoDelete() {
        return this.AutoDelete;
    }

    /**
     * Set <p>自动清除</p>
     * @param AutoDelete <p>自动清除</p>
     */
    public void setAutoDelete(Boolean AutoDelete) {
        this.AutoDelete = AutoDelete;
    }

    /**
     * Get <p>备注</p> 
     * @return Remark <p>备注</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注</p>
     * @param Remark <p>备注</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>MessageTTL参数,classic类型专用</p> 
     * @return MessageTTL <p>MessageTTL参数,classic类型专用</p>
     */
    public Long getMessageTTL() {
        return this.MessageTTL;
    }

    /**
     * Set <p>MessageTTL参数,classic类型专用</p>
     * @param MessageTTL <p>MessageTTL参数,classic类型专用</p>
     */
    public void setMessageTTL(Long MessageTTL) {
        this.MessageTTL = MessageTTL;
    }

    /**
     * Get <p>AutoExpire参数</p> 
     * @return AutoExpire <p>AutoExpire参数</p>
     */
    public Long getAutoExpire() {
        return this.AutoExpire;
    }

    /**
     * Set <p>AutoExpire参数</p>
     * @param AutoExpire <p>AutoExpire参数</p>
     */
    public void setAutoExpire(Long AutoExpire) {
        this.AutoExpire = AutoExpire;
    }

    /**
     * Get <p>MaxLength参数</p> 
     * @return MaxLength <p>MaxLength参数</p>
     */
    public Long getMaxLength() {
        return this.MaxLength;
    }

    /**
     * Set <p>MaxLength参数</p>
     * @param MaxLength <p>MaxLength参数</p>
     */
    public void setMaxLength(Long MaxLength) {
        this.MaxLength = MaxLength;
    }

    /**
     * Get <p>MaxLengthBytes参数</p> 
     * @return MaxLengthBytes <p>MaxLengthBytes参数</p>
     */
    public Long getMaxLengthBytes() {
        return this.MaxLengthBytes;
    }

    /**
     * Set <p>MaxLengthBytes参数</p>
     * @param MaxLengthBytes <p>MaxLengthBytes参数</p>
     */
    public void setMaxLengthBytes(Long MaxLengthBytes) {
        this.MaxLengthBytes = MaxLengthBytes;
    }

    /**
     * Get <p>DeliveryLimit参数,quorum类型专用</p> 
     * @return DeliveryLimit <p>DeliveryLimit参数,quorum类型专用</p>
     */
    public Long getDeliveryLimit() {
        return this.DeliveryLimit;
    }

    /**
     * Set <p>DeliveryLimit参数,quorum类型专用</p>
     * @param DeliveryLimit <p>DeliveryLimit参数,quorum类型专用</p>
     */
    public void setDeliveryLimit(Long DeliveryLimit) {
        this.DeliveryLimit = DeliveryLimit;
    }

    /**
     * Get <p>OverflowBehaviour参数,取值为drop-head, reject-publish或reject-publish-dlx</p> 
     * @return OverflowBehaviour <p>OverflowBehaviour参数,取值为drop-head, reject-publish或reject-publish-dlx</p>
     */
    public String getOverflowBehaviour() {
        return this.OverflowBehaviour;
    }

    /**
     * Set <p>OverflowBehaviour参数,取值为drop-head, reject-publish或reject-publish-dlx</p>
     * @param OverflowBehaviour <p>OverflowBehaviour参数,取值为drop-head, reject-publish或reject-publish-dlx</p>
     */
    public void setOverflowBehaviour(String OverflowBehaviour) {
        this.OverflowBehaviour = OverflowBehaviour;
    }

    /**
     * Get <p>DeadLetterExchange参数</p> 
     * @return DeadLetterExchange <p>DeadLetterExchange参数</p>
     */
    public String getDeadLetterExchange() {
        return this.DeadLetterExchange;
    }

    /**
     * Set <p>DeadLetterExchange参数</p>
     * @param DeadLetterExchange <p>DeadLetterExchange参数</p>
     */
    public void setDeadLetterExchange(String DeadLetterExchange) {
        this.DeadLetterExchange = DeadLetterExchange;
    }

    /**
     * Get <p>DeadLetterRoutingKey参数</p> 
     * @return DeadLetterRoutingKey <p>DeadLetterRoutingKey参数</p>
     */
    public String getDeadLetterRoutingKey() {
        return this.DeadLetterRoutingKey;
    }

    /**
     * Set <p>DeadLetterRoutingKey参数</p>
     * @param DeadLetterRoutingKey <p>DeadLetterRoutingKey参数</p>
     */
    public void setDeadLetterRoutingKey(String DeadLetterRoutingKey) {
        this.DeadLetterRoutingKey = DeadLetterRoutingKey;
    }

    /**
     * Get <p>SingleActiveConsumer参数</p> 
     * @return SingleActiveConsumer <p>SingleActiveConsumer参数</p>
     */
    public Boolean getSingleActiveConsumer() {
        return this.SingleActiveConsumer;
    }

    /**
     * Set <p>SingleActiveConsumer参数</p>
     * @param SingleActiveConsumer <p>SingleActiveConsumer参数</p>
     */
    public void setSingleActiveConsumer(Boolean SingleActiveConsumer) {
        this.SingleActiveConsumer = SingleActiveConsumer;
    }

    /**
     * Get <p>MaximumPriority参数,classic类型专用</p> 
     * @return MaximumPriority <p>MaximumPriority参数,classic类型专用</p>
     */
    public Long getMaximumPriority() {
        return this.MaximumPriority;
    }

    /**
     * Set <p>MaximumPriority参数,classic类型专用</p>
     * @param MaximumPriority <p>MaximumPriority参数,classic类型专用</p>
     */
    public void setMaximumPriority(Long MaximumPriority) {
        this.MaximumPriority = MaximumPriority;
    }

    /**
     * Get <p>LazyMode参数,classic类型专用</p> 
     * @return LazyMode <p>LazyMode参数,classic类型专用</p>
     */
    public Boolean getLazyMode() {
        return this.LazyMode;
    }

    /**
     * Set <p>LazyMode参数,classic类型专用</p>
     * @param LazyMode <p>LazyMode参数,classic类型专用</p>
     */
    public void setLazyMode(Boolean LazyMode) {
        this.LazyMode = LazyMode;
    }

    /**
     * Get <p>MasterLocator参数,classic类型专用</p> 
     * @return MasterLocator <p>MasterLocator参数,classic类型专用</p>
     */
    public String getMasterLocator() {
        return this.MasterLocator;
    }

    /**
     * Set <p>MasterLocator参数,classic类型专用</p>
     * @param MasterLocator <p>MasterLocator参数,classic类型专用</p>
     */
    public void setMasterLocator(String MasterLocator) {
        this.MasterLocator = MasterLocator;
    }

    /**
     * Get <p>MaxInMemoryLength参数,quorum类型专用</p> 
     * @return MaxInMemoryLength <p>MaxInMemoryLength参数,quorum类型专用</p>
     */
    public Long getMaxInMemoryLength() {
        return this.MaxInMemoryLength;
    }

    /**
     * Set <p>MaxInMemoryLength参数,quorum类型专用</p>
     * @param MaxInMemoryLength <p>MaxInMemoryLength参数,quorum类型专用</p>
     */
    public void setMaxInMemoryLength(Long MaxInMemoryLength) {
        this.MaxInMemoryLength = MaxInMemoryLength;
    }

    /**
     * Get <p>MaxInMemoryBytes参数,quorum类型专用</p> 
     * @return MaxInMemoryBytes <p>MaxInMemoryBytes参数,quorum类型专用</p>
     */
    public Long getMaxInMemoryBytes() {
        return this.MaxInMemoryBytes;
    }

    /**
     * Set <p>MaxInMemoryBytes参数,quorum类型专用</p>
     * @param MaxInMemoryBytes <p>MaxInMemoryBytes参数,quorum类型专用</p>
     */
    public void setMaxInMemoryBytes(Long MaxInMemoryBytes) {
        this.MaxInMemoryBytes = MaxInMemoryBytes;
    }

    /**
     * Get <p>创建时间戳,单位秒</p> 
     * @return CreateTime <p>创建时间戳,单位秒</p>
     */
    public Long getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间戳,单位秒</p>
     * @param CreateTime <p>创建时间戳,单位秒</p>
     */
    public void setCreateTime(Long CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>节点</p> 
     * @return Node <p>节点</p>
     */
    public String getNode() {
        return this.Node;
    }

    /**
     * Set <p>节点</p>
     * @param Node <p>节点</p>
     */
    public void setNode(String Node) {
        this.Node = Node;
    }

    /**
     * Get <p>仲裁队列死信一致性策略</p> 
     * @return DeadLetterStrategy <p>仲裁队列死信一致性策略</p>
     */
    public String getDeadLetterStrategy() {
        return this.DeadLetterStrategy;
    }

    /**
     * Set <p>仲裁队列死信一致性策略</p>
     * @param DeadLetterStrategy <p>仲裁队列死信一致性策略</p>
     */
    public void setDeadLetterStrategy(String DeadLetterStrategy) {
        this.DeadLetterStrategy = DeadLetterStrategy;
    }

    /**
     * Get <p>仲裁队列的领导者选举策略</p> 
     * @return QueueLeaderLocator <p>仲裁队列的领导者选举策略</p>
     */
    public String getQueueLeaderLocator() {
        return this.QueueLeaderLocator;
    }

    /**
     * Set <p>仲裁队列的领导者选举策略</p>
     * @param QueueLeaderLocator <p>仲裁队列的领导者选举策略</p>
     */
    public void setQueueLeaderLocator(String QueueLeaderLocator) {
        this.QueueLeaderLocator = QueueLeaderLocator;
    }

    /**
     * Get <p>仲裁队列的初始副本组大小</p> 
     * @return QuorumInitialGroupSize <p>仲裁队列的初始副本组大小</p>
     */
    public Long getQuorumInitialGroupSize() {
        return this.QuorumInitialGroupSize;
    }

    /**
     * Set <p>仲裁队列的初始副本组大小</p>
     * @param QuorumInitialGroupSize <p>仲裁队列的初始副本组大小</p>
     */
    public void setQuorumInitialGroupSize(Long QuorumInitialGroupSize) {
        this.QuorumInitialGroupSize = QuorumInitialGroupSize;
    }

    /**
     * Get <p>是否为独占队列</p> 
     * @return Exclusive <p>是否为独占队列</p>
     */
    public Boolean getExclusive() {
        return this.Exclusive;
    }

    /**
     * Set <p>是否为独占队列</p>
     * @param Exclusive <p>是否为独占队列</p>
     */
    public void setExclusive(Boolean Exclusive) {
        this.Exclusive = Exclusive;
    }

    /**
     * Get <p>生效的策略名</p> 
     * @return Policy <p>生效的策略名</p>
     */
    public String getPolicy() {
        return this.Policy;
    }

    /**
     * Set <p>生效的策略名</p>
     * @param Policy <p>生效的策略名</p>
     */
    public void setPolicy(String Policy) {
        this.Policy = Policy;
    }

    /**
     * Get <p>扩展参数 key-value</p> 
     * @return Arguments <p>扩展参数 key-value</p>
     */
    public String getArguments() {
        return this.Arguments;
    }

    /**
     * Set <p>扩展参数 key-value</p>
     * @param Arguments <p>扩展参数 key-value</p>
     */
    public void setArguments(String Arguments) {
        this.Arguments = Arguments;
    }

    /**
     * Get <p>消费超时时间</p><p>单位：分</p><p>默认值：30</p> 
     * @return ConsumerTimeout <p>消费超时时间</p><p>单位：分</p><p>默认值：30</p>
     */
    public Long getConsumerTimeout() {
        return this.ConsumerTimeout;
    }

    /**
     * Set <p>消费超时时间</p><p>单位：分</p><p>默认值：30</p>
     * @param ConsumerTimeout <p>消费超时时间</p><p>单位：分</p><p>默认值：30</p>
     */
    public void setConsumerTimeout(Long ConsumerTimeout) {
        this.ConsumerTimeout = ConsumerTimeout;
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

    public DescribeRabbitMQServerlessQueueDetailResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRabbitMQServerlessQueueDetailResponse(DescribeRabbitMQServerlessQueueDetailResponse source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.VirtualHost != null) {
            this.VirtualHost = new String(source.VirtualHost);
        }
        if (source.QueueName != null) {
            this.QueueName = new String(source.QueueName);
        }
        if (source.QueueType != null) {
            this.QueueType = new String(source.QueueType);
        }
        if (source.Consumers != null) {
            this.Consumers = new Long(source.Consumers);
        }
        if (source.Durable != null) {
            this.Durable = new Boolean(source.Durable);
        }
        if (source.AutoDelete != null) {
            this.AutoDelete = new Boolean(source.AutoDelete);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.MessageTTL != null) {
            this.MessageTTL = new Long(source.MessageTTL);
        }
        if (source.AutoExpire != null) {
            this.AutoExpire = new Long(source.AutoExpire);
        }
        if (source.MaxLength != null) {
            this.MaxLength = new Long(source.MaxLength);
        }
        if (source.MaxLengthBytes != null) {
            this.MaxLengthBytes = new Long(source.MaxLengthBytes);
        }
        if (source.DeliveryLimit != null) {
            this.DeliveryLimit = new Long(source.DeliveryLimit);
        }
        if (source.OverflowBehaviour != null) {
            this.OverflowBehaviour = new String(source.OverflowBehaviour);
        }
        if (source.DeadLetterExchange != null) {
            this.DeadLetterExchange = new String(source.DeadLetterExchange);
        }
        if (source.DeadLetterRoutingKey != null) {
            this.DeadLetterRoutingKey = new String(source.DeadLetterRoutingKey);
        }
        if (source.SingleActiveConsumer != null) {
            this.SingleActiveConsumer = new Boolean(source.SingleActiveConsumer);
        }
        if (source.MaximumPriority != null) {
            this.MaximumPriority = new Long(source.MaximumPriority);
        }
        if (source.LazyMode != null) {
            this.LazyMode = new Boolean(source.LazyMode);
        }
        if (source.MasterLocator != null) {
            this.MasterLocator = new String(source.MasterLocator);
        }
        if (source.MaxInMemoryLength != null) {
            this.MaxInMemoryLength = new Long(source.MaxInMemoryLength);
        }
        if (source.MaxInMemoryBytes != null) {
            this.MaxInMemoryBytes = new Long(source.MaxInMemoryBytes);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new Long(source.CreateTime);
        }
        if (source.Node != null) {
            this.Node = new String(source.Node);
        }
        if (source.DeadLetterStrategy != null) {
            this.DeadLetterStrategy = new String(source.DeadLetterStrategy);
        }
        if (source.QueueLeaderLocator != null) {
            this.QueueLeaderLocator = new String(source.QueueLeaderLocator);
        }
        if (source.QuorumInitialGroupSize != null) {
            this.QuorumInitialGroupSize = new Long(source.QuorumInitialGroupSize);
        }
        if (source.Exclusive != null) {
            this.Exclusive = new Boolean(source.Exclusive);
        }
        if (source.Policy != null) {
            this.Policy = new String(source.Policy);
        }
        if (source.Arguments != null) {
            this.Arguments = new String(source.Arguments);
        }
        if (source.ConsumerTimeout != null) {
            this.ConsumerTimeout = new Long(source.ConsumerTimeout);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "VirtualHost", this.VirtualHost);
        this.setParamSimple(map, prefix + "QueueName", this.QueueName);
        this.setParamSimple(map, prefix + "QueueType", this.QueueType);
        this.setParamSimple(map, prefix + "Consumers", this.Consumers);
        this.setParamSimple(map, prefix + "Durable", this.Durable);
        this.setParamSimple(map, prefix + "AutoDelete", this.AutoDelete);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "MessageTTL", this.MessageTTL);
        this.setParamSimple(map, prefix + "AutoExpire", this.AutoExpire);
        this.setParamSimple(map, prefix + "MaxLength", this.MaxLength);
        this.setParamSimple(map, prefix + "MaxLengthBytes", this.MaxLengthBytes);
        this.setParamSimple(map, prefix + "DeliveryLimit", this.DeliveryLimit);
        this.setParamSimple(map, prefix + "OverflowBehaviour", this.OverflowBehaviour);
        this.setParamSimple(map, prefix + "DeadLetterExchange", this.DeadLetterExchange);
        this.setParamSimple(map, prefix + "DeadLetterRoutingKey", this.DeadLetterRoutingKey);
        this.setParamSimple(map, prefix + "SingleActiveConsumer", this.SingleActiveConsumer);
        this.setParamSimple(map, prefix + "MaximumPriority", this.MaximumPriority);
        this.setParamSimple(map, prefix + "LazyMode", this.LazyMode);
        this.setParamSimple(map, prefix + "MasterLocator", this.MasterLocator);
        this.setParamSimple(map, prefix + "MaxInMemoryLength", this.MaxInMemoryLength);
        this.setParamSimple(map, prefix + "MaxInMemoryBytes", this.MaxInMemoryBytes);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Node", this.Node);
        this.setParamSimple(map, prefix + "DeadLetterStrategy", this.DeadLetterStrategy);
        this.setParamSimple(map, prefix + "QueueLeaderLocator", this.QueueLeaderLocator);
        this.setParamSimple(map, prefix + "QuorumInitialGroupSize", this.QuorumInitialGroupSize);
        this.setParamSimple(map, prefix + "Exclusive", this.Exclusive);
        this.setParamSimple(map, prefix + "Policy", this.Policy);
        this.setParamSimple(map, prefix + "Arguments", this.Arguments);
        this.setParamSimple(map, prefix + "ConsumerTimeout", this.ConsumerTimeout);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

