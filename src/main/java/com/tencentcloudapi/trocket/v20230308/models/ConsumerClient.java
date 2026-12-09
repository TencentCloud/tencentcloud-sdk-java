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

public class ConsumerClient extends AbstractModel {

    /**
    * <p>客户端ID</p>
    */
    @SerializedName("ClientId")
    @Expose
    private String ClientId;

    /**
    * <p>客户端地址</p>
    */
    @SerializedName("ClientAddr")
    @Expose
    private String ClientAddr;

    /**
    * <p>客户端SDK语言</p>
    */
    @SerializedName("Language")
    @Expose
    private String Language;

    /**
    * <p>客户端SDK版本</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>客户端消费堆积</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConsumerLag")
    @Expose
    private Long ConsumerLag;

    /**
    * <p>消费者客户端类型，枚举值如下：</p><ul><li>grpc：GRPC协议</li><li>remoting：Remoting协议</li><li>http：HTTP协议</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChannelProtocol")
    @Expose
    private String ChannelProtocol;

    /**
    * <p>开启灰度消费特性后，此值为消费者实例的灰度标签</p><p>参数格式：gray-label</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConsumerLabel")
    @Expose
    private String ConsumerLabel;

    /**
     * Get <p>客户端ID</p> 
     * @return ClientId <p>客户端ID</p>
     */
    public String getClientId() {
        return this.ClientId;
    }

    /**
     * Set <p>客户端ID</p>
     * @param ClientId <p>客户端ID</p>
     */
    public void setClientId(String ClientId) {
        this.ClientId = ClientId;
    }

    /**
     * Get <p>客户端地址</p> 
     * @return ClientAddr <p>客户端地址</p>
     */
    public String getClientAddr() {
        return this.ClientAddr;
    }

    /**
     * Set <p>客户端地址</p>
     * @param ClientAddr <p>客户端地址</p>
     */
    public void setClientAddr(String ClientAddr) {
        this.ClientAddr = ClientAddr;
    }

    /**
     * Get <p>客户端SDK语言</p> 
     * @return Language <p>客户端SDK语言</p>
     */
    public String getLanguage() {
        return this.Language;
    }

    /**
     * Set <p>客户端SDK语言</p>
     * @param Language <p>客户端SDK语言</p>
     */
    public void setLanguage(String Language) {
        this.Language = Language;
    }

    /**
     * Get <p>客户端SDK版本</p> 
     * @return Version <p>客户端SDK版本</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>客户端SDK版本</p>
     * @param Version <p>客户端SDK版本</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>客户端消费堆积</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConsumerLag <p>客户端消费堆积</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getConsumerLag() {
        return this.ConsumerLag;
    }

    /**
     * Set <p>客户端消费堆积</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConsumerLag <p>客户端消费堆积</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConsumerLag(Long ConsumerLag) {
        this.ConsumerLag = ConsumerLag;
    }

    /**
     * Get <p>消费者客户端类型，枚举值如下：</p><ul><li>grpc：GRPC协议</li><li>remoting：Remoting协议</li><li>http：HTTP协议</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChannelProtocol <p>消费者客户端类型，枚举值如下：</p><ul><li>grpc：GRPC协议</li><li>remoting：Remoting协议</li><li>http：HTTP协议</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getChannelProtocol() {
        return this.ChannelProtocol;
    }

    /**
     * Set <p>消费者客户端类型，枚举值如下：</p><ul><li>grpc：GRPC协议</li><li>remoting：Remoting协议</li><li>http：HTTP协议</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChannelProtocol <p>消费者客户端类型，枚举值如下：</p><ul><li>grpc：GRPC协议</li><li>remoting：Remoting协议</li><li>http：HTTP协议</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChannelProtocol(String ChannelProtocol) {
        this.ChannelProtocol = ChannelProtocol;
    }

    /**
     * Get <p>开启灰度消费特性后，此值为消费者实例的灰度标签</p><p>参数格式：gray-label</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConsumerLabel <p>开启灰度消费特性后，此值为消费者实例的灰度标签</p><p>参数格式：gray-label</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConsumerLabel() {
        return this.ConsumerLabel;
    }

    /**
     * Set <p>开启灰度消费特性后，此值为消费者实例的灰度标签</p><p>参数格式：gray-label</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConsumerLabel <p>开启灰度消费特性后，此值为消费者实例的灰度标签</p><p>参数格式：gray-label</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConsumerLabel(String ConsumerLabel) {
        this.ConsumerLabel = ConsumerLabel;
    }

    public ConsumerClient() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConsumerClient(ConsumerClient source) {
        if (source.ClientId != null) {
            this.ClientId = new String(source.ClientId);
        }
        if (source.ClientAddr != null) {
            this.ClientAddr = new String(source.ClientAddr);
        }
        if (source.Language != null) {
            this.Language = new String(source.Language);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.ConsumerLag != null) {
            this.ConsumerLag = new Long(source.ConsumerLag);
        }
        if (source.ChannelProtocol != null) {
            this.ChannelProtocol = new String(source.ChannelProtocol);
        }
        if (source.ConsumerLabel != null) {
            this.ConsumerLabel = new String(source.ConsumerLabel);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClientId", this.ClientId);
        this.setParamSimple(map, prefix + "ClientAddr", this.ClientAddr);
        this.setParamSimple(map, prefix + "Language", this.Language);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "ConsumerLag", this.ConsumerLag);
        this.setParamSimple(map, prefix + "ChannelProtocol", this.ChannelProtocol);
        this.setParamSimple(map, prefix + "ConsumerLabel", this.ConsumerLabel);

    }
}

