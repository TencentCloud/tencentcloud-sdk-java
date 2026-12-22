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

public class ContainerCidrConfig extends AbstractModel {

    /**
    * <p>名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>容器网段列表，1-10 个，IPv4 私有地址段标准 CIDR，掩码 /16-/28</p>
    */
    @SerializedName("ContainerCidrList")
    @Expose
    private String [] ContainerCidrList;

    /**
    * <p>排除 IP 列表，最多 50 条，单个 IP 或 CIDR，需落在本条容器网段内</p>
    */
    @SerializedName("ExcludeIpList")
    @Expose
    private String [] ExcludeIpList;

    /**
    * <p>适用节点范围：ALL（全部节点，含后续新增）/ SPECIFIED（指定节点 IP 范围）</p>
    */
    @SerializedName("NodeScope")
    @Expose
    private String NodeScope;

    /**
    * <p>适用节点 IP 范围，单个 IP 或 CIDR；NodeScope=SPECIFIED 时必填</p>
    */
    @SerializedName("NodeIpRangeList")
    @Expose
    private String [] NodeIpRangeList;

    /**
     * Get <p>名称</p> 
     * @return Name <p>名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名称</p>
     * @param Name <p>名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>容器网段列表，1-10 个，IPv4 私有地址段标准 CIDR，掩码 /16-/28</p> 
     * @return ContainerCidrList <p>容器网段列表，1-10 个，IPv4 私有地址段标准 CIDR，掩码 /16-/28</p>
     */
    public String [] getContainerCidrList() {
        return this.ContainerCidrList;
    }

    /**
     * Set <p>容器网段列表，1-10 个，IPv4 私有地址段标准 CIDR，掩码 /16-/28</p>
     * @param ContainerCidrList <p>容器网段列表，1-10 个，IPv4 私有地址段标准 CIDR，掩码 /16-/28</p>
     */
    public void setContainerCidrList(String [] ContainerCidrList) {
        this.ContainerCidrList = ContainerCidrList;
    }

    /**
     * Get <p>排除 IP 列表，最多 50 条，单个 IP 或 CIDR，需落在本条容器网段内</p> 
     * @return ExcludeIpList <p>排除 IP 列表，最多 50 条，单个 IP 或 CIDR，需落在本条容器网段内</p>
     */
    public String [] getExcludeIpList() {
        return this.ExcludeIpList;
    }

    /**
     * Set <p>排除 IP 列表，最多 50 条，单个 IP 或 CIDR，需落在本条容器网段内</p>
     * @param ExcludeIpList <p>排除 IP 列表，最多 50 条，单个 IP 或 CIDR，需落在本条容器网段内</p>
     */
    public void setExcludeIpList(String [] ExcludeIpList) {
        this.ExcludeIpList = ExcludeIpList;
    }

    /**
     * Get <p>适用节点范围：ALL（全部节点，含后续新增）/ SPECIFIED（指定节点 IP 范围）</p> 
     * @return NodeScope <p>适用节点范围：ALL（全部节点，含后续新增）/ SPECIFIED（指定节点 IP 范围）</p>
     */
    public String getNodeScope() {
        return this.NodeScope;
    }

    /**
     * Set <p>适用节点范围：ALL（全部节点，含后续新增）/ SPECIFIED（指定节点 IP 范围）</p>
     * @param NodeScope <p>适用节点范围：ALL（全部节点，含后续新增）/ SPECIFIED（指定节点 IP 范围）</p>
     */
    public void setNodeScope(String NodeScope) {
        this.NodeScope = NodeScope;
    }

    /**
     * Get <p>适用节点 IP 范围，单个 IP 或 CIDR；NodeScope=SPECIFIED 时必填</p> 
     * @return NodeIpRangeList <p>适用节点 IP 范围，单个 IP 或 CIDR；NodeScope=SPECIFIED 时必填</p>
     */
    public String [] getNodeIpRangeList() {
        return this.NodeIpRangeList;
    }

    /**
     * Set <p>适用节点 IP 范围，单个 IP 或 CIDR；NodeScope=SPECIFIED 时必填</p>
     * @param NodeIpRangeList <p>适用节点 IP 范围，单个 IP 或 CIDR；NodeScope=SPECIFIED 时必填</p>
     */
    public void setNodeIpRangeList(String [] NodeIpRangeList) {
        this.NodeIpRangeList = NodeIpRangeList;
    }

    public ContainerCidrConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ContainerCidrConfig(ContainerCidrConfig source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ContainerCidrList != null) {
            this.ContainerCidrList = new String[source.ContainerCidrList.length];
            for (int i = 0; i < source.ContainerCidrList.length; i++) {
                this.ContainerCidrList[i] = new String(source.ContainerCidrList[i]);
            }
        }
        if (source.ExcludeIpList != null) {
            this.ExcludeIpList = new String[source.ExcludeIpList.length];
            for (int i = 0; i < source.ExcludeIpList.length; i++) {
                this.ExcludeIpList[i] = new String(source.ExcludeIpList[i]);
            }
        }
        if (source.NodeScope != null) {
            this.NodeScope = new String(source.NodeScope);
        }
        if (source.NodeIpRangeList != null) {
            this.NodeIpRangeList = new String[source.NodeIpRangeList.length];
            for (int i = 0; i < source.NodeIpRangeList.length; i++) {
                this.NodeIpRangeList[i] = new String(source.NodeIpRangeList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "ContainerCidrList.", this.ContainerCidrList);
        this.setParamArraySimple(map, prefix + "ExcludeIpList.", this.ExcludeIpList);
        this.setParamSimple(map, prefix + "NodeScope", this.NodeScope);
        this.setParamArraySimple(map, prefix + "NodeIpRangeList.", this.NodeIpRangeList);

    }
}

