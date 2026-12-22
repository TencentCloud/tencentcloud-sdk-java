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
package com.tencentcloudapi.edgezone.v20260401.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PublicNetworkSegment extends AbstractModel {

    /**
    * <p>网段Cidr</p>
    */
    @SerializedName("Cidr")
    @Expose
    private String Cidr;

    /**
    * <p>网关Ip</p>
    */
    @SerializedName("Gateway")
    @Expose
    private String Gateway;

    /**
    * <p>VlanId</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VlanId")
    @Expose
    private Long VlanId;

    /**
     * Get <p>网段Cidr</p> 
     * @return Cidr <p>网段Cidr</p>
     */
    public String getCidr() {
        return this.Cidr;
    }

    /**
     * Set <p>网段Cidr</p>
     * @param Cidr <p>网段Cidr</p>
     */
    public void setCidr(String Cidr) {
        this.Cidr = Cidr;
    }

    /**
     * Get <p>网关Ip</p> 
     * @return Gateway <p>网关Ip</p>
     */
    public String getGateway() {
        return this.Gateway;
    }

    /**
     * Set <p>网关Ip</p>
     * @param Gateway <p>网关Ip</p>
     */
    public void setGateway(String Gateway) {
        this.Gateway = Gateway;
    }

    /**
     * Get <p>VlanId</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VlanId <p>VlanId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getVlanId() {
        return this.VlanId;
    }

    /**
     * Set <p>VlanId</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VlanId <p>VlanId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVlanId(Long VlanId) {
        this.VlanId = VlanId;
    }

    public PublicNetworkSegment() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PublicNetworkSegment(PublicNetworkSegment source) {
        if (source.Cidr != null) {
            this.Cidr = new String(source.Cidr);
        }
        if (source.Gateway != null) {
            this.Gateway = new String(source.Gateway);
        }
        if (source.VlanId != null) {
            this.VlanId = new Long(source.VlanId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Cidr", this.Cidr);
        this.setParamSimple(map, prefix + "Gateway", this.Gateway);
        this.setParamSimple(map, prefix + "VlanId", this.VlanId);

    }
}

