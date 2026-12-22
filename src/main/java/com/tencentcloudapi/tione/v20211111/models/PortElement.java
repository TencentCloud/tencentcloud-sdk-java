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

public class PortElement extends AbstractModel {

    /**
    * 任意符合条件字符串
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 容器服务监听端口号
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ServiceListenPort")
    @Expose
    private Long ServiceListenPort;

    /**
    * CLB监听暴露端口号
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublicVisitPort")
    @Expose
    private Long PublicVisitPort;

    /**
    * 端口绑定状态
    */
    @SerializedName("BindStatus")
    @Expose
    private String BindStatus;

    /**
    * 协议
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * 是否取消绑定 Clb
    */
    @SerializedName("UnbindClb")
    @Expose
    private Boolean UnbindClb;

    /**
     * Get 任意符合条件字符串
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name 任意符合条件字符串
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 任意符合条件字符串
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name 任意符合条件字符串
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 容器服务监听端口号
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ServiceListenPort 容器服务监听端口号
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getServiceListenPort() {
        return this.ServiceListenPort;
    }

    /**
     * Set 容器服务监听端口号
注意：此字段可能返回 null，表示取不到有效值。
     * @param ServiceListenPort 容器服务监听端口号
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setServiceListenPort(Long ServiceListenPort) {
        this.ServiceListenPort = ServiceListenPort;
    }

    /**
     * Get CLB监听暴露端口号
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublicVisitPort CLB监听暴露端口号
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPublicVisitPort() {
        return this.PublicVisitPort;
    }

    /**
     * Set CLB监听暴露端口号
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublicVisitPort CLB监听暴露端口号
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublicVisitPort(Long PublicVisitPort) {
        this.PublicVisitPort = PublicVisitPort;
    }

    /**
     * Get 端口绑定状态 
     * @return BindStatus 端口绑定状态
     */
    public String getBindStatus() {
        return this.BindStatus;
    }

    /**
     * Set 端口绑定状态
     * @param BindStatus 端口绑定状态
     */
    public void setBindStatus(String BindStatus) {
        this.BindStatus = BindStatus;
    }

    /**
     * Get 协议 
     * @return Protocol 协议
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set 协议
     * @param Protocol 协议
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get 是否取消绑定 Clb 
     * @return UnbindClb 是否取消绑定 Clb
     */
    public Boolean getUnbindClb() {
        return this.UnbindClb;
    }

    /**
     * Set 是否取消绑定 Clb
     * @param UnbindClb 是否取消绑定 Clb
     */
    public void setUnbindClb(Boolean UnbindClb) {
        this.UnbindClb = UnbindClb;
    }

    public PortElement() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PortElement(PortElement source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ServiceListenPort != null) {
            this.ServiceListenPort = new Long(source.ServiceListenPort);
        }
        if (source.PublicVisitPort != null) {
            this.PublicVisitPort = new Long(source.PublicVisitPort);
        }
        if (source.BindStatus != null) {
            this.BindStatus = new String(source.BindStatus);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.UnbindClb != null) {
            this.UnbindClb = new Boolean(source.UnbindClb);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ServiceListenPort", this.ServiceListenPort);
        this.setParamSimple(map, prefix + "PublicVisitPort", this.PublicVisitPort);
        this.setParamSimple(map, prefix + "BindStatus", this.BindStatus);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "UnbindClb", this.UnbindClb);

    }
}

