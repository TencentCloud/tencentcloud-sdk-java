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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIAgentMachineInfo extends AbstractModel {

    /**
    * <p>机器所属专区类型</p><p>枚举值：</p><ul><li>CVM：云服务器</li><li>BM：黑石</li><li>ECM：边缘计算</li><li>LH：轻量应用服务器</li><li>EKS-NATIVE：TKE原生节点</li><li>Other：混合云专区</li></ul>
    */
    @SerializedName("MachineType")
    @Expose
    private String MachineType;

    /**
    * <p>主机 agent 状态</p><p>枚举值：</p><ul><li>在线： ONLINE</li><li>离线： OFFLINE</li><li>未安装： UNINSTALL</li></ul>
    */
    @SerializedName("AgentStatus")
    @Expose
    private String AgentStatus;

    /**
    * <p>公网 IP</p>
    */
    @SerializedName("WanIP")
    @Expose
    private String WanIP;

    /**
    * <p>内网 IP</p>
    */
    @SerializedName("PrivateIP")
    @Expose
    private String PrivateIP;

    /**
    * <p>资产标签列表，包含标签 ID、键值、中英文名称和颜色</p>
    */
    @SerializedName("TagItems")
    @Expose
    private MiniTagItem [] TagItems;

    /**
    * <p>云主机唯一标识</p>
    */
    @SerializedName("Quuid")
    @Expose
    private String Quuid;

    /**
    * <p>地域数字 ID</p>
    */
    @SerializedName("RegionId")
    @Expose
    private Long RegionId;

    /**
     * Get <p>机器所属专区类型</p><p>枚举值：</p><ul><li>CVM：云服务器</li><li>BM：黑石</li><li>ECM：边缘计算</li><li>LH：轻量应用服务器</li><li>EKS-NATIVE：TKE原生节点</li><li>Other：混合云专区</li></ul> 
     * @return MachineType <p>机器所属专区类型</p><p>枚举值：</p><ul><li>CVM：云服务器</li><li>BM：黑石</li><li>ECM：边缘计算</li><li>LH：轻量应用服务器</li><li>EKS-NATIVE：TKE原生节点</li><li>Other：混合云专区</li></ul>
     */
    public String getMachineType() {
        return this.MachineType;
    }

    /**
     * Set <p>机器所属专区类型</p><p>枚举值：</p><ul><li>CVM：云服务器</li><li>BM：黑石</li><li>ECM：边缘计算</li><li>LH：轻量应用服务器</li><li>EKS-NATIVE：TKE原生节点</li><li>Other：混合云专区</li></ul>
     * @param MachineType <p>机器所属专区类型</p><p>枚举值：</p><ul><li>CVM：云服务器</li><li>BM：黑石</li><li>ECM：边缘计算</li><li>LH：轻量应用服务器</li><li>EKS-NATIVE：TKE原生节点</li><li>Other：混合云专区</li></ul>
     */
    public void setMachineType(String MachineType) {
        this.MachineType = MachineType;
    }

    /**
     * Get <p>主机 agent 状态</p><p>枚举值：</p><ul><li>在线： ONLINE</li><li>离线： OFFLINE</li><li>未安装： UNINSTALL</li></ul> 
     * @return AgentStatus <p>主机 agent 状态</p><p>枚举值：</p><ul><li>在线： ONLINE</li><li>离线： OFFLINE</li><li>未安装： UNINSTALL</li></ul>
     */
    public String getAgentStatus() {
        return this.AgentStatus;
    }

    /**
     * Set <p>主机 agent 状态</p><p>枚举值：</p><ul><li>在线： ONLINE</li><li>离线： OFFLINE</li><li>未安装： UNINSTALL</li></ul>
     * @param AgentStatus <p>主机 agent 状态</p><p>枚举值：</p><ul><li>在线： ONLINE</li><li>离线： OFFLINE</li><li>未安装： UNINSTALL</li></ul>
     */
    public void setAgentStatus(String AgentStatus) {
        this.AgentStatus = AgentStatus;
    }

    /**
     * Get <p>公网 IP</p> 
     * @return WanIP <p>公网 IP</p>
     */
    public String getWanIP() {
        return this.WanIP;
    }

    /**
     * Set <p>公网 IP</p>
     * @param WanIP <p>公网 IP</p>
     */
    public void setWanIP(String WanIP) {
        this.WanIP = WanIP;
    }

    /**
     * Get <p>内网 IP</p> 
     * @return PrivateIP <p>内网 IP</p>
     */
    public String getPrivateIP() {
        return this.PrivateIP;
    }

    /**
     * Set <p>内网 IP</p>
     * @param PrivateIP <p>内网 IP</p>
     */
    public void setPrivateIP(String PrivateIP) {
        this.PrivateIP = PrivateIP;
    }

    /**
     * Get <p>资产标签列表，包含标签 ID、键值、中英文名称和颜色</p> 
     * @return TagItems <p>资产标签列表，包含标签 ID、键值、中英文名称和颜色</p>
     */
    public MiniTagItem [] getTagItems() {
        return this.TagItems;
    }

    /**
     * Set <p>资产标签列表，包含标签 ID、键值、中英文名称和颜色</p>
     * @param TagItems <p>资产标签列表，包含标签 ID、键值、中英文名称和颜色</p>
     */
    public void setTagItems(MiniTagItem [] TagItems) {
        this.TagItems = TagItems;
    }

    /**
     * Get <p>云主机唯一标识</p> 
     * @return Quuid <p>云主机唯一标识</p>
     */
    public String getQuuid() {
        return this.Quuid;
    }

    /**
     * Set <p>云主机唯一标识</p>
     * @param Quuid <p>云主机唯一标识</p>
     */
    public void setQuuid(String Quuid) {
        this.Quuid = Quuid;
    }

    /**
     * Get <p>地域数字 ID</p> 
     * @return RegionId <p>地域数字 ID</p>
     */
    public Long getRegionId() {
        return this.RegionId;
    }

    /**
     * Set <p>地域数字 ID</p>
     * @param RegionId <p>地域数字 ID</p>
     */
    public void setRegionId(Long RegionId) {
        this.RegionId = RegionId;
    }

    public AIAgentMachineInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentMachineInfo(AIAgentMachineInfo source) {
        if (source.MachineType != null) {
            this.MachineType = new String(source.MachineType);
        }
        if (source.AgentStatus != null) {
            this.AgentStatus = new String(source.AgentStatus);
        }
        if (source.WanIP != null) {
            this.WanIP = new String(source.WanIP);
        }
        if (source.PrivateIP != null) {
            this.PrivateIP = new String(source.PrivateIP);
        }
        if (source.TagItems != null) {
            this.TagItems = new MiniTagItem[source.TagItems.length];
            for (int i = 0; i < source.TagItems.length; i++) {
                this.TagItems[i] = new MiniTagItem(source.TagItems[i]);
            }
        }
        if (source.Quuid != null) {
            this.Quuid = new String(source.Quuid);
        }
        if (source.RegionId != null) {
            this.RegionId = new Long(source.RegionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MachineType", this.MachineType);
        this.setParamSimple(map, prefix + "AgentStatus", this.AgentStatus);
        this.setParamSimple(map, prefix + "WanIP", this.WanIP);
        this.setParamSimple(map, prefix + "PrivateIP", this.PrivateIP);
        this.setParamArrayObj(map, prefix + "TagItems.", this.TagItems);
        this.setParamSimple(map, prefix + "Quuid", this.Quuid);
        this.setParamSimple(map, prefix + "RegionId", this.RegionId);

    }
}

