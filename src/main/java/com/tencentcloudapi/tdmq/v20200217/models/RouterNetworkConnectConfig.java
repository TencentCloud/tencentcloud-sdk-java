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

public class RouterNetworkConnectConfig extends AbstractModel {

    /**
    * <p>网络连接方式。<br>VPC：私有网络<br>PUBLIC：公网<br>VGW：专线</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NetworkConnectType")
    @Expose
    private String NetworkConnectType;

    /**
    * <p>VPC ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网 ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>专线类型，网络连接方式为专线时必填。<br>CCN：云联网<br>DCG：专线网关</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VgwType")
    @Expose
    private String VgwType;

    /**
    * <p>云联网 ID 或专线网关 ID，网络连接方式为专线时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExtraNetworkId")
    @Expose
    private String ExtraNetworkId;

    /**
     * Get <p>网络连接方式。<br>VPC：私有网络<br>PUBLIC：公网<br>VGW：专线</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NetworkConnectType <p>网络连接方式。<br>VPC：私有网络<br>PUBLIC：公网<br>VGW：专线</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNetworkConnectType() {
        return this.NetworkConnectType;
    }

    /**
     * Set <p>网络连接方式。<br>VPC：私有网络<br>PUBLIC：公网<br>VGW：专线</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NetworkConnectType <p>网络连接方式。<br>VPC：私有网络<br>PUBLIC：公网<br>VGW：专线</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNetworkConnectType(String NetworkConnectType) {
        this.NetworkConnectType = NetworkConnectType;
    }

    /**
     * Get <p>VPC ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VpcId <p>VPC ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VpcId <p>VPC ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网 ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SubnetId <p>子网 ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网 ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SubnetId <p>子网 ID，网络连接方式为 VPC 时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>专线类型，网络连接方式为专线时必填。<br>CCN：云联网<br>DCG：专线网关</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VgwType <p>专线类型，网络连接方式为专线时必填。<br>CCN：云联网<br>DCG：专线网关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVgwType() {
        return this.VgwType;
    }

    /**
     * Set <p>专线类型，网络连接方式为专线时必填。<br>CCN：云联网<br>DCG：专线网关</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VgwType <p>专线类型，网络连接方式为专线时必填。<br>CCN：云联网<br>DCG：专线网关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVgwType(String VgwType) {
        this.VgwType = VgwType;
    }

    /**
     * Get <p>云联网 ID 或专线网关 ID，网络连接方式为专线时必填</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExtraNetworkId <p>云联网 ID 或专线网关 ID，网络连接方式为专线时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExtraNetworkId() {
        return this.ExtraNetworkId;
    }

    /**
     * Set <p>云联网 ID 或专线网关 ID，网络连接方式为专线时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExtraNetworkId <p>云联网 ID 或专线网关 ID，网络连接方式为专线时必填</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExtraNetworkId(String ExtraNetworkId) {
        this.ExtraNetworkId = ExtraNetworkId;
    }

    public RouterNetworkConnectConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RouterNetworkConnectConfig(RouterNetworkConnectConfig source) {
        if (source.NetworkConnectType != null) {
            this.NetworkConnectType = new String(source.NetworkConnectType);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.VgwType != null) {
            this.VgwType = new String(source.VgwType);
        }
        if (source.ExtraNetworkId != null) {
            this.ExtraNetworkId = new String(source.ExtraNetworkId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NetworkConnectType", this.NetworkConnectType);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "VgwType", this.VgwType);
        this.setParamSimple(map, prefix + "ExtraNetworkId", this.ExtraNetworkId);

    }
}

