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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExposePortConfig extends AbstractModel {

    /**
    * <p>是否开启暴露容器服务端口</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>vpc id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>clb id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClbId")
    @Expose
    private String ClbId;

    /**
    * <p>clb domain</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClbHost")
    @Expose
    private String ClbHost;

    /**
    * <p>单条暴露端口信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PortElements")
    @Expose
    private PortElement [] PortElements;

    /**
     * Get <p>是否开启暴露容器服务端口</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Enable <p>是否开启暴露容器服务端口</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否开启暴露容器服务端口</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Enable <p>是否开启暴露容器服务端口</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>vpc id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VpcId <p>vpc id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>vpc id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VpcId <p>vpc id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>clb id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClbId <p>clb id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getClbId() {
        return this.ClbId;
    }

    /**
     * Set <p>clb id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClbId <p>clb id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClbId(String ClbId) {
        this.ClbId = ClbId;
    }

    /**
     * Get <p>clb domain</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClbHost <p>clb domain</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getClbHost() {
        return this.ClbHost;
    }

    /**
     * Set <p>clb domain</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClbHost <p>clb domain</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClbHost(String ClbHost) {
        this.ClbHost = ClbHost;
    }

    /**
     * Get <p>单条暴露端口信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PortElements <p>单条暴露端口信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PortElement [] getPortElements() {
        return this.PortElements;
    }

    /**
     * Set <p>单条暴露端口信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PortElements <p>单条暴露端口信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPortElements(PortElement [] PortElements) {
        this.PortElements = PortElements;
    }

    public ExposePortConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExposePortConfig(ExposePortConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.ClbId != null) {
            this.ClbId = new String(source.ClbId);
        }
        if (source.ClbHost != null) {
            this.ClbHost = new String(source.ClbHost);
        }
        if (source.PortElements != null) {
            this.PortElements = new PortElement[source.PortElements.length];
            for (int i = 0; i < source.PortElements.length; i++) {
                this.PortElements[i] = new PortElement(source.PortElements[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "ClbId", this.ClbId);
        this.setParamSimple(map, prefix + "ClbHost", this.ClbHost);
        this.setParamArrayObj(map, prefix + "PortElements.", this.PortElements);

    }
}

