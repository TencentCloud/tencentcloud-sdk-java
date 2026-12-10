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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WideTableNodeInfo extends AbstractModel {

    /**
    * <p>节点名（pod 名）</p>
    */
    @SerializedName("NodeName")
    @Expose
    private String NodeName;

    /**
    * <p>节点 IP 地址</p>
    */
    @SerializedName("Ip")
    @Expose
    private String Ip;

    /**
    * <p>节点状态（上游视角），如 running</p>
    */
    @SerializedName("NodeStatus")
    @Expose
    private String NodeStatus;

    /**
    * <p>数据盘容量(GB)</p>
    */
    @SerializedName("DataDisk")
    @Expose
    private Long DataDisk;

    /**
    * <p>日志盘容量(GB)</p>
    */
    @SerializedName("LogDisk")
    @Expose
    private Long LogDisk;

    /**
    * <p>节点ID（上游 TDSQL-B 节点标识）</p>
    */
    @SerializedName("NodeId")
    @Expose
    private String NodeId;

    /**
     * Get <p>节点名（pod 名）</p> 
     * @return NodeName <p>节点名（pod 名）</p>
     */
    public String getNodeName() {
        return this.NodeName;
    }

    /**
     * Set <p>节点名（pod 名）</p>
     * @param NodeName <p>节点名（pod 名）</p>
     */
    public void setNodeName(String NodeName) {
        this.NodeName = NodeName;
    }

    /**
     * Get <p>节点 IP 地址</p> 
     * @return Ip <p>节点 IP 地址</p>
     */
    public String getIp() {
        return this.Ip;
    }

    /**
     * Set <p>节点 IP 地址</p>
     * @param Ip <p>节点 IP 地址</p>
     */
    public void setIp(String Ip) {
        this.Ip = Ip;
    }

    /**
     * Get <p>节点状态（上游视角），如 running</p> 
     * @return NodeStatus <p>节点状态（上游视角），如 running</p>
     */
    public String getNodeStatus() {
        return this.NodeStatus;
    }

    /**
     * Set <p>节点状态（上游视角），如 running</p>
     * @param NodeStatus <p>节点状态（上游视角），如 running</p>
     */
    public void setNodeStatus(String NodeStatus) {
        this.NodeStatus = NodeStatus;
    }

    /**
     * Get <p>数据盘容量(GB)</p> 
     * @return DataDisk <p>数据盘容量(GB)</p>
     */
    public Long getDataDisk() {
        return this.DataDisk;
    }

    /**
     * Set <p>数据盘容量(GB)</p>
     * @param DataDisk <p>数据盘容量(GB)</p>
     */
    public void setDataDisk(Long DataDisk) {
        this.DataDisk = DataDisk;
    }

    /**
     * Get <p>日志盘容量(GB)</p> 
     * @return LogDisk <p>日志盘容量(GB)</p>
     */
    public Long getLogDisk() {
        return this.LogDisk;
    }

    /**
     * Set <p>日志盘容量(GB)</p>
     * @param LogDisk <p>日志盘容量(GB)</p>
     */
    public void setLogDisk(Long LogDisk) {
        this.LogDisk = LogDisk;
    }

    /**
     * Get <p>节点ID（上游 TDSQL-B 节点标识）</p> 
     * @return NodeId <p>节点ID（上游 TDSQL-B 节点标识）</p>
     */
    public String getNodeId() {
        return this.NodeId;
    }

    /**
     * Set <p>节点ID（上游 TDSQL-B 节点标识）</p>
     * @param NodeId <p>节点ID（上游 TDSQL-B 节点标识）</p>
     */
    public void setNodeId(String NodeId) {
        this.NodeId = NodeId;
    }

    public WideTableNodeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WideTableNodeInfo(WideTableNodeInfo source) {
        if (source.NodeName != null) {
            this.NodeName = new String(source.NodeName);
        }
        if (source.Ip != null) {
            this.Ip = new String(source.Ip);
        }
        if (source.NodeStatus != null) {
            this.NodeStatus = new String(source.NodeStatus);
        }
        if (source.DataDisk != null) {
            this.DataDisk = new Long(source.DataDisk);
        }
        if (source.LogDisk != null) {
            this.LogDisk = new Long(source.LogDisk);
        }
        if (source.NodeId != null) {
            this.NodeId = new String(source.NodeId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NodeName", this.NodeName);
        this.setParamSimple(map, prefix + "Ip", this.Ip);
        this.setParamSimple(map, prefix + "NodeStatus", this.NodeStatus);
        this.setParamSimple(map, prefix + "DataDisk", this.DataDisk);
        this.setParamSimple(map, prefix + "LogDisk", this.LogDisk);
        this.setParamSimple(map, prefix + "NodeId", this.NodeId);

    }
}

