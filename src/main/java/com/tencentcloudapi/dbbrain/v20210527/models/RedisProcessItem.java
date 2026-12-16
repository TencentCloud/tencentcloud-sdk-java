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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RedisProcessItem extends AbstractModel {

    /**
    * <p>会话 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>访问来源，IP 地址和端口号。格式：IP:Port。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Address")
    @Expose
    private String Address;

    /**
    * <p>文件描述符。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FileDescriptor")
    @Expose
    private Long FileDescriptor;

    /**
    * <p>会话名称，使用 CLIENT SETNAME 命令设置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>最后一次执行的命令。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LastCommand")
    @Expose
    private String LastCommand;

    /**
    * <p>会话存活时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Age")
    @Expose
    private Long Age;

    /**
    * <p>最后一次执行命令后空闲的时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Idle")
    @Expose
    private Long Idle;

    /**
    * <p>会话所属的 Proxy 节点 ID（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProxyId")
    @Expose
    private String ProxyId;

    /**
    * <p>会话所属的 Node 节点 ID（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeId")
    @Expose
    private String NodeId;

    /**
     * Get <p>会话 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id <p>会话 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>会话 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id <p>会话 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>访问来源，IP 地址和端口号。格式：IP:Port。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Address <p>访问来源，IP 地址和端口号。格式：IP:Port。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAddress() {
        return this.Address;
    }

    /**
     * Set <p>访问来源，IP 地址和端口号。格式：IP:Port。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Address <p>访问来源，IP 地址和端口号。格式：IP:Port。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAddress(String Address) {
        this.Address = Address;
    }

    /**
     * Get <p>文件描述符。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FileDescriptor <p>文件描述符。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getFileDescriptor() {
        return this.FileDescriptor;
    }

    /**
     * Set <p>文件描述符。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FileDescriptor <p>文件描述符。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFileDescriptor(Long FileDescriptor) {
        this.FileDescriptor = FileDescriptor;
    }

    /**
     * Get <p>会话名称，使用 CLIENT SETNAME 命令设置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>会话名称，使用 CLIENT SETNAME 命令设置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>会话名称，使用 CLIENT SETNAME 命令设置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>会话名称，使用 CLIENT SETNAME 命令设置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>最后一次执行的命令。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LastCommand <p>最后一次执行的命令。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLastCommand() {
        return this.LastCommand;
    }

    /**
     * Set <p>最后一次执行的命令。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LastCommand <p>最后一次执行的命令。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLastCommand(String LastCommand) {
        this.LastCommand = LastCommand;
    }

    /**
     * Get <p>会话存活时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Age <p>会话存活时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAge() {
        return this.Age;
    }

    /**
     * Set <p>会话存活时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Age <p>会话存活时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAge(Long Age) {
        this.Age = Age;
    }

    /**
     * Get <p>最后一次执行命令后空闲的时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Idle <p>最后一次执行命令后空闲的时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getIdle() {
        return this.Idle;
    }

    /**
     * Set <p>最后一次执行命令后空闲的时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Idle <p>最后一次执行命令后空闲的时间，单位：秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIdle(Long Idle) {
        this.Idle = Idle;
    }

    /**
     * Get <p>会话所属的 Proxy 节点 ID（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProxyId <p>会话所属的 Proxy 节点 ID（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProxyId() {
        return this.ProxyId;
    }

    /**
     * Set <p>会话所属的 Proxy 节点 ID（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProxyId <p>会话所属的 Proxy 节点 ID（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProxyId(String ProxyId) {
        this.ProxyId = ProxyId;
    }

    /**
     * Get <p>会话所属的 Node 节点 ID（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeId <p>会话所属的 Node 节点 ID（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNodeId() {
        return this.NodeId;
    }

    /**
     * Set <p>会话所属的 Node 节点 ID（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeId <p>会话所属的 Node 节点 ID（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeId(String NodeId) {
        this.NodeId = NodeId;
    }

    public RedisProcessItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RedisProcessItem(RedisProcessItem source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Address != null) {
            this.Address = new String(source.Address);
        }
        if (source.FileDescriptor != null) {
            this.FileDescriptor = new Long(source.FileDescriptor);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.LastCommand != null) {
            this.LastCommand = new String(source.LastCommand);
        }
        if (source.Age != null) {
            this.Age = new Long(source.Age);
        }
        if (source.Idle != null) {
            this.Idle = new Long(source.Idle);
        }
        if (source.ProxyId != null) {
            this.ProxyId = new String(source.ProxyId);
        }
        if (source.NodeId != null) {
            this.NodeId = new String(source.NodeId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Address", this.Address);
        this.setParamSimple(map, prefix + "FileDescriptor", this.FileDescriptor);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "LastCommand", this.LastCommand);
        this.setParamSimple(map, prefix + "Age", this.Age);
        this.setParamSimple(map, prefix + "Idle", this.Idle);
        this.setParamSimple(map, prefix + "ProxyId", this.ProxyId);
        this.setParamSimple(map, prefix + "NodeId", this.NodeId);

    }
}

