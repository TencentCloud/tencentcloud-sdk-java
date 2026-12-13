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

public class RocketMQGroupConfig extends AbstractModel {

    /**
    * <p>命名空间</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>消费组名称</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * <p>是否开启广播消费</p>
    */
    @SerializedName("ConsumeBroadcastEnable")
    @Expose
    private Boolean ConsumeBroadcastEnable;

    /**
    * <p>是否开启消费</p>
    */
    @SerializedName("ConsumeEnable")
    @Expose
    private Boolean ConsumeEnable;

    /**
    * <p>备注信息</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>协议类型，支持以下枚举值<br>TCP;<br>HTTP;</p>
    */
    @SerializedName("ConsumerGroupType")
    @Expose
    private String ConsumerGroupType;

    /**
    * <p>绑定的标签列表</p>
    */
    @SerializedName("TagList")
    @Expose
    private Tag [] TagList;

    /**
     * Get <p>命名空间</p> 
     * @return Namespace <p>命名空间</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>命名空间</p>
     * @param Namespace <p>命名空间</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>消费组名称</p> 
     * @return GroupName <p>消费组名称</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>消费组名称</p>
     * @param GroupName <p>消费组名称</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get <p>是否开启广播消费</p> 
     * @return ConsumeBroadcastEnable <p>是否开启广播消费</p>
     */
    public Boolean getConsumeBroadcastEnable() {
        return this.ConsumeBroadcastEnable;
    }

    /**
     * Set <p>是否开启广播消费</p>
     * @param ConsumeBroadcastEnable <p>是否开启广播消费</p>
     */
    public void setConsumeBroadcastEnable(Boolean ConsumeBroadcastEnable) {
        this.ConsumeBroadcastEnable = ConsumeBroadcastEnable;
    }

    /**
     * Get <p>是否开启消费</p> 
     * @return ConsumeEnable <p>是否开启消费</p>
     */
    public Boolean getConsumeEnable() {
        return this.ConsumeEnable;
    }

    /**
     * Set <p>是否开启消费</p>
     * @param ConsumeEnable <p>是否开启消费</p>
     */
    public void setConsumeEnable(Boolean ConsumeEnable) {
        this.ConsumeEnable = ConsumeEnable;
    }

    /**
     * Get <p>备注信息</p> 
     * @return Remark <p>备注信息</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注信息</p>
     * @param Remark <p>备注信息</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>协议类型，支持以下枚举值<br>TCP;<br>HTTP;</p> 
     * @return ConsumerGroupType <p>协议类型，支持以下枚举值<br>TCP;<br>HTTP;</p>
     */
    public String getConsumerGroupType() {
        return this.ConsumerGroupType;
    }

    /**
     * Set <p>协议类型，支持以下枚举值<br>TCP;<br>HTTP;</p>
     * @param ConsumerGroupType <p>协议类型，支持以下枚举值<br>TCP;<br>HTTP;</p>
     */
    public void setConsumerGroupType(String ConsumerGroupType) {
        this.ConsumerGroupType = ConsumerGroupType;
    }

    /**
     * Get <p>绑定的标签列表</p> 
     * @return TagList <p>绑定的标签列表</p>
     */
    public Tag [] getTagList() {
        return this.TagList;
    }

    /**
     * Set <p>绑定的标签列表</p>
     * @param TagList <p>绑定的标签列表</p>
     */
    public void setTagList(Tag [] TagList) {
        this.TagList = TagList;
    }

    public RocketMQGroupConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RocketMQGroupConfig(RocketMQGroupConfig source) {
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.ConsumeBroadcastEnable != null) {
            this.ConsumeBroadcastEnable = new Boolean(source.ConsumeBroadcastEnable);
        }
        if (source.ConsumeEnable != null) {
            this.ConsumeEnable = new Boolean(source.ConsumeEnable);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.ConsumerGroupType != null) {
            this.ConsumerGroupType = new String(source.ConsumerGroupType);
        }
        if (source.TagList != null) {
            this.TagList = new Tag[source.TagList.length];
            for (int i = 0; i < source.TagList.length; i++) {
                this.TagList[i] = new Tag(source.TagList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "ConsumeBroadcastEnable", this.ConsumeBroadcastEnable);
        this.setParamSimple(map, prefix + "ConsumeEnable", this.ConsumeEnable);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "ConsumerGroupType", this.ConsumerGroupType);
        this.setParamArrayObj(map, prefix + "TagList.", this.TagList);

    }
}

