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

public class BgpNeighborAddress extends AbstractModel {

    /**
    * <p>公网IPv4</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ipv4")
    @Expose
    private String Ipv4;

    /**
    * <p>公网IPv6</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ipv6")
    @Expose
    private String Ipv6;

    /**
     * Get <p>公网IPv4</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Ipv4 <p>公网IPv4</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIpv4() {
        return this.Ipv4;
    }

    /**
     * Set <p>公网IPv4</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Ipv4 <p>公网IPv4</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIpv4(String Ipv4) {
        this.Ipv4 = Ipv4;
    }

    /**
     * Get <p>公网IPv6</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Ipv6 <p>公网IPv6</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIpv6() {
        return this.Ipv6;
    }

    /**
     * Set <p>公网IPv6</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Ipv6 <p>公网IPv6</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIpv6(String Ipv6) {
        this.Ipv6 = Ipv6;
    }

    public BgpNeighborAddress() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BgpNeighborAddress(BgpNeighborAddress source) {
        if (source.Ipv4 != null) {
            this.Ipv4 = new String(source.Ipv4);
        }
        if (source.Ipv6 != null) {
            this.Ipv6 = new String(source.Ipv6);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ipv4", this.Ipv4);
        this.setParamSimple(map, prefix + "Ipv6", this.Ipv6);

    }
}

